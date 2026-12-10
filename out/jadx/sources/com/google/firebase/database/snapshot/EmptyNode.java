package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
public class EmptyNode extends ChildrenNode implements Node {

    /* JADX INFO: renamed from: g */
    private static final EmptyNode f90833g = new EmptyNode();

    private EmptyNode() {
    }

    /* JADX INFO: renamed from: k */
    public static EmptyNode m84834k() {
        return f90833g;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: F0 */
    public boolean mo84786F0() {
        return false;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: J */
    public int mo84787J() {
        return 0;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: K */
    public Node mo84788K() {
        return this;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: M0 */
    public Iterator mo84789M0() {
        return Collections.emptyList().iterator();
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Q */
    public Node mo84790Q(Path path) {
        return this;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: W */
    public Node mo84791W(Path path, Node node) {
        if (path.isEmpty()) {
            return node;
        }
        ChildKey childKeyM84192n = path.m84192n();
        return mo84798j0(childKeyM84192n, mo84793b0(childKeyM84192n).mo84791W(path.m84194u(), node));
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Y */
    public String mo84769Y(Node.HashVersion hashVersion) {
        return "";
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, java.lang.Comparable
    /* JADX INFO: renamed from: b */
    public int compareTo(Node node) {
        return node.isEmpty() ? 0 : -1;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: b0 */
    public Node mo84793b0(ChildKey childKey) {
        return this;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode
    public boolean equals(Object obj) {
        if (obj instanceof EmptyNode) {
            return true;
        }
        if (obj instanceof Node) {
            Node node = (Node) obj;
            if (node.isEmpty() && mo84788K().equals(node.mo84788K())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public String getHash() {
        return "";
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return null;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode
    public int hashCode() {
        return 0;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, java.lang.Iterable
    public Iterator<NamedNode> iterator() {
        return Collections.emptyList().iterator();
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: j0 */
    public Node mo84798j0(ChildKey childKey, Node node) {
        return (node.isEmpty() || childKey.m84783k()) ? this : new ChildrenNode().mo84798j0(childKey, node);
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: k0 */
    public Object mo84799k0(boolean z2) {
        return null;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public EmptyNode mo84768V0(Node node) {
        return this;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: m1 */
    public boolean mo84800m1(ChildKey childKey) {
        return false;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode, com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: s0 */
    public ChildKey mo84801s0(ChildKey childKey) {
        return null;
    }

    @Override // com.google.firebase.database.snapshot.ChildrenNode
    public String toString() {
        return "<Empty Node>";
    }
}
