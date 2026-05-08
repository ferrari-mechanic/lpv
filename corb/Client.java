import StringModule.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

import java.util.Scanner;

class Client {

    public static void main(String args[]) {

        try {

            // Initialize ORB
            ORB orb = ORB.init(args, null);

            // Get naming service reference
            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            // Find remote object
            StringOperations obj =
                    StringOperationsHelper.narrow(
                            ncRef.resolve_str("StringService"));

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter String:");

            String str = sc.nextLine();

            // Call reverse method
            String rev = obj.reverseString(str);

            // Call uppercase method
            String upper = obj.upperString(str);

            System.out.println("Reversed String: " + rev);

            System.out.println("Uppercase String: " + upper);

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}

/*
========================================
EXPLANATION
========================================

resolve_initial_references()
-> Connects to naming service.

resolve_str("StringService")
-> Finds remote server object.

Scanner
-> Takes user input.

obj.reverseString()
-> Calls remote reverse method on server.

obj.upperString()
-> Calls remote uppercase method on server.

Client does not perform processing itself.
Processing happens on server machine.
*/