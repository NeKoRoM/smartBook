package org.apache.commons.lang3.tuple;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.util.Objects;
import org.apache.commons.lang3.builder.CompareToBuilder;

/* JADX INFO: loaded from: classes9.dex */
public abstract class Triple<L, M, R> implements Comparable<Triple<L, M, R>>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final Triple[] f185934b = new TripleAdapter[0];

    /* JADX INFO: loaded from: classes3.dex */
    private static final class TripleAdapter<L, M, R> extends Triple<L, M, R> {
        @Override // org.apache.commons.lang3.tuple.Triple
        /* JADX INFO: renamed from: b */
        public Object mo163592b() {
            return null;
        }

        @Override // org.apache.commons.lang3.tuple.Triple
        /* JADX INFO: renamed from: c */
        public Object mo163593c() {
            return null;
        }

        @Override // org.apache.commons.lang3.tuple.Triple, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Triple) obj);
        }

        @Override // org.apache.commons.lang3.tuple.Triple
        /* JADX INFO: renamed from: d */
        public Object mo163594d() {
            return null;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Triple triple) {
        return new CompareToBuilder().m163136g(mo163592b(), triple.mo163592b()).m163136g(mo163593c(), triple.mo163593c()).m163136g(mo163594d(), triple.mo163594d()).m163149u();
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo163592b();

    /* JADX INFO: renamed from: c */
    public abstract Object mo163593c();

    /* JADX INFO: renamed from: d */
    public abstract Object mo163594d();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        return Objects.equals(mo163592b(), triple.mo163592b()) && Objects.equals(mo163593c(), triple.mo163593c()) && Objects.equals(mo163594d(), triple.mo163594d());
    }

    public int hashCode() {
        return (Objects.hashCode(mo163592b()) ^ Objects.hashCode(mo163593c())) ^ Objects.hashCode(mo163594d());
    }

    public String toString() {
        return "(" + mo163592b() + StringUtils.COMMA + mo163593c() + StringUtils.COMMA + mo163594d() + ")";
    }
}
