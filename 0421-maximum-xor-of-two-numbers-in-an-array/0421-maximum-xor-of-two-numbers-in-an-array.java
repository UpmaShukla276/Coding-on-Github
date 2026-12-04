class Solution {

    class Node {
        Node[] child = new Node[2];
    }

    Node root = new Node();

    // Insert number into Trie
    public void insert(int num) {

        Node curr = root;

        for (int i = 31; i >= 0; i--) {

            int bit = (num >> i) & 1;

            if (curr.child[bit] == null) {
                curr.child[bit] = new Node();
            }

            curr = curr.child[bit];
        }
    }

    // Find maximum XOR for a number
    public int findMax(int num) {

        Node curr = root;
        int maxXor = 0;

        for (int i = 31; i >= 0; i--) {

            int bit = (num >> i) & 1;

            int opposite = 1 - bit;

            if (curr.child[opposite] != null) {

                maxXor = maxXor | (1 << i);
                curr = curr.child[opposite];

            } else {

                curr = curr.child[bit];
            }
        }

        return maxXor;
    }

    public int findMaximumXOR(int[] nums) {

        int ans = 0;

        for (int num : nums) {
            insert(num);
        }

        for (int num : nums) {
            ans = Math.max(ans, findMax(num));
        }

        return ans;
    }
}