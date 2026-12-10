package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Fm */
/* JADX INFO: loaded from: classes13.dex */
public class C23476Fm implements InterfaceC23878Wh {

    /* JADX INFO: renamed from: a */
    public final int f163249a;

    /* JADX INFO: renamed from: b */
    public final int f163250b;

    /* JADX INFO: renamed from: c */
    public int f163251c = 0;

    public C23476Fm(int i3, int i4) {
        this.f163249a = i3;
        this.f163250b = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m144173a() {
        return this.f163250b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m144174b() {
        int i3 = this.f163251c;
        this.f163251c = i3 + 1;
        return i3 < this.f163249a;
    }

    /* JADX INFO: renamed from: c */
    public final void m144175c() {
        this.f163251c = 0;
    }
}
