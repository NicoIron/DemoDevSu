package com.saucedemo.questions;

import com.saucedemo.userInterface.BuyVerificacionPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ConfirmacionCompra implements Question<String>  {

    public static ConfirmacionCompra ConfirmacionCompra() {
        return new ConfirmacionCompra();
    }

    @Override
    public String answeredBy(Actor actor) {
        return BuyVerificacionPage.CONFIRMATION_MESSAGE.resolveFor(actor).getText();
    }
}
