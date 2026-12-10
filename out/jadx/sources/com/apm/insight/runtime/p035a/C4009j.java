package com.apm.insight.runtime.p035a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.Header;
import com.apm.insight.p034l.C3983r;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.j */
/* JADX INFO: loaded from: classes13.dex */
class C4009j extends AbstractC4002c {
    C4009j(Context context, C4001b c4001b, C4003d c4003d) {
        super(CrashType.JAVA, context, c4001b, c4003d);
    }

    @Override // com.apm.insight.runtime.p035a.AbstractC4002c
    /* JADX INFO: renamed from: a */
    public C3926a mo45281a(int i3, C3926a c3926a) {
        C3926a c3926aMo45281a = super.mo45281a(i3, c3926a);
        if (i3 == 0) {
            c3926aMo45281a.m44599a("app_count", (Object) 1);
            c3926aMo45281a.m44599a("magic_tag", "ss_app_log");
            m45291g(c3926aMo45281a);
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
        } else if (i3 == 5) {
            Header.m44560b(c3926aMo45281a.m44614i());
        }
        return c3926aMo45281a;
    }
}
