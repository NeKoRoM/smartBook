package com.apm.insight.runtime.p035a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.Header;
import com.apm.insight.p034l.C3983r;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.i */
/* JADX INFO: loaded from: classes14.dex */
public class C4008i extends AbstractC4002c {
    C4008i(Context context, C4001b c4001b, C4003d c4003d) {
        super(CrashType.ENSURE, context, c4001b, c4003d);
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: a */
    public C3926a mo45223a(C3926a c3926a) {
        C3926a c3926aMo45223a = super.mo45223a(c3926a);
        m45291g(c3926aMo45223a);
        C3983r.m45055a(c3926aMo45223a, (Header) null, this.f52351a);
        return c3926aMo45223a;
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: a */
    protected boolean mo45224a() {
        return false;
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: c */
    protected boolean mo45286c() {
        return false;
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: d */
    protected boolean mo45288d() {
        return false;
    }
}
