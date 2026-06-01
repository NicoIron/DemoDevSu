package com.saucedemo.tests.StepDefinitios;


import com.saucedemo.questions.CantidadProductos;
import com.saucedemo.questions.ConfirmacionCompra;
import com.saucedemo.questions.MensajeError;
import com.saucedemo.tasks.AgregarProductos;
import com.saucedemo.tasks.Login;
import com.saucedemo.tasks.RealizarCompra;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CompraStepDefinitions {

    @Managed
    WebDriver driver;

    Actor actor;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        actor = Actor.named("Usuario")
                .whoCan(BrowseTheWeb.with(driver));
    }

    @Given("el usuario ingresa a la pagina de SauceDemo")
    public void elUsuarioIngresaALaPagina() {
        actor.attemptsTo(
                Open.browserOn().thePageNamed("webdriver.base.url")

        );
    }

    @When("el usuario inicia sesion con usuario {string} y contraseña {string}")
    public void elUsuarioIniciaSession(String username, String password) throws InterruptedException {
        actor.attemptsTo(
                Login.withCredentials(username, password)
        );

        Thread.sleep(2000);
        try {
            java.awt.Robot robot = new java.awt.Robot();
            robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
            robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
        } catch (Exception e) {
            System.out.println("No se pudo cerrar la alerta: " + e.getMessage());
        }
        Thread.sleep(1000);
    }

    @And("el usuario agrega dos productos al carrito")
    public void elUsuarioAgregaProductos() {
        actor.attemptsTo(
                AgregarProductos.alCarrito()
        );
    }

    @Then("el carrito debe tener {string} productos")
    public void
    elCarritoDebeTener(String cantidad) {
        actor.should(seeThat(CantidadProductos.alCarrito(), equalTo(cantidad)));
    }


    @And("el usuario realiza la compra y ve el mensaje {string}")
    public void elUsuarioRealizaLaCompra(String mensaje) {
        actor.attemptsTo(
                RealizarCompra.conDatos("Nicolay", "NOVIKOV", "110111")
        );
        actor.should(seeThat(ConfirmacionCompra.ConfirmacionCompra(), equalTo(mensaje)));
    }

    @Then("el usuario ve el mensaje de error {string}")
    public void elUsuarioVeElMensajeDeError(String mensajeError) {
        actor.should(seeThat(MensajeError.enLogin(), equalTo(mensajeError)));
    }
}