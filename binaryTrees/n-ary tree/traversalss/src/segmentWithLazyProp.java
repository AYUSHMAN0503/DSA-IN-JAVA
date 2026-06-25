class segmentWithLazyProp {

    int n;
    long[] tree;
    long[] lazy;

    segmentWithLazyProp(long[] arr) {
        n = arr.length;
        tree = new long[4 * n];
        lazy = new long[4 * n];
        build(0, 0, n - 1, arr);
    }

    // build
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

    // push lazy value down
    void push(int idx, int l, int r) {
        if (lazy[idx] != 0) {
            tree[idx] += (r - l + 1) * lazy[idx];
            if (l != r) {
                lazy[2 * idx + 1] += lazy[idx];
                lazy[2 * idx + 2] += lazy[idx];
            }
            lazy[idx] = 0;
        }
    }

    // range update: add val to [ql, qr]
    void rangeUpdate(int idx, int l, int r, int ql, int qr, long val) {
        push(idx, l, r);

        if (r < ql || l > qr) return;

        if (ql <= l && r <= qr) {
            lazy[idx] += val;
            push(idx, l, r);
            return;
        }

        int mid = (l + r) / 2;
        rangeUpdate(2 * idx + 1, l, mid, ql, qr, val);
        rangeUpdate(2 * idx + 2, mid + 1, r, ql, qr, val);
        tree[idx] = tree[2 * idx + 1] + tree[2 * idx + 2];
    }

    // range query: sum of [ql, qr]
    long rangeQuery(int idx, int l, int r, int ql, int qr) {
        push(idx, l, r);

        if (r < ql || l > qr) return 0;
        if (ql <= l && r <= qr) return tree[idx];

        int mid = (l + r) / 2;
        return rangeQuery(2 * idx + 1, l, mid, ql, qr)
                + rangeQuery(2 * idx + 2, mid + 1, r, ql, qr);
    }

    // ---------- PUBLIC WRAPPERS ----------

    void rangeUpdate(int l, int r, long val) {
        rangeUpdate(0, 0, n - 1, l, r, val);
    }

    long rangeQuery(int l, int r) {
        return rangeQuery(0, 0, n - 1, l, r);
    }

    void pointUpdate(int pos, long val) {
        rangeUpdate(pos, pos, val);
    }
}
