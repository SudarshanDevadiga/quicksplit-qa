// CY01 - User Authentication (negative): invalid credentials must be rejected
describe('QuickSplit - Authentication', () => {
  it('CY01 - shows an error and stays on login for invalid credentials', () => {
    cy.visit('/');
    cy.get('#username').type('demo');
    cy.get('#password').type('wrongpass');
    cy.get('#login-btn').click();
    cy.get('#login-error').should('contain.text', 'Invalid credentials');
    cy.get('#app-view').should('not.be.visible');
    cy.screenshot('CY01-invalid-login');
  });
});
