package androidx.compose.foundation.pager;

import com.unity3d.mediation.LevelPlayAdError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.pager.PagerState", m151441f = "PagerState.kt", m151442l = {LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, 634}, m151443m = "scroll$suspendImpl")
final class PagerState$scroll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f9355l;

    /* JADX INFO: renamed from: m */
    Object f9356m;

    /* JADX INFO: renamed from: n */
    Object f9357n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f9358o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ PagerState f9359p;

    /* JADX INFO: renamed from: q */
    int f9360q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerState$scroll$1(PagerState pagerState, Continuation continuation) {
        super(continuation);
        this.f9359p = pagerState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f9358o = obj;
        this.f9360q |= Integer.MIN_VALUE;
        return PagerState.m6727X(this.f9359p, null, null, this);
    }
}
