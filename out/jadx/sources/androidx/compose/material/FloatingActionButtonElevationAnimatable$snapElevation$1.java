package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", m151441f = "FloatingActionButton.kt", m151442l = {383}, m151443m = "snapElevation")
final class FloatingActionButtonElevationAnimatable$snapElevation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f13264l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f13265m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FloatingActionButtonElevationAnimatable f13266n;

    /* JADX INFO: renamed from: o */
    int f13267o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevationAnimatable$snapElevation$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, Continuation continuation) {
        super(continuation);
        this.f13266n = floatingActionButtonElevationAnimatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13265m = obj;
        this.f13267o |= Integer.MIN_VALUE;
        return this.f13266n.m9699e(this);
    }
}
