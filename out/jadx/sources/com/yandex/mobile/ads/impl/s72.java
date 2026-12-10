package com.yandex.mobile.ads.impl;

import android.os.Handler;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class s72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i72 f158246a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f158247b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private tf1 f158248c;

    /* JADX INFO: renamed from: d */
    private boolean f158249d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s72$a */
    /* JADX INFO: loaded from: classes14.dex */
    private final class RunnableC22427a implements Runnable {
        public RunnableC22427a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jM137371c = s72.this.f158246a.m137371c();
            tf1 tf1Var = s72.this.f158248c;
            if (tf1Var != null) {
                tf1Var.mo135768a(jM137371c);
            }
            if (s72.this.f158249d) {
                s72.this.f158247b.postDelayed(this, 200L);
            }
        }
    }

    @JvmOverloads
    public s72(@NotNull i72 videoPlayerController, @NotNull Handler handler) {
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(handler, "handler");
        this.f158246a = videoPlayerController;
        this.f158247b = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m140662a() {
        if (this.f158249d) {
            return;
        }
        this.f158249d = true;
        this.f158247b.post(new RunnableC22427a());
    }

    /* JADX INFO: renamed from: a */
    public final void m140663a(@Nullable tf1 tf1Var) {
        this.f158248c = tf1Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m140664b() {
        if (this.f158249d) {
            this.f158247b.removeCallbacksAndMessages(null);
            this.f158249d = false;
        }
    }
}
