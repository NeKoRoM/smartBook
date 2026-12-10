package androidx.compose.p005ui.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/platform/GlobalSnapshotManager;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", C14170v8.h.f104169d0, "c", "sent", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class GlobalSnapshotManager {

    /* JADX INFO: renamed from: a */
    public static final GlobalSnapshotManager f29115a = new GlobalSnapshotManager();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final AtomicBoolean started = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final AtomicBoolean sent = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public static final int f29118d = 8;

    private GlobalSnapshotManager() {
    }

    /* JADX INFO: renamed from: b */
    public final void m21280b() {
        if (started.compareAndSet(false, true)) {
            final Channel channelM158891b = ChannelKt.m158891b(1, null, null, 6, null);
            BuildersKt__Builders_commonKt.m158294d(CoroutineScopeKt.m158407a(AndroidUiDispatcher.INSTANCE.m21123b()), null, null, new GlobalSnapshotManager$ensureStarted$1(channelM158891b, null), 3, null);
            Snapshot.INSTANCE.m16674l(new Function1<Object, Unit>() { // from class: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m21281b(Object obj) {
                    if (GlobalSnapshotManager.sent.compareAndSet(false, true)) {
                        channelM158891b.mo147629A(Unit.f175455a);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m21281b(obj);
                    return Unit.f175455a;
                }
            });
        }
    }
}
