package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import main.Ingredient;
import main.IngredientResponse;
import main.OrderIngredients;

import java.util.List;

import static burgerstest.Resources.*;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Получить ингредиенты")
    public List<Ingredient> getIngredients() {
        Response response =
                given()
                        .header("Content-type", "application/json")
                        .when()
                        .get(GET_INGREDIENTS_LIST);
        IngredientResponse ingredients = response.body().as(IngredientResponse.class);
        return ingredients.getIngredients();
    }

    @Step("Создать заказ")
    public Response orderCreate(String accessToken, List<String> ingredientsId){
        OrderIngredients orderIngredients = new OrderIngredients(ingredientsId);
        Response response =
                given()
                        .header("Content-type", "application/json")
                        .header("authorization", accessToken)
                        .and()
                        .body(orderIngredients)
                        .when()
                        .post(ORDER_API);
        return response;
    }

    @Step("Получить список заказов")
    public Response orderGetList(String accessToken){
        Response response =
                given()
                        .header("Content-type", "application/json")
                        .header("authorization", accessToken)
                        .when()
                        .get(ORDER_API);
        return response;
    }

}
