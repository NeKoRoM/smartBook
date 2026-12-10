package kotlin.reflect.full;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.reflect.full.KCallables", m151441f = "KCallables.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "callSuspendBy")
final class KCallables$callSuspendBy$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f176116l;

    /* JADX INFO: renamed from: m */
    Object f176117m;

    /* JADX INFO: renamed from: n */
    Object f176118n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f176119o;

    /* JADX INFO: renamed from: p */
    int f176120p;

    KCallables$callSuspendBy$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f176119o = obj;
        this.f176120p |= Integer.MIN_VALUE;
        return KCallables.m151961b(null, null, this);
    }
}
