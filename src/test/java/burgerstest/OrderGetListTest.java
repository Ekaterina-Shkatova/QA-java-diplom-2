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

import static burgerstest.Resources.*;
import static burgerstest.Resources.NAME;
import static org.hamcrest.Matchers.equalTo;

public class OrderGetListTest {

    private UserCreate userCreate;
    private UserSteps userSteps;

    public static Object[][] getDataSet() {
        return new Object[][]{
                {true, 200, true, ""},
                {false, 401, false, "You should be authorised"}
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
    public void createOrderTest(boolean authorized, int statusCode, boolean success, String message) {

        // получить токен
        String accessToken;
        if (authorized) {
            accessToken = userSteps.userGetAccessToken(userCreate);
        } else {
            accessToken = "";
        }

        OrderSteps orderSteps = new OrderSteps();
        Response response = orderSteps.orderGetList(accessToken);

        response.then().statusCode(statusCode)
                .and().assertThat().body("success", equalTo(success));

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
