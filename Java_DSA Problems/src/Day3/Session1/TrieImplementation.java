package Day3.Session1;

class TrieNode{
    TrieNode[] children;
    boolean isEndOfWord;
    
    public TrieNode() {
        children = new TrieNode[26]; 
        isEndOfWord = false;
    }
}
public class TrieImplementation 
{
    private TrieNode root;
    
    public TrieImplementation() 
    {
        root = new TrieNode();
    }
    
    public void insert(String word) 
    {
            TrieNode node=root;
            for(char ch:word.toCharArray())
            {
                int index=ch-'a';
                if(node.children[index]==null)
                {
                    node.children[index]=new TrieNode();
                }
                node=node.children[index];
            }
            node.isEndOfWord=true;
    }
    
    public boolean search(String word) 
    {
        TrieNode node=root;
        for(char ch:word.toCharArray())
        {
            int index=ch-'a';
            if(node.children[index]==null)
            {
                return false;
            }
            node=node.children[index];
        }
        return node.isEndOfWord;
        
    }
    
    public boolean startsWith(String prefix) 
    {
        TrieNode node=root;
        for(char ch:prefix.toCharArray())
        {
            int index=ch-'a';
            if(node.children[index]==null)
            {
                return false;
            }
            node=node.children[index];
        }
        return true;
    }
    public static void main(String[] args) {
        TrieImplementation trie = new TrieImplementation();
        
        /*trie.insert("hello");
        trie.insert("world");
        
        System.out.println(trie.search("hello")); // true
        System.out.println(trie.search("world")); // true
        System.out.println(trie.search("hi"));    // false
        
        System.out.println(trie.startsWith("he")); // true
        System.out.println(trie.startsWith("wo")); // true
        System.out.println(trie.startsWith("hi")); // false*/


        trie.insert("apple");
        trie.insert("app");
        System.out.println(trie.search("apple")); // true
        System.out.println(trie.search("app"));   // true
    }
}
