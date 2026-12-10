package com.json;

import android.os.Handler;
import android.os.HandlerThread;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ti */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/ti;", "Landroid/os/HandlerThread;", "Ljava/lang/Runnable;", "task", "", "delay", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "", "name", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class HandlerThreadC14106ti extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private Handler handler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC14106ti(@NotNull String name) {
        super(name);
        Intrinsics.m151744j(name, "name");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m98387a(HandlerThreadC14106ti handlerThreadC14106ti, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        handlerThreadC14106ti.m98390a(runnable, j3);
    }

    /* JADX INFO: renamed from: a */
    public final void m98388a() {
        this.handler = new Handler(getLooper());
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m98389a(@NotNull Runnable task) {
        Intrinsics.m151744j(task, "task");
        m98387a(this, task, 0L, 2, null);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m98390a(@NotNull Runnable task, long delay) {
        Intrinsics.m151744j(task, "task");
        Handler handler = this.handler;
        if (handler != null) {
            handler.postDelayed(task, delay);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m98391b(@NotNull Runnable task) {
        Intrinsics.m151744j(task, "task");
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(task);
        }
    }
}
