Cypress.Commands.add('crearUsuario', (usuario) => {
    return cy.request({
        method: 'POST',
        url: '/v2/user',
        body: usuario,
        failOnStatusCode: false
    })
})

Cypress.Commands.add('buscarUsuario', (username) => {
    return cy.request({
        method: 'GET',
        url: `/v2/user/${username}`,
        failOnStatusCode: false
    })
})

Cypress.Commands.add('actualizarUsuario', (username, usuarioActualizado) => {
    return cy.request({
        method: 'PUT',
        url: `/v2/user/${username}`,
        body: usuarioActualizado,
        failOnStatusCode: false
    })
})

Cypress.Commands.add('eliminarUsuario', (username) => {
    return cy.request({
        method: 'DELETE',
        url: `/v2/user/${username}`,
        failOnStatusCode: false
    })
})