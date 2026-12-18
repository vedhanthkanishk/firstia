
package firstia;

public class App {

    public void avgTwo() {
        System.out.println((2 + 3) / 2.0);
    }

    public void avgThree() {
        System.out.println((2 + 3 + 4) / 3.0);
    }

    public static void main(String[] args) {

        App app = new App();

        app.avgTwo();
        app.avgThree();
    }
}

