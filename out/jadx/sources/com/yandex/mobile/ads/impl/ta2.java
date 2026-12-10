package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public final class ta2 {

    /* JADX INFO: renamed from: a */
    public static boolean f158706a = Log.isLoggable("Volley", 2);

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ta2$a */
    /* JADX INFO: loaded from: classes2.dex */
    static class C22491a {

        /* JADX INFO: renamed from: c */
        public static final boolean f158707c = ta2.f158706a;

        /* JADX INFO: renamed from: a */
        private final ArrayList f158708a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private boolean f158709b = false;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ta2$a$a */
        /* JADX INFO: loaded from: classes9.dex */
        private static class a {

            /* JADX INFO: renamed from: a */
            public final String f158710a;

            /* JADX INFO: renamed from: b */
            public final long f158711b;

            /* JADX INFO: renamed from: c */
            public final long f158712c;

            public a(String str, long j3, long j4) {
                this.f158710a = str;
                this.f158711b = j3;
                this.f158712c = j4;
            }
        }

        C22491a() {
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m141033a(String str) {
            long j3;
            this.f158709b = true;
            if (this.f158708a.size() == 0) {
                j3 = 0;
            } else {
                long j4 = ((a) this.f158708a.get(0)).f158712c;
                ArrayList arrayList = this.f158708a;
                j3 = ((a) arrayList.get(arrayList.size() - 1)).f158712c - j4;
            }
            if (j3 <= 0) {
                return;
            }
            long j5 = ((a) this.f158708a.get(0)).f158712c;
            dl0.m135495a(Long.valueOf(j3), str);
            for (a aVar : this.f158708a) {
                long j6 = aVar.f158712c;
                dl0.m135495a(Long.valueOf(j6 - j5), Long.valueOf(aVar.f158711b), aVar.f158710a);
                j5 = j6;
            }
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m141034a(String str, long j3) {
            if (this.f158709b) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.f158708a.add(new a(str, j3, SystemClock.elapsedRealtime()));
        }

        protected final void finalize() throws Throwable {
            if (this.f158709b) {
                return;
            }
            m141033a("Request on the loose");
            dl0.m135497b(new Object[0]);
        }
    }
}
