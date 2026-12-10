package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ls */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007R\u001b\u0010\f\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/ls;", "", "Ljava/lang/Runnable;", "action", "", "delay", "", "a", "Lcom/ironsource/zp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "()Lcom/ironsource/zp;", "longBlockingTasksExecutorService", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13718ls {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13718ls f101153a = new C13718ls();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Lazy longBlockingTasksExecutorService = LazyKt.m150666b(a.f101155a);

    /* JADX INFO: renamed from: com.ironsource.ls$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/zp;", "a", "()Lcom/ironsource/zp;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<C14335zp> {

        /* JADX INFO: renamed from: a */
        public static final a f101155a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C14335zp invoke() {
            return new C14335zp(16, null, null, 6, null);
        }
    }

    private C13718ls() {
    }

    /* JADX INFO: renamed from: a */
    private final C14335zp m95968a() {
        return (C14335zp) longBlockingTasksExecutorService.getValue();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m95969a(C13718ls c13718ls, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c13718ls.m95971a(runnable, j3);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m95970a(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        m95969a(this, action, 0L, 2, null);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m95971a(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        m95968a().schedule(action, delay, TimeUnit.MILLISECONDS);
    }
}
