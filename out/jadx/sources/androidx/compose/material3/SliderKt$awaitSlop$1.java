package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.SliderKt", m151441f = "Slider.kt", m151442l = {1426}, m151443m = "awaitSlop-8vUncbI")
final class SliderKt$awaitSlop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f20457l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f20458m;

    /* JADX INFO: renamed from: n */
    int f20459n;

    SliderKt$awaitSlop$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f20458m = obj;
        this.f20459n |= Integer.MIN_VALUE;
        return SliderKt.m12783u(null, 0L, 0, this);
    }
}
