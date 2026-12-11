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

    public String serialize(TreeNode root) {

        StringBuilder sb = new StringBuilder();
        dfs(root, sb);
        return sb.toString();
 
    }

    private void dfs(TreeNode node, StringBuilder sb) {

        if (node == null) {
            sb.append("#").append(",");
            return;
        }

        sb.append(node.val).append(",");

        dfs(node.left, sb);
        dfs(node.right, sb);

    }

    private int index;

    public TreeNode deserialize(String data) {

        index =0;

        String[] arr = data.split(",");
        return build(arr);

    }

    private TreeNode build(String[] value) {

        String val = value[index++];

        if (val.equals("#")) return null;

        TreeNode node = new TreeNode(Integer.parseInt(val));

        node.left = build(value);
        node.right = build(value);

        return node;

    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));