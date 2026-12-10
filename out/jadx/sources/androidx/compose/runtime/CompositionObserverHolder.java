package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.tooling.CompositionObserver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@ExperimentalComposeRuntimeApi
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/runtime/CompositionObserverHolder;", "", "Landroidx/compose/runtime/tooling/CompositionObserver;", "observer", "", "root", "<init>", "(Landroidx/compose/runtime/tooling/CompositionObserver;Z)V", "a", "Landroidx/compose/runtime/tooling/CompositionObserver;", "()Landroidx/compose/runtime/tooling/CompositionObserver;", "c", "(Landroidx/compose/runtime/tooling/CompositionObserver;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "setRoot", "(Z)V", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CompositionObserverHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private CompositionObserver observer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean root;

    public CompositionObserverHolder(CompositionObserver compositionObserver, boolean z2) {
        this.observer = compositionObserver;
        this.root = z2;
    }

    public /* synthetic */ CompositionObserverHolder(CompositionObserver compositionObserver, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : compositionObserver, (i3 & 2) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CompositionObserver getObserver() {
        return this.observer;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: c */
    public final void m15186c(CompositionObserver compositionObserver) {
        this.observer = compositionObserver;
    }
}
