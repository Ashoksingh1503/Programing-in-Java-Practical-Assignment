class NumberTask extends Thread {
    NumberTask() {
        setName("Number Thread");
        setPriority(Thread.NORM_PRIORITY);
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + ": " + i);
        }
    }
}

class AlphabetTask extends Thread {
    AlphabetTask() {
        setName("Alphabet Thread");
        setPriority(Thread.NORM_PRIORITY);
    }

    public void run() {
        for (char letter = 'A'; letter <= 'J'; letter++) {
            System.out.println(getName() + ": " + letter);
        }
    }
}

public class TwoThreadTask {
    public static void main(String[] args) {
        NumberTask numbers = new NumberTask();
        AlphabetTask letters = new AlphabetTask();

        numbers.start();
        letters.start();
    }
}
