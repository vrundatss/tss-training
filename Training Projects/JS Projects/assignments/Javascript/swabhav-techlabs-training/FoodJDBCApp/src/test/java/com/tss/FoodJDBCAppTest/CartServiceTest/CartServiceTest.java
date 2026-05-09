package com.tss.FoodJDBCAppTest.CartServiceTest;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.Cart;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.repository.CartItemRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.CartRepository;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.repository.FoodItemRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.CartItemRepositoryImpl;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.CartRepositoryImpl;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.FoodItemRepositoryImpl;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.MenuRepositoryImpl;
import com.tss.MiniProject.FoodOrderingSystem.repository.MenuRepository;
import com.tss.MiniProject.FoodOrderingSystem.service.CartService;
import com.tss.MiniProject.FoodOrderingSystem.service.MenuService;
import org.junit.jupiter.api.*;
import java.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CartServiceTest {

    private CartRepository cartRepo;
    private CartItemRepository cartItemRepo;
    private CartService cartService;
    private FoodItemRepository foodItemRepository;
    private MenuRepository menuRepository;

    private final String testCustomerId = "101";

    @BeforeAll
    public void setupDatabase() throws Exception {
        // Optional: reset DB for testing
        try (Connection conn = DBConnection.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute("DELETE FROM cart_items");
            stmt.execute("DELETE FROM cart");
            stmt.execute("DELETE FROM food_item");

            // insert sample food items
            stmt.execute("INSERT INTO food_item (food_item_id, name, price, category_id) VALUES (1, 'Test Item 1', 100, 1)");
            stmt.execute("INSERT INTO food_item (food_item_id, name, price, category_id) VALUES (2, 'Test Item 2', 200, 2)");
        }

        cartRepo = new CartRepositoryImpl();
        cartItemRepo = new CartItemRepositoryImpl();
        foodItemRepository= new FoodItemRepositoryImpl();
        menuRepository = new MenuRepositoryImpl();
        cartService = new CartService(cartRepo, cartItemRepo);
    }

    @Test
    @DisplayName("Test findById returns correct FoodItem")
    public void testFindByIdValid() {
        MenuService menuService = new MenuService(foodItemRepository , menuRepository);
        FoodItem item = menuService.getItemById(1);
        assertNotNull(item);
        assertEquals(1, Integer.parseInt(item.getId()));
        assertEquals("Test Item 1", item.getName());
    }

    @Test
    @DisplayName("Test findById returns null for invalid ID")
    public void testFindByIdInvalid() {
        MenuService menuService = new MenuService(foodItemRepository, menuRepository);
        FoodItem item = menuService.getItemById(999);
        assertNull(item);
    }

    @Test
    @DisplayName("Test addItem creates cart and adds item")
    public void testAddItemCreatesCart() {
        cartService.addItem(testCustomerId, 1, 2);

        Cart cart = cartRepo.findByCustomerId(Integer.parseInt(testCustomerId));
        assertNotNull(cart, "Cart should be created for new customer");

        // verify quantity in cart_items table
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("SELECT quantity FROM cart_items WHERE cart_id = ? AND food_item_id = ?")) {

            ps.setInt(1, cart.getCartId());
            ps.setInt(2, 1);
            var rs = ps.executeQuery();
            assertTrue(rs.next(), "Cart item should exist");
            assertEquals(2, rs.getInt("quantity"));
        } catch (Exception e) {
            fail("Exception querying cart_items: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Test addItem increments quantity on duplicate")
    public void testAddItemDuplicate() {
        cartService.addItem(testCustomerId, 2, 3);
        cartService.addItem(testCustomerId, 2, 2);

        Cart cart = cartRepo.findByCustomerId(Integer.parseInt(testCustomerId));
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("SELECT quantity FROM cart_items WHERE cart_id = ? AND food_item_id = ?")) {

            ps.setInt(1, cart.getCartId());
            ps.setInt(2, 2);
            var rs = ps.executeQuery();
            assertTrue(rs.next());
            assertEquals(5, rs.getInt("quantity")); // 3 + 2
        } catch (Exception e) {
            fail("Exception querying cart_items: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Cart items include FoodItem info")
    public void testCartItemsHaveFoodItem() {
        Cart cart = cartRepo.findByCustomerId(Integer.parseInt(testCustomerId));
        List<CartItem> items = cartItemRepo.findByCartId(cart.getCartId());

        for (CartItem ci : items) {
            assertNotNull(ci.getFood(), "FoodItem must not be null");
            assertNotNull(ci.getFood().getName(), "FoodItem name must not be null");
            assertTrue(ci.getFood().getPrice() > 0, "FoodItem price must be > 0");
        }
    }

    @Test
    @DisplayName("Gross total calculation")
    public void testGrossTotal() {
        Cart cart = cartRepo.findByCustomerId(Integer.parseInt(testCustomerId));
        List<CartItem> items = cartItemRepo.findByCartId(cart.getCartId());

        double grossTotal = items.stream().mapToDouble(CartItem::getSubTotal).sum();

        assertEquals(200 + 1000, grossTotal, "Gross total should match sum of subtotals");
    }

    @Test
    @DisplayName("Find cart by invalid customer returns null")
    public void testFindCartInvalidCustomer() {
        Cart cart = cartRepo.findByCustomerId(9999); // no such customer
        assertNull(cart);
    }
}
