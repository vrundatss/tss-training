
package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.model.Category.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.repository.AddressRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.CustomerRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CustomerService {

    private AddressRepository addressRepository;
    private CustomerRepository customerRepo;
    private OrderService orderService;
    private MenuService menuService;

    public CustomerService(AddressRepository addressRepository,
                           CustomerRepository customerRepository,
                           OrderService orderService,
                           MenuService menuService) {

        this.addressRepository = addressRepository;
        this.customerRepo = customerRepository;
        this.orderService = orderService;
        this.menuService = menuService;
    }

    public void addAddress(UserRole user, int customerId, Address address) {

        if (user.getUserRole() != UserRole.CUSTOMER) {
            throw new RuntimeException("Access Denied...");
        }

        addressRepository.addCustomerAddress(customerId, address);
        System.out.println("Address added successfully.");
    }

    public Order checkout(String customerId,
                          int addressId,
                          double finalAmount) {

        return orderService.createOrderFromCart(
                customerId,
                addressId,
                finalAmount
        );
    }

    public Customer getCustomerById(String customerId) {
        return customerRepo.findById(customerId);
    }

//    public void viewByCategory() {
//
//        List<FoodItem> menu = menuService.listAllMenuItems();
//
//        Map<ItemCategoryType, List<FoodItem>> groupedMenu = menu.stream()
//                .filter(FoodItem::isAvailable)
//                .filter(item -> item.getCategory() != null)
//                .collect(Collectors.groupingBy(FoodItem::getCategory));
//
//        if (groupedMenu.isEmpty()) {
//            System.out.println("\u001B[33mMenu is currently unavailable.\u001B[0m");
//            return;
//        }
//
//        System.out.println("\n========= MENU BY CATEGORY =========");
//
//        for (Map.Entry<ItemCategoryType, List<FoodItem>> entry : groupedMenu.entrySet()) {
//
//            ItemCategoryType category = entry.getKey();
//            List<FoodItem> items = entry.getValue();
//
//            System.out.println("\n\u001B[34m--- " + category + " ---\u001B[0m");
//
//            for (FoodItem item : items) {
//                System.out.printf("ID: %-5d Name: %-20s Price: ₹%.2f%n",
//                        item.getId(),
//                        item.getName(),
//                        item.getPrice());
//            }
//        }
//    }
//
//    public List<Order> getOrderHistory(String customerId) {
//        return orderService.getCustomerOrders(customerId);
//    }
//
//    public void cancelOrder(Integer orderId) {
//        orderService.cancelOrder(orderId);
//    }

}
