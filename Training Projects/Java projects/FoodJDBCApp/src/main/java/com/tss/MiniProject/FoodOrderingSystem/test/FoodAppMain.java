package com.tss.MiniProject.FoodOrderingSystem.test;

import com.tss.MiniProject.FoodOrderingSystem.controller.AppFacade;

public class FoodAppMain {

    public static void main(String[] args) {
        AppFacade app = AppFacade.getInstance();

        app.start();
    }

}
