package androidx.arch.core.internal;

import androidx.annotation.RestrictTo;
import com.json.C14170v8;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: b */
    Entry f3623b;

    /* JADX INFO: renamed from: c */
    private Entry f3624c;

    /* JADX INFO: renamed from: d */
    private final WeakHashMap f3625d = new WeakHashMap();

    /* JADX INFO: renamed from: f */
    private int f3626f = 0;

    /* JADX INFO: loaded from: classes3.dex */
    static class AscendingIterator<K, V> extends ListIterator<K, V> {
        AscendingIterator(Entry entry, Entry entry2) {
            super(entry, entry2);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* JADX INFO: renamed from: b */
        Entry mo1970b(Entry entry) {
            return entry.f3630f;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* JADX INFO: renamed from: c */
        Entry mo1971c(Entry entry) {
            return entry.f3629d;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class DescendingIterator<K, V> extends ListIterator<K, V> {
        DescendingIterator(Entry entry, Entry entry2) {
            super(entry, entry2);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* JADX INFO: renamed from: b */
        Entry mo1970b(Entry entry) {
            return entry.f3629d;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* JADX INFO: renamed from: c */
        Entry mo1971c(Entry entry) {
            return entry.f3630f;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class Entry<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: b */
        final Object f3627b;

        /* JADX INFO: renamed from: c */
        final Object f3628c;

        /* JADX INFO: renamed from: d */
        Entry f3629d;

        /* JADX INFO: renamed from: f */
        Entry f3630f;

        Entry(Object obj, Object obj2) {
            this.f3627b = obj;
            this.f3628c = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.f3627b.equals(entry.f3627b) && this.f3628c.equals(entry.f3628c);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f3627b;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f3628c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f3627b.hashCode() ^ this.f3628c.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f3627b + C14170v8.i.f104242b + this.f3628c;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RestrictTo
    public class IteratorWithAdditions extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        private Entry f3631b;

        /* JADX INFO: renamed from: c */
        private boolean f3632c = true;

        IteratorWithAdditions() {
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        /* JADX INFO: renamed from: a */
        void mo1972a(Entry entry) {
            Entry entry2 = this.f3631b;
            if (entry == entry2) {
                Entry entry3 = entry2.f3630f;
                this.f3631b = entry3;
                this.f3632c = entry3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f3632c) {
                this.f3632c = false;
                this.f3631b = SafeIterableMap.this.f3623b;
            } else {
                Entry entry = this.f3631b;
                this.f3631b = entry != null ? entry.f3629d : null;
            }
            return this.f3631b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f3632c) {
                return SafeIterableMap.this.f3623b != null;
            }
            Entry entry = this.f3631b;
            return (entry == null || entry.f3629d == null) ? false : true;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static abstract class ListIterator<K, V> extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        Entry f3634b;

        /* JADX INFO: renamed from: c */
        Entry f3635c;

        ListIterator(Entry entry, Entry entry2) {
            this.f3634b = entry2;
            this.f3635c = entry;
        }

        /* JADX INFO: renamed from: e */
        private Entry m1974e() {
            Entry entry = this.f3635c;
            Entry entry2 = this.f3634b;
            if (entry == entry2 || entry2 == null) {
                return null;
            }
            return mo1971c(entry);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        /* JADX INFO: renamed from: a */
        public void mo1972a(Entry entry) {
            if (this.f3634b == entry && entry == this.f3635c) {
                this.f3635c = null;
                this.f3634b = null;
            }
            Entry entry2 = this.f3634b;
            if (entry2 == entry) {
                this.f3634b = mo1970b(entry2);
            }
            if (this.f3635c == entry) {
                this.f3635c = m1974e();
            }
        }

        /* JADX INFO: renamed from: b */
        abstract Entry mo1970b(Entry entry);

        /* JADX INFO: renamed from: c */
        abstract Entry mo1971c(Entry entry);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            Entry entry = this.f3635c;
            this.f3635c = m1974e();
            return entry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3635c != null;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RestrictTo
    public static abstract class SupportRemove<K, V> {
        /* JADX INFO: renamed from: a */
        abstract void mo1972a(Entry entry);
    }

    /* JADX INFO: renamed from: b */
    public Map.Entry m1966b() {
        return this.f3623b;
    }

    /* JADX INFO: renamed from: d */
    protected Entry mo1962d(Object obj) {
        Entry entry = this.f3623b;
        while (entry != null && !entry.f3627b.equals(obj)) {
            entry = entry.f3629d;
        }
        return entry;
    }

    public Iterator descendingIterator() {
        DescendingIterator descendingIterator = new DescendingIterator(this.f3624c, this.f3623b);
        this.f3625d.put(descendingIterator, Boolean.FALSE);
        return descendingIterator;
    }

    /* JADX INFO: renamed from: e */
    public IteratorWithAdditions m1967e() {
        IteratorWithAdditions iteratorWithAdditions = new IteratorWithAdditions();
        this.f3625d.put(iteratorWithAdditions, Boolean.FALSE);
        return iteratorWithAdditions;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SafeIterableMap)) {
            return false;
        }
        SafeIterableMap safeIterableMap = (SafeIterableMap) obj;
        if (size() != safeIterableMap.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = safeIterableMap.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public Map.Entry m1968f() {
        return this.f3624c;
    }

    /* JADX INFO: renamed from: g */
    Entry m1969g(Object obj, Object obj2) {
        Entry entry = new Entry(obj, obj2);
        this.f3626f++;
        Entry entry2 = this.f3624c;
        if (entry2 == null) {
            this.f3623b = entry;
            this.f3624c = entry;
            return entry;
        }
        entry2.f3629d = entry;
        entry.f3630f = entry2;
        this.f3624c = entry;
        return entry;
    }

    /* JADX INFO: renamed from: h */
    public Object mo1963h(Object obj, Object obj2) {
        Entry entryMo1962d = mo1962d(obj);
        if (entryMo1962d != null) {
            return entryMo1962d.f3628c;
        }
        m1969g(obj, obj2);
        return null;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        AscendingIterator ascendingIterator = new AscendingIterator(this.f3623b, this.f3624c);
        this.f3625d.put(ascendingIterator, Boolean.FALSE);
        return ascendingIterator;
    }

    /* JADX INFO: renamed from: j */
    public Object mo1964j(Object obj) {
        Entry entryMo1962d = mo1962d(obj);
        if (entryMo1962d == null) {
            return null;
        }
        this.f3626f--;
        if (!this.f3625d.isEmpty()) {
            Iterator<K> it = this.f3625d.keySet().iterator();
            while (it.hasNext()) {
                ((SupportRemove) it.next()).mo1972a(entryMo1962d);
            }
        }
        Entry entry = entryMo1962d.f3630f;
        if (entry != null) {
            entry.f3629d = entryMo1962d.f3629d;
        } else {
            this.f3623b = entryMo1962d.f3629d;
        }
        Entry entry2 = entryMo1962d.f3629d;
        if (entry2 != null) {
            entry2.f3630f = entry;
        } else {
            this.f3624c = entry;
        }
        entryMo1962d.f3629d = null;
        entryMo1962d.f3630f = null;
        return entryMo1962d.f3628c;
    }

    public int size() {
        return this.f3626f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C14170v8.i.f104246d);
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
