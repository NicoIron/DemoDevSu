package com.saucedemo.tasks;

import com.saucedemo.userInterface.InventarioPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class AgregarProductos  implements Task {

    public static AgregarProductos alCarrito() {
        return new AgregarProductos();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(Click.on(InventarioPage.ADD_TO_CART_BUTTON.of("1")),
                Click.on(InventarioPage.ADD_TO_CART_BUTTON.of("2")),
                Click.on(InventarioPage.CART_ICON));

    }

}
