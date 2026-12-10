package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class vo0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ux1 f160027a;

    /* JADX INFO: renamed from: b */
    private final Context f160028b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final AtomicBoolean f160029c;

    public vo0(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f160027a = new ux1();
        this.f160028b = context.getApplicationContext();
        this.f160029c = new AtomicBoolean();
    }

    /* JADX INFO: renamed from: a */
    public final void m142103a() {
        if (C21915k9.m138104a(this.f160028b)) {
            this.f160027a.getClass();
            if (ux1.m141797a() || this.f160029c.getAndSet(true)) {
                return;
            }
            tk0.m141124c("SDK API usage from a background thread detected. Please, use SDK API only from the main thread.", new Object[0]);
        }
    }
}
