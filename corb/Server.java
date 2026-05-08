import StringModule.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POA;

class Server {

    public static void main(String args[]) {

        try {

            // Initialize ORB
            ORB orb = ORB.init(args, null);

            // Get reference of RootPOA
            POA rootpoa = POAHelper.narrow(
                    orb.resolve_initial_references("RootPOA"));

            // Activate POA manager
            rootpoa.the_POAManager().activate();

            // Create servant object
            StringImpl obj = new StringImpl();

            // Convert servant into CORBA reference
            org.omg.CORBA.Object ref =
                    rootpoa.servant_to_reference(obj);

            StringOperations href =
                    StringOperationsHelper.narrow(ref);

            // Get naming service reference
            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            // Bind object with name
            String name = "StringService";

            NameComponent path[] = ncRef.to_name(name);

            ncRef.rebind(path, href);

            System.out.println("Server Started...");

            // Wait for client requests
            orb.run();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}

/*
========================================
EXPLANATION
========================================

ORB.init()
-> Starts CORBA ORB.

RootPOA
-> Root Portable Object Adapter.

POAManager activate()
-> Starts server object manager.

StringImpl obj
-> Creates servant object.

servant_to_reference()
-> Converts Java object into CORBA object.

Naming Service
-> Used to register object name.

rebind()
-> Registers object using name "StringService".

orb.run()
-> Keeps server running continuously.
*/