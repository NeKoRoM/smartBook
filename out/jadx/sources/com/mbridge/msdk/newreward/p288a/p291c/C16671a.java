package com.mbridge.msdk.newreward.p288a.p291c;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.c.a */
/* JADX INFO: loaded from: classes3.dex */
public class C16671a {

    /* JADX INFO: renamed from: a */
    private static volatile C16671a f124347a;

    /* JADX INFO: renamed from: b */
    private Map<String, c> f124348b;

    /* JADX INFO: renamed from: c */
    private Handler f124349c;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.c.a$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo113633a(String str, long j3);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.c.a$b */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final String f124350a;

        /* JADX INFO: renamed from: b */
        private final long f124351b;

        /* JADX INFO: renamed from: c */
        private boolean f124352c;

        public b(String str, long j3) {
            this.f124350a = str;
            this.f124351b = j3;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.c.a$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final b f124353a;

        /* JADX INFO: renamed from: b */
        private final a f124354b;

        public c(b bVar, a aVar) {
            this.f124353a = bVar;
            this.f124354b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar;
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("MBridgeTimer", "TimerTask run taskID: " + this.f124353a.f124350a + " isStop: " + this.f124353a.f124352c);
            }
            if (this.f124353a.f124352c || (aVar = this.f124354b) == null) {
                return;
            }
            try {
                aVar.mo113633a(this.f124353a.f124350a, this.f124353a.f124351b);
            } catch (Exception unused) {
            }
        }
    }

    public C16671a() {
        HandlerThread handlerThread = new HandlerThread("MBridgeTimerThread");
        handlerThread.start();
        this.f124349c = new Handler(handlerThread.getLooper());
        this.f124348b = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C16671a m113630a() {
        if (f124347a == null) {
            synchronized (C16671a.class) {
                try {
                    if (f124347a == null) {
                        f124347a = new C16671a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f124347a;
    }

    /* JADX INFO: renamed from: a */
    public final void m113631a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c cVarRemove = this.f124348b.remove(str);
        if (MBridgeConstans.DEBUG) {
            C16489af.m112964a("MBridgeTimer", "stopTimer taskID: " + str);
        }
        if (cVarRemove != null) {
            cVarRemove.f124353a.f124352c = true;
            this.f124349c.removeCallbacks(cVarRemove);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113632a(String str, long j3, a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (MBridgeConstans.DEBUG) {
            C16489af.m112964a("MBridgeTimer", "startTimer taskID: " + str + " timeout: " + j3);
        }
        if (this.f124348b.containsKey(str)) {
            return;
        }
        c cVar = new c(new b(str, j3), aVar);
        this.f124348b.put(str, cVar);
        this.f124349c.postDelayed(cVar, j3);
    }
}
