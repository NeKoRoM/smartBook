package androidx.compose.material3;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes9.dex */
@Stable
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR/\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/material3/SnackbarHostState;", "", "<init>", "()V", "Landroidx/compose/material3/SnackbarVisuals;", "visuals", "Landroidx/compose/material3/SnackbarResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material3/SnackbarVisuals;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/sync/Mutex;", "a", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Landroidx/compose/material3/SnackbarData;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/material3/SnackbarData;", "c", "(Landroidx/compose/material3/SnackbarData;)V", "currentSnackbarData", "SnackbarDataImpl", "SnackbarVisualsImpl", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SnackbarHostState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Mutex mutex = MutexKt.m159734b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState currentSnackbarData = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/material3/SnackbarHostState$SnackbarDataImpl;", "Landroidx/compose/material3/SnackbarData;", "Landroidx/compose/material3/SnackbarVisuals;", "visuals", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/material3/SnackbarResult;", "continuation", "<init>", "(Landroidx/compose/material3/SnackbarVisuals;Lkotlinx/coroutines/CancellableContinuation;)V", "", "a", "()V", "dismiss", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/material3/SnackbarVisuals;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/material3/SnackbarVisuals;", "Lkotlinx/coroutines/CancellableContinuation;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class SnackbarDataImpl implements SnackbarData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SnackbarVisuals visuals;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final CancellableContinuation continuation;

        public SnackbarDataImpl(SnackbarVisuals snackbarVisuals, CancellableContinuation cancellableContinuation) {
            this.visuals = snackbarVisuals;
            this.continuation = cancellableContinuation;
        }

        @Override // androidx.compose.material3.SnackbarData
        /* JADX INFO: renamed from: a */
        public void mo12881a() {
            if (this.continuation.isActive()) {
                CancellableContinuation cancellableContinuation = this.continuation;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(SnackbarResult.ActionPerformed));
            }
        }

        @Override // androidx.compose.material3.SnackbarData
        /* JADX INFO: renamed from: b, reason: from getter */
        public SnackbarVisuals getVisuals() {
            return this.visuals;
        }

        @Override // androidx.compose.material3.SnackbarData
        public void dismiss() {
            if (this.continuation.isActive()) {
                CancellableContinuation cancellableContinuation = this.continuation;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(SnackbarResult.Dismissed));
            }
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || SnackbarDataImpl.class != other.getClass()) {
                return false;
            }
            SnackbarDataImpl snackbarDataImpl = (SnackbarDataImpl) other;
            return Intrinsics.m151739e(getVisuals(), snackbarDataImpl.getVisuals()) && Intrinsics.m151739e(this.continuation, snackbarDataImpl.continuation);
        }

        public int hashCode() {
            return (getVisuals().hashCode() * 31) + this.continuation.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/material3/SnackbarHostState$SnackbarVisualsImpl;", "Landroidx/compose/material3/SnackbarVisuals;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "a", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", PglCryptUtils.KEY_MESSAGE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "actionLabel", "c", "Z", "()Z", "withDismissAction", "Landroidx/compose/material3/SnackbarDuration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/material3/SnackbarDuration;", "getDuration", "()Landroidx/compose/material3/SnackbarDuration;", IronSourceConstants.EVENTS_DURATION, "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class SnackbarVisualsImpl implements SnackbarVisuals {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String actionLabel;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean withDismissAction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final SnackbarDuration duration;

        @Override // androidx.compose.material3.SnackbarVisuals
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getWithDismissAction() {
            return this.withDismissAction;
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getActionLabel() {
            return this.actionLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || SnackbarVisualsImpl.class != other.getClass()) {
                return false;
            }
            SnackbarVisualsImpl snackbarVisualsImpl = (SnackbarVisualsImpl) other;
            return Intrinsics.m151739e(getMessage(), snackbarVisualsImpl.getMessage()) && Intrinsics.m151739e(getActionLabel(), snackbarVisualsImpl.getActionLabel()) && getWithDismissAction() == snackbarVisualsImpl.getWithDismissAction() && getDuration() == snackbarVisualsImpl.getDuration();
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public SnackbarDuration getDuration() {
            return this.duration;
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = getMessage().hashCode() * 31;
            String actionLabel = getActionLabel();
            return ((((iHashCode + (actionLabel != null ? actionLabel.hashCode() : 0)) * 31) + AbstractC0536a.m3176a(getWithDismissAction())) * 31) + getDuration().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m12905c(SnackbarData snackbarData) {
        this.currentSnackbarData.setValue(snackbarData);
    }

    /* JADX INFO: renamed from: b */
    public final SnackbarData m12906b() {
        return (SnackbarData) this.currentSnackbarData.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final Object m12907d(SnackbarVisuals snackbarVisuals, Continuation continuation) {
        SnackbarHostState$showSnackbar$2 snackbarHostState$showSnackbar$2;
        Mutex mutex;
        SnackbarHostState snackbarHostState;
        SnackbarVisuals snackbarVisuals2;
        SnackbarHostState snackbarHostState2;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof SnackbarHostState$showSnackbar$2) {
            snackbarHostState$showSnackbar$2 = (SnackbarHostState$showSnackbar$2) continuation;
            int i3 = snackbarHostState$showSnackbar$2.f20587r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snackbarHostState$showSnackbar$2.f20587r = i3 - Integer.MIN_VALUE;
            } else {
                snackbarHostState$showSnackbar$2 = new SnackbarHostState$showSnackbar$2(this, continuation);
            }
        } else {
            snackbarHostState$showSnackbar$2 = new SnackbarHostState$showSnackbar$2(this, continuation);
        }
        Object obj = snackbarHostState$showSnackbar$2.f20585p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = snackbarHostState$showSnackbar$2.f20587r;
        try {
            try {
                if (i4 == 0) {
                    ResultKt.m150695b(obj);
                    mutex = this.mutex;
                    snackbarHostState$showSnackbar$2.f20581l = this;
                    snackbarHostState$showSnackbar$2.f20582m = snackbarVisuals;
                    snackbarHostState$showSnackbar$2.f20583n = mutex;
                    snackbarHostState$showSnackbar$2.f20587r = 1;
                    if (mutex.mo159705d(null, snackbarHostState$showSnackbar$2) == objF) {
                        return objF;
                    }
                    snackbarHostState = this;
                    snackbarVisuals2 = snackbarVisuals;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) snackbarHostState$showSnackbar$2.f20583n;
                        snackbarHostState2 = (SnackbarHostState) snackbarHostState$showSnackbar$2.f20581l;
                        try {
                            ResultKt.m150695b(obj);
                            snackbarHostState2.m12905c(null);
                            mutex2.mo159706e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            snackbarHostState2.m12905c(null);
                            throw th;
                        }
                    }
                    Mutex mutex3 = (Mutex) snackbarHostState$showSnackbar$2.f20583n;
                    SnackbarVisuals snackbarVisuals3 = (SnackbarVisuals) snackbarHostState$showSnackbar$2.f20582m;
                    snackbarHostState = (SnackbarHostState) snackbarHostState$showSnackbar$2.f20581l;
                    ResultKt.m150695b(obj);
                    mutex = mutex3;
                    snackbarVisuals2 = snackbarVisuals3;
                }
                snackbarHostState$showSnackbar$2.f20581l = snackbarHostState;
                snackbarHostState$showSnackbar$2.f20582m = snackbarVisuals2;
                snackbarHostState$showSnackbar$2.f20583n = mutex;
                snackbarHostState$showSnackbar$2.f20584o = snackbarHostState$showSnackbar$2;
                snackbarHostState$showSnackbar$2.f20587r = 2;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(snackbarHostState$showSnackbar$2), 1);
                cancellableContinuationImpl.m158328C();
                snackbarHostState.m12905c(new SnackbarDataImpl(snackbarVisuals2, cancellableContinuationImpl));
                Object objM158345v = cancellableContinuationImpl.m158345v();
                if (objM158345v == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(snackbarHostState$showSnackbar$2);
                }
                if (objM158345v == objF) {
                    return objF;
                }
                snackbarHostState2 = snackbarHostState;
                Mutex mutex4 = mutex;
                obj = objM158345v;
                mutex2 = mutex4;
                snackbarHostState2.m12905c(null);
                mutex2.mo159706e(null);
                return obj;
            } catch (Throwable th3) {
                snackbarHostState2 = snackbarHostState;
                th = th3;
                snackbarHostState2.m12905c(null);
                throw th;
            }
        } catch (Throwable th4) {
            snackbarVisuals.mo159706e(null);
            throw th4;
        }
    }
}
