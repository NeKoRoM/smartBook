package com.yandex.mobile.ads.impl;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ua0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedBlockingQueue f159162a = new LinkedBlockingQueue();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final IBinder m141379a() throws InterruptedException {
        return (IBinder) this.f159162a.poll(5L, TimeUnit.SECONDS);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder binder) {
        Intrinsics.m151744j(componentName, "componentName");
        Intrinsics.m151744j(binder, "binder");
        try {
            this.f159162a.put(binder);
        } catch (InterruptedException unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NotNull ComponentName componentName) {
        Intrinsics.m151744j(componentName, "componentName");
        try {
            this.f159162a.clear();
        } catch (UnsupportedOperationException unused) {
            dl0.m135498c(new Object[0]);
        }
    }
}
