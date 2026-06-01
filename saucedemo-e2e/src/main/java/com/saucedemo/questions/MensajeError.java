package com.saucedemo.questions;

import com.saucedemo.userInterface.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class MensajeError implements Question<String> {

    public static MensajeError enLogin() {
        return new MensajeError();
    }

    @Override
    public String answeredBy(Actor actor) {
        return LoginPage.ERROR_MESSAGE
                .resolveFor(actor)
                .getText();
    }
}
