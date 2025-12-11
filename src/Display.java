public class Display {
    private final int width;
    private final int height;
    private final float ppi;
    private final String model;

    boolean isBigger;
    boolean isSharper;

    Display(int width, int height, float ppi, String model) {
        this.width = width;
        this.height = height;
        this.ppi = ppi;
        this.model = model;
    }

    //setters, getters

    void compareSize(Display m){
        double diagonal1 = Math.sqrt(this.width * this.width + this.height * this.height);
        double diagonal2 = Math.sqrt(m.width * m.width + m.height * m.height);

        System.out.println("\nIf you are interested in a bigger screen, we suggest you the " +
                "following model:");
        if (diagonal1 > diagonal2){
            this.isBigger = true;
            System.out.println(this.model + ", " + this.width + "px X " + this.height + "px.");
        } else if (diagonal1 < diagonal2){
            this.isBigger = false;
            System.out.println(m.model + ", " + m.width + "px X " + m.height + "px.");
        } //handle equal

        m.isBigger = !this.isSharper;

    }
    void compareSharpness(Display m){
        if (this.ppi > m.ppi){
            this.isSharper = true;
            System.out.println(this.model + " is sharper.");
        } else if (this.ppi < m.ppi){
            this.isSharper = false;
            System.out.println(m.model + " is sharper.");
        }

        m.isSharper = !this.isSharper;
    }
    void compareWithMonitor(Display m){
        System.out.println("Bigger and sharper: ");
        if (this.isBigger && this.isSharper){
            System.out.println(this.model);
        } else if (m.isBigger && m.isSharper){
            System.out.println(m.model);
        } else System.out.println("none");
    }
}
