package com.apm.insight.p032j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3981p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.apm.insight.j.d */
/* JADX INFO: loaded from: classes10.dex */
public final class C3951d {

    /* JADX INFO: renamed from: a */
    private List<AbstractRunnableC3948a> f52147a = new ArrayList(3);

    private C3951d(Handler handler, Context context) {
        if (C3966a.m44901b(context)) {
            this.f52147a.add(new C3950c(handler, 0L, 15000L));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3951d m44781a(Handler handler, Context context) {
        return new C3951d(handler, context);
    }

    /* JADX INFO: renamed from: a */
    public void m44782a() {
        C3981p.m45041a((Object) ("[ScheduleTaskManager] execute, task size=" + this.f52147a.size()));
        Iterator<AbstractRunnableC3948a> it = this.f52147a.iterator();
        while (it.hasNext()) {
            try {
                it.next().m44776a();
            } catch (Throwable unused) {
            }
        }
    }
}
