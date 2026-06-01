package com.saucedemo.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class CartPage {
    public static final Target CART_ITEM = Target.the("cart item").locatedBy(".cart_item");

    public static final Target CART_ITEM_NAME = Target.the("cart item name").locatedBy(".inventory_item_name");

    public static final Target CHECKOUT_BUTTON = Target.the("checkout button").locatedBy("#checkout");

    public static final Target CONTINUE_SHOPPING_BUTTON = Target.the("continue shopping button").locatedBy("#continue-shopping");
}
