package burgerstest;

import io.qameta.allure.*;
import io.restassured.RestAssured;
import main.UserCreate;
import org.apache.log4j.BasicConfigurator;
import org.junit.jupiter.api.*;
import steps.UserSteps;

import static burgerstest.Resources.*;
import static org.hamcrest.Matchers.equalTo;

public class UserCreateTest {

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
    }

    @Test
    @DisplayName("Создание нового пользователя")
    @Description("Проверяем, что пользователя можно создать")
    public void createUserTest() {
        userSteps.userCreate(userCreate)
                .then().statusCode(200)
                .and().assertThat().body("success", equalTo(true));

        String accessToken = userSteps.userGetAccessToken(userCreate);
        userSteps.userDelete(accessToken);
    }

    @Test
    @DisplayName("Создание двух одинаковых пользователей")
    @Description("Проверяем, что нельзя создать двух одинаковых пользователей")
    public void createUserDoubleTest() {
        userSteps.userCreate(userCreate)
                .then().statusCode(200)
                .and().assertThat().body("success", equalTo(true));

        // создаем полностью идентичного пользователя
        userSteps.userCreate(userCreate)
                .then().statusCode(403)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("User already exists"));

        String accessToken = userSteps.userGetAccessToken(userCreate);
        userSteps.userDelete(accessToken);
    }

    @Test
    @DisplayName("Создание пользователя с незаполненными полями")
    @Description("Проверяем, что при создании пользователя, нужно заполнить все поля")
    public void createUserNotFilledTest() {
        // без почты
        userCreate.setEmail(null);
        userSteps.userCreate(userCreate)
                .then().statusCode(403)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("Email, password and name are required fields"));

        // без пароля
        userCreate.setEmail(EMAIL);
        userCreate.setPassword(null);
        userSteps.userCreate(userCreate)
                .then().statusCode(403)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("Email, password and name are required fields"));

        // без имени
        userCreate.setPassword(PASSWORD);
        userCreate.setName(null);
        userSteps.userCreate(userCreate)
                .then().statusCode(403)
                .and().assertThat().body("success", equalTo(false))
                .and().assertThat().body("message", equalTo("Email, password and name are required fields"));

    }

}
