package skillforge.dsa;

import skillforge.model.Learner;

public class LearnerBST {

    private static class Node {
        Learner learner;
        Node left, right;
        Node(Learner l) { this.learner = l; }
    }

    private Node root;
    private int size;

    public void insert(Learner learner) {
        root = insertRec(root, learner);
    }

    private Node insertRec(Node node, Learner learner) {
        if (node == null) { size++; return new Node(learner); }
        int cmp = learner.getLearnerId().compareTo(node.learner.getLearnerId());
        if (cmp < 0) node.left = insertRec(node.left, learner);
        else if (cmp > 0) node.right = insertRec(node.right, learner);
        else node.learner = learner;
        return node;
    }

    public Learner search(String learnerId) {
        Node n = searchRec(root, learnerId);
        return n == null ? null : n.learner;
    }

    private Node searchRec(Node node, String id) {
        if (node == null) return null;
        int cmp = id.compareTo(node.learner.getLearnerId());
        if (cmp == 0) return node;
        return cmp < 0 ? searchRec(node.left, id) : searchRec(node.right, id);
    }

    public boolean delete(String learnerId) {
        int before = size;
        root = deleteRec(root, learnerId);
        return size < before;
    }

    private Node deleteRec(Node node, String id) {
        if (node == null) return null;
        int cmp = id.compareTo(node.learner.getLearnerId());
        if (cmp < 0) node.left = deleteRec(node.left, id);
        else if (cmp > 0) node.right = deleteRec(node.right, id);
        else {
            size--;
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node min = findMin(node.right);
            node.learner = min.learner;
            node.right = deleteRec(node.right, min.learner.getLearnerId());
            size++;
        }
        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    public void displaySortedById() {
        if (root == null) { System.out.println("  No learners found."); return; }
        inOrder(root);
    }

    private void inOrder(Node node) {
        if (node == null) return;
        inOrder(node.left);
        System.out.println("  " + node.learner);
        inOrder(node.right);
    }

    public Learner[] getAllLearners() {
        Learner[] arr = new Learner[size];
        int[] idx = {0};
        collect(root, arr, idx);
        return arr;
    }

    private void collect(Node node, Learner[] arr, int[] idx) {
        if (node == null) return;
        collect(node.left, arr, idx);
        arr[idx[0]++] = node.learner;
        collect(node.right, arr, idx);
    }

    public static Learner[] sortByScore(Learner[] arr) {
        mergeSort(arr, 0, arr.length - 1);
        return arr;
    }

    private static void mergeSort(Learner[] arr, int l, int r) {
        if (l >= r) return;
        int mid = (l + r) / 2;
        mergeSort(arr, l, mid);
        mergeSort(arr, mid + 1, r);
        merge(arr, l, mid, r);
    }

    private static void merge(Learner[] arr, int l, int mid, int r) {
        Learner[] L = new Learner[mid - l + 1];
        Learner[] R = new Learner[r - mid];
        System.arraycopy(arr, l, L, 0, L.length);
        System.arraycopy(arr, mid + 1, R, 0, R.length);
        int i = 0, j = 0, k = l;
        while (i < L.length && j < R.length)
            arr[k++] = L[i].getSkillScore() >= R[j].getSkillScore() ? L[i++] : R[j++];
        while (i < L.length) arr[k++] = L[i++];
        while (j < R.length) arr[k++] = R[j++];
    }

    public int getSize() { return size; }
}
