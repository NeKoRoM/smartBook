package com.apm.insight.p033k;

import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.k.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3955c {

    /* JADX INFO: renamed from: a */
    private static ConcurrentLinkedQueue<AbstractC3955c> f52181a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: com.apm.insight.k.c$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f52182a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f52182a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52182a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52182a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.k.c$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private JSONObject f52183a;

        /* JADX INFO: renamed from: b */
        private JSONObject f52184b;

        /* JADX INFO: renamed from: c */
        private CrashType f52185c;

        a(JSONObject jSONObject, CrashType crashType) {
            this.f52185c = crashType;
            if (crashType == CrashType.LAUNCH) {
                this.f52183a = ((JSONArray) jSONObject.opt("data")).optJSONObject(0);
            } else {
                this.f52183a = jSONObject;
            }
            this.f52184b = jSONObject.optJSONObject("header");
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public String m44821a() {
            return this.f52183a.optString("crash_thread_name", null);
        }

        /* JADX INFO: renamed from: b */
        public long m44822b() {
            return this.f52183a.optInt("app_start_time", -1);
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public String m44823c() {
            int i3 = AnonymousClass1.f52182a[this.f52185c.ordinal()];
            if (i3 == 1) {
                return this.f52183a.optString("data", null);
            }
            if (i3 == 2) {
                return this.f52183a.optString("stack", null);
            }
            if (i3 != 3) {
                return null;
            }
            return this.f52183a.optString("data", null);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m44819a(CrashType crashType, JSONObject jSONObject) {
        ConcurrentLinkedQueue<AbstractC3955c> concurrentLinkedQueue = f52181a;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return;
        }
        a aVar = new a(jSONObject, crashType);
        while (!f52181a.isEmpty()) {
            AbstractC3955c abstractC3955cPoll = f52181a.poll();
            if (abstractC3955cPoll != null) {
                abstractC3955cPoll.m44820a(crashType, aVar);
            }
        }
        f52181a = null;
    }

    /* JADX INFO: renamed from: a */
    public abstract void m44820a(CrashType crashType, a aVar);
}
