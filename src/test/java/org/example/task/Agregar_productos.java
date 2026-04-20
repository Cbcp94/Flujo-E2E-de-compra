package org.example.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.example.ui.PaginaSauceDemo;

import java.util.List;

public class Agregar_productos implements Task {
    private final List<String> items;
    public Agregar_productos(List<String> items) {
        this.items = items;
    }
    public static Agregar_productos Carrito(List<String> items) {
        return Tasks.instrumented(Agregar_productos.class, items);
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        for (String item: items) {
            actor.attemptsTo(Click.on(PaginaSauceDemo.BOTON_AGREGAR_AL_CARRITO.of(item)));
        }
        actor.attemptsTo(Click.on(PaginaSauceDemo.CARRITO));
    }
}