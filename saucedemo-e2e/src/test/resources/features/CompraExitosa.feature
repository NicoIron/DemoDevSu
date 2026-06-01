@compra
Feature: Compra exitosa en SauceDemo

  Scenario: El usuario realiza una compra exitosa
    Given el usuario ingresa a la pagina de SauceDemo
    When el usuario inicia sesion con usuario "standard_user" y contraseña "secret_sauce"
    And el usuario agrega dos productos al carrito
    Then el carrito debe tener "2" productos
    And el usuario realiza la compra y ve el mensaje "Thank you for your order!"