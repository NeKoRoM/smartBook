package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SliderKt", m151441f = "Slider.kt", m151442l = {821}, m151443m = "awaitSlop-8vUncbI")
final class SliderKt$awaitSlop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f14256l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f14257m;

    /* JADX INFO: renamed from: n */
    int f14258n;

    SliderKt$awaitSlop$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14257m = obj;
        this.f14258n |= Integer.MIN_VALUE;
        return SliderKt.m10058x(null, 0L, 0, this);
    }
}
