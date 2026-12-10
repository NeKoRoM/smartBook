package com.google.common.util.concurrent;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
public class AtomicDouble extends Number implements Serializable {

    /* JADX INFO: renamed from: b */
    private transient AtomicLong f88346b;

    /* JADX INFO: renamed from: a */
    public final double m82012a() {
        return Double.longBitsToDouble(this.f88346b.get());
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return m82012a();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) m82012a();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) m82012a();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) m82012a();
    }

    public String toString() {
        return Double.toString(m82012a());
    }
}
