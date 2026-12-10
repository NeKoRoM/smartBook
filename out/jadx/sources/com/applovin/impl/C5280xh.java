package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;

/* JADX INFO: renamed from: com.applovin.impl.xh */
/* JADX INFO: loaded from: classes13.dex */
public class C5280xh extends C4245cc {

    /* JADX INFO: renamed from: n */
    private final AbstractC4123a4.a f60441n;

    /* JADX INFO: renamed from: o */
    private final Context f60442o;

    /* JADX INFO: renamed from: p */
    private final boolean f60443p;

    public C5280xh(AbstractC4123a4.a aVar, boolean z2, Context context) {
        super(C4245cc.c.RIGHT_DETAIL);
        this.f60441n = aVar;
        this.f60442o = context;
        this.f53577c = new SpannedString(aVar.m45768a());
        this.f60443p = z2;
    }

    @Override // com.applovin.impl.C4245cc
    /* JADX INFO: renamed from: f */
    public SpannedString mo46818f() {
        return new SpannedString(this.f60441n.m45769a(this.f60442o));
    }

    @Override // com.applovin.impl.C4245cc
    /* JADX INFO: renamed from: o */
    public boolean mo46575o() {
        return false;
    }

    @Override // com.applovin.impl.C4245cc
    /* JADX INFO: renamed from: p */
    public boolean mo46825p() {
        Boolean boolM45770b = this.f60441n.m45770b(this.f60442o);
        if (boolM45770b != null) {
            return boolM45770b.equals(Boolean.valueOf(this.f60443p));
        }
        return false;
    }
}
