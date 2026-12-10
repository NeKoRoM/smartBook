package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollingLogic", m151441f = "Scrollable.kt", m151442l = {769}, m151443m = "doFlingAnimation-QWom1Mo")
final class ScrollingLogic$doFlingAnimation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6866l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6867m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ScrollingLogic f6868n;

    /* JADX INFO: renamed from: o */
    int f6869o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$doFlingAnimation$1(ScrollingLogic scrollingLogic, Continuation continuation) {
        super(continuation);
        this.f6868n = scrollingLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6867m = obj;
        this.f6869o |= Integer.MIN_VALUE;
        return this.f6868n.m4784n(0L, this);
    }
}
