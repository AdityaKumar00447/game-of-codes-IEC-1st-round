
import java.util.ArrayList;
import java.util.List;

public class QuestionA {
    public static List<Integer>CompareTriplets(List<Integer>alice, List<Integer>bob){
        List<Integer>ans = new ArrayList<>();
        int aliceMarks = 0;
        int bobMarks = 0;
        for (int i = 0; i < alice.size(); i++) {
            if(alice.get(i)>bob.get(i)){
                aliceMarks += 1;
            }else if (bob.get(i)>alice.get(i)) {
                bobMarks+=1;
            }
        }
        ans.add(aliceMarks);
        ans.add(bobMarks);
        return ans;
    }
    public static void main(String[] args) {
        List<Integer>alice = new ArrayList<>();
        alice.add(5);
        alice.add(6);
        alice.add(7);
        List<Integer>bob = new ArrayList<>();
        bob.add(3);
        bob.add(6);
        bob.add(10);
        System.out.println(CompareTriplets(alice, bob));
        List<Integer>alice1 = new ArrayList<>();
        alice1.add(10);
        alice1.add(20);
        alice1.add(30);
        List<Integer>bob1 = new ArrayList<>();
        bob1.add(30);
        bob1.add(21);
        bob1.add(10);
        System.out.println(CompareTriplets(alice1, bob1));
    }
}
