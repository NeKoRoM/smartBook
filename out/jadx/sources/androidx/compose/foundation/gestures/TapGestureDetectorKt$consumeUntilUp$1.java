package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", m151441f = "TapGestureDetector.kt", m151442l = {195}, m151443m = "consumeUntilUp")
final class TapGestureDetectorKt$consumeUntilUp$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6901l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6902m;

    /* JADX INFO: renamed from: n */
    int f6903n;

    TapGestureDetectorKt$consumeUntilUp$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6902m = obj;
        this.f6903n |= Integer.MIN_VALUE;
        return TapGestureDetectorKt.m4803g(null, this);
    }
}
