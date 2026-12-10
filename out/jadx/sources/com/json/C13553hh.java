package com.json;

import android.os.Handler;
import com.json.environment.thread.IronSourceThreadManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.hh */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002R\u0017\u0010\u0010\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/hh;", "", "Ljava/lang/Runnable;", "runnable", "", "c", "Lcom/ironsource/yp;", "task", "", "delay", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "callback", "Landroid/os/Handler;", "Landroid/os/Handler;", "()Landroid/os/Handler;", "handler", "<init>", "(Landroid/os/Handler;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13553hh {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Handler handler;

    /* JADX INFO: renamed from: com.ironsource.hh$a */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/hh$a", "Lcom/ironsource/yp;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f100568a;

        a(Runnable runnable) {
            this.f100568a = runnable;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            this.f100568a.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13553hh() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C13553hh(@NotNull Handler handler) {
        Intrinsics.m151744j(handler, "handler");
        this.handler = handler;
    }

    public /* synthetic */ C13553hh(Handler handler, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new Handler(IronSourceThreadManager.INSTANCE.getSharedManagersThread().getLooper()) : handler);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m95172a(C13553hh c13553hh, AbstractRunnableC14298yp abstractRunnableC14298yp, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c13553hh.m95176a(abstractRunnableC14298yp, j3);
    }

    /* JADX INFO: renamed from: c */
    private final void m95173c(Runnable runnable) {
        AbstractRunnableC14298yp aVar = runnable instanceof AbstractRunnableC14298yp ? (AbstractRunnableC14298yp) runnable : new a(runnable);
        if (Thread.currentThread().getId() == this.handler.getLooper().getThread().getId()) {
            aVar.run();
        } else {
            m95172a(this, aVar, 0L, 2, null);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Handler getHandler() {
        return this.handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m95175a(@NotNull AbstractRunnableC14298yp task) {
        Intrinsics.m151744j(task, "task");
        this.handler.removeCallbacks(task);
    }

    /* JADX INFO: renamed from: a */
    public final void m95176a(@NotNull AbstractRunnableC14298yp task, long delay) {
        Intrinsics.m151744j(task, "task");
        this.handler.postDelayed(task, delay);
    }

    /* JADX INFO: renamed from: a */
    public final void m95177a(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        m95173c(callback);
    }

    /* JADX INFO: renamed from: b */
    public final void m95178b(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        m95173c(runnable);
    }
}
