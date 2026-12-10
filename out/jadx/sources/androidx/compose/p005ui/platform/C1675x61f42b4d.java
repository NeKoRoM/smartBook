package androidx.compose.p005ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$1 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", m151441f = "PlatformTextInputModifierNode.kt", m151442l = {239}, m151443m = "startInputMethod")
final class C1675x61f42b4d extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f29007l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1 f29008m;

    /* JADX INFO: renamed from: n */
    int f29009n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1675x61f42b4d(ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1 chainedPlatformTextInputInterceptor$textInputSession$2$scope$1, Continuation continuation) {
        super(continuation);
        this.f29008m = chainedPlatformTextInputInterceptor$textInputSession$2$scope$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f29007l = obj;
        this.f29009n |= Integer.MIN_VALUE;
        return this.f29008m.mo21100a(null, this);
    }
}
