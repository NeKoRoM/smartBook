package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes2.dex */
public class HashCodeBuilder implements Builder<Integer> {

    /* JADX INFO: renamed from: c */
    private static final ThreadLocal f185568c = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    private int f185569b;

    /* JADX INFO: renamed from: a */
    public int m163188a() {
        return this.f185569b;
    }

    public int hashCode() {
        return m163188a();
    }
}
