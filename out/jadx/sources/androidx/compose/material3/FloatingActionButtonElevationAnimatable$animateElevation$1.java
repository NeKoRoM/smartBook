package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.FloatingActionButtonElevationAnimatable", m151441f = "FloatingActionButton.kt", m151442l = {650}, m151443m = "animateElevation")
final class FloatingActionButtonElevationAnimatable$animateElevation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f18083l;

    /* JADX INFO: renamed from: m */
    Object f18084m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f18085n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FloatingActionButtonElevationAnimatable f18086o;

    /* JADX INFO: renamed from: p */
    int f18087p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevationAnimatable$animateElevation$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, Continuation continuation) {
        super(continuation);
        this.f18086o = floatingActionButtonElevationAnimatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f18085n = obj;
        this.f18087p |= Integer.MIN_VALUE;
        return this.f18086o.m11809b(null, this);
    }
}
