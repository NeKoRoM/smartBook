package org.apache.commons.lang3.tuple;

/* JADX INFO: loaded from: classes6.dex */
public final class ImmutableTriple<L, M, R> extends Triple<L, M, R> {

    /* JADX INFO: renamed from: g */
    public static final ImmutableTriple[] f185921g = new ImmutableTriple[0];

    /* JADX INFO: renamed from: h */
    private static final ImmutableTriple f185922h = m163591e(null, null, null);

    /* JADX INFO: renamed from: c */
    public final Object f185923c;

    /* JADX INFO: renamed from: d */
    public final Object f185924d;

    /* JADX INFO: renamed from: f */
    public final Object f185925f;

    public ImmutableTriple(Object obj, Object obj2, Object obj3) {
        this.f185923c = obj;
        this.f185924d = obj2;
        this.f185925f = obj3;
    }

    /* JADX INFO: renamed from: e */
    public static ImmutableTriple m163591e(Object obj, Object obj2, Object obj3) {
        return new ImmutableTriple(obj, obj2, obj3);
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    /* JADX INFO: renamed from: b */
    public Object mo163592b() {
        return this.f185923c;
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    /* JADX INFO: renamed from: c */
    public Object mo163593c() {
        return this.f185924d;
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    /* JADX INFO: renamed from: d */
    public Object mo163594d() {
        return this.f185925f;
    }
}
