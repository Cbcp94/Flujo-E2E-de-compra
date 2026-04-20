package org.example.task;

import net.serenitybdd.screenplay.Tasks;
import org.example.ui.PaginaSauceDemo;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.List;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class login implements Task {
    private final String usuario, password;

    public login (String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
    }

    public static login credenciales(String usuario, String password) {
        return Tasks.instrumented(login.class, usuario, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(usuario).into(PaginaSauceDemo.USUARIO),
                Enter.theValue(password).into(PaginaSauceDemo.PASSWORD),
                Click.on(PaginaSauceDemo.BOTON_LOGIN)
        );
    }
}



