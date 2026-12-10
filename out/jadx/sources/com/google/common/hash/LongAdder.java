package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
@ElementTypesAreNonnullByDefault
final class LongAdder extends Striped64 implements Serializable, LongAddable {
    /* JADX INFO: renamed from: c */
    public long m81481c() {
        long j3 = this.f87754c;
        Striped64.Cell[] cellArr = this.f87753b;
        if (cellArr != null) {
            for (Striped64.Cell cell : cellArr) {
                if (cell != null) {
                    j3 += cell.f87758a;
                }
            }
        }
        return j3;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return m81481c();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return m81481c();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) m81481c();
    }

    @Override // java.lang.Number
    public long longValue() {
        return m81481c();
    }

    public String toString() {
        return Long.toString(m81481c());
    }
}
