package burgerstest;

import io.qameta.allure.*;
import io.restassured.RestAssured;
import main.UserCreate;
import org.apache.log4j.BasicConfigurator;
import org.junit.jupiter.api.*;
import steps.UserSteps;

import static burgerstest.Resources.*;
import static burgerstest.Resources.NAME;
import static org.hamcrest.Matchers.equalTo;

public class UserChangeTest {

    private UserCreate userCreate;
    private UserSteps userSteps;

    @BeforeEach
    public void setUp() {
        BasicConfigurator.configure();
        RestAssured.baseURI = BASE_URL;

        UserCreate userCreate = new UserCreate(EMAIL, PASSWORD, NAME);
        UserSteps userSteps = new UserSteps();
        this.userCreate = userCreate;
        this.userSteps = userSteps;

        userSteps.userCreate(userCreate);
    }

    @Test
    @DisplayName("Изменение email пользователя без ошибки")
    @Description("Проверяем, что можно изменить данные пользователя")
    public void changeUserEmailSuccessTest() {

        String accessToken = userSteps.userGetAccessToken(userCreate);
        String jsonString = "{\"email\": \"" + NEW_EMAIL + "\"}";

        userSteps.userUpdateData(accessToken, jsonString)
                .then().statusCode(200)
                .and().assertThat().body("success", equalTo(true));

        userCreate.setEmail(NEW_EMAIL);
    }

    @Test
    @DisplayName("Изменение password пользователя без ошибки")
    @Description("Проверяем, что можно изменить данные пользователя")
    public void changeUserPasswordSuccessTest() {

        String accessToken = userSteps.userGetAccessToken(userCreate);
        String jsonString = "{\"password\": \"" + NEW_PASSWORD + "\"}";

        userSteps.userUpdateData(accessToken, jsonString)
                .then().statusCode(200)
                .and().assertThat().body("success", equalTo(true));

        userCreate.setPassword(NEW_PASSWORD);
    }

    @Test
    @DisplayName("Изменение name пользователя без ошибки")
    @Description("Проверяем, что можно изменить данные пользователя")
    public void changeUserNameSuccessTest() {

        String accessToken = userSteps.userGetAccessToken(userCreate);
        String jsonString = "{\"name\": \"" + NEW_NAME + "\"}";

        userSteps.userUpdateData(accessToken, jsonString)
                .then().statusCode(200)
                .and().assertThat().body("success", equalTo(true));

        userCreate.setName(NEW_NAME);
    }

    @Test
    @DisplayName("Изменение email пользователя с ошибкой")
    @Description("Проверяем, что нельзя изменить данные пользователя без авторизации")
    public void changeUserEmailNotSuccessTest() {

        String accessToken = "";
        String jsonString = "{\"email\": \"" + NEW_EMAIL + "\"}";

        userSteps.userUpdateData(accessToken, jsonString)
                .then().statusCode(401)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("You should be authorised"));
    }

    @Test
    @DisplayName("Изменение password пользователя с ошибкой")
    @Description("Проверяем, что нельзя изменить данные пользователя без авторизации")
    public void changeUserPasswordNotSuccessTest() {

        String accessToken = "";
        String jsonString = "{\"password\": \"" + NEW_PASSWORD + "\"}";

        userSteps.userUpdateData(accessToken, jsonString)
                .then().statusCode(401)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("You should be authorised"));
    }

    @Test
    @DisplayName("Изменение name пользователя с ошибкой")
    @Description("Проверяем, что нельзя изменить данные пользователя без авторизации")
    public void changeUserNameNotSuccessTest() {

        String accessToken = "";
        String jsonString = "{\"name\": \"" + NEW_NAME + "\"}";

        userSteps.userUpdateData(accessToken, jsonString)
                .then().statusCode(401)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("You should be authorised"));
    }

    @Test
    @DisplayName("Изменение данных пользователя (email уже существует)")
    @Description("Проверяем, что нельзя изменить email на уже занятый")
    public void changeUserDataEmailTest() {

        UserCreate userCreateSecond = new UserCreate(EMAIL_SECOND_USER, PASSWORD_SECOND_USER, NAME_SECOND_USER);
        userSteps.userCreate(userCreateSecond);

        String accessToken = userSteps.userGetAccessToken(userCreate);
        String jsonString = "{\"email\": \"" + EMAIL_SECOND_USER + "\"}";

        userSteps.userUpdateData(accessToken, jsonString)
                .then().statusCode(403)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("User with such email already exists"));

        String accessTokenSecond = userSteps.userGetAccessToken(userCreateSecond);
        userSteps.userDelete(accessTokenSecond);
    }

    @AfterEach
    public void clearData() {
        String accessToken = userSteps.userGetAccessToken(userCreate);
        userSteps.userDelete(accessToken);
    }

}
