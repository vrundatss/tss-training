package com.tss.MiniProject.FoodOrderingSystem.model.Payment;

public enum PaymentStatus {

    PENDING {
        @Override
        public PaymentStatus next(Payment payment) {
            System.out.println("Payment processed successfully!");
            payment.setPaidAt(java.time.LocalDateTime.now());
            return COMPLETED;
        }

        @Override
        public PaymentStatus fail(Payment payment) {
            System.out.println("Payment failed while pending.");
            payment.setPaidAt(java.time.LocalDateTime.now());
            return FAILED;
        }
    },

    COMPLETED {
        @Override
        public PaymentStatus next(Payment payment) {
            System.out.println("Payment already completed.");
            return this;
        }

        @Override
        public PaymentStatus fail(Payment payment) {
            System.out.println("Cannot fail completed payment.");
            return this;
        }
    },

    FAILED {
        @Override
        public PaymentStatus next(Payment payment) {
            System.out.println("Retrying payment...");
            payment.setPaidAt(null);
            return PENDING;
        }

        @Override
        public PaymentStatus fail(Payment payment) {
            System.out.println("Payment already failed.");
            return this;
        }
    };

    public abstract PaymentStatus next(Payment payment);
    public abstract PaymentStatus fail(Payment payment);
}