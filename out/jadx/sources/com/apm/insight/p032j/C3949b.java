package com.apm.insight.p032j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.C3944i;
import com.apm.insight.entity.C3927b;
import com.apm.insight.runtime.C4014d;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.C4029s;
import java.util.Map;

/* JADX INFO: renamed from: com.apm.insight.j.b */
/* JADX INFO: loaded from: classes8.dex */
public class C3949b extends AbstractRunnableC3948a {

    /* JADX INFO: renamed from: b */
    private static Runnable f52145b = new Runnable() { // from class: com.apm.insight.j.b.1
        @Override // java.lang.Runnable
        public void run() {
            C4026p.m45415b().m45464a().removeCallbacks(this);
            C4026p.m45415b().m45466a(new C3949b(C4026p.m45415b().m45464a(), 0L, 30000L, C3944i.m44756g()));
        }
    };

    /* JADX INFO: renamed from: a */
    private Context f52146a;

    public C3949b(Handler handler, long j3, long j4, Context context) {
        super(handler, j3, j4);
        this.f52146a = context;
    }

    /* JADX INFO: renamed from: d */
    public static void m44780d() {
        C4026p.m45415b().m45467a(f52145b, 100L);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #0 {all -> 0x0029, blocks: (B:6:0x0010, B:8:0x0016, B:9:0x001e), top: B:13:0x0010 }] */
    @Override // java.lang.Runnable
    public void run() {
        Map<String, Object> commonParams;
        try {
            commonParams = C3944i.m44736a().m45319c().getCommonParams();
        } catch (Throwable unused) {
            commonParams = null;
        }
        if (commonParams != null) {
            try {
                if (C4014d.m45316a(commonParams)) {
                    m44777a(m44779c());
                } else {
                    C4029s.m45427a().m45438a(commonParams, C3927b.m44626b());
                }
            } catch (Throwable unused2) {
            }
        } else {
            C4029s.m45427a().m45438a(commonParams, C3927b.m44626b());
        }
    }
}
