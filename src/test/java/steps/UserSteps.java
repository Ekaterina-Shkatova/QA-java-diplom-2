package steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import main.UserCreate;
import main.UserLoginResponse;

import static burgerstest.Resources.*;
import static io.restassured.RestAssured.given;

public class UserSteps {

    @Step("Создать пользователя")
    public Response userCreate(UserCreate userCreate) {
        Response response =
                given()
                        .header("Content-type", "application/json")
                        .and()
                        .body(userCreate)
                        .when()
                        .post(CREATE_USER_API);
        return response;
    }

    @Step("Авторизация пользователя")
    public Response userLogin(UserCreate userCreate) {
        Response response =
                given()
                        .header("Content-type", "application/json")
                        .and()
                        .body(userCreate)
                        .when()
                        .post(LOGIN_USER_API);
        return response;
    }

    @Step("Получить токен")
    public String userGetAccessToken(UserCreate userCreate) {
        UserLoginResponse userLoginResponse =
                given()
                        .header("Content-type", "application/json")
                        .and()
                        .body(userCreate)
                        .when()
                        .post(LOGIN_USER_API)
                        .body().as(UserLoginResponse.class);
        return userLoginResponse.getAccessToken();
    }

    @Step("Получить данные пользователя")
    public Response userGetData(String accessToken) {
        Response response =
                given()
                        .header("Content-type", "application/json")
                        .header("authorization", accessToken)
                        .when()
                        .get(DATA_USER_API);
        return response;
    }

    @Step("Изменить данные пользователя")
    public Response userUpdateData(String accessToken, String json){
          Response response =
                given()
                        .header("Content-type", "application/json")
                        .header("authorization", accessToken)
                        .and()
                        .body(json)
                        .when()
                        .patch(DATA_USER_API);
        return response;
    }

    @Step("Удалить пользователя")
    public Response userDelete(String accessToken) {
        Response response =
                given()
                        .header("Content-type", "application/json")
                        .header("authorization", accessToken)
                        .when()
                        .delete(DELETE_USER_API);
        return response;
    }

}
