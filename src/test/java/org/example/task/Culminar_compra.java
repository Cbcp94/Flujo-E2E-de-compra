package org.example.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.example.ui.PaginaSauceDemo;
import net.serenitybdd.screenplay.actions.Scroll;

public class Culminar_compra implements Task {
    private final String nombre,apellido,cPostal;
    public Culminar_compra(String nombre, String apellido, String cPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cPostal = cPostal;
    }

    public static Culminar_compra información(String nombre, String apellido, String cPostal) {
        return Tasks.instrumented(Culminar_compra.class, nombre, apellido, cPostal);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaSauceDemo.BOTON_CHECKOUT),
                Enter.theValue(this.nombre).into(PaginaSauceDemo.NOMBRE),
                Enter.theValue(this.apellido).into(PaginaSauceDemo.APELLIDO),
                Enter.theValue(this.cPostal).into(PaginaSauceDemo.CODIGO_POSTAL),
                Click.on(PaginaSauceDemo.BOTON_CONTINUAR),
                Click.on(PaginaSauceDemo.BOTON_FINALIZAR)
        );
    }
}
