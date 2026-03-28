package lesson3;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Main3 {
    public static void main(String[] args) throws InterruptedException {

        var list = new ArrayList();
        List synchronizedList = Collections.synchronizedList(list);
//        Set<Integer>set = ConcurrentHashMap.newKeySet();
        for (int i = 0; i < 10; i++) {

            new Thread(()->{
                for (int j = 0; j <500; j++) {
                    synchronizedList.add( j );
                }
            }).start();

        }



        Thread.sleep( 3000 );
        System.out.println( synchronizedList.size() );
    }
}
