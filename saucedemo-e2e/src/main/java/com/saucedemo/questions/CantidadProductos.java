package com.saucedemo.questions;

import com.saucedemo.userInterface.InventarioPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class CantidadProductos implements Question<String> {

    public static CantidadProductos alCarrito() {
        return new CantidadProductos();
    }

    @Override
    public String answeredBy(Actor actor) {
        return InventarioPage.COUNT_PRODUCTOS.resolveFor(actor).getText();
    }
}
