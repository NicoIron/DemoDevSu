describe('Petstore API - Usuario Excepciones', () => {

    let usuarioInvalido
    let usuarioInexistente

    before(() => {
        cy.fixture('usuarioData').then((data) => {
            usuarioInvalido = data.usuarioInvalido
            usuarioInexistente = data.usuarioInexistente
        })
    })

    it('Crear un usuario con datos invalidos', () => {
        cy.crearUsuario(usuarioInvalido).then((response) => {
            expect(response.status).to.eq(200)
        })
    })

    it('Buscar un usuario que no existe', () => {
        cy.buscarUsuario(usuarioInexistente).then((response) => {
            expect(response.status).to.eq(404)
            expect(response.body.message).to.eq('User not found')
        })
    })

    it('Eliminar un usuario que no existe', () => {
        cy.eliminarUsuario(usuarioInexistente).then((response) => {
            expect(response.status).to.eq(404)
        })
    })


})