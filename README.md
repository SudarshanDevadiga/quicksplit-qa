# QuickSplit – Software Testing & QA Project

```
app/              Node/Express app under test (UI + REST API)      -> http://localhost:3000
selenium-tests/   Selenium + TestNG + POM + Extent Reports + Log4j2 (6 test cases)
cypress-tests/    Cypress (1 scenario)
jmeter/           QuickSplit_LoadTest.jmx (3 load scenarios)
docs/             Defect_Report.md, Traceability_Matrix.md
Jenkinsfile       CI pipeline
```
Login: `demo` / `demo123`

## Run
```bash
# 1. Start the app (keep running)
cd app && npm install && npm start

# 2. Selenium (needs JDK 17+, Maven, Chrome)
cd selenium-tests && mvn clean test            # add -Dheadless=true for headless
#   report:      selenium-tests/reports/ExtentReport.html
#   screenshots: selenium-tests/reports/screenshots/
#   logs:        selenium-tests/logs/test.log

# 3. Cypress
cd cypress-tests && npm install && npx cypress run      # or: npx cypress open

# 4. JMeter (CLI, generates HTML dashboard)
jmeter -n -t jmeter/QuickSplit_LoadTest.jmx -l jmeter/results.jtl -e -o jmeter/report
#   or open the .jmx in the JMeter GUI
```
