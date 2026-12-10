package kotlinx.coroutines.sync;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.SystemPropsKt__SystemProps_commonKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086H\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015\"\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015\"\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015\"\u0014\u0010\u001e\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011¨\u0006\u001f"}, m150671d2 = {"", "permits", "acquiredPermits", "Lkotlinx/coroutines/sync/Semaphore;", "a", "(II)Lkotlinx/coroutines/sync/Semaphore;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function0;", "action", CampaignEx.JSON_KEY_AD_K, "(Lkotlinx/coroutines/sync/Semaphore;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "prev", "j", "(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", "I", "MAX_SPIN_CYCLES", "Lkotlinx/coroutines/internal/Symbol;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/internal/Symbol;", "PERMIT", "c", "TAKEN", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "BROKEN", "e", "CANCELLED", "f", "SEGMENT_SIZE", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SemaphoreKt {

    /* JADX INFO: renamed from: a */
    private static final int f182464a = SystemPropsKt__SystemProps_commonKt.m159526e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b */
    private static final Symbol f182465b = new Symbol("PERMIT");

    /* JADX INFO: renamed from: c */
    private static final Symbol f182466c = new Symbol("TAKEN");

    /* JADX INFO: renamed from: d */
    private static final Symbol f182467d = new Symbol("BROKEN");

    /* JADX INFO: renamed from: e */
    private static final Symbol f182468e = new Symbol("CANCELLED");

    /* JADX INFO: renamed from: f */
    private static final int f182469f = SystemPropsKt__SystemProps_commonKt.m159526e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: renamed from: a */
    public static final Semaphore m159760a(int i3, int i4) {
        return new SemaphoreImpl(i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Semaphore m159761b(int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return m159760a(i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final SemaphoreSegment m159769j(long j3, SemaphoreSegment semaphoreSegment) {
        return new SemaphoreSegment(j3, semaphoreSegment, 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public static final Object m159770k(Semaphore semaphore, Function0 function0, Continuation continuation) {
        SemaphoreKt$withPermit$1 semaphoreKt$withPermit$1;
        if (continuation instanceof SemaphoreKt$withPermit$1) {
            semaphoreKt$withPermit$1 = (SemaphoreKt$withPermit$1) continuation;
            int i3 = semaphoreKt$withPermit$1.f182473o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                semaphoreKt$withPermit$1.f182473o = i3 - Integer.MIN_VALUE;
            } else {
                semaphoreKt$withPermit$1 = new SemaphoreKt$withPermit$1(continuation);
            }
        } else {
            semaphoreKt$withPermit$1 = new SemaphoreKt$withPermit$1(continuation);
        }
        Object obj = semaphoreKt$withPermit$1.f182472n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = semaphoreKt$withPermit$1.f182473o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            semaphoreKt$withPermit$1.f182470l = semaphore;
            semaphoreKt$withPermit$1.f182471m = function0;
            semaphoreKt$withPermit$1.f182473o = 1;
            if (semaphore.mo159738c(semaphoreKt$withPermit$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function0 = (Function0) semaphoreKt$withPermit$1.f182471m;
            semaphore = (Semaphore) semaphoreKt$withPermit$1.f182470l;
            ResultKt.m150695b(obj);
        }
        try {
            return function0.invoke();
        } finally {
            InlineMarker.m151731b(1);
            semaphore.release();
            InlineMarker.m151730a(1);
        }
    }
}
