public class App {
    public static void main(String[] args) throws Exception {
        
        Boiler boiler=Boiler.getInstance(); //create a unique instance of boiler

        //Boiler operations
        boiler.fill();
        boiler.mix();
        boiler.empty();
    }
}
