package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: com.applovin.impl.ik */
/* JADX INFO: loaded from: classes14.dex */
public class C4477ik {

    /* JADX INFO: renamed from: h */
    private static final Comparator f55263h = new Comparator() { // from class: com.applovin.impl.ly
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C4477ik.m48830a((C4477ik.b) obj, (C4477ik.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Comparator f55264i = new Comparator() { // from class: com.applovin.impl.my
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C4477ik.m48832b((C4477ik.b) obj, (C4477ik.b) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f55265a;

    /* JADX INFO: renamed from: e */
    private int f55269e;

    /* JADX INFO: renamed from: f */
    private int f55270f;

    /* JADX INFO: renamed from: g */
    private int f55271g;

    /* JADX INFO: renamed from: c */
    private final b[] f55267c = new b[5];

    /* JADX INFO: renamed from: b */
    private final ArrayList f55266b = new ArrayList();

    /* JADX INFO: renamed from: d */
    private int f55268d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.ik$b */
    static class b {

        /* JADX INFO: renamed from: a */
        public int f55272a;

        /* JADX INFO: renamed from: b */
        public int f55273b;

        /* JADX INFO: renamed from: c */
        public float f55274c;

        private b() {
        }
    }

    public C4477ik(int i3) {
        this.f55265a = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m48830a(b bVar, b bVar2) {
        return bVar.f55272a - bVar2.f55272a;
    }

    /* JADX INFO: renamed from: a */
    private void m48831a() {
        if (this.f55268d != 1) {
            Collections.sort(this.f55266b, f55263h);
            this.f55268d = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m48832b(b bVar, b bVar2) {
        return Float.compare(bVar.f55274c, bVar2.f55274c);
    }

    /* JADX INFO: renamed from: b */
    private void m48833b() {
        if (this.f55268d != 0) {
            Collections.sort(this.f55266b, f55264i);
            this.f55268d = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public float m48836a(float f3) {
        m48833b();
        float f4 = f3 * this.f55270f;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f55266b.size(); i4++) {
            b bVar = (b) this.f55266b.get(i4);
            i3 += bVar.f55273b;
            if (i3 >= f4) {
                return bVar.f55274c;
            }
        }
        if (this.f55266b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.f55266b;
        return ((b) arrayList.get(arrayList.size() - 1)).f55274c;
    }

    /* JADX INFO: renamed from: a */
    public void m48837a(int i3, float f3) {
        b bVar;
        m48831a();
        int i4 = this.f55271g;
        if (i4 > 0) {
            b[] bVarArr = this.f55267c;
            int i5 = i4 - 1;
            this.f55271g = i5;
            bVar = bVarArr[i5];
        } else {
            bVar = new b();
        }
        int i6 = this.f55269e;
        this.f55269e = i6 + 1;
        bVar.f55272a = i6;
        bVar.f55273b = i3;
        bVar.f55274c = f3;
        this.f55266b.add(bVar);
        this.f55270f += i3;
        while (true) {
            int i7 = this.f55270f;
            int i8 = this.f55265a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            b bVar2 = (b) this.f55266b.get(0);
            int i10 = bVar2.f55273b;
            if (i10 <= i9) {
                this.f55270f -= i10;
                this.f55266b.remove(0);
                int i11 = this.f55271g;
                if (i11 < 5) {
                    b[] bVarArr2 = this.f55267c;
                    this.f55271g = i11 + 1;
                    bVarArr2[i11] = bVar2;
                }
            } else {
                bVar2.f55273b = i10 - i9;
                this.f55270f -= i9;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m48838c() {
        this.f55266b.clear();
        this.f55268d = -1;
        this.f55269e = 0;
        this.f55270f = 0;
    }
}
