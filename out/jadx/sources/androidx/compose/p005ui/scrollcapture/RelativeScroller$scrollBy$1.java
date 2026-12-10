package androidx.compose.p005ui.scrollcapture;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.scrollcapture.RelativeScroller", m151441f = "ComposeScrollCaptureCallback.android.kt", m151442l = {306}, m151443m = "scrollBy")
final class RelativeScroller$scrollBy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f29470l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f29471m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RelativeScroller f29472n;

    /* JADX INFO: renamed from: o */
    int f29473o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RelativeScroller$scrollBy$1(RelativeScroller relativeScroller, Continuation continuation) {
        super(continuation);
        this.f29472n = relativeScroller;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f29471m = obj;
        this.f29473o |= Integer.MIN_VALUE;
        return this.f29472n.m21617e(0.0f, this);
    }
}
