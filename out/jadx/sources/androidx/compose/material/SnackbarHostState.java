package androidx.compose.material;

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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR/\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/material/SnackbarHostState;", "", "<init>", "()V", "", PglCryptUtils.KEY_MESSAGE, "actionLabel", "Landroidx/compose/material/SnackbarDuration;", IronSourceConstants.EVENTS_DURATION, "Landroidx/compose/material/SnackbarResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/SnackbarDuration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/sync/Mutex;", "a", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Landroidx/compose/material/SnackbarData;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/material/SnackbarData;", "c", "(Landroidx/compose/material/SnackbarData;)V", "currentSnackbarData", "SnackbarDataImpl", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SnackbarHostState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Mutex mutex = MutexKt.m159734b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState currentSnackbarData = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: loaded from: classes8.dex */
    @Stable
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/material/SnackbarHostState$SnackbarDataImpl;", "Landroidx/compose/material/SnackbarData;", "", PglCryptUtils.KEY_MESSAGE, "actionLabel", "Landroidx/compose/material/SnackbarDuration;", IronSourceConstants.EVENTS_DURATION, "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/material/SnackbarResult;", "continuation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/SnackbarDuration;Lkotlinx/coroutines/CancellableContinuation;)V", "", "a", "()V", "dismiss", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Landroidx/compose/material/SnackbarDuration;", "getDuration", "()Landroidx/compose/material/SnackbarDuration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CancellableContinuation;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class SnackbarDataImpl implements SnackbarData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String actionLabel;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final SnackbarDuration duration;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final CancellableContinuation continuation;

        public SnackbarDataImpl(String str, String str2, SnackbarDuration snackbarDuration, CancellableContinuation cancellableContinuation) {
            this.message = str;
            this.actionLabel = str2;
            this.duration = snackbarDuration;
            this.continuation = cancellableContinuation;
        }

        @Override // androidx.compose.material.SnackbarData
        /* JADX INFO: renamed from: a */
        public void mo10107a() {
            if (this.continuation.isActive()) {
                CancellableContinuation cancellableContinuation = this.continuation;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(SnackbarResult.ActionPerformed));
            }
        }

        @Override // androidx.compose.material.SnackbarData
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getActionLabel() {
            return this.actionLabel;
        }

        @Override // androidx.compose.material.SnackbarData
        public void dismiss() {
            if (this.continuation.isActive()) {
                CancellableContinuation cancellableContinuation = this.continuation;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(SnackbarResult.Dismissed));
            }
        }

        @Override // androidx.compose.material.SnackbarData
        public SnackbarDuration getDuration() {
            return this.duration;
        }

        @Override // androidx.compose.material.SnackbarData
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m10127c(SnackbarData snackbarData) {
        this.currentSnackbarData.setValue(snackbarData);
    }

    /* JADX INFO: renamed from: b */
    public final SnackbarData m10128b() {
        return (SnackbarData) this.currentSnackbarData.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final Object m10129d(String str, String str2, SnackbarDuration snackbarDuration, Continuation continuation) {
        SnackbarHostState$showSnackbar$1 snackbarHostState$showSnackbar$1;
        Mutex mutex;
        SnackbarDuration snackbarDuration2;
        String str3;
        SnackbarHostState snackbarHostState;
        String str4;
        Mutex mutex2;
        if (continuation instanceof SnackbarHostState$showSnackbar$1) {
            snackbarHostState$showSnackbar$1 = (SnackbarHostState$showSnackbar$1) continuation;
            int i3 = snackbarHostState$showSnackbar$1.f14406t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snackbarHostState$showSnackbar$1.f14406t = i3 - Integer.MIN_VALUE;
            } else {
                snackbarHostState$showSnackbar$1 = new SnackbarHostState$showSnackbar$1(this, continuation);
            }
        } else {
            snackbarHostState$showSnackbar$1 = new SnackbarHostState$showSnackbar$1(this, continuation);
        }
        Object obj = snackbarHostState$showSnackbar$1.f14404r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = snackbarHostState$showSnackbar$1.f14406t;
        try {
            try {
                if (i4 == 0) {
                    ResultKt.m150695b(obj);
                    mutex = this.mutex;
                    snackbarHostState$showSnackbar$1.f14398l = this;
                    snackbarHostState$showSnackbar$1.f14399m = str;
                    snackbarHostState$showSnackbar$1.f14400n = str2;
                    snackbarHostState$showSnackbar$1.f14401o = snackbarDuration;
                    snackbarHostState$showSnackbar$1.f14402p = mutex;
                    snackbarHostState$showSnackbar$1.f14406t = 1;
                    if (mutex.mo159705d(null, snackbarHostState$showSnackbar$1) == objF) {
                        return objF;
                    }
                    snackbarDuration2 = snackbarDuration;
                    str3 = str2;
                    snackbarHostState = this;
                    str4 = str;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) snackbarHostState$showSnackbar$1.f14402p;
                        snackbarHostState = (SnackbarHostState) snackbarHostState$showSnackbar$1.f14398l;
                        try {
                            ResultKt.m150695b(obj);
                            snackbarHostState.m10127c(null);
                            mutex2.mo159706e(null);
                            return obj;
                        } catch (Throwable th) {
                            th = th;
                            snackbarHostState.m10127c(null);
                            throw th;
                        }
                    }
                    Mutex mutex3 = (Mutex) snackbarHostState$showSnackbar$1.f14402p;
                    SnackbarDuration snackbarDuration3 = (SnackbarDuration) snackbarHostState$showSnackbar$1.f14401o;
                    String str5 = (String) snackbarHostState$showSnackbar$1.f14400n;
                    String str6 = (String) snackbarHostState$showSnackbar$1.f14399m;
                    SnackbarHostState snackbarHostState2 = (SnackbarHostState) snackbarHostState$showSnackbar$1.f14398l;
                    ResultKt.m150695b(obj);
                    mutex = mutex3;
                    str4 = str6;
                    snackbarDuration2 = snackbarDuration3;
                    str3 = str5;
                    snackbarHostState = snackbarHostState2;
                }
                snackbarHostState$showSnackbar$1.f14398l = snackbarHostState;
                snackbarHostState$showSnackbar$1.f14399m = str4;
                snackbarHostState$showSnackbar$1.f14400n = str3;
                snackbarHostState$showSnackbar$1.f14401o = snackbarDuration2;
                snackbarHostState$showSnackbar$1.f14402p = mutex;
                snackbarHostState$showSnackbar$1.f14403q = snackbarHostState$showSnackbar$1;
                snackbarHostState$showSnackbar$1.f14406t = 2;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(snackbarHostState$showSnackbar$1), 1);
                cancellableContinuationImpl.m158328C();
                snackbarHostState.m10127c(new SnackbarDataImpl(str4, str3, snackbarDuration2, cancellableContinuationImpl));
                Object objM158345v = cancellableContinuationImpl.m158345v();
                if (objM158345v == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(snackbarHostState$showSnackbar$1);
                }
                if (objM158345v == objF) {
                    return objF;
                }
                Mutex mutex4 = mutex;
                obj = objM158345v;
                mutex2 = mutex4;
                snackbarHostState.m10127c(null);
                mutex2.mo159706e(null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                snackbarHostState.m10127c(null);
                throw th;
            }
        } catch (Throwable th3) {
            str.mo159706e(null);
            throw th3;
        }
    }
}
