describe('Pruebas de Carrito en Swag Labs', () => {
  it('Debe loguearse y agregar 4 productos al carrito', () => {
    cy.visit('https://www.saucedemo.com/');

    // Login
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();

    // Validar URL y Título
    cy.url().should('include', '/inventory.html');
    cy.title().should('eq', 'Swag Labs');

    // Agregar 4 productos
    // Seleccionamos los primeros 4 botones de "Add to cart"
    cy.get('.inventory_item').each(($el, index) => {
      if (index < 4) {
        const name = $el.find('.inventory_item_name').text();
        const price = $el.find('.inventory_item_price').text();
        
        cy.wrap($el).find('button').click();
        
        // Imprimir en la consola del navegador (y terminal de Cypress)
        cy.log(`Agregado: ${name} - ${price}`);
        console.log(`Agregado: ${name} - ${price}`);
      }
    });

    // Validar el badge del carrito
    cy.get('.shopping_cart_badge')
      .should('have.text', '4')
      .then(($badge) => {
        console.log(`Total de artículos en carrito: ${$badge.text()}`);
      });
  });
});