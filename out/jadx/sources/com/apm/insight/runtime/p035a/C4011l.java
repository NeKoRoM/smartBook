package com.apm.insight.runtime.p035a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.C3992b;
import com.apm.insight.p034l.C3983r;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.l */
/* JADX INFO: loaded from: classes5.dex */
class C4011l extends AbstractC4002c {
    C4011l(Context context, C4001b c4001b, C4003d c4003d) {
        super(CrashType.NATIVE, context, c4001b, c4003d);
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: a */
    public C3926a mo45281a(int i3, C3926a c3926a) {
        C3926a c3926aMo45281a = super.mo45281a(i3, c3926a);
        if (i3 == 0) {
            Header headerM44555a = Header.m44555a(this.f52352b);
            headerM44555a.m44575c();
            c3926aMo45281a.m44592a(headerM44555a);
            C3983r.m45055a(c3926aMo45281a, headerM44555a, this.f52351a);
        } else if (i3 == 1) {
            Header headerM44614i = c3926aMo45281a.m44614i();
            headerM44614i.m44576d();
            headerM44614i.m44577e();
        } else if (i3 == 2) {
            Header.m44557a(c3926aMo45281a.m44614i());
        }
        return c3926aMo45281a;
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: a */
    protected boolean mo45224a() {
        return false;
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: b */
    public int mo45283b() {
        return C3992b.m45145a();
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: d */
    protected boolean mo45288d() {
        return false;
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: h */
    protected void mo45292h(C3926a c3926a) {
    }
}
