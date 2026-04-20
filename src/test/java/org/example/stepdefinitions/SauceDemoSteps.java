package org.example.stepdefinitions;

import io.cucumber.java.Before;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import org.example.task.Agregar_productos;
import org.example.task.Culminar_compra;
import org.example.task.login;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;

import org.example.ui.PaginaSauceDemo;

import java.util.List;
import java.util.Map;



public class SauceDemoSteps {
    @Before
    public void setup() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que el usuario navega a la pagina de login de saucedemo")
    public void dirigirsePagina() {
        OnStage.theActorCalled("Usuario").attemptsTo(Open.url("https://www.saucedemo.com/"));
    }

    @When("ingresa sus credenciales")
    public void autenticarse(List<Map<String, String>> data) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                login.credenciales(data.get(0).get("usuario"), data.get(0).get("password"))
        );
    }
    @And("Agrega 2 productos al  carrito")
    public void agregaItems(List<String> productos) {
        OnStage.theActorInTheSpotlight().attemptsTo(Agregar_productos.Carrito(productos)
        );
    }

    @And("completa formulario de compra")
    public void culminarCheckout(List<Map<String, String>> data) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Culminar_compra.información(data.get(0).get("firstName"), data.get(0).get("lastName"), data.get(0).get("zipCode"))
        );
    }

    @Then("Finaliza compra y verifica mensaje {string}")
    public void verificarMensaje(String mensaje) {
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(WebElementQuestion.the(PaginaSauceDemo.MENSAJE_CONFIRMACION),
                        WebElementStateMatchers.containsText(mensaje))
        );
    }
}