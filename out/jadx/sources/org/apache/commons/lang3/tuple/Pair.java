package org.apache.commons.lang3.tuple;

import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.builder.CompareToBuilder;

/* JADX INFO: loaded from: classes11.dex */
public abstract class Pair<L, R> implements Map.Entry<L, R>, Comparable<Pair<L, R>>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final Pair[] f185933b = new PairAdapter[0];

    /* JADX INFO: loaded from: classes13.dex */
    private static final class PairAdapter<L, R> extends Pair<L, R> {
        @Override // org.apache.commons.lang3.tuple.Pair
        /* JADX INFO: renamed from: b */
        public Object mo163151b() {
            return null;
        }

        @Override // org.apache.commons.lang3.tuple.Pair
        /* JADX INFO: renamed from: c */
        public Object mo163152c() {
            return null;
        }

        @Override // org.apache.commons.lang3.tuple.Pair, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Pair) obj);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            return null;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Pair pair) {
        return new CompareToBuilder().m163136g(mo163151b(), pair.mo163151b()).m163136g(mo163152c(), pair.mo163152c()).m163149u();
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo163151b();

    /* JADX INFO: renamed from: c */
    public abstract Object mo163152c();

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(getKey(), entry.getKey()) && Objects.equals(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return mo163151b();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return mo163152c();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return Objects.hashCode(getKey()) ^ Objects.hashCode(getValue());
    }

    public String toString() {
        return "(" + mo163151b() + ',' + mo163152c() + ')';
    }
}
