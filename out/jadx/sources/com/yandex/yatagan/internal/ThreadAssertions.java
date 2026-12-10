package com.yandex.yatagan.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.yatagan.ThreadAsserter;
import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lcom/yandex/yatagan/internal/ThreadAssertions;", "", "<init>", "()V", "", "a", "Lcom/yandex/yatagan/ThreadAsserter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/yatagan/ThreadAsserter;", "asserter", BuildConfig.SDK_BUILD_FLAVOR}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ThreadAssertions {

    /* JADX INFO: renamed from: a */
    public static final ThreadAssertions f162268a = new ThreadAssertions();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static volatile ThreadAsserter asserter;

    private ThreadAssertions() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m143686a() {
        ThreadAsserter threadAsserter = asserter;
        if (threadAsserter != null) {
            threadAsserter.m143682a();
        }
    }
}
