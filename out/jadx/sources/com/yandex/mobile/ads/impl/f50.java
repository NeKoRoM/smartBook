package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ro0 f152288a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f152289b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final LinkedHashMap f152290c;

    /* JADX INFO: renamed from: d */
    private boolean f152291d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f50$a */
    @SourceDebugExtension
    public static final class RunnableC21585a implements Runnable {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ e50 f152293c;

        RunnableC21585a(e50 e50Var) {
            this.f152293c = e50Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LinkedHashMap linkedHashMap = f50.this.f152290c;
            e50 e50Var = this.f152293c;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                View view = (View) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (w92.m142367a(view) >= 1) {
                    e50Var.mo135695a(iIntValue);
                }
            }
            f50.this.f152289b.postDelayed(this, 200L);
        }
    }

    public /* synthetic */ f50() {
        this(new ro0(), new Handler(Looper.getMainLooper()));
    }

    public f50(@NotNull ro0 mainThreadExecutor, @NotNull Handler handler) {
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(handler, "handler");
        this.f152288a = mainThreadExecutor;
        this.f152289b = handler;
        this.f152290c = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m136087a() {
        this.f152290c.clear();
        this.f152289b.removeCallbacksAndMessages(null);
        this.f152291d = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m136088a(@NotNull View feedAdView) {
        Intrinsics.m151744j(feedAdView, "feedAdView");
        this.f152290c.remove(feedAdView);
    }

    /* JADX INFO: renamed from: a */
    public final void m136089a(@NotNull View feedAdView, int i3) {
        Intrinsics.m151744j(feedAdView, "feedAdView");
        this.f152290c.put(feedAdView, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public final void m136090a(@NotNull e50 listener) {
        Intrinsics.m151744j(listener, "listener");
        if (this.f152291d) {
            return;
        }
        this.f152291d = true;
        this.f152288a.m140430a(new RunnableC21585a(listener));
    }
}
