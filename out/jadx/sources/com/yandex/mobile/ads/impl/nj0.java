package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class nj0 implements fk0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f155932a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private fh0 f155933b;

    public /* synthetic */ nj0() {
        this(new Handler(Looper.getMainLooper()));
    }

    public nj0(@NotNull Handler handler) {
        Intrinsics.m151744j(handler, "handler");
        this.f155932a = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m139163a(nj0 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        fh0 fh0Var = this$0.f155933b;
        if (fh0Var != null) {
            fh0Var.onInstreamAdPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m139164a(nj0 this$0, String reason) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(reason, "$reason");
        fh0 fh0Var = this$0.f155933b;
        if (fh0Var != null) {
            fh0Var.onError(reason);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m139165b(nj0 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        fh0 fh0Var = this$0.f155933b;
        if (fh0Var != null) {
            fh0Var.onInstreamAdCompleted();
        }
    }

    @Override // com.yandex.mobile.ads.impl.fk0
    /* JADX INFO: renamed from: a */
    public final void mo136205a() {
        this.f155932a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.mo2
            @Override // java.lang.Runnable
            public final void run() {
                nj0.m139165b(this.f155607b);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m139169a(@Nullable ae2 ae2Var) {
        this.f155933b = ae2Var;
    }

    @Override // com.yandex.mobile.ads.impl.fk0
    /* JADX INFO: renamed from: b */
    public final void mo136206b() {
        final String str = "Video player returned error";
        Intrinsics.m151744j("Video player returned error", "reason");
        this.f155932a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.no2
            @Override // java.lang.Runnable
            public final void run() {
                nj0.m139164a(this.f155979b, str);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.fk0
    public final void onInstreamAdPrepared() {
        this.f155932a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.lo2
            @Override // java.lang.Runnable
            public final void run() {
                nj0.m139163a(this.f155202b);
            }
        });
    }
}
