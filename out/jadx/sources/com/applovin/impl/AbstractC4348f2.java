package com.applovin.impl;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.applovin.impl.f2 */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC4348f2 implements InterfaceC4391g8 {

    /* JADX INFO: renamed from: a */
    protected final C4803oo f54360a;

    /* JADX INFO: renamed from: b */
    protected final int f54361b;

    /* JADX INFO: renamed from: c */
    protected final int[] f54362c;

    /* JADX INFO: renamed from: d */
    private final int f54363d;

    /* JADX INFO: renamed from: e */
    private final C4318e9[] f54364e;

    /* JADX INFO: renamed from: f */
    private final long[] f54365f;

    /* JADX INFO: renamed from: g */
    private int f54366g;

    public AbstractC4348f2(C4803oo c4803oo, int[] iArr, int i3) {
        int i4 = 0;
        AbstractC4198b1.m46369b(iArr.length > 0);
        this.f54363d = i3;
        this.f54360a = (C4803oo) AbstractC4198b1.m46363a(c4803oo);
        int length = iArr.length;
        this.f54361b = length;
        this.f54364e = new C4318e9[length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            this.f54364e[i5] = c4803oo.m50595a(iArr[i5]);
        }
        Arrays.sort(this.f54364e, new Comparator() { // from class: com.applovin.impl.gv
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC4348f2.m47757a((C4318e9) obj, (C4318e9) obj2);
            }
        });
        this.f54362c = new int[this.f54361b];
        while (true) {
            int i6 = this.f54361b;
            if (i4 >= i6) {
                this.f54365f = new long[i6];
                return;
            } else {
                this.f54362c[i4] = c4803oo.m50594a(this.f54364e[i4]);
                i4++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m47757a(C4318e9 c4318e9, C4318e9 c4318e10) {
        return c4318e10.f54142i - c4318e9.f54142i;
    }

    @Override // com.applovin.impl.InterfaceC5102so
    /* JADX INFO: renamed from: a */
    public final C4318e9 mo47759a(int i3) {
        return this.f54364e[i3];
    }

    @Override // com.applovin.impl.InterfaceC5102so
    /* JADX INFO: renamed from: a */
    public final C4803oo mo47760a() {
        return this.f54360a;
    }

    @Override // com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: a */
    public void mo47761a(float f3) {
    }

    @Override // com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo47762a(boolean z2) {
        AbstractC4812ox.m50620a(this, z2);
    }

    @Override // com.applovin.impl.InterfaceC5102so
    /* JADX INFO: renamed from: b */
    public final int mo47763b() {
        return this.f54362c.length;
    }

    @Override // com.applovin.impl.InterfaceC5102so
    /* JADX INFO: renamed from: b */
    public final int mo47764b(int i3) {
        return this.f54362c[i3];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC4348f2 abstractC4348f2 = (AbstractC4348f2) obj;
        return this.f54360a == abstractC4348f2.f54360a && Arrays.equals(this.f54362c, abstractC4348f2.f54362c);
    }

    @Override // com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: f */
    public void mo47765f() {
    }

    @Override // com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: g */
    public final C4318e9 mo47766g() {
        return this.f54364e[mo48215h()];
    }

    public int hashCode() {
        if (this.f54366g == 0) {
            this.f54366g = (System.identityHashCode(this.f54360a) * 31) + Arrays.hashCode(this.f54362c);
        }
        return this.f54366g;
    }

    @Override // com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: i */
    public void mo47767i() {
    }

    @Override // com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo47768j() {
        AbstractC4812ox.m50621b(this);
    }

    @Override // com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo47769k() {
        AbstractC4812ox.m50622c(this);
    }
}
