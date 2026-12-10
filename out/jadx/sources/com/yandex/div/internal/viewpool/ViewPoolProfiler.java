package com.yandex.div.internal.viewpool;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0018\u0010\u0018\u001a\u00060\u0016R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ViewPoolProfiler;", "", "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$Reporter;", "reporter", "<init>", "(Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$Reporter;)V", "", "durationNs", "", "c", "(J)V", "", "viewName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "()V", "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$Reporter;", "Lcom/yandex/div/internal/viewpool/ProfilingSession;", "Lcom/yandex/div/internal/viewpool/ProfilingSession;", "session", "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$FrameWatcher;", "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$FrameWatcher;", "frameWatcher", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "FrameWatcher", "Reporter", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ViewPoolProfiler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Reporter reporter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ProfilingSession session;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FrameWatcher frameWatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Handler handler;

    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$FrameWatcher;", "Ljava/lang/Runnable;", "<init>", "(Lcom/yandex/div/internal/viewpool/ViewPoolProfiler;)V", "", "run", "()V", "Landroid/os/Handler;", "handler", "a", "(Landroid/os/Handler;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "watching", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private final class FrameWatcher implements Runnable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean watching;

        public FrameWatcher() {
        }

        /* JADX INFO: renamed from: a */
        public final void m123623a(Handler handler) {
            Intrinsics.m151744j(handler, "handler");
            if (this.watching) {
                return;
            }
            handler.post(this);
            this.watching = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPoolProfiler.this.m123619a();
            this.watching = false;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \t2\u00020\u0001:\u0001\nJ+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$Reporter;", "", "", PglCryptUtils.KEY_MESSAGE, "", "result", "", "reportEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "a", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface Reporter {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.f135777a;

        /* JADX INFO: renamed from: b */
        public static final Reporter f135776b = new Reporter() { // from class: com.yandex.div.internal.viewpool.ViewPoolProfiler$Reporter$Companion$NO_OP$1
            @Override // com.yandex.div.internal.viewpool.ViewPoolProfiler.Reporter
            public void reportEvent(String message, Map result) {
                Intrinsics.m151744j(message, "message");
                Intrinsics.m151744j(result, "result");
            }
        };

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$Reporter$Companion;", "", "()V", "NO_OP", "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler$Reporter;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ Companion f135777a = new Companion();

            private Companion() {
            }
        }

        void reportEvent(String message, Map result);
    }

    public ViewPoolProfiler(Reporter reporter) {
        Intrinsics.m151744j(reporter, "reporter");
        this.reporter = reporter;
        this.session = new ProfilingSession();
        this.frameWatcher = new FrameWatcher();
        this.handler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public final void m123619a() {
        synchronized (this.session) {
            try {
                if (this.session.m123597c()) {
                    this.reporter.reportEvent("view pool profiling", this.session.m123596b());
                }
                this.session.m123595a();
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m123620b(String viewName, long durationNs) {
        Intrinsics.m151744j(viewName, "viewName");
        synchronized (this.session) {
            this.session.m123598d(viewName, durationNs);
            this.frameWatcher.m123623a(this.handler);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m123621c(long durationNs) {
        synchronized (this.session) {
            this.session.m123599e(durationNs);
            this.frameWatcher.m123623a(this.handler);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m123622d(long durationNs) {
        this.session.m123600f(durationNs);
        this.frameWatcher.m123623a(this.handler);
    }
}
