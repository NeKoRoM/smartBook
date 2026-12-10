package org.jsoup.nodes;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Node;

/* JADX INFO: loaded from: classes3.dex */
public class NodeIterator<T extends Node> implements Iterator<T> {

    /* JADX INFO: renamed from: b */
    private Node f186616b;

    /* JADX INFO: renamed from: c */
    private Node f186617c;

    /* JADX INFO: renamed from: d */
    private Node f186618d;

    /* JADX INFO: renamed from: f */
    private Node f186619f;

    /* JADX INFO: renamed from: g */
    private Node f186620g;

    /* JADX INFO: renamed from: h */
    private final Class f186621h;

    public NodeIterator(Node node, Class cls) {
        Validate.m164101i(node);
        Validate.m164101i(cls);
        this.f186621h = cls;
        m164366d(node);
    }

    /* JADX INFO: renamed from: a */
    private Node m164363a() {
        Node nodeMo164256L = this.f186618d;
        do {
            if (nodeMo164256L.mo164282l() > 0) {
                nodeMo164256L = nodeMo164256L.m164354i(0);
            } else if (this.f186616b.equals(nodeMo164256L)) {
                nodeMo164256L = null;
            } else if (nodeMo164256L.m164335B() != null) {
                nodeMo164256L = nodeMo164256L.m164335B();
            } else {
                do {
                    nodeMo164256L = nodeMo164256L.mo164256L();
                    if (nodeMo164256L == null || this.f186616b.equals(nodeMo164256L)) {
                        return null;
                    }
                } while (nodeMo164256L.m164335B() == null);
                nodeMo164256L = nodeMo164256L.m164335B();
            }
            if (nodeMo164256L == null) {
                return null;
            }
        } while (!this.f186621h.isInstance(nodeMo164256L));
        return nodeMo164256L;
    }

    /* JADX INFO: renamed from: b */
    private void m164364b() {
        if (this.f186617c != null) {
            return;
        }
        if (this.f186620g != null && !this.f186618d.m164359w()) {
            this.f186618d = this.f186619f;
        }
        this.f186617c = m164363a();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Node next() {
        m164364b();
        Node node = this.f186617c;
        if (node == null) {
            throw new NoSuchElementException();
        }
        this.f186619f = this.f186618d;
        this.f186618d = node;
        this.f186620g = node.mo164256L();
        this.f186617c = null;
        return node;
    }

    /* JADX INFO: renamed from: d */
    public void m164366d(Node node) {
        if (this.f186621h.isInstance(node)) {
            this.f186617c = node;
        }
        this.f186618d = node;
        this.f186619f = node;
        this.f186616b = node;
        this.f186620g = node.mo164256L();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        m164364b();
        return this.f186617c != null;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f186618d.m164342Q();
    }
}
