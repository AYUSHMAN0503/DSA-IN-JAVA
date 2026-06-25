class SegmentTree {

    int n;
    long[] tree;

    SegmentTree(long[] arr) {
        this.n = arr.length;
        tree = new long[4 * n];
        build(0, 0, n - 1, arr);
    }

    // build segment tree
    void build(int idx, int l, int r, long[] arr) {
        if (l == r) {
            tree[idx] = arr[l];
            return;
        }
        int mid = (l + r) / 2;
        build(2 * idx + 1, l, mid, arr);
        build(2 * idx + 2, mid + 1, r, arr);
        tree[idx] = tree[2 * idx + 1] + tree[2 * idx + 2];
    }

    // range sum query [ql, qr]
    long query(int idx, int l, int r, int ql, int qr) {
        if (r < ql || l > qr) return 0;            // no overlap
        if (ql <= l && r <= qr) return tree[idx]; // full overlap

        int mid = (l + r) / 2;
        return query(2 * idx + 1, l, mid, ql, qr)
                + query(2 * idx + 2, mid + 1, r, ql, qr);
    }

    // wrapper
    long rangeQuery(int l, int r) {
        return query(0, 0, n - 1, l, r);
    }
}
