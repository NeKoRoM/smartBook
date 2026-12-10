package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.si */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22448si implements o30 {

    /* JADX INFO: renamed from: a */
    protected final ry1 f158368a;

    /* JADX INFO: renamed from: b */
    protected final int f158369b;

    /* JADX INFO: renamed from: c */
    protected final int[] f158370c;

    /* JADX INFO: renamed from: d */
    private final k80[] f158371d;

    /* JADX INFO: renamed from: e */
    private int f158372e;

    public AbstractC22448si(ry1 ry1Var, int[] iArr) {
        int i3 = 0;
        C21988le.m138532b(iArr.length > 0);
        this.f158368a = (ry1) C21988le.m138527a(ry1Var);
        int length = iArr.length;
        this.f158369b = length;
        this.f158371d = new k80[length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            this.f158371d[i4] = ry1Var.m140585a(iArr[i4]);
        }
        Arrays.sort(this.f158371d, new Comparator() { // from class: com.yandex.mobile.ads.impl.ws2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC22448si.m140742a((k80) obj, (k80) obj2);
            }
        });
        this.f158370c = new int[this.f158369b];
        while (true) {
            int i5 = this.f158369b;
            if (i3 >= i5) {
                long[] jArr = new long[i5];
                return;
            } else {
                this.f158370c[i3] = ry1Var.m140584a(this.f158371d[i3]);
                i3++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m140742a(k80 k80Var, k80 k80Var2) {
        return k80Var2.f154451i - k80Var.f154451i;
    }

    @Override // com.yandex.mobile.ads.impl.vy1
    /* JADX INFO: renamed from: a */
    public final k80 mo140744a(int i3) {
        return this.f158371d[i3];
    }

    @Override // com.yandex.mobile.ads.impl.vy1
    /* JADX INFO: renamed from: a */
    public final ry1 mo140745a() {
        return this.f158368a;
    }

    @Override // com.yandex.mobile.ads.impl.o30
    /* JADX INFO: renamed from: a */
    public void mo139342a(float f3) {
    }

    @Override // com.yandex.mobile.ads.impl.o30
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo139343a(boolean z2) {
        wo2.m142480a(this, z2);
    }

    @Override // com.yandex.mobile.ads.impl.vy1
    /* JADX INFO: renamed from: b */
    public final int mo140746b() {
        return this.f158370c.length;
    }

    @Override // com.yandex.mobile.ads.impl.vy1
    /* JADX INFO: renamed from: b */
    public final int mo140747b(int i3) {
        return this.f158370c[i3];
    }

    @Override // com.yandex.mobile.ads.impl.vy1
    /* JADX INFO: renamed from: c */
    public final int mo140748c(int i3) {
        for (int i4 = 0; i4 < this.f158369b; i4++) {
            if (this.f158370c[i4] == i3) {
                return i4;
            }
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.o30
    /* JADX INFO: renamed from: c */
    public void mo139344c() {
    }

    @Override // com.yandex.mobile.ads.impl.o30
    /* JADX INFO: renamed from: d */
    public void mo139345d() {
    }

    @Override // com.yandex.mobile.ads.impl.o30
    /* JADX INFO: renamed from: e */
    public final k80 mo139346e() {
        return this.f158371d[0];
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC22448si abstractC22448si = (AbstractC22448si) obj;
        return this.f158368a == abstractC22448si.f158368a && Arrays.equals(this.f158370c, abstractC22448si.f158370c);
    }

    @Override // com.yandex.mobile.ads.impl.o30
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo139347f() {
        wo2.m142481b(this);
    }

    @Override // com.yandex.mobile.ads.impl.o30
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void mo139348g() {
        wo2.m142482c(this);
    }

    public final int hashCode() {
        if (this.f158372e == 0) {
            this.f158372e = Arrays.hashCode(this.f158370c) + (System.identityHashCode(this.f158368a) * 31);
        }
        return this.f158372e;
    }
}
