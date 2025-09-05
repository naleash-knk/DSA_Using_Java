package DynamicProgramming.Huffman;

import java.util.*;

public class HuffmanCode {

    static class Node {
        char ch;
        int freq;
        Node left, right;

        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }

        Node(int freq, Node left, Node right) {
            this.freq = freq;
            this.left = left;
            this.right = right;
        }
    }

    static class HuffmanComparater implements Comparator<Node> {
        public int compare(Node node1, Node node2) {
            return Integer.compare(node1.freq, node2.freq);
        }
    }

    public static void generateCodes(Node root, String code, Map<Character,String> huffmanCode) {
        if (root == null) return;
        if (root.left == null && root.right == null) huffmanCode.put(root.ch, code);
        generateCodes(root.left, code + "0", huffmanCode);
        generateCodes(root.right, code + "1", huffmanCode);
    }

    public static Node buildHuffmanTree(String text) {
        Map<Character,Integer> freqMap = new HashMap<>();
        for (char ch : text.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch,0) + 1);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(new HuffmanComparater());
        for (Map.Entry<Character,Integer> entry : freqMap.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();
            pq.add(new Node(left.freq + right.freq, left, right));
        }

        return pq.poll();
    }

    public static String encode(String text, Map<Character,String> huffmanCode) {
        StringBuilder encodedText = new StringBuilder();
        for (char ch : text.toCharArray()) {
            encodedText.append(huffmanCode.get(ch));
        }
        return encodedText.toString();
    }

    public static String decode(String encodedText, Node root) {
        StringBuilder decodedText = new StringBuilder();
        Node current = root;
        for (int i = 0; i < encodedText.length(); i++) {
            current = (encodedText.charAt(i) == '0') ? current.left : current.right;
            if (current.left == null && current.right == null) {
                decodedText.append(current.ch);
                current = root;
            }
        }
        return decodedText.toString();
    }

    public static void main(String[] args) {
        String name = "Naleaswara Kumaran K";
        Node root = buildHuffmanTree(name);
        Map<Character,String> huffmanCode = new HashMap<>();
        generateCodes(root, "", huffmanCode);
        System.out.println("Huffman Codes: " + huffmanCode);
        String encodedText = encode(name, huffmanCode);
        System.out.println("Encoded Text: " + encodedText);
        String decodedText = decode(encodedText, root);
        System.out.println("Decoded Text: " + decodedText);
    }
}
