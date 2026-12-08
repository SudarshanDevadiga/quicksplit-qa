pipeline {
    agent any
    // Requires on the Jenkins agent: Node 18+, JDK 17, Maven, Chrome, JMeter (on PATH).
    // Plugin: "HTML Publisher". Windows agent? Replace `sh` with `bat`.
    stages {
        stage('Checkout') { steps { checkout scm } }

        stage('Install & Start App') {
            steps {
                dir('app') {
                    sh 'npm install'
                    sh 'BUILD_ID=dontKillMe nohup node server.js > ../app.log 2>&1 &'
                }
                sh 'sleep 3 && curl -sf http://localhost:3000/api/health'
            }
        }

        stage('Selenium Tests') {
            steps { dir('selenium-tests') { sh 'mvn -q clean test -Dheadless=true' } }
        }

        stage('Cypress Test') {
            steps { dir('cypress-tests') { sh 'npm install && npx cypress run' } }
        }

        stage('JMeter Load Tests') {
            steps {
                sh 'rm -rf jmeter/results jmeter/report && mkdir -p jmeter/results'
                sh 'jmeter -n -t jmeter/QuickSplit_LoadTest.jmx -l jmeter/results/results.jtl -e -o jmeter/report'
            }
        }
    }
    post {
        always {
            publishHTML(target: [reportDir: 'selenium-tests/reports', reportFiles: 'ExtentReport.html',
                                 reportName: 'Extent Report', keepAll: true, allowMissing: true, alwaysLinkToLastBuild: true])
            publishHTML(target: [reportDir: 'jmeter/report', reportFiles: 'index.html',
                                 reportName: 'JMeter Report', keepAll: true, allowMissing: true])
            archiveArtifacts artifacts: 'selenium-tests/reports/**, selenium-tests/logs/**, cypress-tests/cypress/screenshots/**, jmeter/results/**', allowEmptyArchive: true
            sh 'pkill -f "node server.js" || true'
        }
    }
}
