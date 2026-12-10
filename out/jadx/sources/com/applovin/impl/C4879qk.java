package com.applovin.impl;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.applovin.impl.qk */
/* JADX INFO: loaded from: classes11.dex */
final class C4879qk {

    /* JADX INFO: renamed from: c */
    private final InterfaceC4863q4 f57578c;

    /* JADX INFO: renamed from: b */
    private final SparseArray f57577b = new SparseArray();

    /* JADX INFO: renamed from: a */
    private int f57576a = -1;

    public C4879qk(InterfaceC4863q4 interfaceC4863q4) {
        this.f57578c = interfaceC4863q4;
    }

    /* JADX INFO: renamed from: a */
    public void m50873a() {
        for (int i3 = 0; i3 < this.f57577b.size(); i3++) {
            this.f57578c.accept(this.f57577b.valueAt(i3));
        }
        this.f57576a = -1;
        this.f57577b.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m50874a(int i3) {
        for (int size = this.f57577b.size() - 1; size >= 0 && i3 < this.f57577b.keyAt(size); size--) {
            this.f57578c.accept(this.f57577b.valueAt(size));
            this.f57577b.removeAt(size);
        }
        this.f57576a = this.f57577b.size() > 0 ? Math.min(this.f57576a, this.f57577b.size() - 1) : -1;
    }

    /* JADX INFO: renamed from: a */
    public void m50875a(int i3, Object obj) {
        if (this.f57576a == -1) {
            AbstractC4198b1.m46369b(this.f57577b.size() == 0);
            this.f57576a = 0;
        }
        if (this.f57577b.size() > 0) {
            SparseArray sparseArray = this.f57577b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            AbstractC4198b1.m46366a(i3 >= iKeyAt);
            if (iKeyAt == i3) {
                InterfaceC4863q4 interfaceC4863q4 = this.f57578c;
                SparseArray sparseArray2 = this.f57577b;
                interfaceC4863q4.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f57577b.append(i3, obj);
    }

    /* JADX INFO: renamed from: b */
    public Object m50876b() {
        SparseArray sparseArray = this.f57577b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: b */
    public void m50877b(int i3) {
        int i4 = 0;
        while (i4 < this.f57577b.size() - 1) {
            int i5 = i4 + 1;
            if (i3 < this.f57577b.keyAt(i5)) {
                return;
            }
            this.f57578c.accept(this.f57577b.valueAt(i4));
            this.f57577b.removeAt(i4);
            int i6 = this.f57576a;
            if (i6 > 0) {
                this.f57576a = i6 - 1;
            }
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: c */
    public Object m50878c(int i3) {
        if (this.f57576a == -1) {
            this.f57576a = 0;
        }
        while (true) {
            int i4 = this.f57576a;
            if (i4 <= 0 || i3 >= this.f57577b.keyAt(i4)) {
                break;
            }
            this.f57576a--;
        }
        while (this.f57576a < this.f57577b.size() - 1 && i3 >= this.f57577b.keyAt(this.f57576a + 1)) {
            this.f57576a++;
        }
        return this.f57577b.valueAt(this.f57576a);
    }

    /* JADX INFO: renamed from: c */
    public boolean m50879c() {
        return this.f57577b.size() == 0;
    }
}
