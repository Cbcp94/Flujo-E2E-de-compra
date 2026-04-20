package org.example.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

import javax.swing.plaf.PanelUI;

public class PaginaSauceDemo {
    public static final Target USUARIO = Target.the("usuario").located(By.id("user-name"));
    public static final Target PASSWORD = Target.the("password").located(By.id("password"));
    public static final Target BOTON_LOGIN = Target.the("boton login").located(By.id("login-button"));

    public static final  Target BOTON_AGREGAR_AL_CARRITO = Target.the("botón agregar {0}").locatedBy("//div[text()='{0}']/ancestor::div[@class='inventory_item_description']//button");
    public static final Target BOTON_AGREGAR_AL_CARRITO_2 = Target.the("boton agregar producto2").located(By.id("add-to-cart-sauce-labs-bike-light"));
    public static final Target CARRITO = Target.the("Ingresar al carrito de compras").located(By.className("shopping_cart_link"));

    public static final Target BOTON_CHECKOUT = Target.the("Finalizar compra").located(By.id("checkout"));

    public static final Target NOMBRE = Target.the("Nombre").located(By.id("first-name"));
    public static final Target APELLIDO = Target.the("Apellido").located(By.id("last-name"));
    public static final Target CODIGO_POSTAL = Target.the("Código Postal").located(By.id("postal-code"));
    public static final Target BOTON_CONTINUAR = Target.the("Continuar compra").located(By.id("continue"));

    public static final Target BOTON_FINALIZAR = Target.the("Finalizar").located(By.id("finish"));

    public static final Target MENSAJE_CONFIRMACION = Target.the("Mensaje de confirmación").located(By.className("complete-header"));

}