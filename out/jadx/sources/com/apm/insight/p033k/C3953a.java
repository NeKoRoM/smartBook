package com.apm.insight.p033k;

import androidx.annotation.Nullable;
import com.apm.insight.C3944i;
import com.apm.insight.entity.C3927b;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3980o;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.C4031u;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.k.a */
/* JADX INFO: loaded from: classes11.dex */
public class C3953a {

    /* JADX INFO: renamed from: a */
    private static Runnable f52148a = new Runnable() { // from class: com.apm.insight.k.a.1
        @Override // java.lang.Runnable
        public void run() {
            C4031u c4031uM45415b;
            Runnable runnable;
            long j3;
            if (C3980o.m45039b(C3944i.m44756g())) {
                C3953a.m44793i();
            }
            if (C3953a.f52149b > 0) {
                if (C3966a.m44901b(C3944i.m44756g())) {
                    c4031uM45415b = C4026p.m45415b();
                    runnable = C3953a.f52148a;
                    j3 = 15000;
                } else {
                    c4031uM45415b = C4026p.m45415b();
                    runnable = C3953a.f52148a;
                    j3 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                }
                c4031uM45415b.m45467a(runnable, j3);
            }
        }
    };

    /* JADX INFO: renamed from: b */
    private static int f52149b = 0;

    /* JADX INFO: renamed from: a */
    public static void m44785a() {
        f52149b = 40;
        C4026p.m45415b().m45466a(f52148a);
    }

    /* JADX INFO: renamed from: b */
    public static void m44786b() {
        if (!C3963k.m44882b()) {
            C3963k.m44883c();
        }
        if (C3980o.m45039b(C3944i.m44756g()) && C3963k.m44881a(false)) {
            m44793i();
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m44787c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m44788d() {
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    private static byte[] m44792h() {
        try {
            return C3957e.m44840a(C3944i.m44758i().getConfigUrl(), (Map<String, String>) null, C3927b.m44616a().toString().getBytes());
        } catch (Throwable th) {
            C3981p.m45046a(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static synchronized void m44793i() {
        try {
            int i3 = f52149b;
            if (i3 > 0) {
                f52149b = i3 - 1;
            }
            C3981p.m45041a((Object) "try fetchApmConfig");
            if (C3966a.m44901b(C3944i.m44756g())) {
                JSONArray jSONArrayOptJSONArray = null;
                try {
                    byte[] bArrM44792h = m44792h();
                    if (bArrM44792h != null) {
                        jSONArrayOptJSONArray = new JSONObject(new String(bArrM44792h)).optJSONArray("data");
                    }
                } catch (Throwable th) {
                    C3981p.m45045a("npth", th);
                }
                C3981p.m45041a((Object) ("after fetchApmConfig net " + jSONArrayOptJSONArray));
                if (jSONArrayOptJSONArray != null) {
                    C3999a.m45208a(jSONArrayOptJSONArray, true);
                    f52149b = 0;
                } else {
                    f52149b -= 10;
                }
            } else {
                C3963k.m44883c();
                if (C3963k.m44880a()) {
                    f52149b = 0;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
