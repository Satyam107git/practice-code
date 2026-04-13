package com.ag.OOPS;

//it is not public package com.ag.OOPS;
//You are correct that the public keyword is absent in the interface definition,
//        but in a Java interface, all methods declared without an explicit access
//        modifier are implicitly public and abstract by default.
//Therefore, the pay() method within the PaymentMehod interface is inherently public,
//even if not explicitly written:
//
//can i make pay in interface as private

//Yes, since Java 9, you can make a method private in an interface. However, a private
// interface method must have a body   and cannot be abstract.
//
//In your case, you have a pay() method in the PaymentMehod interface without a body.
//An interface method without a body is implicitly public and abstract by default,
//so you cannot make it private.

public interface PaymentMehod {

    void pay();
}
