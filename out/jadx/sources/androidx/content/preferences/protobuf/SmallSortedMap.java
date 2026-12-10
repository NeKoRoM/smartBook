package androidx.content.preferences.protobuf;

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

/* JADX INFO: loaded from: classes7.dex */
class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: b */
    private final int f37046b;

    /* JADX INFO: renamed from: c */
    private List f37047c;

    /* JADX INFO: renamed from: d */
    private Map f37048d;

    /* JADX INFO: renamed from: f */
    private boolean f37049f;

    /* JADX INFO: renamed from: g */
    private volatile EntrySet f37050g;

    /* JADX INFO: renamed from: h */
    private Map f37051h;

    /* JADX INFO: renamed from: i */
    private volatile DescendingEntrySet f37052i;

    /* JADX INFO: loaded from: classes.dex */
    private class DescendingEntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        private int f37053b;

        /* JADX INFO: renamed from: c */
        private Iterator f37054c;

        private DescendingEntryIterator() {
            this.f37053b = SmallSortedMap.this.f37047c.size();
        }

        /* JADX INFO: renamed from: a */
        private Iterator m30036a() {
            if (this.f37054c == null) {
                this.f37054c = SmallSortedMap.this.f37051h.entrySet().iterator();
            }
            return this.f37054c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (m30036a().hasNext()) {
                return (Map.Entry) m30036a().next();
            }
            List list = SmallSortedMap.this.f37047c;
            int i3 = this.f37053b - 1;
            this.f37053b = i3;
            return (Map.Entry) list.get(i3);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i3 = this.f37053b;
            return (i3 > 0 && i3 <= SmallSortedMap.this.f37047c.size()) || m30036a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private class DescendingEntrySet extends SmallSortedMap<K, V>.EntrySet {
        private DescendingEntrySet() {
            super();
        }

        @Override // androidx.datastore.preferences.protobuf.SmallSortedMap.EntrySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new DescendingEntryIterator();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class EmptySet {

        /* JADX INFO: renamed from: a */
        private static final Iterator f37057a = new Iterator<Object>() { // from class: androidx.datastore.preferences.protobuf.SmallSortedMap.EmptySet.1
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
        private static final Iterable f37058b = new Iterable<Object>() { // from class: androidx.datastore.preferences.protobuf.SmallSortedMap.EmptySet.2
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return EmptySet.f37057a;
            }
        };

        /* JADX INFO: renamed from: b */
        static Iterable m30039b() {
            return f37058b;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class Entry implements Map.Entry<K, V>, Comparable<SmallSortedMap<K, V>.Entry> {

        /* JADX INFO: renamed from: b */
        private final Comparable f37059b;

        /* JADX INFO: renamed from: c */
        private Object f37060c;

        Entry(Comparable comparable, Object obj) {
            this.f37059b = comparable;
            this.f37060c = obj;
        }

        Entry(SmallSortedMap smallSortedMap, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: b */
        private boolean m30040b(Object obj, Object obj2) {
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
            return this.f37059b;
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
            return m30040b(this.f37059b, entry.getKey()) && m30040b(this.f37060c, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f37060c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f37059b;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f37060c;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            SmallSortedMap.this.m30023h();
            Object obj2 = this.f37060c;
            this.f37060c = obj;
            return obj2;
        }

        public String toString() {
            return this.f37059b + C14170v8.i.f104242b + this.f37060c;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class EntryIterator implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        private int f37062b;

        /* JADX INFO: renamed from: c */
        private boolean f37063c;

        /* JADX INFO: renamed from: d */
        private Iterator f37064d;

        private EntryIterator() {
            this.f37062b = -1;
        }

        /* JADX INFO: renamed from: a */
        private Iterator m30043a() {
            if (this.f37064d == null) {
                this.f37064d = SmallSortedMap.this.f37048d.entrySet().iterator();
            }
            return this.f37064d;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f37063c = true;
            int i3 = this.f37062b + 1;
            this.f37062b = i3;
            return i3 < SmallSortedMap.this.f37047c.size() ? (Map.Entry) SmallSortedMap.this.f37047c.get(this.f37062b) : (Map.Entry) m30043a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f37062b + 1 >= SmallSortedMap.this.f37047c.size()) {
                return !SmallSortedMap.this.f37048d.isEmpty() && m30043a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f37063c) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f37063c = false;
            SmallSortedMap.this.m30023h();
            if (this.f37062b >= SmallSortedMap.this.f37047c.size()) {
                m30043a().remove();
                return;
            }
            SmallSortedMap smallSortedMap = SmallSortedMap.this;
            int i3 = this.f37062b;
            this.f37062b = i3 - 1;
            smallSortedMap.m30027w(i3);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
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
        this.f37046b = i3;
        this.f37047c = Collections.emptyList();
        this.f37048d = Collections.emptyMap();
        this.f37051h = Collections.emptyMap();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    private int m30022g(Comparable comparable) {
        int i3;
        int i4;
        int i5;
        int iCompareTo;
        int size = this.f37047c.size();
        int i6 = size - 1;
        if (i6 < 0) {
            i3 = 0;
            while (i3 <= i6) {
                i5 = (i3 + i6) / 2;
                iCompareTo = comparable.compareTo(((Entry) this.f37047c.get(i5)).getKey());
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
            int iCompareTo2 = comparable.compareTo(((Entry) this.f37047c.get(i6)).getKey());
            if (iCompareTo2 > 0) {
                i4 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i6;
                }
                i3 = 0;
                while (i3 <= i6) {
                    i5 = (i3 + i6) / 2;
                    iCompareTo = comparable.compareTo(((Entry) this.f37047c.get(i5)).getKey());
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
    public void m30023h() {
        if (this.f37049f) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m30024j() {
        m30023h();
        if (!this.f37047c.isEmpty() || (this.f37047c instanceof ArrayList)) {
            return;
        }
        this.f37047c = new ArrayList(this.f37046b);
    }

    /* JADX INFO: renamed from: p */
    private SortedMap m30025p() {
        m30023h();
        if (this.f37048d.isEmpty() && !(this.f37048d instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f37048d = treeMap;
            this.f37051h = treeMap.descendingMap();
        }
        return (SortedMap) this.f37048d;
    }

    /* JADX INFO: renamed from: t */
    static SmallSortedMap m30026t(int i3) {
        return new SmallSortedMap<FieldSet.FieldDescriptorLite<Object>, Object>(i3) { // from class: androidx.datastore.preferences.protobuf.SmallSortedMap.1
            @Override // androidx.content.preferences.protobuf.SmallSortedMap, java.util.AbstractMap, java.util.Map
            public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
                return super.put((FieldSet.FieldDescriptorLite) obj, obj2);
            }

            @Override // androidx.content.preferences.protobuf.SmallSortedMap
            /* JADX INFO: renamed from: r */
            public void mo30034r() {
                if (!m30033q()) {
                    for (int i4 = 0; i4 < m30030l(); i4++) {
                        Map.Entry entryM30029k = m30029k(i4);
                        if (((FieldSet.FieldDescriptorLite) entryM30029k.getKey()).isRepeated()) {
                            entryM30029k.setValue(Collections.unmodifiableList((List) entryM30029k.getValue()));
                        }
                    }
                    for (Map.Entry entry : m30032o()) {
                        if (((FieldSet.FieldDescriptorLite) entry.getKey()).isRepeated()) {
                            entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                        }
                    }
                }
                super.mo30034r();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public Object m30027w(int i3) {
        m30023h();
        Object value = ((Entry) this.f37047c.remove(i3)).getValue();
        if (!this.f37048d.isEmpty()) {
            Iterator it = m30025p().entrySet().iterator();
            this.f37047c.add(new Entry(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m30023h();
        if (!this.f37047c.isEmpty()) {
            this.f37047c.clear();
        }
        if (this.f37048d.isEmpty()) {
            return;
        }
        this.f37048d.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m30022g(comparable) >= 0 || this.f37048d.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f37050g == null) {
            this.f37050g = new EntrySet();
        }
        return this.f37050g;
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
        int iM30030l = m30030l();
        if (iM30030l != smallSortedMap.m30030l()) {
            return entrySet().equals(smallSortedMap.entrySet());
        }
        for (int i3 = 0; i3 < iM30030l; i3++) {
            if (!m30029k(i3).equals(smallSortedMap.m30029k(i3))) {
                return false;
            }
        }
        if (iM30030l != size) {
            return this.f37048d.equals(smallSortedMap.f37048d);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM30022g = m30022g(comparable);
        return iM30022g >= 0 ? ((Entry) this.f37047c.get(iM30022g)).getValue() : this.f37048d.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM30030l = m30030l();
        int iHashCode = 0;
        for (int i3 = 0; i3 < iM30030l; i3++) {
            iHashCode += ((Entry) this.f37047c.get(i3)).hashCode();
        }
        return m30031m() > 0 ? iHashCode + this.f37048d.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    Set m30028i() {
        if (this.f37052i == null) {
            this.f37052i = new DescendingEntrySet();
        }
        return this.f37052i;
    }

    /* JADX INFO: renamed from: k */
    public Map.Entry m30029k(int i3) {
        return (Map.Entry) this.f37047c.get(i3);
    }

    /* JADX INFO: renamed from: l */
    public int m30030l() {
        return this.f37047c.size();
    }

    /* JADX INFO: renamed from: m */
    public int m30031m() {
        return this.f37048d.size();
    }

    /* JADX INFO: renamed from: o */
    public Iterable m30032o() {
        return this.f37048d.isEmpty() ? EmptySet.m30039b() : this.f37048d.entrySet();
    }

    /* JADX INFO: renamed from: q */
    public boolean m30033q() {
        return this.f37049f;
    }

    /* JADX INFO: renamed from: r */
    public void mo30034r() {
        if (this.f37049f) {
            return;
        }
        this.f37048d = this.f37048d.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f37048d);
        this.f37051h = this.f37051h.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f37051h);
        this.f37049f = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m30023h();
        Comparable comparable = (Comparable) obj;
        int iM30022g = m30022g(comparable);
        if (iM30022g >= 0) {
            return m30027w(iM30022g);
        }
        if (this.f37048d.isEmpty()) {
            return null;
        }
        return this.f37048d.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f37047c.size() + this.f37048d.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Object put(Comparable comparable, Object obj) {
        m30023h();
        int iM30022g = m30022g(comparable);
        if (iM30022g >= 0) {
            return ((Entry) this.f37047c.get(iM30022g)).setValue(obj);
        }
        m30024j();
        int i3 = -(iM30022g + 1);
        if (i3 >= this.f37046b) {
            return m30025p().put(comparable, obj);
        }
        int size = this.f37047c.size();
        int i4 = this.f37046b;
        if (size == i4) {
            Entry entry = (Entry) this.f37047c.remove(i4 - 1);
            m30025p().put(entry.getKey(), entry.getValue());
        }
        this.f37047c.add(i3, new Entry(comparable, obj));
        return null;
    }
}
