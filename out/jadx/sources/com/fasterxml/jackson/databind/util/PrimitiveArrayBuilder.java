package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: classes14.dex */
public abstract class PrimitiveArrayBuilder<T> {

    /* JADX INFO: renamed from: a */
    protected Object f71561a;

    /* JADX INFO: renamed from: b */
    protected Node f71562b;

    /* JADX INFO: renamed from: c */
    protected Node f71563c;

    /* JADX INFO: renamed from: d */
    protected int f71564d;

    static final class Node<T> {

        /* JADX INFO: renamed from: a */
        final Object f71565a;

        /* JADX INFO: renamed from: b */
        final int f71566b;

        /* JADX INFO: renamed from: c */
        Node f71567c;

        public Node(Object obj, int i3) {
            this.f71565a = obj;
            this.f71566b = i3;
        }

        /* JADX INFO: renamed from: a */
        public int m65621a(Object obj, int i3) {
            System.arraycopy(this.f71565a, 0, obj, i3, this.f71566b);
            return i3 + this.f71566b;
        }

        /* JADX INFO: renamed from: b */
        public Object m65622b() {
            return this.f71565a;
        }

        /* JADX INFO: renamed from: c */
        public void m65623c(Node node) {
            if (this.f71567c != null) {
                throw new IllegalStateException();
            }
            this.f71567c = node;
        }

        /* JADX INFO: renamed from: d */
        public Node m65624d() {
            return this.f71567c;
        }
    }

    protected PrimitiveArrayBuilder() {
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo65469a(int i3);

    /* JADX INFO: renamed from: b */
    protected void m65616b() {
        Node node = this.f71563c;
        if (node != null) {
            this.f71561a = node.m65622b();
        }
        this.f71563c = null;
        this.f71562b = null;
        this.f71564d = 0;
    }

    /* JADX INFO: renamed from: c */
    public final Object m65617c(Object obj, int i3) {
        Node node = new Node(obj, i3);
        if (this.f71562b == null) {
            this.f71563c = node;
            this.f71562b = node;
        } else {
            this.f71563c.m65623c(node);
            this.f71563c = node;
        }
        this.f71564d += i3;
        return mo65469a(i3 < 16384 ? i3 + i3 : i3 + (i3 >> 2));
    }

    /* JADX INFO: renamed from: d */
    public int m65618d() {
        return this.f71564d;
    }

    /* JADX INFO: renamed from: e */
    public Object m65619e(Object obj, int i3) {
        int i4 = this.f71564d + i3;
        Object objMo65469a = mo65469a(i4);
        int iM65621a = 0;
        for (Node nodeM65624d = this.f71562b; nodeM65624d != null; nodeM65624d = nodeM65624d.m65624d()) {
            iM65621a = nodeM65624d.m65621a(objMo65469a, iM65621a);
        }
        System.arraycopy(obj, 0, objMo65469a, iM65621a, i3);
        int i5 = iM65621a + i3;
        if (i5 == i4) {
            return objMo65469a;
        }
        throw new IllegalStateException("Should have gotten " + i4 + " entries, got " + i5);
    }

    /* JADX INFO: renamed from: f */
    public Object m65620f() {
        m65616b();
        Object obj = this.f71561a;
        return obj == null ? mo65469a(12) : obj;
    }
}
