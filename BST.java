import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class BST<K extends Comparable<K>, V> implements Iterable<BST<K, V>.Entry> {
    private Node root;
    private int size;
    
    private class Node {
        private K key;
        private V val;
        private Node left, right;
        
        public Node(K key, V val) {
            this.key = key;
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }
    
    // Entry class for iteration
    public class Entry {
        private K key;
        private V value;
        
        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
        
        public K getKey() {
            return key;
        }
        
        public V getValue() {
            return value;
        }
    }
    
    public BST() {
        root = null;
        size = 0;
    }
    
    // Size method
    public int size() {
        return size;
    }
    
    // Put method (iterative)
    public void put(K key, V val) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        
        if (root == null) {
            root = new Node(key, val);
            size++;
            return;
        }
        
        Node current = root;
        Node parent = null;
        int cmp = 0;
        
        while (current != null) {
            parent = current;
            cmp = key.compareTo(current.key);
            
            if (cmp < 0) {
                current = current.left;
            } else if (cmp > 0) {
                current = current.right;
            } else {
                current.val = val; // Update existing key
                return;
            }
        }
        
        if (cmp < 0) {
            parent.left = new Node(key, val);
        } else {
            parent.right = new Node(key, val);
        }
        size++;
    }
    
    // Get method (iterative)
    public V get(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        
        Node current = root;
        while (current != null) {
            int cmp = key.compareTo(current.key);
            if (cmp < 0) {
                current = current.left;
            } else if (cmp > 0) {
                current = current.right;
            } else {
                return current.val;
            }
        }
        return null;
    }
    
    // Delete method (iterative)
    public void delete(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        
        root = deleteIterative(root, key);
    }
    
    private Node deleteIterative(Node root, K key) {
        Node parent = null;
        Node current = root;
        
        // Find the node to delete
        while (current != null && !key.equals(current.key)) {
            parent = current;
            int cmp = key.compareTo(current.key);
            if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        
        // Key not found
        if (current == null) {
            return root;
        }
        
        // Case 1: Node with only one child or no child
        if (current.left == null || current.right == null) {
            Node newChild = (current.left != null) ? current.left : current.right;
            
            if (parent == null) {
                size--;
                return newChild;
            }
            
            if (parent.left == current) {
                parent.left = newChild;
            } else {
                parent.right = newChild;
            }
        } else {
            // Case 2: Node with two children
            Node successorParent = current;
            Node successor = current.right;
            
            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }
            
            current.key = successor.key;
            current.val = successor.val;
            
            if (successorParent == current) {
                successorParent.right = successor.right;
            } else {
                successorParent.left = successor.right;
            }
        }
        
        size--;
        return root;
    }
    
    // Iterator method for in-order traversal
    @Override
    public Iterator<Entry> iterator() {
        return new BSTIterator();
    }
    
    private class BSTIterator implements Iterator<Entry> {
        private Stack<Node> stack;
        
        public BSTIterator() {
            stack = new Stack<>();
            pushLeftBranch(root);
        }
        
        private void pushLeftBranch(Node node) {
            Node current = node;
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
        }
        
        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }
        
        @Override
        public Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            
            Node node = stack.pop();
            pushLeftBranch(node.right);
            
            return new Entry(node.key, node.val);
        }
    }
}