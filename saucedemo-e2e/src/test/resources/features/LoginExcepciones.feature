@excepciones
Feature: Excepciones en el login de SauceDemo

  Scenario: El usuario ingresa con usuario incorrecto
    Given el usuario ingresa a la pagina de SauceDemo
    When el usuario inicia sesion con usuario "usuario_incorrecto" y contraseña "secret_sauce"
    Then el usuario ve el mensaje de error "Epic sadface: Username and password do not match any user in this service"

  Scenario: El usuario ingresa con contraseña incorrecta
    Given el usuario ingresa a la pagina de SauceDemo
    When el usuario inicia sesion con usuario "standard_user" y contraseña "contraseña_incorrecta"
    Then el usuario ve el mensaje de error "Epic sadface: Username and password do not match any user in this service"

  Scenario: El usuario ingresa con campos vacios
    Given el usuario ingresa a la pagina de SauceDemo
    When el usuario inicia sesion con usuario "" y contraseña ""
    Then el usuario ve el mensaje de error "Epic sadface: Username is required"