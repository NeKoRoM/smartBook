package org.apache.commons.lang3.tuple;

/* JADX INFO: loaded from: classes8.dex */
public class MutablePair<L, R> extends Pair<L, R> {

    /* JADX INFO: renamed from: f */
    public static final MutablePair[] f185926f = new MutablePair[0];

    /* JADX INFO: renamed from: c */
    public Object f185927c;

    /* JADX INFO: renamed from: d */
    public Object f185928d;

    @Override // org.apache.commons.lang3.tuple.Pair
    /* JADX INFO: renamed from: b */
    public Object mo163151b() {
        return this.f185927c;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    /* JADX INFO: renamed from: c */
    public Object mo163152c() {
        return this.f185928d;
    }

    /* JADX INFO: renamed from: d */
    public void m163595d(Object obj) {
        this.f185928d = obj;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        Object objMo163152c = mo163152c();
        m163595d(obj);
        return objMo163152c;
    }
}
