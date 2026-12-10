package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", m151441f = "FloatingActionButton.kt", m151442l = {397}, m151443m = "animateElevation")
final class FloatingActionButtonElevationAnimatable$animateElevation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f13259l;

    /* JADX INFO: renamed from: m */
    Object f13260m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f13261n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FloatingActionButtonElevationAnimatable f13262o;

    /* JADX INFO: renamed from: p */
    int f13263p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevationAnimatable$animateElevation$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, Continuation continuation) {
        super(continuation);
        this.f13262o = floatingActionButtonElevationAnimatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13261n = obj;
        this.f13263p |= Integer.MIN_VALUE;
        return this.f13262o.m9700b(null, this);
    }
}
