

// Computers in warehouse
// UI which we are exposing
// On selection, pop all the computers related info from a repo
// Filter(bean) as the input

import javax.print.attribute.IntegerSyntax;
import java.util.*;
import java.util.ArrayList;

public class Informatica {

    // Client - select and hit on Submit

    // server - REST API
    // https protocol
    // REST API

    // URL, Request body, Auth header, XML/JSON
    // Database -> REST -> Client

    // https://<IP>/comp/

    // @RestController
    // ("/comp/")
//    static class ComputersRetrievalController {
//
//        // @GET("/info/{inp}")
//
//        // https://<IP>/comp/info?q1="SONY||DELL"&&q2=30k&&q3=45k
//        public List<Computers> getComputersInformation(//@QueryParam
//                                                       String input, int price1, int price2 ) {
//            List<Computers> computers = null;
//
//            List<String> list = parseInput(input);
//
//            if ((input.equals("SONY") || input.equals("DELL")) && (price1 > 30 && price2 < 45)) {
//                //
//            }
//
//
//
//            // SONy / DELL / price < 30k
//
//            return computers;
//        }
//
//        private static List<String> parseInput(String input) {
//            List<String> res = null;
//
//            // SONY||DELL
//
//            String result[] = input.split("//");
//            for (String resString : result) {
//                res.add(resString);
//            }
//
//            return res;
//        }
//    }
//
//    class ComputersRetrievalDAO {
//
//    }
//
//    static class Computers {
//        String name;
//        int ram;
//        int hd;
//        int size;
//        int MB;
//        int price;
//
//        public String getName() {
//            return name;
//        }
//
//        public void setName(String name) {
//            this.name = name;
//        }
//
//        public int getRam() {
//            return ram;
//        }
//
//        public void setRam(int ram) {
//            this.ram = ram;
//        }
//
//        public int getHd() {
//            return hd;
//        }
//
//        public void setHd(int hd) {
//            this.hd = hd;
//        }
//
//        public int getSize() {
//            return size;
//        }
//
//        public void setSize(int size) {
//            this.size = size;
//        }
//
//        public int getMB() {
//            return MB;
//        }
//
//        public void setMB(int MB) {
//            this.MB = MB;
//        }
//
//        public int getPrice() {
//            return price;
//        }
//
//        public void setPrice(int price) {
//            this.price = price;
//        }
//    }











    // Linked List with next and random pointers


    public static void main(String[] args) {
        Map<Integer, List<Integer>> map = new LinkedHashMap<>();
        List<Node> list = new ArrayList<>(); // Natural order

        Map<Node, Node> map1 = new HashMap<>();
        // 5, 4
        // node5, node4

        // Input linked list
        // Node1, random -> Arrays.asList(node.random)

        // Map
        // 1,5
        // 2,3
        // 3, {6,2}
        // 5,3
        // 6,1

        // List
        // node1
        // node2
        //..
        // node6

        // Clone

        // Linked list with next pointers
        // Temp node with head of the Linked list
        // Iterate through map
        // Map's value -> size < 1 -> next
        // size > 1 => size = 2
        // {1,2,3,3,5,6}

        // 1 -> List 5
        // Get value of 5 from ArrayList
        // 1 node1.random = node5
        // 2 node2.random = node3
        // 3 in Map -> {6, 2}
        //   First node in arraylist => node3.random = node6
        //   Second node in AL => node3.random = node2
        // 5
        // 6
        // End of the map -> Linked list last element should point to null

    }

}

 class Node {
    int data;
    Node next;
    Node random;

    Node (int data) {
        this.data = data;
    }
}
