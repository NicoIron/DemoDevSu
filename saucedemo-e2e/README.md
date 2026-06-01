SAUCEDEMO E2E - AUTOMATIZACIÓN DE PRUEBAS
==========================================

PRE-REQUISITOS
--------------
- Java JDK 11
- Maven 3.x
- Google Chrome instalado
- Conexión a internet

ESTRUCTURA DEL PROYECTO
------------------------
src/main/java/com/saucedemo/
  - userinterfaces/  -> Localizadores de elementos
  - tasks/           -> Acciones del usuario
  - questions/       -> Validaciones

src/test/java/com/saucedemo/tests/
  - StepDefinitios/  -> Step definitions de Cucumber
  - CucumberRunner   -> Runner de Cucumber

src/test/resources/
  - features/        -> Escenarios en Gherkin
  - junit-platform.properties -> Configuración de Cucumber

ESCENARIO DE PRUEBA
--------------------
1. Compra exitosa
- Login en https://www.saucedemo.com/
  Usuario: standard_user
  Contraseña: secret_sauce
- Agregar dos productos al carrito
- Validar que el carrito tiene 2 productos
- Completar el formulario de compra
- Finalizar la compra hasta la confirmación "Thank you for your order!"

2. Excepciones en el login (tag: @excepciones)
    - Login con usuario incorrecto
    - Login con contraseña incorrecta
    - Login con campos vacíos

CÓMO EJECUTAR
--------------
1. Clonar el repositorio:
   git clone https://github.com/NicoIron/sauceDemo.git

2. Abrir una terminal en la raíz del proyecto:
   cd saucedemo-e2e

3. Ejecutar todos los escenarios:
   mvn clean verify

4. Ejecutar solo los escenarios de compra:
   mvn clean verify "-Dcucumber.filter.tags=@compra" en Windos PowerShell

5. Ejecutar solo los escenarios de excepciones:
   mvn clean verify "-Dcucumber.filter.tags=@excepciones" en Windos PowerShell

6. El reporte se generará automáticamente en:
   target/site/serenity/index.html

7. Para ejecutar con Junit 5

   Clic Derecho en la clase CucumberRunner.java
   NOTA: AL ejecutar esta accion ejecuta todos los escenarios, tanto de compra como de excepciones

FRAMEWORK UTILIZADO
--------------------
- Selenium WebDriver 4.10.0
- Serenity BDD 3.9.8
- Screenplay Pattern
- Cucumber BDD 7.14.0
- JUnit 5.10.0
- Maven 3.x
- WebDriverManager 5.6.3
- Java JDK 11
- Google Chrome 148
