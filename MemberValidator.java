public class MemberValidator {

    public static boolean isValidPlan(String plan) {

        return plan.equalsIgnoreCase("Basic")
                || plan.equalsIgnoreCase("Premium")
                || plan.equalsIgnoreCase("VIP");
    }

    public static boolean isValidPaymentStatus(String paymentStatus) {

        return paymentStatus.equalsIgnoreCase("Paid")
                || paymentStatus.equalsIgnoreCase("Pending");
    }
}