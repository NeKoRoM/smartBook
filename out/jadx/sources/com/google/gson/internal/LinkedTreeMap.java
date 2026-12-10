package com.google.gson.internal;

import com.json.C14170v8;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: k */
    private static final Comparator f92733k = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedTreeMap.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* JADX INFO: renamed from: b */
    private final Comparator f92734b;

    /* JADX INFO: renamed from: c */
    private final boolean f92735c;

    /* JADX INFO: renamed from: d */
    Node f92736d;

    /* JADX INFO: renamed from: f */
    int f92737f;

    /* JADX INFO: renamed from: g */
    int f92738g;

    /* JADX INFO: renamed from: h */
    final Node f92739h;

    /* JADX INFO: renamed from: i */
    private EntrySet f92740i;

    /* JADX INFO: renamed from: j */
    private KeySet f92741j;

    /* JADX INFO: loaded from: classes12.dex */
    class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.m87206c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new LinkedTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedTreeMap.EntrySet.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry next() {
                    return m87212a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Node nodeM87206c;
            if (!(obj instanceof Map.Entry) || (nodeM87206c = LinkedTreeMap.this.m87206c((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.m87208g(nodeM87206c, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.f92737f;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    final class KeySet extends AbstractSet<K> {
        KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new LinkedTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.google.gson.internal.LinkedTreeMap.KeySet.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public Object next() {
                    return m87212a().f92755h;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.m87209i(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.f92737f;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private abstract class LinkedTreeMapIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        Node f92746b;

        /* JADX INFO: renamed from: c */
        Node f92747c = null;

        /* JADX INFO: renamed from: d */
        int f92748d;

        LinkedTreeMapIterator() {
            this.f92746b = LinkedTreeMap.this.f92739h.f92753f;
            this.f92748d = LinkedTreeMap.this.f92738g;
        }

        /* JADX INFO: renamed from: a */
        final Node m87212a() {
            Node node = this.f92746b;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (node == linkedTreeMap.f92739h) {
                throw new NoSuchElementException();
            }
            if (linkedTreeMap.f92738g != this.f92748d) {
                throw new ConcurrentModificationException();
            }
            this.f92746b = node.f92753f;
            this.f92747c = node;
            return node;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f92746b != LinkedTreeMap.this.f92739h;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node node = this.f92747c;
            if (node == null) {
                throw new IllegalStateException();
            }
            LinkedTreeMap.this.m87208g(node, true);
            this.f92747c = null;
            this.f92748d = LinkedTreeMap.this.f92738g;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class Node<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: b */
        Node f92750b;

        /* JADX INFO: renamed from: c */
        Node f92751c;

        /* JADX INFO: renamed from: d */
        Node f92752d;

        /* JADX INFO: renamed from: f */
        Node f92753f;

        /* JADX INFO: renamed from: g */
        Node f92754g;

        /* JADX INFO: renamed from: h */
        final Object f92755h;

        /* JADX INFO: renamed from: i */
        final boolean f92756i;

        /* JADX INFO: renamed from: j */
        Object f92757j;

        /* JADX INFO: renamed from: k */
        int f92758k;

        Node(boolean z2) {
            this.f92755h = null;
            this.f92756i = z2;
            this.f92754g = this;
            this.f92753f = this;
        }

        Node(boolean z2, Node node, Object obj, Node node2, Node node3) {
            this.f92750b = node;
            this.f92755h = obj;
            this.f92756i = z2;
            this.f92758k = 1;
            this.f92753f = node2;
            this.f92754g = node3;
            node3.f92753f = this;
            node2.f92754g = this;
        }

        /* JADX INFO: renamed from: a */
        public Node m87213a() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.f92751c; node2 != null; node2 = node2.f92751c) {
                node = node2;
            }
            return node;
        }

        /* JADX INFO: renamed from: b */
        public Node m87214b() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.f92752d; node2 != null; node2 = node2.f92752d) {
                node = node2;
            }
            return node;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f92755h;
            if (obj2 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!obj2.equals(entry.getKey())) {
                return false;
            }
            Object obj3 = this.f92757j;
            if (obj3 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!obj3.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f92755h;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f92757j;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f92755h;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f92757j;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f92756i) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f92757j;
            this.f92757j = obj;
            return obj2;
        }

        public String toString() {
            return this.f92755h + C14170v8.i.f104242b + this.f92757j;
        }
    }

    public LinkedTreeMap() {
        this(f92733k, true);
    }

    public LinkedTreeMap(Comparator comparator, boolean z2) {
        this.f92737f = 0;
        this.f92738g = 0;
        this.f92734b = comparator == null ? f92733k : comparator;
        this.f92735c = z2;
        this.f92739h = new Node(z2);
    }

    public LinkedTreeMap(boolean z2) {
        this(f92733k, z2);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m87200a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: f */
    private void m87201f(Node node, boolean z2) {
        while (node != null) {
            Node node2 = node.f92751c;
            Node node3 = node.f92752d;
            int i3 = node2 != null ? node2.f92758k : 0;
            int i4 = node3 != null ? node3.f92758k : 0;
            int i5 = i3 - i4;
            if (i5 == -2) {
                Node node4 = node3.f92751c;
                Node node5 = node3.f92752d;
                int i6 = (node4 != null ? node4.f92758k : 0) - (node5 != null ? node5.f92758k : 0);
                if (i6 == -1 || (i6 == 0 && !z2)) {
                    m87203k(node);
                } else {
                    m87204m(node3);
                    m87203k(node);
                }
                if (z2) {
                    return;
                }
            } else if (i5 == 2) {
                Node node6 = node2.f92751c;
                Node node7 = node2.f92752d;
                int i7 = (node6 != null ? node6.f92758k : 0) - (node7 != null ? node7.f92758k : 0);
                if (i7 == 1 || (i7 == 0 && !z2)) {
                    m87204m(node);
                } else {
                    m87203k(node2);
                    m87204m(node);
                }
                if (z2) {
                    return;
                }
            } else if (i5 == 0) {
                node.f92758k = i3 + 1;
                if (z2) {
                    return;
                }
            } else {
                node.f92758k = Math.max(i3, i4) + 1;
                if (!z2) {
                    return;
                }
            }
            node = node.f92750b;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m87202j(Node node, Node node2) {
        Node node3 = node.f92750b;
        node.f92750b = null;
        if (node2 != null) {
            node2.f92750b = node3;
        }
        if (node3 == null) {
            this.f92736d = node2;
        } else if (node3.f92751c == node) {
            node3.f92751c = node2;
        } else {
            node3.f92752d = node2;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m87203k(Node node) {
        Node node2 = node.f92751c;
        Node node3 = node.f92752d;
        Node node4 = node3.f92751c;
        Node node5 = node3.f92752d;
        node.f92752d = node4;
        if (node4 != null) {
            node4.f92750b = node;
        }
        m87202j(node, node3);
        node3.f92751c = node;
        node.f92750b = node3;
        int iMax = Math.max(node2 != null ? node2.f92758k : 0, node4 != null ? node4.f92758k : 0) + 1;
        node.f92758k = iMax;
        node3.f92758k = Math.max(iMax, node5 != null ? node5.f92758k : 0) + 1;
    }

    /* JADX INFO: renamed from: m */
    private void m87204m(Node node) {
        Node node2 = node.f92751c;
        Node node3 = node.f92752d;
        Node node4 = node2.f92751c;
        Node node5 = node2.f92752d;
        node.f92751c = node5;
        if (node5 != null) {
            node5.f92750b = node;
        }
        m87202j(node, node2);
        node2.f92752d = node;
        node.f92750b = node2;
        int iMax = Math.max(node3 != null ? node3.f92758k : 0, node5 != null ? node5.f92758k : 0) + 1;
        node.f92758k = iMax;
        node2.f92758k = Math.max(iMax, node4 != null ? node4.f92758k : 0) + 1;
    }

    /* JADX INFO: renamed from: b */
    Node m87205b(Object obj, boolean z2) {
        int iCompareTo;
        Node node;
        Comparator comparator = this.f92734b;
        Node node2 = this.f92736d;
        if (node2 != null) {
            Comparable comparable = comparator == f92733k ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(node2.f92755h) : comparator.compare(obj, node2.f92755h);
                if (iCompareTo == 0) {
                    return node2;
                }
                Node node3 = iCompareTo < 0 ? node2.f92751c : node2.f92752d;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z2) {
            return null;
        }
        Node node4 = this.f92739h;
        if (node2 != null) {
            node = new Node(this.f92735c, node2, obj, node4, node4.f92754g);
            if (iCompareTo < 0) {
                node2.f92751c = node;
            } else {
                node2.f92752d = node;
            }
            m87201f(node2, true);
        } else {
            if (comparator == f92733k && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            node = new Node(this.f92735c, node2, obj, node4, node4.f92754g);
            this.f92736d = node;
        }
        this.f92737f++;
        this.f92738g++;
        return node;
    }

    /* JADX INFO: renamed from: c */
    Node m87206c(Map.Entry entry) {
        Node nodeM87207d = m87207d(entry.getKey());
        if (nodeM87207d == null || !m87200a(nodeM87207d.f92757j, entry.getValue())) {
            return null;
        }
        return nodeM87207d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f92736d = null;
        this.f92737f = 0;
        this.f92738g++;
        Node node = this.f92739h;
        node.f92754g = node;
        node.f92753f = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m87207d(obj) != null;
    }

    /* JADX INFO: renamed from: d */
    Node m87207d(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return m87205b(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        EntrySet entrySet = this.f92740i;
        if (entrySet != null) {
            return entrySet;
        }
        EntrySet entrySet2 = new EntrySet();
        this.f92740i = entrySet2;
        return entrySet2;
    }

    /* JADX INFO: renamed from: g */
    void m87208g(Node node, boolean z2) {
        int i3;
        if (z2) {
            Node node2 = node.f92754g;
            node2.f92753f = node.f92753f;
            node.f92753f.f92754g = node2;
        }
        Node node3 = node.f92751c;
        Node node4 = node.f92752d;
        Node node5 = node.f92750b;
        int i4 = 0;
        if (node3 == null || node4 == null) {
            if (node3 != null) {
                m87202j(node, node3);
                node.f92751c = null;
            } else if (node4 != null) {
                m87202j(node, node4);
                node.f92752d = null;
            } else {
                m87202j(node, null);
            }
            m87201f(node5, false);
            this.f92737f--;
            this.f92738g++;
            return;
        }
        Node nodeM87214b = node3.f92758k > node4.f92758k ? node3.m87214b() : node4.m87213a();
        m87208g(nodeM87214b, false);
        Node node6 = node.f92751c;
        if (node6 != null) {
            i3 = node6.f92758k;
            nodeM87214b.f92751c = node6;
            node6.f92750b = nodeM87214b;
            node.f92751c = null;
        } else {
            i3 = 0;
        }
        Node node7 = node.f92752d;
        if (node7 != null) {
            i4 = node7.f92758k;
            nodeM87214b.f92752d = node7;
            node7.f92750b = nodeM87214b;
            node.f92752d = null;
        }
        nodeM87214b.f92758k = Math.max(i3, i4) + 1;
        m87202j(node, nodeM87214b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Node nodeM87207d = m87207d(obj);
        if (nodeM87207d != null) {
            return nodeM87207d.f92757j;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    Node m87209i(Object obj) {
        Node nodeM87207d = m87207d(obj);
        if (nodeM87207d != null) {
            m87208g(nodeM87207d, true);
        }
        return nodeM87207d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        KeySet keySet = this.f92741j;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet();
        this.f92741j = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f92735c) {
            throw new NullPointerException("value == null");
        }
        Node nodeM87205b = m87205b(obj, true);
        Object obj3 = nodeM87205b.f92757j;
        nodeM87205b.f92757j = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Node nodeM87209i = m87209i(obj);
        if (nodeM87209i != null) {
            return nodeM87209i.f92757j;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f92737f;
    }
}
