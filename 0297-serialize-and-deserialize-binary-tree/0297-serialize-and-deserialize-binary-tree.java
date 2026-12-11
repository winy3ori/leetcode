/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    private int index;

    public String serialize(TreeNode root) {

        StringBuilder sb = new StringBuilder();
        encode(root, sb);
        return sb.toString();
 
    }

    private void encode(TreeNode node, StringBuilder sb) {

        if (node == null) {
            sb.append("#,");
            return;
        }

        sb.append(node.val).append(",");

        encode(node.left, sb);
        encode(node.right, sb);

    }

    public TreeNode deserialize(String data) {

        index = 0;

        String[] arr = data.split(",");
        return decode(arr);

    }

    private TreeNode decode(String[] values) {

        String val = values[index++];

        if (val.equals("#")) return null;

        TreeNode node = new TreeNode(Integer.parseInt(val));

        node.left = decode(values);
        node.right = decode(values);

        return node;

    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));