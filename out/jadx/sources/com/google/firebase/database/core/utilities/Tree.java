package com.google.firebase.database.core.utilities;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class Tree<T> {

    /* JADX INFO: renamed from: a */
    private ChildKey f90652a;

    /* JADX INFO: renamed from: b */
    private Tree f90653b;

    /* JADX INFO: renamed from: c */
    private TreeNode f90654c;

    /* JADX INFO: loaded from: classes4.dex */
    public interface TreeFilter<T> {
        /* JADX INFO: renamed from: a */
        boolean mo84265a(Tree tree);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface TreeVisitor<T> {
        /* JADX INFO: renamed from: a */
        void mo84263a(Tree tree);
    }

    public Tree() {
        this(null, null, new TreeNode());
    }

    public Tree(ChildKey childKey, Tree tree, TreeNode treeNode) {
        this.f90652a = childKey;
        this.f90653b = tree;
        this.f90654c = treeNode;
    }

    /* JADX INFO: renamed from: m */
    private void m84567m(ChildKey childKey, Tree tree) {
        boolean zM84577i = tree.m84577i();
        boolean zContainsKey = this.f90654c.f90658a.containsKey(childKey);
        if (zM84577i && zContainsKey) {
            this.f90654c.f90658a.remove(childKey);
            m84568n();
        } else {
            if (zM84577i || zContainsKey) {
                return;
            }
            this.f90654c.f90658a.put(childKey, tree.f90654c);
            m84568n();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m84568n() {
        Tree tree = this.f90653b;
        if (tree != null) {
            tree.m84567m(this.f90652a, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84569a(TreeFilter treeFilter) {
        return m84570b(treeFilter, false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m84570b(TreeFilter treeFilter, boolean z2) {
        for (Tree tree = z2 ? this : this.f90653b; tree != null; tree = tree.f90653b) {
            if (treeFilter.mo84265a(tree)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m84571c(TreeVisitor treeVisitor) {
        for (Object obj : this.f90654c.f90658a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            treeVisitor.mo84263a(new Tree((ChildKey) entry.getKey(), this, (TreeNode) entry.getValue()));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m84572d(TreeVisitor treeVisitor) {
        m84573e(treeVisitor, false, false);
    }

    /* JADX INFO: renamed from: e */
    public void m84573e(final TreeVisitor treeVisitor, boolean z2, final boolean z3) {
        if (z2 && !z3) {
            treeVisitor.mo84263a(this);
        }
        m84571c(new TreeVisitor<T>() { // from class: com.google.firebase.database.core.utilities.Tree.1
            @Override // com.google.firebase.database.core.utilities.Tree.TreeVisitor
            /* JADX INFO: renamed from: a */
            public void mo84263a(Tree tree) {
                tree.m84573e(treeVisitor, true, z3);
            }
        });
        if (z2 && z3) {
            treeVisitor.mo84263a(this);
        }
    }

    /* JADX INFO: renamed from: f */
    public Path m84574f() {
        if (this.f90653b == null) {
            return this.f90652a != null ? new Path(this.f90652a) : Path.m84184m();
        }
        Utilities.m84587f(this.f90652a != null);
        return this.f90653b.m84574f().m84188h(this.f90652a);
    }

    /* JADX INFO: renamed from: g */
    public Object m84575g() {
        return this.f90654c.f90659b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m84576h() {
        return !this.f90654c.f90658a.isEmpty();
    }

    /* JADX INFO: renamed from: i */
    public boolean m84577i() {
        TreeNode treeNode = this.f90654c;
        return treeNode.f90659b == null && treeNode.f90658a.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public void m84578j(Object obj) {
        this.f90654c.f90659b = obj;
        m84568n();
    }

    /* JADX INFO: renamed from: k */
    public Tree m84579k(Path path) {
        ChildKey childKeyM84192n = path.m84192n();
        Tree<T> tree = this;
        while (childKeyM84192n != null) {
            Tree<T> tree2 = new Tree<>(childKeyM84192n, tree, tree.f90654c.f90658a.containsKey(childKeyM84192n) ? (TreeNode) tree.f90654c.f90658a.get(childKeyM84192n) : new TreeNode());
            path = path.m84194u();
            childKeyM84192n = path.m84192n();
            tree = tree2;
        }
        return tree;
    }

    /* JADX INFO: renamed from: l */
    String m84580l(String str) {
        ChildKey childKey = this.f90652a;
        String strM84779b = childKey == null ? "<anon>" : childKey.m84779b();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(strM84779b);
        sb.append("\n");
        sb.append(this.f90654c.m84581a(str + "\t"));
        return sb.toString();
    }

    public String toString() {
        return m84580l("");
    }
}
