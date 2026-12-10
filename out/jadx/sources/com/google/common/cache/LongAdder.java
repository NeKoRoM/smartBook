package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class LongAdder extends Striped64 implements Serializable, LongAddable {
    @Override // com.google.common.cache.LongAddable
    /* JADX INFO: renamed from: a */
    public void mo79576a(long j3) {
        int length;
        Striped64.Cell cell;
        Striped64.Cell[] cellArr = this.f86347b;
        if (cellArr == null) {
            long j4 = this.f86348c;
            if (m79588d(j4, j4 + j3)) {
                return;
            }
        }
        int[] iArr = (int[]) Striped64.f86341f.get();
        boolean zM79592a = true;
        if (iArr != null && cellArr != null && (length = cellArr.length) >= 1 && (cell = cellArr[(length - 1) & iArr[0]]) != null) {
            long j5 = cell.f86352a;
            zM79592a = cell.m79592a(j5, j5 + j3);
            if (zM79592a) {
                return;
            }
        }
        m79590i(j3, iArr, zM79592a);
    }

    @Override // com.google.common.cache.LongAddable
    /* JADX INFO: renamed from: b */
    public void mo79577b() {
        mo79576a(1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return m79582j();
    }

    @Override // com.google.common.cache.Striped64
    /* JADX INFO: renamed from: f */
    final long mo79581f(long j3, long j4) {
        return j3 + j4;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return m79582j();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) m79582j();
    }

    /* JADX INFO: renamed from: j */
    public long m79582j() {
        long j3 = this.f86348c;
        Striped64.Cell[] cellArr = this.f86347b;
        if (cellArr != null) {
            for (Striped64.Cell cell : cellArr) {
                if (cell != null) {
                    j3 += cell.f86352a;
                }
            }
        }
        return j3;
    }

    @Override // java.lang.Number
    public long longValue() {
        return m79582j();
    }

    public String toString() {
        return Long.toString(m79582j());
    }
}
