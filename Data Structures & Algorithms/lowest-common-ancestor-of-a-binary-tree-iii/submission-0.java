/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node parent;
};
*/

class Solution {
    public Node lowestCommonAncestor(Node p, Node q) {
        Set <Node> set = new HashSet<>();
        while(p!=null){
            set.add(p); //this will add the node itself
            p=p.parent; // this will take us to the parent of the node . ie for 2 its parent is 3 therefore now p contains 3
        }

        //< 2 , 3,5 >

        while(q!=null){
            if(set.contains(q)){
                return q;
            }

            q=q.parent;
        }

        return null;
    }
}