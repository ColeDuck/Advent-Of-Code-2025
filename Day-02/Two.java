import java.io.FileReader;
import java.math.BigInteger;
import java.util.*;

public class Two {

    public static void main(String[] args) {

        FileReader f;
        try {
            f = new FileReader("Two/src/input.txt");
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        System.out.println("Result of 2121212120 is " + evaluateString("2121212120"));

        Scanner sc = new Scanner(f);

        String input = sc.next();
        String[] split = input.split(",");
        ArrayList<Entry> entries = new ArrayList<>();

        for (String s : split) {
            String[] splitAgain = s.split("-");
            Entry newEntry = new Entry(new BigInteger(splitAgain[0]), new BigInteger(splitAgain[1]));
            entries.add(newEntry);
        }

        BigInteger sum = new BigInteger("0");

        for (Entry e : entries) {
            for (BigInteger i = e.getStart(); i.compareTo(e.getEnd()) != 1; i = i.add(new BigInteger("1"))) {
                if (evaluateString(String.valueOf(i))) {
                    System.out.println(i + " has passed");
                    sum = sum.add(i);
                }
            }
        }

        System.out.println("Sum is " + sum);


    }

    public static boolean evaluateString(String curr) {

        boolean passed = false;

        outerloop:
        for (int i = 1; i < (curr.length() / 2) + 1; i++) {
            String matching = curr.substring(0, i);

            if (curr.length() % i != 0) continue;

            for (int j = i; j+i <= curr.length(); j += i) {
                String next = curr.substring(j, j+i);
                if (!matching.equals(next)) {continue outerloop;}
            }

            return true;
        }

        return false;
    }
}

class Entry {
    private BigInteger start;
    private BigInteger end;

    public BigInteger getStart() {
        return start;
    }

    public BigInteger getEnd() {
        return end;
    }

    public Entry(BigInteger start, BigInteger end) {
        this.start = start;
        this.end = end;
    }
}
