// Java implementation of search and insert operations
// on Trie
// Trie is an efficient information reTrieval data structure.
// Using Trie, search complexities can be brought to optimal limit (key length).
// If we store keys in binary search tree, a well balanced BST will need time
// proportional to M * log N, where M is maximum string length and N is number
// of keys in tree. Using Trie, we can search the key in O(M) time.
// However the penalty is on Trie storage requirements.

// Time complexity - O(m) where m is key length
// Space complexity - O(ALPHABET_SIZE * key_length * N) where N is number of keys in Trie
public class Trie {

    // Alphabet size (# of symbols) 
    static final int ALPHABET_SIZE = 26;

    // trie node 
    static class TrieNode
    {
        TrieNode[] children = new TrieNode[ALPHABET_SIZE];

        // isEndOfWord is true if the node represents 
        // end of a word 
        boolean isEndOfWord;

        TrieNode(){
            isEndOfWord = false;
            for (int i = 0; i < ALPHABET_SIZE; i++)
                children[i] = null;
        }
    };

    static TrieNode root;

    // If not present, inserts key into trie 
    // If the key is prefix of trie node,  
    // just marks leaf node 
    static void insert(String key)
    {
        TrieNode node = root;

        for (int level = 0; level < key.length(); level++)
        {
            int index = key.charAt(level) - 'a';
            if (node.children[index] == null)
                node.children[index] = new TrieNode();

            node = node.children[index];
        }

        // mark last node as leaf 
        node.isEndOfWord = true;
    }

    // Returns true if key presents in trie, else false 
    static boolean search(String key)
    {
       TrieNode node = root;

        for (int level = 0; level < key.length(); level++)
        {
            int index = key.charAt(level) - 'a';

            if (node.children[index] == null)
                return false;

            node = node.children[index];
        }

        return (node != null && node.isEndOfWord);
    }

    // Driver 
    public static void main(String args[])
    {
        // Input keys (use only 'a' through 'z' and lower case) 
        String keys[] = {"the", "a", "there", "answer", "any",
                "by", "bye", "their"};

        String ke[][] = {{"sha"}, {"as", "fd"}, {"as", "As", "Sa"}};

        System.out.println("keys " + ke[2][2]);

        String output[] = {"Not present in trie", "Present in trie"};


        root = new TrieNode();

        // Construct trie 
        int i;
        for (i = 0; i < keys.length ; i++)
            insert(keys[i]);

        // Search for different keys 
        if(search("the"))
            System.out.println("the --- " + output[1]);
        else System.out.println("the --- " + output[0]);

        if(search("these"))
            System.out.println("these --- " + output[1]);
        else System.out.println("these --- " + output[0]);

        if(search("their"))
            System.out.println("their --- " + output[1]);
        else System.out.println("their --- " + output[0]);

        if(search("thaw"))
            System.out.println("thaw --- " + output[1]);
        else System.out.println("thaw --- " + output[0]);

        if(search("a"))
            System.out.println("thaw --- " + output[1]);
        else System.out.println("thaw --- " + output[0]);

    }
}