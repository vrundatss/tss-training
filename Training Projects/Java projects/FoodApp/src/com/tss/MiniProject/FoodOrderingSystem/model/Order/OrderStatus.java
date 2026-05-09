package com.tss.MiniProject.FoodOrderingSystem.model.Order;

public enum OrderStatus {

    PENDING {
        public OrderStatus next() { return PLACED; }
    },

    PLACED {
        public OrderStatus next() { return ASSIGNED; }
    },

    ASSIGNED {
        public OrderStatus next() { return OUT_FOR_DELIVERY; }
    },

    OUT_FOR_DELIVERY {
        public OrderStatus next() { return DELIVERED; }
    },

    DELIVERED {
        public OrderStatus next() {
            throw new IllegalStateException("Order already delivered.");
        }
    },

    CANCELLED {
        public OrderStatus next() {
            throw new IllegalStateException("Cancelled order cannot proceed.");
        }
    };

    public abstract OrderStatus next();

    public boolean canCancel() {
        return this != DELIVERED && this != CANCELLED;
    }


}