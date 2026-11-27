import java.util.*;

public class Main{

    record Payment(String player, String item, int amount){};

    public static void main(String[] args){
        List<String> members = List.of("たろう","はなこ","じろう","むぎ");

        List<Payment> payments = new ArrayList<>();
        payments.add(new Payment("たろう", "居酒屋", 2300));
        payments.add(new Payment("はなこ", "カラオケ", 2080));
        payments.add(new Payment("じろう", "タクシー", 1500));
        payments.add(new Payment("むぎ", "タクシー", 1800));

        System.out.println("---支払い記録---");
        for (Payment p : payments){
            System.out.println(p.player() + "　" + p.item() + " : " + p.amount() + "円");
        }

        Map<String,Integer> paid = new LinkedHashMap<>();
        for(String name : members){
            paid.put(name, 0);
        }
        for(Payment p : payments){
            paid.put(p.player, p.amount + paid.get(p.player));
        }

        int total = 0;
        for(Payment p : payments){
            total = total + p.amount;
        }

        int share = total / members.size();
        System.out.println("合計支払額 " + total + "一人" + share + "円の支払い");

        Map<String, Integer> balance = new LinkedHashMap<>();
        List<String> takers = new ArrayList<>();
        List<String> payers = new ArrayList<>();

        for(String m : members){
            balance.put(m, paid.get(m) - share); //多く払い過ぎた分
        }
        for (String m : members){
            if (balance.get(m) > 0) takers.add(m);
            if(balance.get(m) < 0) payers.add(m);
        }
        takers.sort((a, b) -> balance.get(b) - balance.get(a));
        payers.sort((a, b) -> balance.get(a) - balance.get(b));

        int i;
        int j;
        for(i=0 ; i < payers.size() ; i++){
            for( j=0 ; j < takers.size() ; j++ ) {
                if( balance.get( payers.get(i) ) < 0 && balance.get( takers.get(j) ) > 0 ){
                    int amount = Math.min(-balance.get(payers.get(i)), balance.get(takers.get(j)));

                    balance.put(takers.get(j), balance.get(takers.get(j)) - amount);
                    balance.put(payers.get(i), balance.get(payers.get(i)) + amount);
                    System.out.println(payers.get(i) + " → " + takers.get(j) + " " + amount + "円");
                }
            }
        }

    }
}