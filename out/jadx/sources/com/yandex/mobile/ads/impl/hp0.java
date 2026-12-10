package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class hp0 implements yo0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f153285a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private yo0 f153286b;

    public /* synthetic */ hp0() {
        this(new Handler(Looper.getMainLooper()));
    }

    public hp0(@NotNull Handler handler) {
        Intrinsics.m151744j(handler, "handler");
        this.f153285a = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137078a(hp0 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        yo0 yo0Var = this$0.f153286b;
        if (yo0Var != null) {
            yo0Var.onInstreamAdBreakCompleted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137079a(hp0 this$0, String reason) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(reason, "$reason");
        yo0 yo0Var = this$0.f153286b;
        if (yo0Var != null) {
            yo0Var.onInstreamAdBreakError(reason);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m137080b(hp0 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        yo0 yo0Var = this$0.f153286b;
        if (yo0Var != null) {
            yo0Var.onInstreamAdBreakPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m137081c(hp0 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        yo0 yo0Var = this$0.f153286b;
        if (yo0Var != null) {
            yo0Var.onInstreamAdBreakStarted();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137086a(@Nullable xd2 xd2Var) {
        this.f153286b = xd2Var;
    }

    @Override // com.yandex.mobile.ads.impl.yo0
    public final void onInstreamAdBreakCompleted() {
        this.f153285a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.hl2
            @Override // java.lang.Runnable
            public final void run() {
                hp0.m137078a(this.f153259b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.yo0
    public final void onInstreamAdBreakError(@NotNull final String reason) {
        Intrinsics.m151744j(reason, "reason");
        this.f153285a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.il2
            @Override // java.lang.Runnable
            public final void run() {
                hp0.m137079a(this.f153838b, reason);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.yo0
    public final void onInstreamAdBreakPrepared() {
        this.f153285a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.jl2
            @Override // java.lang.Runnable
            public final void run() {
                hp0.m137080b(this.f154240b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.yo0
    public final void onInstreamAdBreakStarted() {
        this.f153285a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.gl2
            @Override // java.lang.Runnable
            public final void run() {
                hp0.m137081c(this.f152839b);
            }
        });
    }
}
