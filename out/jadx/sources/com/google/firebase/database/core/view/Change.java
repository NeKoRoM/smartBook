package com.google.firebase.database.core.view;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes2.dex */
public class Change {

    /* JADX INFO: renamed from: a */
    private final Event.EventType f90681a;

    /* JADX INFO: renamed from: b */
    private final IndexedNode f90682b;

    /* JADX INFO: renamed from: c */
    private final IndexedNode f90683c;

    /* JADX INFO: renamed from: d */
    private final ChildKey f90684d;

    /* JADX INFO: renamed from: e */
    private final ChildKey f90685e;

    private Change(Event.EventType eventType, IndexedNode indexedNode, ChildKey childKey, ChildKey childKey2, IndexedNode indexedNode2) {
        this.f90681a = eventType;
        this.f90682b = indexedNode;
        this.f90684d = childKey;
        this.f90685e = childKey2;
        this.f90683c = indexedNode2;
    }

    /* JADX INFO: renamed from: b */
    public static Change m84644b(ChildKey childKey, IndexedNode indexedNode) {
        return new Change(Event.EventType.CHILD_ADDED, indexedNode, childKey, null, null);
    }

    /* JADX INFO: renamed from: c */
    public static Change m84645c(ChildKey childKey, Node node) {
        return m84644b(childKey, IndexedNode.m84845d(node));
    }

    /* JADX INFO: renamed from: d */
    public static Change m84646d(ChildKey childKey, IndexedNode indexedNode, IndexedNode indexedNode2) {
        return new Change(Event.EventType.CHILD_CHANGED, indexedNode, childKey, null, indexedNode2);
    }

    /* JADX INFO: renamed from: e */
    public static Change m84647e(ChildKey childKey, Node node, Node node2) {
        return m84646d(childKey, IndexedNode.m84845d(node), IndexedNode.m84845d(node2));
    }

    /* JADX INFO: renamed from: f */
    public static Change m84648f(ChildKey childKey, IndexedNode indexedNode) {
        return new Change(Event.EventType.CHILD_MOVED, indexedNode, childKey, null, null);
    }

    /* JADX INFO: renamed from: g */
    public static Change m84649g(ChildKey childKey, IndexedNode indexedNode) {
        return new Change(Event.EventType.CHILD_REMOVED, indexedNode, childKey, null, null);
    }

    /* JADX INFO: renamed from: h */
    public static Change m84650h(ChildKey childKey, Node node) {
        return m84649g(childKey, IndexedNode.m84845d(node));
    }

    /* JADX INFO: renamed from: n */
    public static Change m84651n(IndexedNode indexedNode) {
        return new Change(Event.EventType.VALUE, indexedNode, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public Change m84652a(ChildKey childKey) {
        return new Change(this.f90681a, this.f90682b, this.f90684d, childKey, this.f90683c);
    }

    /* JADX INFO: renamed from: i */
    public ChildKey m84653i() {
        return this.f90684d;
    }

    /* JADX INFO: renamed from: j */
    public Event.EventType m84654j() {
        return this.f90681a;
    }

    /* JADX INFO: renamed from: k */
    public IndexedNode m84655k() {
        return this.f90682b;
    }

    /* JADX INFO: renamed from: l */
    public IndexedNode m84656l() {
        return this.f90683c;
    }

    /* JADX INFO: renamed from: m */
    public ChildKey m84657m() {
        return this.f90685e;
    }

    public String toString() {
        return "Change: " + this.f90681a + " " + this.f90684d;
    }
}
