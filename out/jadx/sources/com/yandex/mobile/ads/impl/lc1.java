package com.yandex.mobile.ads.impl;

import android.media.metrics.LogSessionId;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
public final class lc1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C21986a f155040a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lc1$a */
    @RequiresApi
    private static final class C21986a {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int f155041b = 0;

        /* JADX INFO: renamed from: a */
        public final LogSessionId f155042a;

        static {
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
        }

        public C21986a(LogSessionId logSessionId) {
            this.f155042a = logSessionId;
        }
    }

    static {
        if (u12.f159069a < 31) {
            new lc1();
        } else {
            int i3 = C21986a.f155041b;
        }
    }

    public lc1() {
        this((C21986a) null);
        C21988le.m138532b(u12.f159069a < 31);
    }

    @RequiresApi
    public lc1(LogSessionId logSessionId) {
        this(new C21986a(logSessionId));
    }

    private lc1(@Nullable C21986a c21986a) {
        this.f155040a = c21986a;
    }

    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final LogSessionId m138513a() {
        C21986a c21986a = this.f155040a;
        c21986a.getClass();
        return c21986a.f155042a;
    }
}
