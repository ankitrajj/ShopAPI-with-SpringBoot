package in.ankit.utils;

public class ConfixSql {

    public interface Product {
        String SEARCH_PRODUCT_BY_KEYWORD = "SELECT p FROM Product p WHERE " +
                "(:categoryId IS NULL OR :categoryId = 0 OR p.category.id = :categoryId) " +
                "AND (:keyword IS NULL OR :keyword = '' OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
                "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')))";

        String GET_DETAIL_PRODUCT = "SELECT p FROM Product p LEFT JOIN FETCH p.productImages where p.id = :productId";

        String FIND_PRODUCT_BY_IDS = "SELECT p FROM Product p where p.id IN :productIds";
    }

    public interface Category {
        String GET_ALL_CATEGORY = "SELECT c FROM Category c WHERE c.active = true";

        String GET_CATEGORY_BY_ID = "SELECT c FROM Category c WHERE c.id = :categoryId";
    }

    public interface User {
        String GET_ALL_USER = "SELECT o FROM User o WHERE o.active = true AND (:keyword IS NULL OR :keyword = '' " +
                "OR o.fullName LIKE %:keyword% " +
                "OR o.address LIKE %:keyword% " +
                "OR o.phoneNumber LIKE %:keyword%) " +
                "AND LOWER(o.role.name) = 'user'";
    }

    public interface Order {
        String GET_ALL_ORDER = "SELECT o FROM Order o WHERE " +
                "(:keyword IS NULL OR :keyword = '' OR o.fullName LIKE %:keyword% OR o.address LIKE %:keyword% " +
                "OR o.note LIKE %:keyword%)";
    }

}
