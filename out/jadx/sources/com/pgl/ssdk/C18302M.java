package com.pgl.ssdk;

import android.os.HandlerThread;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.pgl.ssdk.M */
/* JADX INFO: loaded from: classes12.dex */
public class C18302M {

    /* JADX INFO: renamed from: a */
    private final C18305P<HandlerC18303N> f130466a;

    /* JADX INFO: renamed from: b */
    private HandlerC18306Q f130467b;

    /* JADX INFO: renamed from: com.pgl.ssdk.M$b */
    /* JADX INFO: loaded from: classes5.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        private static final C18302M f130468a = new C18302M();
    }

    private C18302M() {
        this.f130466a = C18305P.m119238a(2);
    }

    /* JADX INFO: renamed from: a */
    public static C18302M m119232a() {
        return b.f130468a;
    }

    /* JADX INFO: renamed from: a */
    public HandlerC18306Q m119233a(String str) {
        HandlerC18303N handlerC18303N = (HandlerC18303N) this.f130466a.m119239a();
        if (handlerC18303N != null) {
            handlerC18303N.f130471a = new WeakReference<>(null);
            handlerC18303N.m119237a(str);
            return handlerC18303N;
        }
        if (!C18297H.m119218b().m119219a()) {
            try {
                HandlerThread handlerThread = new HandlerThread(str);
                handlerThread.start();
                return new HandlerC18303N(handlerThread, null);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public HandlerC18306Q m119234b() {
        if (this.f130467b == null) {
            synchronized (C18302M.class) {
                try {
                    if (this.f130467b == null) {
                        this.f130467b = m119233a("ssdk_net_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f130467b;
    }

    /* JADX INFO: renamed from: c */
    public HandlerC18306Q m119235c() {
        if (this.f130467b == null) {
            synchronized (C18302M.class) {
                try {
                    if (this.f130467b == null) {
                        this.f130467b = m119233a("ssdk_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f130467b;
    }
}
