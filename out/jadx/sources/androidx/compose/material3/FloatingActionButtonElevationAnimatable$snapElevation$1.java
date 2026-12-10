package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.FloatingActionButtonElevationAnimatable", m151441f = "FloatingActionButton.kt", m151442l = {636}, m151443m = "snapElevation")
final class FloatingActionButtonElevationAnimatable$snapElevation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f18088l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f18089m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FloatingActionButtonElevationAnimatable f18090n;

    /* JADX INFO: renamed from: o */
    int f18091o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevationAnimatable$snapElevation$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, Continuation continuation) {
        super(continuation);
        this.f18090n = floatingActionButtonElevationAnimatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f18089m = obj;
        this.f18091o |= Integer.MIN_VALUE;
        return this.f18090n.m11808e(this);
    }
}
