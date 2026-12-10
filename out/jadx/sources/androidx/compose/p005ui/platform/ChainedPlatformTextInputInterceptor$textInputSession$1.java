package androidx.compose.p005ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor", m151441f = "PlatformTextInputModifierNode.kt", m151442l = {229}, m151443m = "textInputSession")
final class ChainedPlatformTextInputInterceptor$textInputSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f28996l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ChainedPlatformTextInputInterceptor f28997m;

    /* JADX INFO: renamed from: n */
    int f28998n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChainedPlatformTextInputInterceptor$textInputSession$1(ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor, Continuation continuation) {
        super(continuation);
        this.f28997m = chainedPlatformTextInputInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f28996l = obj;
        this.f28998n |= Integer.MIN_VALUE;
        return this.f28997m.m21143d(null, null, this);
    }
}
