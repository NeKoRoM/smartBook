package com.airbnb.lottie.parser.moshi;

import com.json.C14170v8;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: k */
    private static final Comparator f51764k = new Comparator<Comparable>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* JADX INFO: renamed from: b */
    Comparator f51765b;

    /* JADX INFO: renamed from: c */
    Node[] f51766c;

    /* JADX INFO: renamed from: d */
    final Node f51767d;

    /* JADX INFO: renamed from: f */
    int f51768f;

    /* JADX INFO: renamed from: g */
    int f51769g;

    /* JADX INFO: renamed from: h */
    int f51770h;

    /* JADX INFO: renamed from: i */
    private EntrySet f51771i;

    /* JADX INFO: renamed from: j */
    private KeySet f51772j;

    static final class AvlBuilder<K, V> {

        /* JADX INFO: renamed from: a */
        private Node f51773a;

        /* JADX INFO: renamed from: b */
        private int f51774b;

        /* JADX INFO: renamed from: c */
        private int f51775c;

        /* JADX INFO: renamed from: d */
        private int f51776d;

        AvlBuilder() {
        }

        /* JADX INFO: renamed from: a */
        void m44289a(Node node) {
            node.f51788d = null;
            node.f51786b = null;
            node.f51787c = null;
            node.f51794k = 1;
            int i3 = this.f51774b;
            if (i3 > 0) {
                int i4 = this.f51776d;
                if ((i4 & 1) == 0) {
                    this.f51776d = i4 + 1;
                    this.f51774b = i3 - 1;
                    this.f51775c++;
                }
            }
            node.f51786b = this.f51773a;
            this.f51773a = node;
            int i5 = this.f51776d;
            int i6 = i5 + 1;
            this.f51776d = i6;
            int i7 = this.f51774b;
            if (i7 > 0 && (i6 & 1) == 0) {
                this.f51776d = i5 + 2;
                this.f51774b = i7 - 1;
                this.f51775c++;
            }
            int i8 = 4;
            while (true) {
                int i9 = i8 - 1;
                if ((this.f51776d & i9) != i9) {
                    return;
                }
                int i10 = this.f51775c;
                if (i10 == 0) {
                    Node node2 = this.f51773a;
                    Node node3 = node2.f51786b;
                    Node node4 = node3.f51786b;
                    node3.f51786b = node4.f51786b;
                    this.f51773a = node3;
                    node3.f51787c = node4;
                    node3.f51788d = node2;
                    node3.f51794k = node2.f51794k + 1;
                    node4.f51786b = node3;
                    node2.f51786b = node3;
                } else if (i10 == 1) {
                    Node node5 = this.f51773a;
                    Node node6 = node5.f51786b;
                    this.f51773a = node6;
                    node6.f51788d = node5;
                    node6.f51794k = node5.f51794k + 1;
                    node5.f51786b = node6;
                    this.f51775c = 0;
                } else if (i10 == 2) {
                    this.f51775c = 0;
                }
                i8 *= 2;
            }
        }

        /* JADX INFO: renamed from: b */
        void m44290b(int i3) {
            this.f51774b = ((Integer.highestOneBit(i3) * 2) - 1) - i3;
            this.f51776d = 0;
            this.f51775c = 0;
            this.f51773a = null;
        }

        /* JADX INFO: renamed from: c */
        Node m44291c() {
            Node node = this.f51773a;
            if (node.f51786b == null) {
                return node;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class AvlIterator<K, V> {

        /* JADX INFO: renamed from: a */
        private Node f51777a;

        AvlIterator() {
        }

        /* JADX INFO: renamed from: a */
        public Node m44292a() {
            Node node = this.f51777a;
            if (node == null) {
                return null;
            }
            Node node2 = node.f51786b;
            node.f51786b = null;
            Node node3 = node.f51788d;
            while (true) {
                Node node4 = node2;
                node2 = node3;
                if (node2 == null) {
                    this.f51777a = node4;
                    return node;
                }
                node2.f51786b = node4;
                node3 = node2.f51787c;
            }
        }

        /* JADX INFO: renamed from: b */
        void m44293b(Node node) {
            Node node2 = null;
            while (node != null) {
                node.f51786b = node2;
                node2 = node;
                node = node.f51787c;
            }
            this.f51777a = node2;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.m44284f((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.EntrySet.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry next() {
                    return m44295a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Node nodeM44284f;
            if (!(obj instanceof Map.Entry) || (nodeM44284f = LinkedHashTreeMap.this.m44284f((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.m44286j(nodeM44284f, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.f51768f;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    final class KeySet extends AbstractSet<K> {
        KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.KeySet.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public Object next() {
                    return m44295a().f51791h;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.m44287k(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.f51768f;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    abstract class LinkedTreeMapIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        Node f51782b;

        /* JADX INFO: renamed from: c */
        Node f51783c = null;

        /* JADX INFO: renamed from: d */
        int f51784d;

        LinkedTreeMapIterator() {
            this.f51782b = LinkedHashTreeMap.this.f51767d.f51789f;
            this.f51784d = LinkedHashTreeMap.this.f51769g;
        }

        /* JADX INFO: renamed from: a */
        final Node m44295a() {
            Node node = this.f51782b;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (node == linkedHashTreeMap.f51767d) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.f51769g != this.f51784d) {
                throw new ConcurrentModificationException();
            }
            this.f51782b = node.f51789f;
            this.f51783c = node;
            return node;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f51782b != LinkedHashTreeMap.this.f51767d;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node node = this.f51783c;
            if (node == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.m44286j(node, true);
            this.f51783c = null;
            this.f51784d = LinkedHashTreeMap.this.f51769g;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class Node<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: b */
        Node f51786b;

        /* JADX INFO: renamed from: c */
        Node f51787c;

        /* JADX INFO: renamed from: d */
        Node f51788d;

        /* JADX INFO: renamed from: f */
        Node f51789f;

        /* JADX INFO: renamed from: g */
        Node f51790g;

        /* JADX INFO: renamed from: h */
        final Object f51791h;

        /* JADX INFO: renamed from: i */
        final int f51792i;

        /* JADX INFO: renamed from: j */
        Object f51793j;

        /* JADX INFO: renamed from: k */
        int f51794k = 1;

        Node(Node node, Object obj, int i3, Node node2, Node node3) {
            this.f51786b = node;
            this.f51791h = obj;
            this.f51792i = i3;
            this.f51789f = node2;
            this.f51790g = node3;
            node3.f51789f = this;
            node2.f51790g = this;
        }

        /* JADX INFO: renamed from: a */
        public Node m44296a() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.f51787c; node2 != null; node2 = node2.f51787c) {
                node = node2;
            }
            return node;
        }

        /* JADX INFO: renamed from: b */
        public Node m44297b() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.f51788d; node2 != null; node2 = node2.f51788d) {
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
            Object obj2 = this.f51791h;
            if (obj2 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!obj2.equals(entry.getKey())) {
                return false;
            }
            Object obj3 = this.f51793j;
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
            return this.f51791h;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f51793j;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f51791h;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f51793j;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f51793j;
            this.f51793j = obj;
            return obj2;
        }

        public String toString() {
            return this.f51791h + C14170v8.i.f104242b + this.f51793j;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44275a() {
        Node[] nodeArrM44276b = m44276b(this.f51766c);
        this.f51766c = nodeArrM44276b;
        this.f51770h = (nodeArrM44276b.length / 2) + (nodeArrM44276b.length / 4);
    }

    /* JADX INFO: renamed from: b */
    static Node[] m44276b(Node[] nodeArr) {
        int length = nodeArr.length;
        Node[] nodeArr2 = new Node[length * 2];
        AvlIterator avlIterator = new AvlIterator();
        AvlBuilder avlBuilder = new AvlBuilder();
        AvlBuilder avlBuilder2 = new AvlBuilder();
        for (int i3 = 0; i3 < length; i3++) {
            Node node = nodeArr[i3];
            if (node != null) {
                avlIterator.m44293b(node);
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    Node nodeM44292a = avlIterator.m44292a();
                    if (nodeM44292a == null) {
                        break;
                    }
                    if ((nodeM44292a.f51792i & length) == 0) {
                        i4++;
                    } else {
                        i5++;
                    }
                }
                avlBuilder.m44290b(i4);
                avlBuilder2.m44290b(i5);
                avlIterator.m44293b(node);
                while (true) {
                    Node nodeM44292a2 = avlIterator.m44292a();
                    if (nodeM44292a2 == null) {
                        break;
                    }
                    if ((nodeM44292a2.f51792i & length) == 0) {
                        avlBuilder.m44289a(nodeM44292a2);
                    } else {
                        avlBuilder2.m44289a(nodeM44292a2);
                    }
                }
                nodeArr2[i3] = i4 > 0 ? avlBuilder.m44291c() : null;
                nodeArr2[i3 + length] = i5 > 0 ? avlBuilder2.m44291c() : null;
            }
        }
        return nodeArr2;
    }

    /* JADX INFO: renamed from: c */
    private boolean m44277c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: i */
    private void m44278i(Node node, boolean z2) {
        while (node != null) {
            Node node2 = node.f51787c;
            Node node3 = node.f51788d;
            int i3 = node2 != null ? node2.f51794k : 0;
            int i4 = node3 != null ? node3.f51794k : 0;
            int i5 = i3 - i4;
            if (i5 == -2) {
                Node node4 = node3.f51787c;
                Node node5 = node3.f51788d;
                int i6 = (node4 != null ? node4.f51794k : 0) - (node5 != null ? node5.f51794k : 0);
                if (i6 == -1 || (i6 == 0 && !z2)) {
                    m44280o(node);
                } else {
                    m44281p(node3);
                    m44280o(node);
                }
                if (z2) {
                    return;
                }
            } else if (i5 == 2) {
                Node node6 = node2.f51787c;
                Node node7 = node2.f51788d;
                int i7 = (node6 != null ? node6.f51794k : 0) - (node7 != null ? node7.f51794k : 0);
                if (i7 == 1 || (i7 == 0 && !z2)) {
                    m44281p(node);
                } else {
                    m44280o(node2);
                    m44281p(node);
                }
                if (z2) {
                    return;
                }
            } else if (i5 == 0) {
                node.f51794k = i3 + 1;
                if (z2) {
                    return;
                }
            } else {
                node.f51794k = Math.max(i3, i4) + 1;
                if (!z2) {
                    return;
                }
            }
            node = node.f51786b;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m44279m(Node node, Node node2) {
        Node node3 = node.f51786b;
        node.f51786b = null;
        if (node2 != null) {
            node2.f51786b = node3;
        }
        if (node3 == null) {
            int i3 = node.f51792i;
            Node[] nodeArr = this.f51766c;
            nodeArr[i3 & (nodeArr.length - 1)] = node2;
        } else if (node3.f51787c == node) {
            node3.f51787c = node2;
        } else {
            node3.f51788d = node2;
        }
    }

    /* JADX INFO: renamed from: o */
    private void m44280o(Node node) {
        Node node2 = node.f51787c;
        Node node3 = node.f51788d;
        Node node4 = node3.f51787c;
        Node node5 = node3.f51788d;
        node.f51788d = node4;
        if (node4 != null) {
            node4.f51786b = node;
        }
        m44279m(node, node3);
        node3.f51787c = node;
        node.f51786b = node3;
        int iMax = Math.max(node2 != null ? node2.f51794k : 0, node4 != null ? node4.f51794k : 0) + 1;
        node.f51794k = iMax;
        node3.f51794k = Math.max(iMax, node5 != null ? node5.f51794k : 0) + 1;
    }

    /* JADX INFO: renamed from: p */
    private void m44281p(Node node) {
        Node node2 = node.f51787c;
        Node node3 = node.f51788d;
        Node node4 = node2.f51787c;
        Node node5 = node2.f51788d;
        node.f51787c = node5;
        if (node5 != null) {
            node5.f51786b = node;
        }
        m44279m(node, node2);
        node2.f51788d = node;
        node.f51786b = node2;
        int iMax = Math.max(node3 != null ? node3.f51794k : 0, node5 != null ? node5.f51794k : 0) + 1;
        node.f51794k = iMax;
        node2.f51794k = Math.max(iMax, node4 != null ? node4.f51794k : 0) + 1;
    }

    /* JADX INFO: renamed from: q */
    private static int m44282q(int i3) {
        int i4 = i3 ^ ((i3 >>> 20) ^ (i3 >>> 12));
        return (i4 >>> 4) ^ ((i4 >>> 7) ^ i4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f51766c, (Object) null);
        this.f51768f = 0;
        this.f51769g++;
        Node node = this.f51767d;
        Node node2 = node.f51789f;
        while (node2 != node) {
            Node node3 = node2.f51789f;
            node2.f51790g = null;
            node2.f51789f = null;
            node2 = node3;
        }
        node.f51790g = node;
        node.f51789f = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m44285g(obj) != null;
    }

    /* JADX INFO: renamed from: d */
    Node m44283d(Object obj, boolean z2) {
        Node node;
        int i3;
        Node node2;
        Comparator comparator = this.f51765b;
        Node[] nodeArr = this.f51766c;
        int iM44282q = m44282q(obj.hashCode());
        int length = (nodeArr.length - 1) & iM44282q;
        Node node3 = nodeArr[length];
        if (node3 != null) {
            Comparable comparable = comparator == f51764k ? (Comparable) obj : null;
            while (true) {
                int iCompareTo = comparable != null ? comparable.compareTo(node3.f51791h) : comparator.compare(obj, node3.f51791h);
                if (iCompareTo == 0) {
                    return node3;
                }
                Node node4 = iCompareTo < 0 ? node3.f51787c : node3.f51788d;
                if (node4 == null) {
                    node = node3;
                    i3 = iCompareTo;
                    break;
                }
                node3 = node4;
            }
        } else {
            node = node3;
            i3 = 0;
        }
        if (!z2) {
            return null;
        }
        Node node5 = this.f51767d;
        if (node != null) {
            node2 = new Node(node, obj, iM44282q, node5, node5.f51790g);
            if (i3 < 0) {
                node.f51787c = node2;
            } else {
                node.f51788d = node2;
            }
            m44278i(node, true);
        } else {
            if (comparator == f51764k && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            node2 = new Node(node, obj, iM44282q, node5, node5.f51790g);
            nodeArr[length] = node2;
        }
        int i4 = this.f51768f;
        this.f51768f = i4 + 1;
        if (i4 > this.f51770h) {
            m44275a();
        }
        this.f51769g++;
        return node2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        EntrySet entrySet = this.f51771i;
        if (entrySet != null) {
            return entrySet;
        }
        EntrySet entrySet2 = new EntrySet();
        this.f51771i = entrySet2;
        return entrySet2;
    }

    /* JADX INFO: renamed from: f */
    Node m44284f(Map.Entry entry) {
        Node nodeM44285g = m44285g(entry.getKey());
        if (nodeM44285g == null || !m44277c(nodeM44285g.f51793j, entry.getValue())) {
            return null;
        }
        return nodeM44285g;
    }

    /* JADX INFO: renamed from: g */
    Node m44285g(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return m44283d(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Node nodeM44285g = m44285g(obj);
        if (nodeM44285g != null) {
            return nodeM44285g.f51793j;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    void m44286j(Node node, boolean z2) {
        int i3;
        if (z2) {
            Node node2 = node.f51790g;
            node2.f51789f = node.f51789f;
            node.f51789f.f51790g = node2;
            node.f51790g = null;
            node.f51789f = null;
        }
        Node node3 = node.f51787c;
        Node node4 = node.f51788d;
        Node node5 = node.f51786b;
        int i4 = 0;
        if (node3 == null || node4 == null) {
            if (node3 != null) {
                m44279m(node, node3);
                node.f51787c = null;
            } else if (node4 != null) {
                m44279m(node, node4);
                node.f51788d = null;
            } else {
                m44279m(node, null);
            }
            m44278i(node5, false);
            this.f51768f--;
            this.f51769g++;
            return;
        }
        Node nodeM44297b = node3.f51794k > node4.f51794k ? node3.m44297b() : node4.m44296a();
        m44286j(nodeM44297b, false);
        Node node6 = node.f51787c;
        if (node6 != null) {
            i3 = node6.f51794k;
            nodeM44297b.f51787c = node6;
            node6.f51786b = nodeM44297b;
            node.f51787c = null;
        } else {
            i3 = 0;
        }
        Node node7 = node.f51788d;
        if (node7 != null) {
            i4 = node7.f51794k;
            nodeM44297b.f51788d = node7;
            node7.f51786b = nodeM44297b;
            node.f51788d = null;
        }
        nodeM44297b.f51794k = Math.max(i3, i4) + 1;
        m44279m(node, nodeM44297b);
    }

    /* JADX INFO: renamed from: k */
    Node m44287k(Object obj) {
        Node nodeM44285g = m44285g(obj);
        if (nodeM44285g != null) {
            m44286j(nodeM44285g, true);
        }
        return nodeM44285g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        KeySet keySet = this.f51772j;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet();
        this.f51772j = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        Node nodeM44283d = m44283d(obj, true);
        Object obj3 = nodeM44283d.f51793j;
        nodeM44283d.f51793j = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Node nodeM44287k = m44287k(obj);
        if (nodeM44287k != null) {
            return nodeM44287k.f51793j;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f51768f;
    }
}
