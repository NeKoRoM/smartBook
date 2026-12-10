package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class s62 implements x62 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f158243a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    @Nullable
    private InterfaceC22856yr f158244b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m140655a(s62 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22856yr interfaceC22856yr = this$0.f158244b;
        if (interfaceC22856yr != null) {
            interfaceC22856yr.onVideoComplete();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140657a(@Nullable nf2 nf2Var) {
        this.f158244b = nf2Var;
    }

    @Override // com.yandex.mobile.ads.impl.x62
    public final void onVideoComplete() {
        this.f158243a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ts2
            @Override // java.lang.Runnable
            public final void run() {
                s62.m140655a(this.f158924b);
            }
        });
    }
}
