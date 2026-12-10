package io.ktor.utils.p391io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/utils/io/internal/AwaitingSlot;", "", "Lkotlin/Function0;", "", "sleepCondition", "e", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "()V", "", "cause", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;)V", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/CompletableJob;", "a", "Lkotlinx/atomicfu/AtomicRef;", "suspension", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AwaitingSlot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AtomicRef suspension;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m149035e(Function0 function0, Continuation continuation) {
        AwaitingSlot$trySuspend$1 awaitingSlot$trySuspend$1;
        int i3;
        if (continuation instanceof AwaitingSlot$trySuspend$1) {
            awaitingSlot$trySuspend$1 = (AwaitingSlot$trySuspend$1) continuation;
            int i4 = awaitingSlot$trySuspend$1.f170177o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                awaitingSlot$trySuspend$1.f170177o = i4 - Integer.MIN_VALUE;
            } else {
                awaitingSlot$trySuspend$1 = new AwaitingSlot$trySuspend$1(this, continuation);
            }
        } else {
            awaitingSlot$trySuspend$1 = new AwaitingSlot$trySuspend$1(this, continuation);
        }
        Object obj = awaitingSlot$trySuspend$1.f170175m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = awaitingSlot$trySuspend$1.f170177o;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            CompletableJob completableJobM158541b = JobKt__JobKt.m158541b(null, 1, null);
            if (this.suspension.m158237a(null, completableJobM158541b) && ((Boolean) function0.invoke()).booleanValue()) {
                awaitingSlot$trySuspend$1.f170174l = 1;
                awaitingSlot$trySuspend$1.f170177o = 1;
                if (completableJobM158541b.mo148636r0(awaitingSlot$trySuspend$1) == objF) {
                    return objF;
                }
                i3 = 1;
            } else {
                i3 = 0;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = awaitingSlot$trySuspend$1.f170174l;
            ResultKt.m150695b(obj);
        }
        return Boxing.m151433a(i3 != 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m149036b(Throwable cause) {
        CompletableJob completableJob = (CompletableJob) this.suspension.m158238b(null);
        if (completableJob == null) {
            return;
        }
        if (cause != null) {
            completableJob.mo158364e(cause);
        } else {
            completableJob.mo158363b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m149037c() {
        CompletableJob completableJob = (CompletableJob) this.suspension.m158238b(null);
        if (completableJob != null) {
            completableJob.mo158363b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m149038d(Function0 function0, Continuation continuation) {
        AwaitingSlot$sleep$1 awaitingSlot$sleep$1;
        AwaitingSlot awaitingSlot;
        if (continuation instanceof AwaitingSlot$sleep$1) {
            awaitingSlot$sleep$1 = (AwaitingSlot$sleep$1) continuation;
            int i3 = awaitingSlot$sleep$1.f170173o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                awaitingSlot$sleep$1.f170173o = i3 - Integer.MIN_VALUE;
            } else {
                awaitingSlot$sleep$1 = new AwaitingSlot$sleep$1(this, continuation);
            }
        } else {
            awaitingSlot$sleep$1 = new AwaitingSlot$sleep$1(this, continuation);
        }
        Object objM149035e = awaitingSlot$sleep$1.f170171m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = awaitingSlot$sleep$1.f170173o;
        if (i4 == 0) {
            ResultKt.m150695b(objM149035e);
            awaitingSlot$sleep$1.f170170l = this;
            awaitingSlot$sleep$1.f170173o = 1;
            objM149035e = m149035e(function0, awaitingSlot$sleep$1);
            if (objM149035e == objF) {
                return objF;
            }
            awaitingSlot = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awaitingSlot = (AwaitingSlot) awaitingSlot$sleep$1.f170170l;
            ResultKt.m150695b(objM149035e);
        }
        if (((Boolean) objM149035e).booleanValue()) {
            return Unit.f175455a;
        }
        awaitingSlot.m149037c();
        return Unit.f175455a;
    }
}
