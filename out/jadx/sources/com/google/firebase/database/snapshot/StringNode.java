package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

/* JADX INFO: loaded from: classes6.dex */
public class StringNode extends LeafNode<StringNode> {

    /* JADX INFO: renamed from: d */
    private final String f90861d;

    /* JADX INFO: renamed from: com.google.firebase.database.snapshot.StringNode$1 */
    static /* synthetic */ class C120381 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90862a;

        static {
            int[] iArr = new int[Node.HashVersion.values().length];
            f90862a = iArr;
            try {
                iArr[Node.HashVersion.V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90862a[Node.HashVersion.V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public StringNode(String str, Node node) {
        super(node);
        this.f90861d = str;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Y */
    public String mo84769Y(Node.HashVersion hashVersion) {
        int i3 = C120381.f90862a[hashVersion.ordinal()];
        if (i3 == 1) {
            return m84859g(hashVersion) + "string:" + this.f90861d;
        }
        if (i3 != 2) {
            throw new IllegalArgumentException("Invalid hash version for string node: " + hashVersion);
        }
        return m84859g(hashVersion) + "string:" + Utilities.m84591j(this.f90861d);
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: e */
    protected LeafNode.LeafType mo84771e() {
        return LeafNode.LeafType.String;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StringNode)) {
            return false;
        }
        StringNode stringNode = (StringNode) obj;
        return this.f90861d.equals(stringNode.f90861d) && this.f90839b.equals(stringNode.f90839b);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return this.f90861d;
    }

    public int hashCode() {
        return this.f90861d.hashCode() + this.f90839b.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int mo84770a(StringNode stringNode) {
        return this.f90861d.compareTo(stringNode.f90861d);
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public StringNode mo84768V0(Node node) {
        return new StringNode(this.f90861d, node);
    }
}
