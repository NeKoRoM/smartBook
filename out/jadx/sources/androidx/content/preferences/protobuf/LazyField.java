package androidx.content.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class LazyField extends LazyFieldLite {

    /* JADX INFO: renamed from: f */
    private final MessageLite f36937f;

    /* JADX INFO: loaded from: classes9.dex */
    static class LazyEntry<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: b */
        private Map.Entry f36938b;

        private LazyEntry(Map.Entry entry) {
            this.f36938b = entry;
        }

        /* JADX INFO: renamed from: a */
        public LazyField m29777a() {
            return (LazyField) this.f36938b.getValue();
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f36938b.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField lazyField = (LazyField) this.f36938b.getValue();
            if (lazyField == null) {
                return null;
            }
            return lazyField.m29776f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof MessageLite) {
                return ((LazyField) this.f36938b.getValue()).m29782d((MessageLite) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class LazyIterator<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: b */
        private Iterator f36939b;

        public LazyIterator(Iterator it) {
            this.f36939b = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            Map.Entry entry = (Map.Entry) this.f36939b.next();
            return entry.getValue() instanceof LazyField ? new LazyEntry(entry) : entry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36939b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f36939b.remove();
        }
    }

    @Override // androidx.content.preferences.protobuf.LazyFieldLite
    public boolean equals(Object obj) {
        return m29776f().equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public MessageLite m29776f() {
        return m29781c(this.f36937f);
    }

    @Override // androidx.content.preferences.protobuf.LazyFieldLite
    public int hashCode() {
        return m29776f().hashCode();
    }

    public String toString() {
        return m29776f().toString();
    }
}
