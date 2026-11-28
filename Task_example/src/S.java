

public class S implements Runnable{
    boolean state;
    S (boolean state) { this.state = state; }

    @Override
    public synchronized void run() {
        state = ChangeState(state);
    }

    boolean getSt() { return state; }

    public synchronized boolean ChangeState(boolean st){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (st) { notify(); }
        st = !st;
        return st;
    }
}
