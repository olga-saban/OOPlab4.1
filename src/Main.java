//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Display d1 = new Display(1080, 2340, 425, "Samsung Galaxy S23");
        Display d2 = new Display(2160, 3840, 163, "Dell UltraSharp U2723QE");
        Display d3 = new Display(2234, 3456, 226, "Apple MacBook Pro 16");


        d1.compareSize(d2);
        d1.compareSharpness(d2);
        d1.compareWithMonitor(d2);

        d1.compareSize(d3);
        d1.compareSharpness(d3);
        d1.compareWithMonitor(d3);

        d2.compareSize(d3);
        d2.compareSharpness(d3);
        d2.compareWithMonitor(d3);
    }
}
