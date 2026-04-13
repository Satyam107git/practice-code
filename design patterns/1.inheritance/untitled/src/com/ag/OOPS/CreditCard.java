package com.ag.OOPS;

public class CreditCard extends Card {
    public CreditCard(String cardNo, String name) {
        super(cardNo, name);
    }
//    "attempting to assign weaker access privileges; was 'public'"
//    This error occurs because the pay() method in the subclass com.ag.OOPS.CreditCard has a more restrictive access
//    modifier than the pay() method in its superclass or interface com.ag.OOPS.PaymentMethod.
//    The method in com.ag.OOPS.PaymentMethod is declared as public, the least restrictive access level.
//    The method in com.ag.OOPS.CreditCard is implicitly or explicitly declared with a weaker access privilege,
//    specifically package-private (the default access level if no modifier is specified).
//    This is prohibited in Java because it would allow code to interact with an object through a superclass reference,
//    expecting to call a public method, only to have the call fail at runtime
//    because the actual implementation in the subclass is less accessible.

//Access Modifier Hierarchy
//    The hierarchy of access modifiers from most to least restrictive in Java is:
//    private: Only accessible within the same class.
//            package-private (default/no modifier): Accessible within the same package.
//    protected: Accessible within the same package and by subclasses in any package.
//    public: Accessible from any other class anywhere.
    @Override
    public void pay() {
        System.out.println("Payment via Credit Card");
    }

}
