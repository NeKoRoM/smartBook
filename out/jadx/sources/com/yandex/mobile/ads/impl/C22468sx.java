package com.yandex.mobile.ads.impl;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sx */
/* JADX INFO: loaded from: classes7.dex */
public final class C22468sx implements al1 {

    /* JADX INFO: renamed from: a */
    private int f158511a;

    /* JADX INFO: renamed from: b */
    private int f158512b;

    /* JADX INFO: renamed from: c */
    private final int f158513c;

    /* JADX INFO: renamed from: d */
    private final float f158514d;

    public C22468sx() {
        this(1.0f, 2500, 1);
    }

    public C22468sx(float f3, int i3, int i4) {
        this.f158511a = i3;
        this.f158513c = i4;
        this.f158514d = f3;
    }

    @Override // com.yandex.mobile.ads.impl.al1
    /* JADX INFO: renamed from: a */
    public final int mo134012a() {
        return this.f158511a;
    }

    @Override // com.yandex.mobile.ads.impl.al1
    /* JADX INFO: renamed from: a */
    public final void mo134013a(sa2 sa2Var) throws sa2 {
        int i3 = this.f158512b + 1;
        this.f158512b = i3;
        int i4 = this.f158511a;
        this.f158511a = i4 + ((int) (i4 * this.f158514d));
        if (i3 > this.f158513c) {
            throw sa2Var;
        }
    }

    @Override // com.yandex.mobile.ads.impl.al1
    /* JADX INFO: renamed from: b */
    public final int mo134014b() {
        return this.f158512b;
    }
}
