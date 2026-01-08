import java.io.FileReader;
import java.util.*;

public class dayOne {

    public static void main(String[] args) {

        FileReader f;
        try {
            f = new FileReader("src/input.txt");
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }


        Scanner sc = new Scanner(f);

        ArrayList<Turns> turns = new ArrayList<>();

        while (sc.hasNext()) {
            String curr = sc.next();
            Turns newTurn = new Turns(Integer.parseInt(curr.substring(1)), curr.substring(0, 1));
            turns.add(newTurn);
        }

        int dial = 50;
        int sum = 0;
        int otherSum = 0;
        int otherDial = 50;

        int changeN;
        int changeO;

        for (Turns t : turns) {
            changeN = 0;
            changeO = 0;

            int amountDiv100 = t.getAmount() / 100;
            sum += amountDiv100;
            changeN += amountDiv100;
            int beginDial = dial;

            if (t.getLeftOrRight().equals("L")) {
                dial = mod(dial - t.getAmount(),100);
                if ((dial > beginDial || dial == 0) && beginDial != 0) {
                    changeN++;
                    sum++;
                }

            } else {
                dial = mod(dial + t.getAmount(), 100);
                if ((dial < beginDial || dial == 0) && beginDial != 0) {
                    changeN++;
                    sum++;
                }
            }


            for (int i = 0; i < t.getAmount(); i++) {
                if (t.getLeftOrRight().equals("L")) {
                    otherDial--;
                } else {
                    otherDial++;
                }

                otherDial = otherDial % 100;
                if (otherDial == 0) {
                    otherSum++;
                    changeO++;
                }
            }

            if (changeN != changeO) {
                System.out.println("Not equal after " + t.getLeftOrRight() + t.getAmount());
                System.out.println("dial was " + beginDial);
                System.out.println("normal is " + changeN + " other is " + changeO);
                System.out.println("------------\n");
            }



        }

        System.out.println("Sum is " + sum);
        System.out.println("othersum is " + otherSum);
    }



    public static int mod(int number, int n) {
        if (number < 0 && number % 100 != 0) {
            int modded = Math.abs(number) % n;
            return n - modded;
        } else {
            return number % n;
        }
    }

}

class Turns {
    private int amount;
    private String leftOrRight;

    Turns(int amount, String leftOrRight) {
        this.amount = amount;
        this.leftOrRight = leftOrRight;
    }

    public int getAmount() {
        return amount;
    }

    public String getLeftOrRight() {
        return leftOrRight;
    }
}
