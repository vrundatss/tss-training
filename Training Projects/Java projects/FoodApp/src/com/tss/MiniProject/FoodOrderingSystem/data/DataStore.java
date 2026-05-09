package com.tss.MiniProject.FoodOrderingSystem.data;

import com.tss.MiniProject.FoodOrderingSystem.model.Admin.Admin;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.Order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderObserver;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
import com.tss.MiniProject.FoodOrderingSystem.model.discount.DiscountStrategy;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuComponent;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class DataStore {

    private static volatile DataStore instance;

    private DataStore(){}

    public static DataStore getInstance() {

        if(instance == null){
            synchronized (DataStore.class){
                if(instance == null){
                    instance = new DataStore();
                }
            }
        }

        return instance;
    }

    // ---------------- STORAGE ----------------

    private final ConcurrentMap<String, Admin> admins = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, Customer> customers = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, DeliveryAgent> agents = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, Order> orders = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, Payment> payments = new ConcurrentHashMap<>();
    private final List<FoodItem> foodItems = new CopyOnWriteArrayList<>();
    private MenuComponent menuRoot;

    private final List<DiscountStrategy> discounts = new CopyOnWriteArrayList<>();

    private final List<OrderObserver> customerObservers = new CopyOnWriteArrayList<>();
    private final List<OrderObserver> agentObservers = new CopyOnWriteArrayList<>();
    private final List<OrderObserver> adminObservers = new CopyOnWriteArrayList<>();


    // ---------------- ADMIN ----------------

    public void addAdmin(Admin admin){
        admins.put(admin.getId(), admin);
    }

    public ConcurrentMap<String, Admin> getAdmins(){
        return admins;
    }


    // ---------------- CUSTOMER ----------------

    public void addCustomer(Customer customer){
        customers.put(customer.getId(), customer);
    }

    public ConcurrentMap<String, Customer> getCustomers(){
        return customers;
    }


    // ---------------- DELIVERY AGENT ----------------

    public void addAgent(DeliveryAgent agent){
        agents.put(agent.getId(), agent);
    }

    public ConcurrentMap<String, DeliveryAgent> getAgents(){
        return agents;
    }


    // ---------------- ORDERS ----------------

    public void addOrder(Order order){
        orders.put(order.getId(), order);
    }

    public ConcurrentMap<String, Order> getOrders(){
        return orders;
    }


    // ---------------- PAYMENTS ----------------

    public void addPayment(Payment payment){
        payments.put(payment.getPaymentId(), payment);
    }

    public ConcurrentMap<String, Payment> getPayments(){
        return payments;
    }


    // ---------------- DISCOUNTS ----------------

    public List<DiscountStrategy> getDiscounts(){
        return discounts;
    }


    // ---------------- OBSERVERS ----------------

    public List<OrderObserver> getCustomerObservers(){
        return customerObservers;
    }

    public List<OrderObserver> getAgentObservers(){
        return agentObservers;
    }

    public List<OrderObserver> getAdminObservers(){
        return adminObservers;
    }


    // ---------------- MENU ----------------

    public MenuComponent getMenuRoot(){
        return menuRoot;
    }

    public void setMenuRoot(MenuComponent menuRoot){
        this.menuRoot = menuRoot;
    }

    // ---------------- FOOD ITEMS ----------------

//    private final List<FoodItem> foodItems = new CopyOnWriteArrayList<>();

    public void addFoodItem(FoodItem foodItem){
        foodItems.add(foodItem);
    }

    public List<FoodItem> getFoodItems(){
        return foodItems;
    }
}



