package com.arkivanov.decompose.mainthread;

import android.os.Looper;
import com.arkivanov.decompose.errorhandler.ErrorHandlersKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"", "a", "()V", "", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Long;", "mainThreadId", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class CheckMainThreadKt {

    /* JADX INFO: renamed from: a */
    private static final Lazy f61513a = LazyKt.m150666b(new Function0<Long>() { // from class: com.arkivanov.decompose.mainthread.CheckMainThreadKt$mainThreadId$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            try {
                return Long.valueOf(Looper.getMainLooper().getThread().getId());
            } catch (Exception unused) {
                return null;
            }
        }
    });

    /* JADX INFO: renamed from: a */
    public static final void m54885a() {
        if (m54886b() != null) {
            long id = Thread.currentThread().getId();
            Long lM54886b = m54886b();
            if (lM54886b != null && id == lM54886b.longValue()) {
                return;
            }
            ErrorHandlersKt.m54656a().invoke(new NotOnMainThreadException(Thread.currentThread().getName()));
        }
    }

    /* JADX INFO: renamed from: b */
    private static final Long m54886b() {
        return (Long) f61513a.getValue();
    }
}
