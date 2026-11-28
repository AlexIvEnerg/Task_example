//import java.time.Duration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static volatile boolean state = true;

    public static void main(String[] args) {

        Runnable s = new S(state);
        S sE = new S(state);   state = sE.getSt() ;
        var thrS = new Thread(s);
        W w = new W(state);  var thrW = new Thread(w);
        thrS.start();  thrW.start();
        // W wE = new W(state);
        if(w.getStope()) { thrS.interrupt();  thrW.interrupt(); }
    }
}