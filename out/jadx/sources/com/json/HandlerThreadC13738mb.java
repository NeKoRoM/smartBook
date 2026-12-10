package com.json;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mb */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/mb;", "Landroid/os/HandlerThread;", "Ljava/lang/Runnable;", "task", "", "a", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "", "name", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
final class HandlerThreadC13738mb extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private Handler mHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC13738mb(@NotNull String name) {
        super(name);
        Intrinsics.m151744j(name, "name");
    }

    /* JADX INFO: renamed from: a */
    public final void m96165a() {
        this.mHandler = new Handler(getLooper());
    }

    /* JADX INFO: renamed from: a */
    public final void m96166a(@NotNull Runnable task) {
        Intrinsics.m151744j(task, "task");
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(task);
        }
    }
}
