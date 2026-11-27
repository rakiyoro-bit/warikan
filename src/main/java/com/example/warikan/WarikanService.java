package com.example.warikan;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import java.util.*;

@Service
@SessionScope   // ブラウザ（使う人）ごとに別々の WarikanService を作る
public class WarikanService {
    private final List<String> members = new ArrayList<>();
    private final List<Payment> payments = new ArrayList<>();

    public List<String> getMembers() {
        return members;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void addMember(String name) {
        String n;
        n = name.trim();
        if (!n.isEmpty() && !members.contains(n)) members.add(n);
    }

    public void addPayment(String payer, String item, int amount) {
        payments.add(new Payment(payer, item, amount));
    }

    public void reset() {
        members.clear();
        payments.clear();
    }

    public int getTotal() {
        int total = 0;
        for (Payment p : payments) total = total + p.amount();
        return total;
    }

    public int getShare() {
        if (members.isEmpty()) return 0;
        return getTotal() / members.size();
    }

    public List<Transfer> settle() {
        int share = getShare();
        Map<String, Integer> paid = new LinkedHashMap<>();

        for (String m : members) {
            paid.put(m, 0);
        }
        for (Payment p : payments) {
            paid.put(p.payer(), paid.get(p.payer()) + p.amount());
        }

        Map<String, Integer> balance = new LinkedHashMap<>();
        List<String> takers = new ArrayList<>();
        List<String> payers = new ArrayList<>();

        for (String m : members) {
            balance.put(m, paid.get(m) - share);
        }
        for (String m : members){
            if(balance.get(m) > 0) takers.add(m);
            if(balance.get(m) < 0) payers.add(m);
        }
        takers.sort((a, b) -> balance.get(b) - balance.get(a));
        payers.sort((a, b) -> balance.get(a) - balance.get(b));

        List<Transfer> transfers = new ArrayList<>();
        int i;
        int j;
        for(i=0 ; i < payers.size() ; i++){
            for( j=0 ; j < takers.size() ; j++ ) {
                if( balance.get( payers.get(i) ) < 0 && balance.get( takers.get(j) ) > 0 ){
                    int amount = Math.min(-balance.get(payers.get(i)), balance.get(takers.get(j)));
                    transfers.add( new Transfer(payers.get(i), takers.get(j), amount) );

                    balance.put(takers.get(j), balance.get(takers.get(j)) - amount);
                    balance.put(payers.get(i), balance.get(payers.get(i)) + amount);
                }
            }
        }
        return transfers;
    }
}