package com.google.android.exoplayer2.source;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class SpannedData<V> {

    /* JADX INFO: renamed from: c */
    private final Consumer f77292c;

    /* JADX INFO: renamed from: b */
    private final SparseArray f77291b = new SparseArray();

    /* JADX INFO: renamed from: a */
    private int f77290a = -1;

    public SpannedData(Consumer consumer) {
        this.f77292c = consumer;
    }

    /* JADX INFO: renamed from: a */
    public void m71018a(int i3, Object obj) {
        if (this.f77290a == -1) {
            Assertions.m73588g(this.f77291b.size() == 0);
            this.f77290a = 0;
        }
        if (this.f77291b.size() > 0) {
            SparseArray sparseArray = this.f77291b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            Assertions.m73582a(i3 >= iKeyAt);
            if (iKeyAt == i3) {
                Consumer consumer = this.f77292c;
                SparseArray sparseArray2 = this.f77291b;
                consumer.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f77291b.append(i3, obj);
    }

    /* JADX INFO: renamed from: b */
    public void m71019b() {
        for (int i3 = 0; i3 < this.f77291b.size(); i3++) {
            this.f77292c.accept(this.f77291b.valueAt(i3));
        }
        this.f77290a = -1;
        this.f77291b.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m71020c(int i3) {
        for (int size = this.f77291b.size() - 1; size >= 0 && i3 < this.f77291b.keyAt(size); size--) {
            this.f77292c.accept(this.f77291b.valueAt(size));
            this.f77291b.removeAt(size);
        }
        this.f77290a = this.f77291b.size() > 0 ? Math.min(this.f77290a, this.f77291b.size() - 1) : -1;
    }

    /* JADX INFO: renamed from: d */
    public void m71021d(int i3) {
        int i4 = 0;
        while (i4 < this.f77291b.size() - 1) {
            int i5 = i4 + 1;
            if (i3 < this.f77291b.keyAt(i5)) {
                return;
            }
            this.f77292c.accept(this.f77291b.valueAt(i4));
            this.f77291b.removeAt(i4);
            int i6 = this.f77290a;
            if (i6 > 0) {
                this.f77290a = i6 - 1;
            }
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: e */
    public Object m71022e(int i3) {
        if (this.f77290a == -1) {
            this.f77290a = 0;
        }
        while (true) {
            int i4 = this.f77290a;
            if (i4 <= 0 || i3 >= this.f77291b.keyAt(i4)) {
                break;
            }
            this.f77290a--;
        }
        while (this.f77290a < this.f77291b.size() - 1 && i3 >= this.f77291b.keyAt(this.f77290a + 1)) {
            this.f77290a++;
        }
        return this.f77291b.valueAt(this.f77290a);
    }

    /* JADX INFO: renamed from: f */
    public Object m71023f() {
        SparseArray sparseArray = this.f77291b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    public boolean m71024g() {
        return this.f77291b.size() == 0;
    }
}
