package testdata;

import tests.BaseTest;

public class TestData {
    public static String locale = BaseTest.getLocale();

    public static String HOME_PAGE_TITLE;
    public static String HOME_PAGE_CATEGORY_BUTTON_TITLE;
    public static String SELECT_CATEGORY_PAGE_TITLE;
    public static String SELECT_CATEGORY_PAGE_ACTION_TAG_TITLE;
    public static String SELECT_CATEGORY_PAGE_BROWSE_ALL_BUTTON_TITLE;
    public static String CATEGORY_PAGE_TITLE;
    public static String CATEGORY_PAGE_WISHLIST_BLOCK_TITLE;
    public static String CATEGORY_PAGE_TOP_SELLERS_TAB_TITLE;
    public static String ADULT_CHECK_TEXT;
    public static final String URL = "http://store.steampowered.com/";

    private static final String fileName = "SteamSetup.exe";
    public static final String filePath = "C:\\Users\\r.larchenko\\IdeaProjects\\SteamTask01\\downloads\\" + fileName;

    static int minYear = 1900;
    static int maxYear = 2025;
    static int minAdultYear = (maxYear - 19);
    public static int year =  minYear + (int)(Math.random() * ((minAdultYear - minYear) + 1));

    public static final int waitingDurationSeconds = 10;



    static {
        if ("ru".equalsIgnoreCase(locale)) {
            HOME_PAGE_TITLE = "";
            HOME_PAGE_CATEGORY_BUTTON_TITLE = "Категории";
            SELECT_CATEGORY_PAGE_TITLE = "Популярные метки";
            SELECT_CATEGORY_PAGE_ACTION_TAG_TITLE = "Экшен";
            SELECT_CATEGORY_PAGE_BROWSE_ALL_BUTTON_TITLE = "Просмотреть все";
            CATEGORY_PAGE_TITLE = "Экшены";
            CATEGORY_PAGE_WISHLIST_BLOCK_TITLE = "В списке желаемого";
            CATEGORY_PAGE_TOP_SELLERS_TAB_TITLE = "Лидеры продаж";
            ADULT_CHECK_TEXT = "Внимание: игра может содержать контент, не подходящий";
        } else {
            HOME_PAGE_TITLE = "";
            HOME_PAGE_CATEGORY_BUTTON_TITLE = "Categories";
            SELECT_CATEGORY_PAGE_TITLE = "Popular Tags";
            SELECT_CATEGORY_PAGE_ACTION_TAG_TITLE = "Action";
            SELECT_CATEGORY_PAGE_BROWSE_ALL_BUTTON_TITLE = "Browse all";
            CATEGORY_PAGE_TITLE = "Action";
            CATEGORY_PAGE_WISHLIST_BLOCK_TITLE = "On Your Wishlist";
            CATEGORY_PAGE_TOP_SELLERS_TAB_TITLE = "Top Sellers";
            ADULT_CHECK_TEXT = "This game may contain content not appropriate for all ages";

        }
    }
//    Todo: I am not sure but consider, maybe it is better to save it in enum
}
