package com.tss.MiniProject.FoodOrderingSystem.controller;

import com.tss.MiniProject.FoodOrderingSystem.repository.*;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.*;
import com.tss.MiniProject.FoodOrderingSystem.service.AuthService;
import com.tss.MiniProject.FoodOrderingSystem.service.*;
import com.tss.MiniProject.FoodOrderingSystem.util.ValidationUtil;
import java.util.Scanner;

public class AppFacade {

    private static AppFacade instance;
    private static  Scanner sc = new Scanner(System.in);

    AdminController adminCtrl;
    CustomerController customerCtrl;
    DeliveryAgentController deliveryCtrl;

    private final AdminService adminService;
    private final CustomerService customerService;
    private final AuthService authService;
    private final PaymentService paymentService;
    private final OrderService orderService;
    private final InvoiceService invoiceService;
    private final DeliveryService deliveryService;
    private final NotificationService notificationService;
    private final CartService cartService;
    private final MenuService menuService;
    private final DiscountService discountService;
    private final AddressService addressService;


    private final AdminRepository adminRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentRepository;
    private final DeliveryAgentRepository deliveryAgentRepository;
    private final MenuRepository menuRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final DiscountRepository discountRepository;
    private final CustomerRepository customerRepository;
    private final AuthRepository authRepo;
    private final FoodItemRepository foodItemRepository;
    private final AddressRepository addressRepository;

    public AppFacade(Scanner sc) {
        this.sc = sc;

        // assign static instance first
        AppFacade.instance = this;

        this.adminRepository = new AdminRepositoryImpl();
        this.orderRepository = new OrderRepositoryImpl();
        this.orderItemRepository = new OrderItemRepositoryImpl();
        this.paymentRepository = new PaymentRepositoryImpl();
        this.deliveryAgentRepository = new DeliveryAgentRepositoryImpl();
        this.menuRepository = new MenuRepositoryImpl();
        this.cartRepository = new CartRepositoryImpl();
        this.cartItemRepository = new CartItemRepositoryImpl();
        this.customerRepository = new CustomerRepositoryImpl();
        this.discountRepository = new DiscountRepositoryImpl();
        this.authRepo = new AuthRepositoryImpl();
        this.addressRepository = new AddressRepositoryImpl();
        this.foodItemRepository = new FoodItemRepositoryImpl();

        this.notificationService = new NotificationService();


        this.menuService = new MenuService(foodItemRepository , menuRepository);

        this.cartService = new CartService(cartRepository, cartItemRepository);

        this.paymentService = new PaymentService(paymentRepository , orderRepository);

        this.orderService = new OrderService(orderRepository, orderItemRepository,
                deliveryAgentRepository, customerRepository,
                foodItemRepository, cartRepository, cartItemRepository);

        this.customerService = new CustomerService(addressRepository, customerRepository,
                orderService, menuService);

        this.deliveryService = new DeliveryService(deliveryAgentRepository, orderService , customerService , notificationService);

        this.discountService = new DiscountService(discountRepository);

        this.adminService = new AdminService(adminRepository, deliveryAgentRepository, paymentRepository);

        this.authService = new AuthService(authRepo, customerRepository, deliveryAgentRepository);
        this.authService.setFacade(this);

        this.invoiceService = new InvoiceService(orderItemRepository , foodItemRepository);

        this.addressService = new AddressService(addressRepository);

        adminService.loadDefaultCategories();
//        MenuInitializer.loadDefaultMenu();

        adminCtrl = new AdminController(this, sc);
        customerCtrl = new CustomerController(this, sc);
        deliveryCtrl = new DeliveryAgentController(this, sc);
    }

    public static synchronized AppFacade getInstance() {
        if (instance == null) {
            instance = new AppFacade(new Scanner(System.in));
        }
        return instance;
    }

    public AdminService getAdminService() { return adminService; }
    public CustomerService getCustomerService() { return customerService; }
    public AuthService getAuthService() { return authService; }
    public PaymentService getPaymentService() { return paymentService; }
    public OrderService getOrderService() { return orderService; }
    public InvoiceService getInvoiceService() { return invoiceService; }
    public DeliveryService getDeliveryService() { return deliveryService; }
    public NotificationService getNotificationService() { return notificationService; }
    public CartService getCartService() { return cartService; }
    public MenuService getMenuService() { return menuService; }
    public DiscountService getDiscountService() { return discountService; }
    public AddressService getAddressService() { return addressService; }


    public void start() {

        System.out.println("******************************************");
        System.out.println("*  WELCOME TO THE FOOD ORDERING SYSTEM   *");
        System.out.println("******************************************");

        try {

            while (true) {

                System.out.println("\n============== MAIN PANEL ==============");
                System.out.println("1. ADMIN PANEL");
                System.out.println("2. CUSTOMER PANEL");
                System.out.println("3. DELIVERY AGENT PANEL");
                System.out.println("0. EXIT SYSTEM");
                System.out.print("Please select your role: ");

                int choice;

                try {
                    choice = ValidationUtil.getValidInt(sc, "choice", 0);
                } catch (Exception e) {
                    System.out.println("Invalid input...Please enter a number...");
                    sc.nextLine();
                    continue;
                }

                if (choice == 0) {
                    System.out.println("Thank you for using our system...");
                    break;
                }

                switch (choice) {

                    case 1 -> adminCtrl.handleAdminAuth(this);

                    case 2 -> customerCtrl.authMenu();

                    case 3 -> deliveryCtrl.authMenu();


                    default -> System.out.println("Invalid choice! Please try again.");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}