import StringModule.*;
import org.omg.CORBA.*;

class StringImpl extends StringOperationsPOA {

    // Reverse String using inbuilt function
    public String reverseString(String str) {

        return new StringBuilder(str).reverse().toString();
    }

    // Convert string to uppercase
    public String upperString(String str) {

        return str.toUpperCase();
    }
}

/*
========================================
EXPLANATION
========================================

extends StringOperationsPOA
-> Inherits CORBA generated abstract class.

reverseString()
-> Uses StringBuilder reverse() method.

toString()
-> Converts StringBuilder object into String.

upperString()
-> Uses Java inbuilt toUpperCase() function.

This class contains actual business logic.
*/