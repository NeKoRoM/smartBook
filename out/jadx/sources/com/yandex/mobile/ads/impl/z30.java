package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.yandex.mobile.ads.impl.y92.InterfaceC22821a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class z30<T extends View & y92.InterfaceC22821a> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final T f161771a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final x30 f161772b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final f91 f161773c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Handler f161774d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private RunnableC22873a f161775e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z30$a */
    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    public static final class RunnableC22873a<T extends View & y92.InterfaceC22821a> implements Runnable {

        /* JADX INFO: renamed from: f */
        static final /* synthetic */ KProperty<Object>[] f161776f = {C22170o9.m139387a(RunnableC22873a.class, "exposureUpdateListenerReference", "getExposureUpdateListenerReference()Lcom/monetization/ads/base/webview/mraid/exposure/OnExposureUpdateListener;", 0), C22170o9.m139387a(RunnableC22873a.class, "viewReference", "getViewReference()Landroid/view/View;", 0)};

        /* JADX INFO: renamed from: b */
        @NotNull
        private final Handler f161777b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final x30 f161778c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final vh1 f161779d;

        /* JADX INFO: renamed from: e */
        @NotNull
        private final vh1 f161780e;

        public RunnableC22873a(@NotNull Handler handler, @NotNull View view, @NotNull x30 exposureProvider, @NotNull f91 exposureUpdateListener) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(exposureUpdateListener, "exposureUpdateListener");
            Intrinsics.m151744j(handler, "handler");
            Intrinsics.m151744j(exposureProvider, "exposureProvider");
            this.f161777b = handler;
            this.f161778c = exposureProvider;
            this.f161779d = wh1.m142438a(exposureUpdateListener);
            this.f161780e = wh1.m142438a(view);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            vh1 vh1Var = this.f161780e;
            KProperty<?>[] kPropertyArr = f161776f;
            View view = (View) vh1Var.getValue(this, kPropertyArr[1]);
            f91 f91Var = (f91) this.f161779d.getValue(this, kPropertyArr[0]);
            if (view == null || f91Var == null) {
                return;
            }
            f91Var.mo136123a(this.f161778c.m142604a(view));
            this.f161777b.postDelayed(this, 200L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z30(@NotNull Handler handler, @NotNull View view, @NotNull x30 exposureProvider, @NotNull f91 listener) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(exposureProvider, "exposureProvider");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(handler, "handler");
        this.f161771a = view;
        this.f161772b = exposureProvider;
        this.f161773c = listener;
        this.f161774d = handler;
    }

    public /* synthetic */ z30(View view, x30 x30Var, f91 f91Var) {
        this(new Handler(Looper.getMainLooper()), view, x30Var, f91Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m143492a() {
        if (this.f161775e == null) {
            RunnableC22873a runnableC22873a = new RunnableC22873a(this.f161774d, this.f161771a, this.f161772b, this.f161773c);
            this.f161775e = runnableC22873a;
            this.f161774d.post(runnableC22873a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m143493b() {
        this.f161774d.removeCallbacksAndMessages(null);
        this.f161775e = null;
    }
}
