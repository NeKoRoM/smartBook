package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class l52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b52<?> f154892a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i52 f154893b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f154894c;

    /* JADX INFO: renamed from: d */
    private boolean f154895d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l52$a */
    /* JADX INFO: loaded from: classes11.dex */
    private final class RunnableC21973a implements Runnable {
        public RunnableC21973a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long adPosition = l52.this.f154892a.getAdPosition();
            l52.this.f154893b.mo134281a(l52.this.f154892a.mo134223b(), adPosition);
            if (l52.this.f154895d) {
                l52.this.f154894c.postDelayed(this, 200L);
            }
        }
    }

    public /* synthetic */ l52(b52 b52Var, i52 i52Var) {
        this(b52Var, i52Var, new Handler(Looper.getMainLooper()));
    }

    public l52(@NotNull b52<?> videoAdPlayer, @NotNull i52 videoAdProgressEventsObservable, @NotNull Handler handler) {
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoAdProgressEventsObservable, "videoAdProgressEventsObservable");
        Intrinsics.m151744j(handler, "handler");
        this.f154892a = videoAdPlayer;
        this.f154893b = videoAdProgressEventsObservable;
        this.f154894c = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m138390a() {
        if (this.f154895d) {
            return;
        }
        this.f154895d = true;
        this.f154893b.mo134280a();
        this.f154894c.post(new RunnableC21973a());
    }

    /* JADX INFO: renamed from: b */
    public final void m138391b() {
        if (this.f154895d) {
            this.f154893b.mo134282b();
            this.f154894c.removeCallbacksAndMessages(null);
            this.f154895d = false;
        }
    }
}
