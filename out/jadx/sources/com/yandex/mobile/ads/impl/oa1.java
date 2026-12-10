package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface oa1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f156222a = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oa1$a */
    public static final class C22172a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ C22172a f156223a = new C22172a();

        private C22172a() {
        }

        /* JADX INFO: renamed from: a */
        public static oa1 m139398a(boolean z2) {
            Handler handler = new Handler(Looper.getMainLooper());
            Intrinsics.m151744j(handler, "handler");
            return new pa1(z2, handler);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo139396a(long j3, @Nullable qa1 qa1Var);

    /* JADX INFO: renamed from: a */
    void mo139397a(@Nullable gy1 gy1Var);

    void invalidate();

    void pause();

    void resume();

    void stop();
}
