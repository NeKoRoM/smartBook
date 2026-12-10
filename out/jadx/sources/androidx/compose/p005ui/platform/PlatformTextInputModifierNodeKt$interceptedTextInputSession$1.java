package androidx.compose.p005ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", m151441f = "PlatformTextInputModifierNode.kt", m151442l = {194, 196}, m151443m = "interceptedTextInputSession")
final class PlatformTextInputModifierNodeKt$interceptedTextInputSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f29215l;

    /* JADX INFO: renamed from: m */
    int f29216m;

    PlatformTextInputModifierNodeKt$interceptedTextInputSession$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f29215l = obj;
        this.f29216m |= Integer.MIN_VALUE;
        return PlatformTextInputModifierNodeKt.m21355d(null, null, null, this);
    }
}
