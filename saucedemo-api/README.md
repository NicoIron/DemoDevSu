PETSTORE API - PRUEBAS DE API CON CYPRESS
==========================================

PRE-REQUISITOS
--------------
- Node.js v24.x o superior
- Cypress 15.x
- Conexión a internet

ESTRUCTURA DEL PROYECTO
------------------------
cypress/
  - e2e/petstore/
      - usuario.cy.js          -> Pruebas del flujo principal de usuario
      - usuarioExcepciones.cy.js -> Pruebas de excepción
  - fixtures/
      - usuarioData.json       -> Datos de prueba
  - support/
      - commands.js            -> Custom commands de Cypress
      - e2e.js                 -> Configuración de soporte

cypress.config.js              -> Configuración de Cypress

ESCENARIOS DE PRUEBA
--------------------
1. Flujo principal (usuario.cy.js)
   - Crear un usuario
   - Buscar el usuario creado
   - Actualizar el nombre y el correo del usuario
   - Buscar el usuario actualizado
   - Eliminar el usuario

2. Excepciones (usuarioExcepciones.cy.js)
   - Buscar un usuario que no existe
   - Eliminar un usuario que no existe
   - Crear un usuario con datos inválidos

CÓMO EJECUTAR
--------------
1. Clonar el repositorio:
   git clone https://github.com/NicoIron/sauceDemo.git

2. Abrir una terminal en la carpeta saucedemo-api:
   cd saucedemo-api

3. Instalar dependencias:
   npm install

4. Ejecutar todas las pruebas:
   npx cypress run

5. Ejecutar solo el flujo principal:
   npx cypress run --spec "cypress/e2e/petstore/usuario.cy.js"

6. Ejecutar solo las excepciones:
   npx cypress run --spec "cypress/e2e/petstore/usuarioExcepciones.cy.js"

7. Ejecutar con interfaz gráfica:
   npx cypress open

FRAMEWORK UTILIZADO
--------------------
- Cypress 15.16.0
- Node.js v24.15.0
- Patrón: Custom Commands
