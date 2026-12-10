package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", m151441f = "AndroidOverscroll.android.kt", m151442l = {533, 559}, m151443m = "applyToFling-BMRW4eQ")
final class AndroidEdgeEffectOverscrollEffect$applyToFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f5441l;

    /* JADX INFO: renamed from: m */
    long f5442m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f5443n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AndroidEdgeEffectOverscrollEffect f5444o;

    /* JADX INFO: renamed from: p */
    int f5445p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidEdgeEffectOverscrollEffect$applyToFling$1(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Continuation continuation) {
        super(continuation);
        this.f5444o = androidEdgeEffectOverscrollEffect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5443n = obj;
        this.f5445p |= Integer.MIN_VALUE;
        return this.f5444o.mo3810d(0L, null, this);
    }
}
