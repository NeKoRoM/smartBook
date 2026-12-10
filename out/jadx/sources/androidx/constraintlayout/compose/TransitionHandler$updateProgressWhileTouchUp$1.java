package androidx.constraintlayout.compose;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.TransitionHandler", m151441f = "TransitionHandler.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "updateProgressWhileTouchUp")
final class TransitionHandler$updateProgressWhileTouchUp$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f31631l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f31632m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TransitionHandler f31633n;

    /* JADX INFO: renamed from: o */
    int f31634o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransitionHandler$updateProgressWhileTouchUp$1(TransitionHandler transitionHandler, Continuation continuation) {
        super(continuation);
        this.f31633n = transitionHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31632m = obj;
        this.f31634o |= Integer.MIN_VALUE;
        return this.f31633n.m24275h(this);
    }
}
