import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DesignPatternExamples {

    // Creational Design Patterns
    //      Singleton Pattern
    //      Factory Pattern
    //      Abstract Factory Pattern
    //      Builder Pattern
    //      Prototype Pattern

    // Structural Design Patterns
    //      Adapter Pattern    Ex: java.util.Arrays#asList(), java.io.InputStreamReader(InputStream) (returns a Reader), java.io.OutputStreamWriter(OutputStream) (returns a Writer)
    //      Composite Pattern
    //      Proxy Pattern
    //      Flyweight Pattern
    //      Facade Pattern
    //      Bridge Pattern
    //      Decorator Pattern -- used to modify the functionality of an object at runtime.

    // Behavioral Design Patterns
    //      Template Method Pattern
    //      Mediator Pattern
    //      Chain of Responsibility Pattern
    //      Observer Pattern
    //      Strategy Pattern
    //      Command Pattern
    //      State Pattern
    //      Visitor Pattern
    //      Interpreter Pattern
    //      Iterator Pattern
    //      Memento Pattern

    // Miscellaneous Design Patterns
    //      DAO Design Pattern  -- The idea is to keep the service layer separate from the Data Access layer.
    //      Dependency Injection Pattern -- allows us to remove the hard-coded dependencies and make our application loosely coupled, extendable, and maintainable
    //      MVC Pattern

    // Need not be static
    static class Singleton {

        // private access as it can be accessed only by Singleton class and instance method
        private static Singleton singleton;

        // To ensure user of this class
        // must use getSingleInstance() method
        private Singleton() {

        }

        // 1. Eager initialization
        public static Singleton getEagerInitialization() {
            //Singleton singleton = new Singleton();    // Do this while declaring
            return singleton;
        }

        // 2. Lazy Initialization with double check locking
        public static Singleton getLazyInitialization() {

            if (singleton == null) {

                synchronized (Singleton.class) {

                    if (singleton == null) {
                        singleton = new Singleton();
                    }
                }
            }
            return singleton;
        }

        //3. Using static block
        static {
            singleton = new Singleton();
        }

        // 4. Lazy Initialization without thread safe
        public static Singleton getLazyInitializationWithoutThreadSafe() {

            if (singleton == null)
                    singleton = new Singleton();

            return singleton;
        }

        // 5. Bill pugh Singleton
        // When the singleton class is loaded, inner class is not loaded and
        // hence doesn’t create object when loading the class.
        // Inner class is created only when getSingleInstance() method is called.
        // So it may seem like eager initialization but it is lazy initialization.
        // This is the most widely used approach as it doesn’t use synchronization.
        private static class BillPughSingleton {
            private static final Singleton singleInstance = new Singleton();
        }

        public static Singleton getSingleInstance() {
            return BillPughSingleton.singleInstance;
        }
    }



    static class FactoryDesign {

        abstract class RBI {

            double ROI = 7;

            public abstract double getRateOfInterest(String name);
        }

        class HDFC extends RBI {

            double ROI = 7.25;
            String name = "HDFC";

            public double getRateOfInterest(String name) {
                return ROI;
            }
        }

        class SBI extends RBI {

            double ROI = 7.00;
            String name = "SBI";

            public double getRateOfInterest(String name) {
                return ROI;
            }
        }

        public RBI getFactory(String bankName) {

            if (bankName.equals("HDFC")) {
                return new HDFC();
            }

            if (bankName.equals("SBI")) {
                return new SBI();
            }

            return null;
        }

        public static void main(String[] args) {

            FactoryDesign factoryDesign = new FactoryDesign();

            RBI bank = factoryDesign.getFactory("HDFC");

            RBI nationalisedBank = factoryDesign.getFactory("SBI");

        }

    }


    // Adapter design is used so that two unrelated interfaces can work together
    // One of the great real life example of Adapter design pattern is mobile charger.
    // Mobile battery needs 3 volts to charge but the normal socket produces either 120V (US) or 240V (India).
    // So the mobile charger works as an adapter between mobile charging socket and the wall socket.

    static class AdapterDesign {

        class Volt {

            private int volts;

            public Volt(int v){
                this.volts=v;
            }

            public int getVolts() {
                return volts;
            }

            public void setVolts(int volts) {
                this.volts = volts;
            }

        }

        class Socket {

            public Volt getVolt(){
                return new Volt(120);
            }
        }

        interface SocketAdapter {

            Volt get120Volt();

            Volt get12Volt();

            Volt get3Volt();
        }

        class SocketObjectAdapterImpl implements SocketAdapter{

            //Using Composition for adapter pattern
            private Socket sock = new Socket();

            @Override
            public Volt get120Volt() {
                return sock.getVolt();
            }

            @Override
            public Volt get12Volt() {
                Volt v= sock.getVolt();
                return convertVolt(v,10);
            }

            @Override
            public Volt get3Volt() {
                Volt v= sock.getVolt();
                return convertVolt(v,40);
            }

            private Volt convertVolt(Volt v, int i) {
                return new Volt(v.getVolts()/i);
            }
        }

    }


    // Provide a unified interface to a set of interfaces in a subsystem.
    // Facade Pattern defines a higher-level interface that makes the subsystem easier to use.

    static class FacadeDesign {

        interface MobileShop {
            public void modelNo();
            public void price();
        }

        class Iphone implements MobileShop {
            @Override
            public void modelNo() {
                System.out.println(" Iphone 6s ");
            }
            @Override
            public void price() {
                System.out.println(" Rs 55000.00 ");
            }
        }

        class Samsung implements MobileShop {
            @Override
            public void modelNo() {
                System.out.println(" Samsung galaxy tab 3 ");
            }
            @Override
            public void price() {
                System.out.println(" Rs 45000.00 ");
            }
        }

        // Helper Facade
        class ShopKeeper {
            private MobileShop iphone;
            private MobileShop samsung;

            public ShopKeeper() {
                iphone = new Iphone();
                samsung = new Samsung();
            }

            public void iphoneSale() {
                iphone.modelNo();
                iphone.price();
            }

            public void samsungSale() {
                samsung.modelNo();
                samsung.price();
            }
        }

        class FacadePatternClient {
            private int choice;
            public void main(String args[]) throws NumberFormatException, IOException{
                do{
                    System.out.print("========= Mobile Shop ============ \n");
                    System.out.print("            1. IPHONE.              \n");
                    System.out.print("            2. SAMSUNG.              \n");
                    System.out.print("            3. Exit.                     \n");
                    System.out.print("Enter your choice: ");

                    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
                    choice=Integer.parseInt(br.readLine());
                    ShopKeeper sk = new ShopKeeper();

                    switch (choice) {
                        case 1:
                        {
                            sk.iphoneSale();
                        }
                        break;
                        case 2:
                        {
                            sk.samsungSale();
                        }
                        break;
                        default:
                        {
                            System.out.println("Nothing You purchased");
                        }
                        return;
                    }

                }while(choice!=3);
            }
        }
    }


    // Decorator design pattern is used to modify the functionality of an object at runtime.
    static class DecoratorDesign {

        interface Car {
            void assemble();
        }

         class BasicCar implements Car {
            @Override
            public void assemble() {
                System.out.print("Basic Car.");
            }
        }

         class CarDecorator implements Car {

            protected Car car;

            public CarDecorator(Car c){
                this.car=c;
            }

            @Override
            public void assemble() {
                this.car.assemble();
            }

        }

         class SportsCar extends CarDecorator {

            public SportsCar(Car c) {
                super(c);
            }

            @Override
            public void assemble(){
                super.assemble();
                System.out.print(" Adding features of Sports Car.");
            }
        }

         class LuxuryCar extends CarDecorator {

            public LuxuryCar(Car c) {
                super(c);
            }

            @Override
            public void assemble(){
                super.assemble();
                System.out.print(" Adding features of Luxury Car.");
            }
        }

         class DecoratorPatternTest {

            public void main(String[] args) {
                Car sportsCar = new SportsCar(new BasicCar());
                sportsCar.assemble();
                System.out.println("\n*****");

                Car sportsLuxuryCar = new SportsCar(new LuxuryCar(new BasicCar()));
                sportsLuxuryCar.assemble();
            }

        }

    }
}
