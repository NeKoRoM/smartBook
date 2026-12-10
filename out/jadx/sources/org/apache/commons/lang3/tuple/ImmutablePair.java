package org.apache.commons.lang3.tuple;

/* JADX INFO: loaded from: classes11.dex */
public final class ImmutablePair<L, R> extends Pair<L, R> {

    /* JADX INFO: renamed from: f */
    public static final ImmutablePair[] f185917f = new ImmutablePair[0];

    /* JADX INFO: renamed from: g */
    private static final ImmutablePair f185918g = m163590d(null, null);

    /* JADX INFO: renamed from: c */
    public final Object f185919c;

    /* JADX INFO: renamed from: d */
    public final Object f185920d;

    public ImmutablePair(Object obj, Object obj2) {
        this.f185919c = obj;
        this.f185920d = obj2;
    }

    /* JADX INFO: renamed from: d */
    public static ImmutablePair m163590d(Object obj, Object obj2) {
        return new ImmutablePair(obj, obj2);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    /* JADX INFO: renamed from: b */
    public Object mo163151b() {
        return this.f185919c;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    /* JADX INFO: renamed from: c */
    public Object mo163152c() {
        return this.f185920d;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
