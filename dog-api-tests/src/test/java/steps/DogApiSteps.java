package steps;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.json.JSONObject;
import support.ApiUtils;
import static org.junit.Assert.*;  // JUnit 4

public class DogApiSteps {
    private Response response;

    @Given("que a API está disponível")
    public void apiDisponivel() {
        // Apenas preparando, sem request ainda
    }

    @When("eu consulto todas as raças")
    public void consultarRacas() {
        response = ApiUtils.get("/breeds/list/all");
    }

    @When("eu consulto imagens da raça {string}")
    public void consultarImagensRaca(String raca) {
        response = ApiUtils.get("/breed/" + raca + "/images");
    }

    @When("eu consulto imagens da sub-raça {string}")
    public void consultarImagensSubraca(String subraca) {
        response = ApiUtils.get("/breed/" + subraca + "/images");
    }

    @When("eu consulto uma imagem aleatória")
    public void consultarImagemAleatoria() {
        response = ApiUtils.get("/breeds/image/random");
    }

    @Then("a resposta deve conter a raça {string}")
    public void respostaContemRaca(String raca) {
        JSONObject json = new JSONObject(response.getBody().asString());
        assertTrue("A raça " + raca + " não foi encontrada na resposta!",
                   json.getJSONObject("message").has(raca));
    }

    @Then("devo receber uma lista de URLs de imagens")
    public void listaDeUrls() {
        JSONObject json = new JSONObject(response.getBody().asString());
        assertTrue("A lista de imagens está vazia!",
                   json.getJSONArray("message").length() > 0);
    }

    @Then("a resposta deve conter um link de imagem válido")
    public void linkImagemValido() {
        JSONObject json = new JSONObject(response.getBody().asString());
        String url = json.getString("message");
        assertTrue("A URL retornada não é válida: " + url,
                   url.startsWith("https://"));
    }

    @Then("o status code deve ser {int}")
    public void statusCode(int code) {
        assertEquals("Status code incorreto!",
                     code, response.statusCode());
    }
}
