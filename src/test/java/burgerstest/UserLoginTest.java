package burgerstest;

import io.qameta.allure.Description;
import io.restassured.RestAssured;
import main.UserCreate;
import org.apache.log4j.BasicConfigurator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.UserSteps;

import static burgerstest.Resources.*;
import static burgerstest.Resources.NAME;
import static org.hamcrest.Matchers.equalTo;

public class UserLoginTest {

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
    @DisplayName("Авторизация существующего пользователя")
    @Description("Проверяем, что под сущетсвующим пользователем можно авторизироваться")
    public void loginUserExistTest() {
        userSteps.userLogin(userCreate)
                .then().statusCode(200)
                .and().assertThat().body("success", equalTo(true));
    }

    @Test
    @DisplayName("Авторизация не существующего пользователя")
    @Description("Проверяем, что под не сущетсвующим пользователем нельзя авторизироваться")
    public void loginUserNotExistTest() {

        userCreate.setEmail(INCORRECT_EMAIL);
        userSteps.userLogin(userCreate)
                .then().statusCode(401)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("email or password are incorrect"));
        userCreate.setEmail(EMAIL);
    }

    @Test
    @DisplayName("Авторизация пользователя с неправильным паролем")
    @Description("Проверяем, что под пользователем с неправильным паролем нельзя авторизироваться")
    public void loginUserWrongPasswordTest() {

        userCreate.setPassword(INCORRECT_PASSWORD);
        userSteps.userLogin(userCreate)
                .then().statusCode(401)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("email or password are incorrect"));
        userCreate.setPassword(PASSWORD);
    }

    @AfterEach
    public void clearData() {
        String accessToken = userSteps.userGetAccessToken(userCreate);
        userSteps.userDelete(accessToken);
    }
}
