package com.saucedemo.tasks;

import com.saucedemo.userInterface.BuyVerificacionPage;
import com.saucedemo.userInterface.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class RealizarCompra implements Task {
    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public RealizarCompra(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;

    }

    public static RealizarCompra conDatos(String firstName, String lastName, String postalCode) {
        return new RealizarCompra(firstName, lastName, postalCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.CHECKOUT_BUTTON),
                Enter.theValue(firstName).into(BuyVerificacionPage.FIRST_NAME_FIELD),
                Enter.theValue(lastName).into(BuyVerificacionPage.LAST_NAME_FIELD),
                Enter.theValue(postalCode).into(BuyVerificacionPage.POSTAL_CODE_FIELD),
                Click.on(BuyVerificacionPage.CONTINUE_BUTTON),
                Click.on(BuyVerificacionPage.FINISH_BUTTON));
    }
}
