package burgerstest;

import java.util.List;

public class Resources {

    public static final String BASE_URL = "https://stellarburgers.nomoreparties.site";
    public static final String CREATE_USER_API = "/api/auth/register"; // POST
    public static final String DELETE_USER_API = "/api/auth/user"; // DELETE
    public static final String LOGIN_USER_API = "/api/auth/login"; // POST
    public static final String DATA_USER_API = "/api/auth/user"; // GET, PATCH
    public static final String GET_INGREDIENTS_LIST = "/api/ingredients"; // GET
    public static final String ORDER_API = "/api/orders"; // POST, GET
//    public static final String CANCEL_ORDER_API = "/api/v1/orders/cancel"; // PUT
//    public static final String ORDER_LIST_API = "/api/v1/orders"; // GET
//
    public static final String EMAIL = "ivanov@ya.ru";
    public static final String PASSWORD = "1234567890";
    public static final String NAME = "Ivan";

    public static final String EMAIL_SECOND_USER = "ivanov2@ya.ru";
    public static final String PASSWORD_SECOND_USER = "0987654321";
    public static final String NAME_SECOND_USER = "Ivan2";

    public static final String NEW_EMAIL = "ivanov_new@ya.ru";
    public static final String NEW_PASSWORD = "123123123";
    public static final String NEW_NAME = "Ivan_New";

    public static final String INCORRECT_EMAIL = "ivanov_wrong@ya.ru";
    public static final String INCORRECT_PASSWORD = "333444222";

    public static final List<String> CORRECT_INGREDIENTS_ID = List.of("61c0c5a71d1f82001bdaaa6d","61c0c5a71d1f82001bdaaa70","61c0c5a71d1f82001bdaaa72");
    public static final List<String> EMPTY_INGREDIENTS_ID = List.of();
    public static final List<String> INCORRECT_INGREDIENTS_ID = List.of("61c0c5","61c0c5a71d1f82001bdaaa70","61c0c5a71d1f82001bdaaa72");
//
//    public static final String ORDER_FIRST_NAME  = "Ekaterina";
//    public static final String LAST_NAME = "Petrova";
//    public static final String ADDRESS = "Каширское ш., 114 корпус 1";
//    public static final int METRO_STATION = 5;
//    public static final String PHONE = "+7 999 290 90 84";
//    public static final int RENT_TIME = 5;
//    public static final String DELIVERY_DATE = "2025-07-15";
//    public static final String COMMENT = "Проверьте, что аккумулятор достаточно заряжен. Очень хочется чтоб мне хватило его на весь срок аренды";
//    public static final String[] COLOUR_GREY = {"GREY"};
//    public static final String[] COLOUR_BLACK = {"BLACK"};
//    public static final String[] COLOUR_GREY_BLACK = {"GREY", "BLACK"};

}
