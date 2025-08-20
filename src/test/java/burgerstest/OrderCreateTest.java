package burgerstest;

import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import main.UserCreate;
import org.apache.log4j.BasicConfigurator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import steps.OrderSteps;
import steps.UserSteps;

import java.util.List;

import static burgerstest.Resources.*;
import static burgerstest.Resources.NAME;
import static org.hamcrest.Matchers.equalTo;

public class OrderCreateTest {

    private UserCreate userCreate;
    private UserSteps userSteps;

    public static Object[][] getDataSet() {
        return new Object[][]{
                {true, CORRECT_INGREDIENTS_ID, 200, ""},
                {true, EMPTY_INGREDIENTS_ID, 400, "Ingredient ids must be provided"},
                {true, INCORRECT_INGREDIENTS_ID, 500, ""},
                {false, CORRECT_INGREDIENTS_ID, 401, "You should be authorised"}
        };
    }

    @BeforeEach
    public void setUp() {
        BasicConfigurator.configure();
        RestAssured.baseURI = BASE_URL;

        UserCreate userCreate = new UserCreate(EMAIL, PASSWORD, NAME);
        UserSteps userSteps = new UserSteps();
        userSteps.userCreate(userCreate);
        this.userCreate = userCreate;
        this.userSteps = userSteps;

    }

    @ParameterizedTest
    @MethodSource("getDataSet")
    @DisplayName("Создание заказа")
    @Description("Проверяем, что заказ можно создать с ингридиентами и нельзя - без нигредиентов, с неверным хешем, без авторизации")
    public void createOrderTest(boolean authorized, List<String> ingerdientsId, int statusCode, String message) {

        // получить токен
        String accessToken;
        if (authorized) {
            accessToken = userSteps.userGetAccessToken(userCreate);
        } else {
            accessToken = "";
        }

        OrderSteps orderSteps = new OrderSteps();
        Response response = orderSteps.orderCreate(accessToken, ingerdientsId);

        response.then().statusCode(statusCode);
        if (statusCode == 200) {
            response.then().assertThat().body("success", equalTo(true));
        } else if (statusCode == 400 || statusCode == 401) {
            response.then().assertThat().body("success", equalTo(false));
        }

        if (!message.isEmpty()) {
            response.then().assertThat().body("message", equalTo(message));
        }

    }

    @AfterEach
    public void clearData() {
        String accessToken = userSteps.userGetAccessToken(userCreate);
        userSteps.userDelete(accessToken);
    }

}
