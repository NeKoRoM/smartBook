package kotlin.reflect.jvm.internal.impl.protobuf;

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

/* JADX INFO: loaded from: classes.dex */
class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: b */
    private final int f178980b;

    /* JADX INFO: renamed from: c */
    private List f178981c;

    /* JADX INFO: renamed from: d */
    private Map f178982d;

    /* JADX INFO: renamed from: f */
    private boolean f178983f;

    /* JADX INFO: renamed from: g */
    private volatile EntrySet f178984g;

    /* JADX INFO: loaded from: classes6.dex */
    private static class EmptySet {

        /* JADX INFO: renamed from: a */
        private static final Iterator f178985a = new Iterator<Object>() { // from class: kotlin.reflect.jvm.internal.impl.protobuf.SmallSortedMap.EmptySet.1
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
        private static final Iterable f178986b = new Iterable<Object>() { // from class: kotlin.reflect.jvm.internal.impl.protobuf.SmallSortedMap.EmptySet.2
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return EmptySet.f178985a;
            }
        };

        /* JADX INFO: renamed from: b */
        static Iterable m156010b() {
            return f178986b;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class Entry implements Comparable<SmallSortedMap<K, V>.Entry>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: b */
        private final Comparable f178987b;

        /* JADX INFO: renamed from: c */
        private Object f178988c;

        Entry(Comparable comparable, Object obj) {
            this.f178987b = comparable;
            this.f178988c = obj;
        }

        Entry(SmallSortedMap smallSortedMap, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: b */
        private boolean m156011b(Object obj, Object obj2) {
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
            return this.f178987b;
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
            return m156011b(this.f178987b, entry.getKey()) && m156011b(this.f178988c, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f178988c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f178987b;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f178988c;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            SmallSortedMap.this.m155998g();
            Object obj2 = this.f178988c;
            this.f178988c = obj;
            return obj2;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f178987b);
            String strValueOf2 = String.valueOf(this.f178988c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append(C14170v8.i.f104242b);
            sb.append(strValueOf2);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class EntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        private int f178990b;

        /* JADX INFO: renamed from: c */
        private boolean f178991c;

        /* JADX INFO: renamed from: d */
        private Iterator f178992d;

        private EntryIterator() {
            this.f178990b = -1;
        }

        /* JADX INFO: renamed from: a */
        private Iterator m156014a() {
            if (this.f178992d == null) {
                this.f178992d = SmallSortedMap.this.f178982d.entrySet().iterator();
            }
            return this.f178992d;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f178991c = true;
            int i3 = this.f178990b + 1;
            this.f178990b = i3;
            return i3 < SmallSortedMap.this.f178981c.size() ? (Map.Entry) SmallSortedMap.this.f178981c.get(this.f178990b) : (Map.Entry) m156014a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f178990b + 1 < SmallSortedMap.this.f178981c.size() || m156014a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f178991c) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f178991c = false;
            SmallSortedMap.this.m155998g();
            if (this.f178990b >= SmallSortedMap.this.f178981c.size()) {
                m156014a().remove();
                return;
            }
            SmallSortedMap smallSortedMap = SmallSortedMap.this;
            int i3 = this.f178990b;
            this.f178990b = i3 - 1;
            smallSortedMap.m156002r(i3);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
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
        this.f178980b = i3;
        this.f178981c = Collections.emptyList();
        this.f178982d = Collections.emptyMap();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    private int m155997f(Comparable comparable) {
        int i3;
        int i4;
        int i5;
        int iCompareTo;
        int size = this.f178981c.size();
        int i6 = size - 1;
        if (i6 < 0) {
            i3 = 0;
            while (i3 <= i6) {
                i5 = (i3 + i6) / 2;
                iCompareTo = comparable.compareTo(((Entry) this.f178981c.get(i5)).getKey());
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
            int iCompareTo2 = comparable.compareTo(((Entry) this.f178981c.get(i6)).getKey());
            if (iCompareTo2 > 0) {
                i4 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i6;
                }
                i3 = 0;
                while (i3 <= i6) {
                    i5 = (i3 + i6) / 2;
                    iCompareTo = comparable.compareTo(((Entry) this.f178981c.get(i5)).getKey());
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
    /* JADX INFO: renamed from: g */
    public void m155998g() {
        if (this.f178983f) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m155999h() {
        m155998g();
        if (!this.f178981c.isEmpty() || (this.f178981c instanceof ArrayList)) {
            return;
        }
        this.f178981c = new ArrayList(this.f178980b);
    }

    /* JADX INFO: renamed from: l */
    private SortedMap m156000l() {
        m155998g();
        if (this.f178982d.isEmpty() && !(this.f178982d instanceof TreeMap)) {
            this.f178982d = new TreeMap();
        }
        return (SortedMap) this.f178982d;
    }

    /* JADX INFO: renamed from: p */
    static SmallSortedMap m156001p(int i3) {
        return new SmallSortedMap<FieldSet.FieldDescriptorLite<Object>, Object>(i3) { // from class: kotlin.reflect.jvm.internal.impl.protobuf.SmallSortedMap.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.SmallSortedMap
            /* JADX INFO: renamed from: o */
            public void mo156007o() {
                if (!m156006m()) {
                    for (int i4 = 0; i4 < m156004j(); i4++) {
                        Map.Entry entryM156003i = m156003i(i4);
                        if (((FieldSet.FieldDescriptorLite) entryM156003i.getKey()).isRepeated()) {
                            entryM156003i.setValue(Collections.unmodifiableList((List) entryM156003i.getValue()));
                        }
                    }
                    for (Map.Entry entry : m156005k()) {
                        if (((FieldSet.FieldDescriptorLite) entry.getKey()).isRepeated()) {
                            entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                        }
                    }
                }
                super.mo156007o();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.SmallSortedMap, java.util.AbstractMap, java.util.Map
            public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
                return super.put((FieldSet.FieldDescriptorLite) obj, obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public Object m156002r(int i3) {
        m155998g();
        Object value = ((Entry) this.f178981c.remove(i3)).getValue();
        if (!this.f178982d.isEmpty()) {
            Iterator it = m156000l().entrySet().iterator();
            this.f178981c.add(new Entry(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m155998g();
        if (!this.f178981c.isEmpty()) {
            this.f178981c.clear();
        }
        if (this.f178982d.isEmpty()) {
            return;
        }
        this.f178982d.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m155997f(comparable) >= 0 || this.f178982d.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f178984g == null) {
            this.f178984g = new EntrySet();
        }
        return this.f178984g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM155997f = m155997f(comparable);
        return iM155997f >= 0 ? ((Entry) this.f178981c.get(iM155997f)).getValue() : this.f178982d.get(comparable);
    }

    /* JADX INFO: renamed from: i */
    public Map.Entry m156003i(int i3) {
        return (Map.Entry) this.f178981c.get(i3);
    }

    /* JADX INFO: renamed from: j */
    public int m156004j() {
        return this.f178981c.size();
    }

    /* JADX INFO: renamed from: k */
    public Iterable m156005k() {
        return this.f178982d.isEmpty() ? EmptySet.m156010b() : this.f178982d.entrySet();
    }

    /* JADX INFO: renamed from: m */
    public boolean m156006m() {
        return this.f178983f;
    }

    /* JADX INFO: renamed from: o */
    public void mo156007o() {
        if (this.f178983f) {
            return;
        }
        this.f178982d = this.f178982d.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f178982d);
        this.f178983f = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Object put(Comparable comparable, Object obj) {
        m155998g();
        int iM155997f = m155997f(comparable);
        if (iM155997f >= 0) {
            return ((Entry) this.f178981c.get(iM155997f)).setValue(obj);
        }
        m155999h();
        int i3 = -(iM155997f + 1);
        if (i3 >= this.f178980b) {
            return m156000l().put(comparable, obj);
        }
        int size = this.f178981c.size();
        int i4 = this.f178980b;
        if (size == i4) {
            Entry entry = (Entry) this.f178981c.remove(i4 - 1);
            m156000l().put(entry.getKey(), entry.getValue());
        }
        this.f178981c.add(i3, new Entry(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m155998g();
        Comparable comparable = (Comparable) obj;
        int iM155997f = m155997f(comparable);
        if (iM155997f >= 0) {
            return m156002r(iM155997f);
        }
        if (this.f178982d.isEmpty()) {
            return null;
        }
        return this.f178982d.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f178981c.size() + this.f178982d.size();
    }
}
