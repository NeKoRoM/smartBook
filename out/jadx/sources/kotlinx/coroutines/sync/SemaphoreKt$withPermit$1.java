package kotlinx.coroutines.sync;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.sync.SemaphoreKt", m151441f = "Semaphore.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "withPermit")
final class SemaphoreKt$withPermit$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f182470l;

    /* JADX INFO: renamed from: m */
    Object f182471m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f182472n;

    /* JADX INFO: renamed from: o */
    int f182473o;

    SemaphoreKt$withPermit$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182472n = obj;
        this.f182473o |= Integer.MIN_VALUE;
        return SemaphoreKt.m159770k(null, null, this);
    }
}
