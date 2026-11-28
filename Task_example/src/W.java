import java.time.Duration;

public class W implements Runnable {
    Duration time_period = Duration.ofSeconds(30);

    boolean state;

    boolean stope = false;

    W(boolean state) { this.state = state; }

    @Override
    public void run() { state = CheckState(state);
    }

    boolean CheckState(boolean st) {
        if (st) {
            try {
                Thread.sleep(100);
            }  catch (InterruptedException _) {}
            time_period = time_period.minusSeconds(1);
            System.out.println(time_period + "seconds left");
        }  else {
            try {
                wait();
            }  catch (InterruptedException _) {}
        }
        if(time_period.isZero()) { stope = true;}
        return stope;
    }
    boolean getStope () { return stope; }
}
