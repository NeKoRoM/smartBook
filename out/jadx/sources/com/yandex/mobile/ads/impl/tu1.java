package com.yandex.mobile.ads.impl;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes6.dex */
final class tu1<V> {

    /* JADX INFO: renamed from: c */
    private final InterfaceC22082mp<V> f158956c;

    /* JADX INFO: renamed from: b */
    private final SparseArray<V> f158955b = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    private int f158954a = -1;

    public tu1(InterfaceC22082mp<V> interfaceC22082mp) {
        this.f158956c = interfaceC22082mp;
    }

    /* JADX INFO: renamed from: a */
    public final void m141190a() {
        for (int i3 = 0; i3 < this.f158955b.size(); i3++) {
            this.f158956c.mo116240a(this.f158955b.valueAt(i3));
        }
        this.f158954a = -1;
        this.f158955b.clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m141191a(int i3) {
        int i4 = 0;
        while (i4 < this.f158955b.size() - 1) {
            int i5 = i4 + 1;
            if (i3 < this.f158955b.keyAt(i5)) {
                return;
            }
            this.f158956c.mo116240a(this.f158955b.valueAt(i4));
            this.f158955b.removeAt(i4);
            int i6 = this.f158954a;
            if (i6 > 0) {
                this.f158954a = i6 - 1;
            }
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141192a(int i3, V v2) {
        if (this.f158954a == -1) {
            if (this.f158955b.size() != 0) {
                throw new IllegalStateException();
            }
            this.f158954a = 0;
        }
        if (this.f158955b.size() > 0) {
            SparseArray<V> sparseArray = this.f158955b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            if (i3 < iKeyAt) {
                throw new IllegalArgumentException();
            }
            if (iKeyAt == i3) {
                InterfaceC22082mp<V> interfaceC22082mp = this.f158956c;
                SparseArray<V> sparseArray2 = this.f158955b;
                interfaceC22082mp.mo116240a(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f158955b.append(i3, v2);
    }

    /* JADX INFO: renamed from: b */
    public final V m141193b() {
        SparseArray<V> sparseArray = this.f158955b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: b */
    public final V m141194b(int i3) {
        if (this.f158954a == -1) {
            this.f158954a = 0;
        }
        while (true) {
            int i4 = this.f158954a;
            if (i4 <= 0 || i3 >= this.f158955b.keyAt(i4)) {
                break;
            }
            this.f158954a--;
        }
        while (this.f158954a < this.f158955b.size() - 1 && i3 >= this.f158955b.keyAt(this.f158954a + 1)) {
            this.f158954a++;
        }
        return this.f158955b.valueAt(this.f158954a);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m141195c() {
        return this.f158955b.size() == 0;
    }
}
