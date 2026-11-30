public class Main {
    public static void main(String[] args) {
        Singleton a = Singleton.getInstance();
        Singleton b = Singleton.getInstance();

        System.out.println("Same instance: " + (a == b));
        System.out.println("Before invrement:");
        System.out.println("a.count: " + a.getCount());
        System.out.println("b.count: " + b.getCount());

        a.increment();

        System.out.println("After increment:");
        System.out.println("a.count: " + a.getCount());
        System.out.println("b.count: " + b.getCount());
    } 
}