//
//package com.tss.MiniProject.FoodOrderingSystem.data;
//
//import com.tss.MiniProject.FoodOrderingSystem.model.Admin.Admin;
//import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
//import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
//import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuComponent;
////import com.tss.MiniProject.FoodOrderingSystem.model.menu.MenuItem;
//import com.tss.MiniProject.FoodOrderingSystem.model.Order.Order;
//import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderObserver;
//import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
//import com.tss.MiniProject.FoodOrderingSystem.model.discount.DiscountStrategy;
//
//import java.util.concurrent.ConcurrentHashMap;
//import java.util.concurrent.ConcurrentMap;
//import java.util.List;
//import java.util.concurrent.CopyOnWriteArrayList;
//
//public class DataStore {
//
//    private static volatile DataStore instance;
//
//    // THREAD SAFE MAPS
//    //ConcurrentHashMap allows multiple threads to read/write safely.
//
//    private final ConcurrentMap<String, Admin> admins = new ConcurrentHashMap<>();
//    private final ConcurrentMap<String, Customer> customers = new ConcurrentHashMap<>();
//    private final ConcurrentMap<String, DeliveryAgent> agents = new ConcurrentHashMap<>();
////    private final ConcurrentMap<String, MenuItem> menuItems = new ConcurrentHashMap<>();
//    private final ConcurrentMap<String, Order> orders = new ConcurrentHashMap<>();
//    private final ConcurrentMap<String, Payment> payments = new ConcurrentHashMap<>();
//    private MenuComponent menuRoot;
//
//    // discounts normally read heavy
//    private final List<DiscountStrategy> discounts = new CopyOnWriteArrayList<>();
//
//    // observers (rarely modified)
//    private final List<OrderObserver> customerObservers = new CopyOnWriteArrayList<>();
//    private final List<OrderObserver> agentObservers = new CopyOnWriteArrayList<>();
//    private final List<OrderObserver> adminObservers = new CopyOnWriteArrayList<>();
//
//
//    private DataStore(){}
//
//    public static DataStore getInstance() {
//
//        if(instance == null) {
//            synchronized (DataStore.class) {
//
//                if(instance == null) {
//                    instance = new DataStore();
//                }
//
//            }
//        }
//
//        return instance;
//    }
//
//    // GETTERS
//
//    public ConcurrentMap<String, Admin> getAdmins() {
//        return admins;
//    }
//
//    public ConcurrentMap<String, Customer> getCustomers() {
//        return customers;
//    }
//
//    public ConcurrentMap<String, DeliveryAgent> getAgents() {
//        return agents;
//    }
//
////    public ConcurrentMap<String, MenuItem> getMenuItems() {
////        return menuItems;
////    }
//
//    public ConcurrentMap<String, Order> getOrders() {
//        return orders;
//    }
//
//    public ConcurrentMap<String, Payment> getPayments() {
//        return payments;
//    }
//
//    public List<DiscountStrategy> getDiscounts() {
//        return discounts;
//    }
//
//    public List<OrderObserver> getCustomerObservers() {
//        return customerObservers;
//    }
//
//    public List<OrderObserver> getAgentObservers() {
//        return agentObservers;
//    }
//
//    public List<OrderObserver> getAdminObservers() {
//        return adminObservers;
//    }
//
//    public MenuComponent getMenuRoot() {
//        return menuRoot;
//    }
//
//    public void setMenuRoot(MenuComponent menuRoot) {
//        this.menuRoot = menuRoot;
//    }
//}
//


//package com.tss.MiniProject.FoodOrderingSystem.data;
//
//import com.tss.MiniProject.FoodOrderingSystem.model.Admin.Admin;
//import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
//import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
//import com.tss.MiniProject.FoodOrderingSystem.model.MenuItem.MenuItem;
//import com.tss.MiniProject.FoodOrderingSystem.model.Order.Order;
//import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderObserver;
//import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
//import com.tss.MiniProject.FoodOrderingSystem.model.discount.DiscountStrategy;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class DataStore {
//    private static DataStore instance;
//
//    private final List<Admin> admins = new ArrayList<>();
//    private final List<Customer> customers = new ArrayList<>();
//    private final List<DeliveryAgent> agents = new ArrayList<>();
//    private final List<MenuItem> menuItems = new ArrayList<>();
//    private final List<Order> orders = new ArrayList<>();
//    private final List<DiscountStrategy> discounts = new ArrayList<>();
//    private final List<Payment> payments = new ArrayList<>();
//
//    private List<OrderObserver> customerObservers = new ArrayList<>();
//    private List<OrderObserver> agentObservers = new ArrayList<>();
//    private List<OrderObserver> adminObservers = new ArrayList<>();
//
//
//    private DataStore() {} //private constructor for Singleton
//
//    public static synchronized DataStore getInstance() {
//        if (instance == null) instance = new DataStore();
//        return instance;
//    }
//
//    public List<Customer> getCustomers() { return customers; }
//    public List<DeliveryAgent> getAgents() { return agents; }
//    public List<MenuItem> getMenuItems() { return menuItems; }
//    public List<Order> getOrders() { return orders; }
//    public List<DiscountStrategy> getDiscounts() { return discounts; }
//    public List<Admin> getAdmins() {
//        return admins;
//    }
//    public List<Payment> getPayments() {
//        return payments;
//    }
//
//    public List<OrderObserver> getCustomerObservers() { return customerObservers; }
//    public List<OrderObserver> getAgentObservers() { return agentObservers; }
//    public List<OrderObserver> getAdminObservers() { return adminObservers; }
//
//
//}