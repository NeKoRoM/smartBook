package com.apm.insight.p032j;

import android.os.Handler;
import android.text.TextUtils;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3981p;

/* JADX INFO: renamed from: com.apm.insight.j.c */
/* JADX INFO: loaded from: classes5.dex */
public class C3950c extends AbstractRunnableC3948a {
    C3950c(Handler handler, long j3, long j4) {
        super(handler, j3, j4);
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (C3944i.m44749c().m45457b()) {
            return;
        }
        String strM45320d = C3944i.m44736a().m45320d();
        if (TextUtils.isEmpty(strM45320d) || "0".equals(strM45320d)) {
            m44777a(m44779c());
            str = "[DeviceIdTask] did is null, continue check.";
        } else {
            C3944i.m44749c().m45456a(strM45320d);
            str = "[DeviceIdTask] did is " + strM45320d;
        }
        C3981p.m45041a((Object) str);
    }
}
