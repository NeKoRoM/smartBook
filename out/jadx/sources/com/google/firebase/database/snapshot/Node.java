package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public interface Node extends Comparable<Node>, Iterable<NamedNode> {

    /* JADX INFO: renamed from: r8 */
    public static final ChildrenNode f90852r8 = new ChildrenNode() { // from class: com.google.firebase.database.snapshot.Node.1
        @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
        /* JADX INFO: renamed from: K */
        public Node mo84788K() {
            return this;
        }

        @Override // com.google.firebase.database.snapshot.ChildrenNode, java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(Node node) {
            return node == this ? 0 : 1;
        }

        @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
        /* JADX INFO: renamed from: b0 */
        public Node mo84793b0(ChildKey childKey) {
            return childKey.m84783k() ? mo84788K() : EmptyNode.m84834k();
        }

        @Override // com.google.firebase.database.snapshot.ChildrenNode
        public boolean equals(Object obj) {
            return obj == this;
        }

        @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
        public boolean isEmpty() {
            return false;
        }

        @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
        /* JADX INFO: renamed from: m1 */
        public boolean mo84800m1(ChildKey childKey) {
            return false;
        }

        @Override // com.google.firebase.database.snapshot.ChildrenNode
        public String toString() {
            return "<Max Node>";
        }
    };

    /* JADX INFO: loaded from: classes6.dex */
    public enum HashVersion {
        V1,
        V2
    }

    /* JADX INFO: renamed from: F0 */
    boolean mo84786F0();

    /* JADX INFO: renamed from: J */
    int mo84787J();

    /* JADX INFO: renamed from: K */
    Node mo84788K();

    /* JADX INFO: renamed from: M0 */
    Iterator mo84789M0();

    /* JADX INFO: renamed from: Q */
    Node mo84790Q(Path path);

    /* JADX INFO: renamed from: V0 */
    Node mo84768V0(Node node);

    /* JADX INFO: renamed from: W */
    Node mo84791W(Path path, Node node);

    /* JADX INFO: renamed from: Y */
    String mo84769Y(HashVersion hashVersion);

    /* JADX INFO: renamed from: b0 */
    Node mo84793b0(ChildKey childKey);

    String getHash();

    Object getValue();

    boolean isEmpty();

    /* JADX INFO: renamed from: j0 */
    Node mo84798j0(ChildKey childKey, Node node);

    /* JADX INFO: renamed from: k0 */
    Object mo84799k0(boolean z2);

    /* JADX INFO: renamed from: m1 */
    boolean mo84800m1(ChildKey childKey);

    /* JADX INFO: renamed from: s0 */
    ChildKey mo84801s0(ChildKey childKey);
}
