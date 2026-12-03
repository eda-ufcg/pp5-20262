public class AssertsFixTree {

    public static void main(String[] args) {
        BST bst = new BST();

        // Caso esquerda-esquerda (LL)
        Node rootLL = new Node(30, false);
        Node childLL = new Node(20, false);
        Node grandLL = new Node(10, false);
        rootLL.left = childLL; childLL.parent = rootLL;
        childLL.left = grandLL; grandLL.parent = childLL;
        bst.fixTree(rootLL);
        verifyFixed(rootLL, childLL, grandLL, 10, 20, 30);

        // Caso direita-direita (RR)
        Node rootRR = new Node(10, false);
        Node childRR = new Node(20, false);
        Node grandRR = new Node(30, false);
        rootRR.right = childRR; childRR.parent = rootRR;
        childRR.right = grandRR; grandRR.parent = childRR;
        bst.fixTree(rootRR);
        verifyFixed(rootRR, childRR, grandRR, 10, 20, 30);

        // Caso esquerda-direita (LR)
        Node rootLR = new Node(30, false);
        Node childLR = new Node(10, false);
        Node grandLR = new Node(20, false);
        rootLR.left = childLR; childLR.parent = rootLR;
        childLR.right = grandLR; grandLR.parent = childLR;
        bst.fixTree(rootLR);
        verifyFixed(rootLR, childLR, grandLR, 10, 20, 30);

        // Caso direita-esquerda (RL)
        Node rootRL = new Node(10, false);
        Node childRL = new Node(30, false);
        Node grandRL = new Node(20, false);
        rootRL.right = childRL; childRL.parent = rootRL;
        childRL.left = grandRL; grandRL.parent = childRL;
        bst.fixTree(rootRL);
        verifyFixed(rootRL, childRL, grandRL, 10, 20, 30);
    }

    /**
     * Confere que, entre os três nós passados, exatamente um deles ficou no
     * topo (sem parent) com o valor do meio, e os outros dois são seus
     * filhos esquerdo (menor valor) e direito (maior valor).
     */
    private static void verifyFixed(Node a, Node b, Node c, int min, int mid, int max) {
        Node topo = top(a, b, c);

        assert topo.value == mid;
        assert topo.parent == null;

        assert topo.left != null && topo.left.value == min;
        assert topo.right != null && topo.right.value == max;

        assert topo.left.parent == topo;
        assert topo.right.parent == topo;

        assert topo.left.left == null && topo.left.right == null;
        assert topo.right.left == null && topo.right.right == null;
    }

    private static Node top(Node a, Node b, Node c) {
        if (a.parent == null) return a;
        if (b.parent == null) return b;
        return c;
    }

}
