package com.yandex.div.internal.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.InternalApi;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@InternalApi
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/internal/util/UiThreadHandler;", "", "<init>", "()V", "Ljava/lang/Thread;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Thread;", "", "c", "()Z", "Landroid/os/Handler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroid/os/Handler;", "Lkotlin/Function0;", "", "runnable", "e", "(Lkotlin/jvm/functions/Function0;)Z", "Landroid/os/Handler;", "INSTANCE", "utils_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class UiThreadHandler {

    /* JADX INFO: renamed from: a */
    public static final UiThreadHandler f135722a = new UiThreadHandler();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Handler INSTANCE = new Handler(Looper.getMainLooper());

    private UiThreadHandler() {
    }

    /* JADX INFO: renamed from: b */
    public static final Handler m123560b() {
        return INSTANCE;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m123561c() {
        return Intrinsics.m151739e(Thread.currentThread(), m123562d());
    }

    /* JADX INFO: renamed from: d */
    public static final Thread m123562d() {
        Thread thread = Looper.getMainLooper().getThread();
        Intrinsics.m151743i(thread, "getMainLooper().thread");
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m123563f(Function0 tmp0) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m123564e(final Function0 runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        return INSTANCE.post(new Runnable() { // from class: com.yandex.div.internal.util.a
            @Override // java.lang.Runnable
            public final void run() {
                UiThreadHandler.m123563f(runnable);
            }
        });
    }
}
