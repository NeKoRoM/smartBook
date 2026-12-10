package com.json;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ve */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0007J\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0007J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0007J\b\u0010\u0007\u001a\u0004\u0018\u00010\rJ\u0006\u0010\f\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0013\u001a\u0004\b\n\u0010\u0014\"\u0004\b\u0007\u0010\u0015R\u001b\u0010\u001a\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c¨\u0006#"}, m150671d2 = {"Lcom/ironsource/ve;", "Lcom/ironsource/jt;", "Ljava/lang/Runnable;", "action", "", "f", "", "a", "", "delay", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Landroid/os/Looper;", "Ljava/util/concurrent/ThreadPoolExecutor;", "e", "Landroid/os/Handler;", "Landroid/os/Handler;", "uiHandler", "Z", "()Z", "(Z)V", "useSharedExecutorService", "Lcom/ironsource/zp;", "Lkotlin/Lazy;", "()Lcom/ironsource/zp;", "executorService", "Lcom/ironsource/ti;", "Lcom/ironsource/ti;", "backgroundHandler", "publisherCallbackHandler", "g", "releaseHandler", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14176ve implements InterfaceC13638jt {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static boolean useSharedExecutorService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private static final HandlerThreadC14106ti backgroundHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final HandlerThreadC14106ti publisherCallbackHandler;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private static final HandlerThreadC14106ti releaseHandler;

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C14176ve f104298a = new C14176ve();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Handler uiHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Lazy executorService = LazyKt.m150666b(a.f104305a);

    /* JADX INFO: renamed from: com.ironsource.ve$a */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/zp;", "a", "()Lcom/ironsource/zp;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<C14335zp> {

        /* JADX INFO: renamed from: a */
        public static final a f104305a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C14335zp invoke() {
            return new C14335zp(0, null, null, 7, null);
        }
    }

    static {
        HandlerThreadC14106ti handlerThreadC14106ti = new HandlerThreadC14106ti("isadplayer-background");
        handlerThreadC14106ti.start();
        handlerThreadC14106ti.m98388a();
        backgroundHandler = handlerThreadC14106ti;
        HandlerThreadC14106ti handlerThreadC14106ti2 = new HandlerThreadC14106ti("isadplayer-publisher-callbacks");
        handlerThreadC14106ti2.start();
        handlerThreadC14106ti2.m98388a();
        publisherCallbackHandler = handlerThreadC14106ti2;
        HandlerThreadC14106ti handlerThreadC14106ti3 = new HandlerThreadC14106ti("isadplayer-release");
        handlerThreadC14106ti3.start();
        handlerThreadC14106ti3.m98388a();
        releaseHandler = handlerThreadC14106ti3;
    }

    private C14176ve() {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m98648a(C14176ve c14176ve, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c14176ve.m98656b(runnable, j3);
    }

    /* JADX INFO: renamed from: b */
    private final C14335zp m98649b() {
        return (C14335zp) executorService.getValue();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m98650b(C14176ve c14176ve, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c14176ve.m98659c(runnable, j3);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m98651c(C14176ve c14176ve, Runnable runnable, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = 0;
        }
        c14176ve.m98661d(runnable, j3);
    }

    /* JADX INFO: renamed from: f */
    private final boolean m98652f(Runnable action) {
        return useSharedExecutorService && m98649b().getQueue().contains(action);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Looper m98653a() {
        return backgroundHandler.getLooper();
    }

    @Override // com.json.InterfaceC13638jt
    /* JADX INFO: renamed from: a */
    public void mo95573a(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        m98651c(this, action, 0L, 2, null);
    }

    @Override // com.json.InterfaceC13638jt
    /* JADX INFO: renamed from: a */
    public void mo95574a(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        if (useSharedExecutorService) {
            m98649b().schedule(action, delay, TimeUnit.MILLISECONDS);
        } else {
            releaseHandler.m98390a(action, delay);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m98654a(boolean z2) {
        useSharedExecutorService = z2;
    }

    @JvmOverloads
    /* JADX INFO: renamed from: b */
    public final void m98655b(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        m98648a(this, action, 0L, 2, null);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: b */
    public final void m98656b(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        backgroundHandler.m98390a(action, delay);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final ThreadPoolExecutor m98657c() {
        return m98649b();
    }

    @JvmOverloads
    /* JADX INFO: renamed from: c */
    public final void m98658c(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        m98650b(this, action, 0L, 2, null);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: c */
    public final void m98659c(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        publisherCallbackHandler.m98390a(action, delay);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: d */
    public final void m98660d(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        m98651c(this, action, 0L, 2, null);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: d */
    public final void m98661d(@NotNull Runnable action, long delay) {
        Intrinsics.m151744j(action, "action");
        uiHandler.postDelayed(action, delay);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m98662d() {
        return useSharedExecutorService;
    }

    /* JADX INFO: renamed from: e */
    public final void m98663e(@NotNull Runnable action) {
        Intrinsics.m151744j(action, "action");
        if (m98652f(action)) {
            m98649b().remove(action);
        } else {
            releaseHandler.m98391b(action);
        }
    }
}
