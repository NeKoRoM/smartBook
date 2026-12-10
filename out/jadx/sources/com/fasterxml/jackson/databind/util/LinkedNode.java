package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: classes9.dex */
public final class LinkedNode<T> {

    /* JADX INFO: renamed from: a */
    private final Object f71548a;

    /* JADX INFO: renamed from: b */
    private LinkedNode f71549b;

    public LinkedNode(Object obj, LinkedNode linkedNode) {
        this.f71548a = obj;
        this.f71549b = linkedNode;
    }

    /* JADX INFO: renamed from: a */
    public void m65600a(LinkedNode linkedNode) {
        if (this.f71549b != null) {
            throw new IllegalStateException();
        }
        this.f71549b = linkedNode;
    }

    /* JADX INFO: renamed from: b */
    public LinkedNode m65601b() {
        return this.f71549b;
    }

    /* JADX INFO: renamed from: c */
    public Object m65602c() {
        return this.f71548a;
    }
}
