package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class LazyField extends LazyFieldLite {

    /* JADX INFO: renamed from: e */
    private final MessageLite f178945e;

    /* JADX INFO: loaded from: classes11.dex */
    static class LazyEntry<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: b */
        private Map.Entry f178946b;

        private LazyEntry(Map.Entry entry) {
            this.f178946b = entry;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f178946b.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField lazyField = (LazyField) this.f178946b.getValue();
            if (lazyField == null) {
                return null;
            }
            return lazyField.m155959e();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof MessageLite) {
                return ((LazyField) this.f178946b.getValue()).m155964d((MessageLite) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class LazyIterator<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: b */
        private Iterator f178947b;

        public LazyIterator(Iterator it) {
            this.f178947b = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            Map.Entry entry = (Map.Entry) this.f178947b.next();
            return entry.getValue() instanceof LazyField ? new LazyEntry(entry) : entry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f178947b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f178947b.remove();
        }
    }

    /* JADX INFO: renamed from: e */
    public MessageLite m155959e() {
        return m155963c(this.f178945e);
    }

    public boolean equals(Object obj) {
        return m155959e().equals(obj);
    }

    public int hashCode() {
        return m155959e().hashCode();
    }

    public String toString() {
        return m155959e().toString();
    }
}
