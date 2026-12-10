package kotlin.reflect.full;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.reflect.full.KCallables", m151441f = "KCallables.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "callSuspend")
final class KCallables$callSuspend$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f176112l;

    /* JADX INFO: renamed from: m */
    Object f176113m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f176114n;

    /* JADX INFO: renamed from: o */
    int f176115o;

    KCallables$callSuspend$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f176114n = obj;
        this.f176115o |= Integer.MIN_VALUE;
        return KCallables.m151960a(null, null, this);
    }
}
