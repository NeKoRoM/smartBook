package com.apm.insight.runtime.p035a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.Header;
import com.apm.insight.p031i.C3945a;
import com.apm.insight.p034l.C3983r;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.k */
/* JADX INFO: loaded from: classes11.dex */
class C4010k extends AbstractC4002c {
    C4010k(Context context, C4001b c4001b, C4003d c4003d) {
        super(CrashType.LAUNCH, context, c4001b, c4003d);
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
            try {
                c3926aMo45281a.m44614i().m44578f().put("launch_did", C3945a.m44771a(this.f52352b));
            } catch (Throwable unused) {
            }
        } else if (i3 == 5) {
            Header.m44560b(c3926aMo45281a.m44614i());
        }
        return c3926aMo45281a;
    }
}
