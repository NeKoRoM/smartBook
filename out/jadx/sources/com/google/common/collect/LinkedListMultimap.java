package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class LinkedListMultimap<K, V> extends AbstractMultimap<K, V> implements ListMultimap<K, V>, Serializable {

    /* JADX INFO: renamed from: g */
    private transient Node f86869g;

    /* JADX INFO: renamed from: h */
    private transient Node f86870h;

    /* JADX INFO: renamed from: i */
    private transient Map f86871i;

    /* JADX INFO: renamed from: j */
    private transient int f86872j;

    /* JADX INFO: renamed from: k */
    private transient int f86873k;

    /* JADX INFO: loaded from: classes7.dex */
    private class DistinctKeyIterator implements Iterator<K> {

        /* JADX INFO: renamed from: b */
        final Set f86880b;

        /* JADX INFO: renamed from: c */
        Node f86881c;

        /* JADX INFO: renamed from: d */
        Node f86882d;

        /* JADX INFO: renamed from: f */
        int f86883f;

        private DistinctKeyIterator() {
            this.f86880b = Sets.m80991i(LinkedListMultimap.this.keySet().size());
            this.f86881c = LinkedListMultimap.this.f86869g;
            this.f86883f = LinkedListMultimap.this.f86873k;
        }

        /* JADX INFO: renamed from: a */
        private void m80497a() {
            if (LinkedListMultimap.this.f86873k != this.f86883f) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m80497a();
            return this.f86881c != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            Node node;
            m80497a();
            Node node2 = this.f86881c;
            if (node2 == null) {
                throw new NoSuchElementException();
            }
            this.f86882d = node2;
            this.f86880b.add(node2.f86888b);
            do {
                node = this.f86881c.f86890d;
                this.f86881c = node;
                if (node == null) {
                    break;
                }
            } while (!this.f86880b.add(node.f86888b));
            return this.f86882d.f86888b;
        }

        @Override // java.util.Iterator
        public void remove() {
            m80497a();
            Preconditions.m79310x(this.f86882d != null, "no calls to next() since the last call to remove()");
            LinkedListMultimap.this.m80481C(this.f86882d.f86888b);
            this.f86882d = null;
            this.f86883f = LinkedListMultimap.this.f86873k;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class KeyList<K, V> {

        /* JADX INFO: renamed from: a */
        Node f86885a;

        /* JADX INFO: renamed from: b */
        Node f86886b;

        /* JADX INFO: renamed from: c */
        int f86887c;

        KeyList(Node node) {
            this.f86885a = node;
            this.f86886b = node;
            node.f86893h = null;
            node.f86892g = null;
            this.f86887c = 1;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class Node<K, V> extends AbstractMapEntry<K, V> {

        /* JADX INFO: renamed from: b */
        final Object f86888b;

        /* JADX INFO: renamed from: c */
        Object f86889c;

        /* JADX INFO: renamed from: d */
        Node f86890d;

        /* JADX INFO: renamed from: f */
        Node f86891f;

        /* JADX INFO: renamed from: g */
        Node f86892g;

        /* JADX INFO: renamed from: h */
        Node f86893h;

        Node(Object obj, Object obj2) {
            this.f86888b = obj;
            this.f86889c = obj2;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.f86888b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            return this.f86889c;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f86889c;
            this.f86889c = obj;
            return obj2;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class NodeIterator implements ListIterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        int f86894b;

        /* JADX INFO: renamed from: c */
        Node f86895c;

        /* JADX INFO: renamed from: d */
        Node f86896d;

        /* JADX INFO: renamed from: f */
        Node f86897f;

        /* JADX INFO: renamed from: g */
        int f86898g;

        NodeIterator(int i3) {
            this.f86898g = LinkedListMultimap.this.f86873k;
            int size = LinkedListMultimap.this.size();
            Preconditions.m79306t(i3, size);
            if (i3 < size / 2) {
                this.f86895c = LinkedListMultimap.this.f86869g;
                while (true) {
                    int i4 = i3 - 1;
                    if (i3 <= 0) {
                        break;
                    }
                    next();
                    i3 = i4;
                }
            } else {
                this.f86897f = LinkedListMultimap.this.f86870h;
                this.f86894b = size;
                while (true) {
                    int i5 = i3 + 1;
                    if (i3 >= size) {
                        break;
                    }
                    previous();
                    i3 = i5;
                }
            }
            this.f86896d = null;
        }

        /* JADX INFO: renamed from: b */
        private void m80498b() {
            if (LinkedListMultimap.this.f86873k != this.f86898g) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(Map.Entry entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Node next() {
            m80498b();
            Node node = this.f86895c;
            if (node == null) {
                throw new NoSuchElementException();
            }
            this.f86896d = node;
            this.f86897f = node;
            this.f86895c = node.f86890d;
            this.f86894b++;
            return node;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Node previous() {
            m80498b();
            Node node = this.f86897f;
            if (node == null) {
                throw new NoSuchElementException();
            }
            this.f86896d = node;
            this.f86895c = node;
            this.f86897f = node.f86891f;
            this.f86894b--;
            return node;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(Map.Entry entry) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: f */
        void m80503f(Object obj) {
            Preconditions.m79309w(this.f86896d != null);
            this.f86896d.f86889c = obj;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            m80498b();
            return this.f86895c != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            m80498b();
            return this.f86897f != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f86894b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f86894b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            m80498b();
            Preconditions.m79310x(this.f86896d != null, "no calls to next() since the last call to remove()");
            Node node = this.f86896d;
            if (node != this.f86895c) {
                this.f86897f = node.f86891f;
                this.f86894b--;
            } else {
                this.f86895c = node.f86890d;
            }
            LinkedListMultimap.this.m80482D(node);
            this.f86896d = null;
            this.f86898g = LinkedListMultimap.this.f86873k;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private class ValueForKeyIterator implements ListIterator<V> {

        /* JADX INFO: renamed from: b */
        final Object f86900b;

        /* JADX INFO: renamed from: c */
        int f86901c;

        /* JADX INFO: renamed from: d */
        Node f86902d;

        /* JADX INFO: renamed from: f */
        Node f86903f;

        /* JADX INFO: renamed from: g */
        Node f86904g;

        ValueForKeyIterator(Object obj) {
            this.f86900b = obj;
            KeyList keyList = (KeyList) LinkedListMultimap.this.f86871i.get(obj);
            this.f86902d = keyList == null ? null : keyList.f86885a;
        }

        public ValueForKeyIterator(Object obj, int i3) {
            KeyList keyList = (KeyList) LinkedListMultimap.this.f86871i.get(obj);
            int i4 = keyList == null ? 0 : keyList.f86887c;
            Preconditions.m79306t(i3, i4);
            if (i3 < i4 / 2) {
                this.f86902d = keyList == null ? null : keyList.f86885a;
                while (true) {
                    int i5 = i3 - 1;
                    if (i3 <= 0) {
                        break;
                    }
                    next();
                    i3 = i5;
                }
            } else {
                this.f86904g = keyList == null ? null : keyList.f86886b;
                this.f86901c = i4;
                while (true) {
                    int i6 = i3 + 1;
                    if (i3 >= i4) {
                        break;
                    }
                    previous();
                    i3 = i6;
                }
            }
            this.f86900b = obj;
            this.f86903f = null;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f86904g = LinkedListMultimap.this.m80491v(this.f86900b, obj, this.f86902d);
            this.f86901c++;
            this.f86903f = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f86902d != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f86904g != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            Node node = this.f86902d;
            if (node == null) {
                throw new NoSuchElementException();
            }
            this.f86903f = node;
            this.f86904g = node;
            this.f86902d = node.f86892g;
            this.f86901c++;
            return node.f86889c;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f86901c;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            Node node = this.f86904g;
            if (node == null) {
                throw new NoSuchElementException();
            }
            this.f86903f = node;
            this.f86902d = node;
            this.f86904g = node.f86893h;
            this.f86901c--;
            return node.f86889c;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f86901c - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            Preconditions.m79310x(this.f86903f != null, "no calls to next() since the last call to remove()");
            Node node = this.f86903f;
            if (node != this.f86902d) {
                this.f86904g = node.f86893h;
                this.f86901c--;
            } else {
                this.f86902d = node.f86892g;
            }
            LinkedListMultimap.this.m80482D(node);
            this.f86903f = null;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            Preconditions.m79309w(this.f86903f != null);
            this.f86903f.f86889c = obj;
        }
    }

    /* JADX INFO: renamed from: B */
    private List m80480B(Object obj) {
        return Collections.unmodifiableList(Lists.m80514k(new ValueForKeyIterator(obj)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m80481C(Object obj) {
        Iterators.m80427e(new ValueForKeyIterator(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m80482D(Node node) {
        Node node2 = node.f86891f;
        if (node2 != null) {
            node2.f86890d = node.f86890d;
        } else {
            this.f86869g = node.f86890d;
        }
        Node node3 = node.f86890d;
        if (node3 != null) {
            node3.f86891f = node2;
        } else {
            this.f86870h = node2;
        }
        if (node.f86893h == null && node.f86892g == null) {
            KeyList keyList = (KeyList) this.f86871i.remove(node.f86888b);
            Objects.requireNonNull(keyList);
            keyList.f86887c = 0;
            this.f86873k++;
        } else {
            KeyList keyList2 = (KeyList) this.f86871i.get(node.f86888b);
            Objects.requireNonNull(keyList2);
            keyList2.f86887c--;
            Node node4 = node.f86893h;
            if (node4 == null) {
                Node node5 = node.f86892g;
                Objects.requireNonNull(node5);
                keyList2.f86885a = node5;
            } else {
                node4.f86892g = node.f86892g;
            }
            Node node6 = node.f86892g;
            if (node6 == null) {
                Node node7 = node.f86893h;
                Objects.requireNonNull(node7);
                keyList2.f86886b = node7;
            } else {
                node6.f86893h = node.f86893h;
            }
        }
        this.f86872j--;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public Node m80491v(Object obj, Object obj2, Node node) {
        Node node2 = new Node(obj, obj2);
        if (this.f86869g == null) {
            this.f86870h = node2;
            this.f86869g = node2;
            this.f86871i.put(obj, new KeyList(node2));
            this.f86873k++;
        } else if (node == null) {
            Node node3 = this.f86870h;
            Objects.requireNonNull(node3);
            node3.f86890d = node2;
            node2.f86891f = this.f86870h;
            this.f86870h = node2;
            KeyList keyList = (KeyList) this.f86871i.get(obj);
            if (keyList == null) {
                this.f86871i.put(obj, new KeyList(node2));
                this.f86873k++;
            } else {
                keyList.f86887c++;
                Node node4 = keyList.f86886b;
                node4.f86892g = node2;
                node2.f86893h = node4;
                keyList.f86886b = node2;
            }
        } else {
            KeyList keyList2 = (KeyList) this.f86871i.get(obj);
            Objects.requireNonNull(keyList2);
            keyList2.f86887c++;
            node2.f86891f = node.f86891f;
            node2.f86893h = node.f86893h;
            node2.f86890d = node;
            node2.f86892g = node;
            Node node5 = node.f86893h;
            if (node5 == null) {
                keyList2.f86885a = node2;
            } else {
                node5.f86892g = node2;
            }
            Node node6 = node.f86891f;
            if (node6 == null) {
                this.f86869g = node2;
            } else {
                node6.f86890d = node2;
            }
            node.f86891f = node2;
            node.f86893h = node2;
        }
        this.f86872j++;
        return node2;
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public List mo79632b() {
        return (List) super.mo79632b();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public List values() {
        return (List) super.values();
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    public List mo80228v(Object obj) {
        List listM80480B = m80480B(obj);
        m80481C(obj);
        return listM80480B;
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: c */
    Map mo79633c() {
        return new Multimaps.AsMap(this);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        this.f86869g = null;
        this.f86870h = null;
        this.f86871i.clear();
        this.f86872j = 0;
        this.f86873k++;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return this.f86871i.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: e */
    Set mo79635e() {
        return new Sets.ImprovedAbstractSet<K>() { // from class: com.google.common.collect.LinkedListMultimap.1KeySetImpl
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return LinkedListMultimap.this.containsKey(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new DistinctKeyIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                return !LinkedListMultimap.this.mo80228v(obj).isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return LinkedListMultimap.this.f86871i.size();
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: g */
    Iterator mo79637g() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    public List mo80227s(final Object obj) {
        return new AbstractSequentialList<V>() { // from class: com.google.common.collect.LinkedListMultimap.1
            @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
            public ListIterator listIterator(int i3) {
                return new ValueForKeyIterator(obj, i3);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                KeyList keyList = (KeyList) LinkedListMultimap.this.f86871i.get(obj);
                if (keyList == null) {
                    return 0;
                }
                return keyList.f86887c;
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean isEmpty() {
        return this.f86869g == null;
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean put(Object obj, Object obj2) {
        m80491v(obj, obj2, null);
        return true;
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.f86872j;
    }

    @Override // com.google.common.collect.AbstractMultimap
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public List mo79634d() {
        return new AbstractSequentialList<Map.Entry<K, V>>() { // from class: com.google.common.collect.LinkedListMultimap.1EntriesImpl
            @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
            public ListIterator listIterator(int i3) {
                return new NodeIterator(i3);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return LinkedListMultimap.this.f86872j;
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: x */
    public /* bridge */ /* synthetic */ Map mo79621x() {
        return super.mo79621x();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: y */
    public /* bridge */ /* synthetic */ boolean mo79693y(Object obj, Object obj2) {
        return super.mo79693y(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public List mo79636f() {
        return new AbstractSequentialList<V>() { // from class: com.google.common.collect.LinkedListMultimap.1ValuesImpl
            @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
            public ListIterator listIterator(int i3) {
                final NodeIterator nodeIterator = new NodeIterator(i3);
                return new TransformedListIterator<Map.Entry<K, V>, V>(this, nodeIterator) { // from class: com.google.common.collect.LinkedListMultimap.1ValuesImpl.1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    @Override // com.google.common.collect.TransformedIterator
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public Object mo79727a(Map.Entry entry) {
                        return entry.getValue();
                    }

                    @Override // com.google.common.collect.TransformedListIterator, java.util.ListIterator
                    public void set(Object obj) {
                        nodeIterator.m80503f(obj);
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return LinkedListMultimap.this.f86872j;
            }
        };
    }
}
