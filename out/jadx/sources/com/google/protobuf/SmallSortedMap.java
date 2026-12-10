package com.google.protobuf;

import com.json.C14170v8;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes13.dex */
class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: b */
    private final int f93958b;

    /* JADX INFO: renamed from: c */
    private List f93959c;

    /* JADX INFO: renamed from: d */
    private Map f93960d;

    /* JADX INFO: renamed from: f */
    private boolean f93961f;

    /* JADX INFO: renamed from: g */
    private volatile EntrySet f93962g;

    /* JADX INFO: renamed from: h */
    private Map f93963h;

    /* JADX INFO: renamed from: i */
    private volatile DescendingEntrySet f93964i;

    /* JADX INFO: loaded from: classes3.dex */
    private class DescendingEntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        private int f93965b;

        /* JADX INFO: renamed from: c */
        private Iterator f93966c;

        private DescendingEntryIterator() {
            this.f93965b = SmallSortedMap.this.f93959c.size();
        }

        /* JADX INFO: renamed from: a */
        private Iterator m88659a() {
            if (this.f93966c == null) {
                this.f93966c = SmallSortedMap.this.f93963h.entrySet().iterator();
            }
            return this.f93966c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (m88659a().hasNext()) {
                return (Map.Entry) m88659a().next();
            }
            List list = SmallSortedMap.this.f93959c;
            int i3 = this.f93965b - 1;
            this.f93965b = i3;
            return (Map.Entry) list.get(i3);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i3 = this.f93965b;
            return (i3 > 0 && i3 <= SmallSortedMap.this.f93959c.size()) || m88659a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private class DescendingEntrySet extends SmallSortedMap<K, V>.EntrySet {
        private DescendingEntrySet() {
            super();
        }

        @Override // com.google.protobuf.SmallSortedMap.EntrySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new DescendingEntryIterator();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class EmptySet {

        /* JADX INFO: renamed from: a */
        private static final Iterator f93969a = new Iterator<Object>() { // from class: com.google.protobuf.SmallSortedMap.EmptySet.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };

        /* JADX INFO: renamed from: b */
        private static final Iterable f93970b = new Iterable<Object>() { // from class: com.google.protobuf.SmallSortedMap.EmptySet.2
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return EmptySet.f93969a;
            }
        };

        /* JADX INFO: renamed from: b */
        static Iterable m88662b() {
            return f93970b;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class Entry implements Map.Entry<K, V>, Comparable<SmallSortedMap<K, V>.Entry> {

        /* JADX INFO: renamed from: b */
        private final Comparable f93971b;

        /* JADX INFO: renamed from: c */
        private Object f93972c;

        Entry(Comparable comparable, Object obj) {
            this.f93971b = comparable;
            this.f93972c = obj;
        }

        Entry(SmallSortedMap smallSortedMap, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: b */
        private boolean m88663b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Entry entry) {
            return getKey().compareTo(entry.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f93971b;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m88663b(this.f93971b, entry.getKey()) && m88663b(this.f93972c, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f93972c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f93971b;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f93972c;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            SmallSortedMap.this.m88646h();
            Object obj2 = this.f93972c;
            this.f93972c = obj;
            return obj2;
        }

        public String toString() {
            return this.f93971b + C14170v8.i.f104242b + this.f93972c;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class EntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        private int f93974b;

        /* JADX INFO: renamed from: c */
        private boolean f93975c;

        /* JADX INFO: renamed from: d */
        private Iterator f93976d;

        private EntryIterator() {
            this.f93974b = -1;
        }

        /* JADX INFO: renamed from: a */
        private Iterator m88666a() {
            if (this.f93976d == null) {
                this.f93976d = SmallSortedMap.this.f93960d.entrySet().iterator();
            }
            return this.f93976d;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f93975c = true;
            int i3 = this.f93974b + 1;
            this.f93974b = i3;
            return i3 < SmallSortedMap.this.f93959c.size() ? (Map.Entry) SmallSortedMap.this.f93959c.get(this.f93974b) : (Map.Entry) m88666a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f93974b + 1 >= SmallSortedMap.this.f93959c.size()) {
                return !SmallSortedMap.this.f93960d.isEmpty() && m88666a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f93975c) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f93975c = false;
            SmallSortedMap.this.m88646h();
            if (this.f93974b >= SmallSortedMap.this.f93959c.size()) {
                m88666a().remove();
                return;
            }
            SmallSortedMap smallSortedMap = SmallSortedMap.this;
            int i3 = this.f93974b;
            this.f93974b = i3 - 1;
            smallSortedMap.m88650w(i3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        private EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            SmallSortedMap.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            SmallSortedMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = SmallSortedMap.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new EntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            SmallSortedMap.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return SmallSortedMap.this.size();
        }
    }

    private SmallSortedMap(int i3) {
        this.f93958b = i3;
        this.f93959c = Collections.emptyList();
        this.f93960d = Collections.emptyMap();
        this.f93963h = Collections.emptyMap();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    private int m88645g(Comparable comparable) {
        int i3;
        int i4;
        int i5;
        int iCompareTo;
        int size = this.f93959c.size();
        int i6 = size - 1;
        if (i6 < 0) {
            i3 = 0;
            while (i3 <= i6) {
                i5 = (i3 + i6) / 2;
                iCompareTo = comparable.compareTo(((Entry) this.f93959c.get(i5)).getKey());
                if (iCompareTo < 0) {
                    i6 = i5 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i5;
                    }
                    i3 = i5 + 1;
                }
            }
            i4 = i3 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((Entry) this.f93959c.get(i6)).getKey());
            if (iCompareTo2 > 0) {
                i4 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i6;
                }
                i3 = 0;
                while (i3 <= i6) {
                    i5 = (i3 + i6) / 2;
                    iCompareTo = comparable.compareTo(((Entry) this.f93959c.get(i5)).getKey());
                    if (iCompareTo < 0) {
                        i6 = i5 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i5;
                        }
                        i3 = i5 + 1;
                    }
                }
                i4 = i3 + 1;
            }
        }
        return -i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m88646h() {
        if (this.f93961f) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m88647j() {
        m88646h();
        if (!this.f93959c.isEmpty() || (this.f93959c instanceof ArrayList)) {
            return;
        }
        this.f93959c = new ArrayList(this.f93958b);
    }

    /* JADX INFO: renamed from: p */
    private SortedMap m88648p() {
        m88646h();
        if (this.f93960d.isEmpty() && !(this.f93960d instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f93960d = treeMap;
            this.f93963h = treeMap.descendingMap();
        }
        return (SortedMap) this.f93960d;
    }

    /* JADX INFO: renamed from: t */
    static SmallSortedMap m88649t(int i3) {
        return new SmallSortedMap<FieldSet.FieldDescriptorLite<Object>, Object>(i3) { // from class: com.google.protobuf.SmallSortedMap.1
            @Override // com.google.protobuf.SmallSortedMap, java.util.AbstractMap, java.util.Map
            public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
                return super.put((Comparable) obj, obj2);
            }

            @Override // com.google.protobuf.SmallSortedMap
            /* JADX INFO: renamed from: r */
            public void mo88657r() {
                if (!m88656q()) {
                    for (int i4 = 0; i4 < m88653l(); i4++) {
                        Map.Entry entryM88652k = m88652k(i4);
                        if (((FieldSet.FieldDescriptorLite) entryM88652k.getKey()).isRepeated()) {
                            entryM88652k.setValue(Collections.unmodifiableList((List) entryM88652k.getValue()));
                        }
                    }
                    for (Map.Entry entry : m88655o()) {
                        if (((FieldSet.FieldDescriptorLite) entry.getKey()).isRepeated()) {
                            entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                        }
                    }
                }
                super.mo88657r();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public Object m88650w(int i3) {
        m88646h();
        Object value = ((Entry) this.f93959c.remove(i3)).getValue();
        if (!this.f93960d.isEmpty()) {
            Iterator it = m88648p().entrySet().iterator();
            this.f93959c.add(new Entry(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m88646h();
        if (!this.f93959c.isEmpty()) {
            this.f93959c.clear();
        }
        if (this.f93960d.isEmpty()) {
            return;
        }
        this.f93960d.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m88645g(comparable) >= 0 || this.f93960d.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f93962g == null) {
            this.f93962g = new EntrySet();
        }
        return this.f93962g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmallSortedMap)) {
            return super.equals(obj);
        }
        SmallSortedMap smallSortedMap = (SmallSortedMap) obj;
        int size = size();
        if (size != smallSortedMap.size()) {
            return false;
        }
        int iM88653l = m88653l();
        if (iM88653l != smallSortedMap.m88653l()) {
            return entrySet().equals(smallSortedMap.entrySet());
        }
        for (int i3 = 0; i3 < iM88653l; i3++) {
            if (!m88652k(i3).equals(smallSortedMap.m88652k(i3))) {
                return false;
            }
        }
        if (iM88653l != size) {
            return this.f93960d.equals(smallSortedMap.f93960d);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM88645g = m88645g(comparable);
        return iM88645g >= 0 ? ((Entry) this.f93959c.get(iM88645g)).getValue() : this.f93960d.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM88653l = m88653l();
        int iHashCode = 0;
        for (int i3 = 0; i3 < iM88653l; i3++) {
            iHashCode += ((Entry) this.f93959c.get(i3)).hashCode();
        }
        return m88654m() > 0 ? iHashCode + this.f93960d.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    Set m88651i() {
        if (this.f93964i == null) {
            this.f93964i = new DescendingEntrySet();
        }
        return this.f93964i;
    }

    /* JADX INFO: renamed from: k */
    public Map.Entry m88652k(int i3) {
        return (Map.Entry) this.f93959c.get(i3);
    }

    /* JADX INFO: renamed from: l */
    public int m88653l() {
        return this.f93959c.size();
    }

    /* JADX INFO: renamed from: m */
    public int m88654m() {
        return this.f93960d.size();
    }

    /* JADX INFO: renamed from: o */
    public Iterable m88655o() {
        return this.f93960d.isEmpty() ? EmptySet.m88662b() : this.f93960d.entrySet();
    }

    /* JADX INFO: renamed from: q */
    public boolean m88656q() {
        return this.f93961f;
    }

    /* JADX INFO: renamed from: r */
    public void mo88657r() {
        if (this.f93961f) {
            return;
        }
        this.f93960d = this.f93960d.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f93960d);
        this.f93963h = this.f93963h.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f93963h);
        this.f93961f = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m88646h();
        Comparable comparable = (Comparable) obj;
        int iM88645g = m88645g(comparable);
        if (iM88645g >= 0) {
            return m88650w(iM88645g);
        }
        if (this.f93960d.isEmpty()) {
            return null;
        }
        return this.f93960d.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f93959c.size() + this.f93960d.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Object put(Comparable comparable, Object obj) {
        m88646h();
        int iM88645g = m88645g(comparable);
        if (iM88645g >= 0) {
            return ((Entry) this.f93959c.get(iM88645g)).setValue(obj);
        }
        m88647j();
        int i3 = -(iM88645g + 1);
        if (i3 >= this.f93958b) {
            return m88648p().put(comparable, obj);
        }
        int size = this.f93959c.size();
        int i4 = this.f93958b;
        if (size == i4) {
            Entry entry = (Entry) this.f93959c.remove(i4 - 1);
            m88648p().put(entry.getKey(), entry.getValue());
        }
        this.f93959c.add(i3, new Entry(comparable, obj));
        return null;
    }
}
