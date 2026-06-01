package com.saucedemo.userInterface;


import net.serenitybdd.screenplay.targets.Target;

public class InventarioPage {

    public static final Target PRODUCTO_TITTLE = Target.the("producto 1").locatedBy("//div[@class='inventory_item_name']");
    public static final Target ADD_TO_CART_BUTTON = Target.the("add to cart button 1").locatedBy("(//button[@class='btn btn_primary btn_small btn_inventory '])[{0}]");
    public static final Target COUNT_PRODUCTOS = Target.the("count productos").locatedBy("//span[@class='shopping_cart_badge']");
    public static final Target CART_ICON = Target.the("cart icon").locatedBy(".shopping_cart_link");


}
