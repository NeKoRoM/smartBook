package com.apm.insight.runtime.p035a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.Header;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3983r;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.a */
/* JADX INFO: loaded from: classes5.dex */
class C4000a extends AbstractC4002c {
    C4000a(Context context, C4001b c4001b, C4003d c4003d) {
        super(CrashType.ANR, context, c4001b, c4003d);
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: a */
    public C3926a mo45223a(C3926a c3926a) {
        C3926a c3926aMo45223a = super.mo45223a(c3926a);
        Header headerM44555a = Header.m44555a(this.f52352b);
        Header.m44557a(headerM44555a);
        Header.m44560b(headerM44555a);
        headerM44555a.m44575c();
        headerM44555a.m44576d();
        headerM44555a.m44577e();
        c3926aMo45223a.m44592a(headerM44555a);
        c3926aMo45223a.m44599a("process_name", (Object) C3966a.m44902c(this.f52352b));
        C3983r.m45055a(c3926aMo45223a, headerM44555a, this.f52351a);
        return c3926aMo45223a;
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: a */
    protected boolean mo45224a() {
        return true;
    }
}
