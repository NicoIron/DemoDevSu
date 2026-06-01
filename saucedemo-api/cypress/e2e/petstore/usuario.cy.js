describe('Petstore API - Usuario', () => {
    let usuario
    let usuarioActualizado

    before(() => {
        cy.fixture('usuarioData').then((data) => {
            usuario = data.usuario
            usuarioActualizado = data.usuarioActualizado
        })
    })

    it('Crear un usuario', () => {
        cy.crearUsuario(usuario).then((response) => {
            expect(response.status).to.eq(200)
            expect(response.body.code).to.eq(200)
            expect(response.body.message).to.eq(usuario.id.toString())
        })
    })

    it('Buscar el usuario creado', () => {
        cy.buscarUsuario(usuario.username).then((response) => {
            expect(response.status).to.eq(200)
            expect(response.body.id).to.eq(usuario.id)
            expect(response.body.username).to.eq(usuario.username)
            expect(response.body.firstName).to.eq(usuario.firstName)
            expect(response.body.email).to.eq(usuario.email)
        })
    })

    it('Actualizar el nombre y el correo del usuario', () => {
        cy.actualizarUsuario(usuario.username, usuarioActualizado).then((response) => {
            cy.log(JSON.stringify(response.body))
            expect(response.status).to.eq(200)
            expect(response.body.code).to.eq(200)
            expect(response.body.message).to.eq(usuarioActualizado.id.toString())
        })
    })

    it('Buscar el usuario actualizado', () => {
        cy.buscarUsuario(usuarioActualizado.username).then((response) => {
            expect(response.status).to.eq(200)
            expect(response.body.id).to.eq(usuarioActualizado.id)
            expect(response.body.username).to.eq(usuarioActualizado.username)
            expect(response.body.firstName).to.eq(usuarioActualizado.firstName)
            expect(response.body.email).to.eq(usuarioActualizado.email)
        })
    })

    it('Eliminar el usuario', () => {
        cy.eliminarUsuario(usuarioActualizado.username).then((response) => {
            expect(response.status).to.eq(200)
            expect(response.body.code).to.eq(200)
            expect(response.body.message).to.eq(usuarioActualizado.username)
        })
    })
})