package com.yandex.div.internal.viewpool.optimization;

import androidx.annotation.AnyThread;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivScope;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;", "", "", "isDebuggingViewPoolOptimization", "<init>", "(Z)V", "a", "Z", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession;", "session", "c", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@AnyThread
@SourceDebugExtension
public final class PerformanceDependentSessionProfiler {

    /* JADX INFO: renamed from: c */
    private static final Companion f135810c = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean isDebuggingViewPoolOptimization;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private PerformanceDependentSession session;

    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler$Companion;", "", "()V", "TAG", "", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PerformanceDependentSessionProfiler(boolean z2) {
        this.isDebuggingViewPoolOptimization = z2;
    }
}
