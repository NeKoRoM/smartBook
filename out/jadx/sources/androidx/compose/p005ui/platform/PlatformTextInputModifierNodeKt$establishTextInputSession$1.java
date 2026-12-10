package androidx.compose.p005ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", m151441f = "PlatformTextInputModifierNode.kt", m151442l = {143}, m151443m = "establishTextInputSession")
final class PlatformTextInputModifierNodeKt$establishTextInputSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f29213l;

    /* JADX INFO: renamed from: m */
    int f29214m;

    PlatformTextInputModifierNodeKt$establishTextInputSession$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f29213l = obj;
        this.f29214m |= Integer.MIN_VALUE;
        return PlatformTextInputModifierNodeKt.m21354c(null, null, this);
    }
}
