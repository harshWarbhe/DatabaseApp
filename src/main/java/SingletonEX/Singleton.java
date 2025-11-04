package SingletonEX;
    public class Singleton {
        // Step 1: Create a private static variable of the same class
        private static Singleton singleInstance = null;

        // Step 2: Make constructor private so no other class can instantiate
        private Singleton() {
            System.out.println("Singleton instance created.");
        }

        // Step 3: Provide a public static method that returns the single instance
        public static Singleton getInstance() {
            if (singleInstance == null) {
                singleInstance = new Singleton();
            }
            return singleInstance;
        }

        public void showMessage() {
            System.out.println("Hello from Singleton!");
        }


}
