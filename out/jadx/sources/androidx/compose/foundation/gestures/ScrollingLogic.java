package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001O\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u0011*\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u0011*\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u0010*\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u00020\u0010*\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u0011*\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001b\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0086@ø\u0001\u0001¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001dH\u0086@ø\u0001\u0001¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010%JC\u0010-\u001a\u00020\u001f2\b\b\u0002\u0010'\u001a\u00020&2'\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020)\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0*\u0012\u0006\u0012\u0004\u0018\u00010\u00010(¢\u0006\u0002\b+H\u0086@¢\u0006\u0004\b-\u0010.J?\u0010/\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u0010%J\u0016\u00102\u001a\u00020\u0010*\u00020\u001dH\u0002ø\u0001\u0001¢\u0006\u0004\b2\u0010\u0017J\u0016\u00103\u001a\u00020\u001d*\u00020\u001dH\u0002ø\u0001\u0001¢\u0006\u0004\b3\u0010\u0015J\u001e\u00105\u001a\u00020\u001d*\u00020\u001d2\u0006\u00104\u001a\u00020\u0010H\u0002ø\u0001\u0001¢\u0006\u0004\b5\u00106J&\u0010;\u001a\u00020\u0011*\u0002072\u0006\u00108\u001a\u00020\u00112\u0006\u0010:\u001a\u000209H\u0002ø\u0001\u0001¢\u0006\u0004\b;\u0010<R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010K\u001a\u0002098\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010%\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006Y"}, m150671d2 = {"Landroidx/compose/foundation/gestures/ScrollingLogic;", "", "Landroidx/compose/foundation/gestures/ScrollableState;", "scrollableState", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "reverseDirection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "nestedScrollDispatcher", "<init>", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "", "Landroidx/compose/ui/geometry/Offset;", "B", "(F)J", "x", "(J)J", "A", "(J)F", "t", "(F)F", "u", "scroll", "r", "Landroidx/compose/ui/unit/Velocity;", "initialVelocity", "", CampaignEx.JSON_KEY_AD_Q, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "available", C13832nb.f102296q, "w", "()Z", "Landroidx/compose/foundation/MutatePriority;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/NestedScrollScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "v", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/OverscrollEffect;ZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)Z", TtmlNode.TAG_P, "z", "y", "newValue", "D", "(JF)J", "Landroidx/compose/foundation/gestures/ScrollScope;", "delta", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "s", "(Landroidx/compose/foundation/gestures/ScrollScope;JI)J", "a", "Landroidx/compose/foundation/gestures/ScrollableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/OverscrollEffect;", "c", "Landroidx/compose/foundation/gestures/FlingBehavior;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/gestures/Orientation;", "e", "Z", "f", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "g", "I", "latestScrollSource", "h", "Landroidx/compose/foundation/gestures/ScrollScope;", "outerStateScope", "androidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1", "i", "Landroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1;", "nestedScrollScope", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "performScrollForOverscroll", "o", "shouldDispatchOverscroll", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ScrollingLogic {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private ScrollableState scrollableState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private FlingBehavior flingBehavior;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Orientation orientation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean reverseDirection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private NestedScrollDispatcher nestedScrollDispatcher;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int latestScrollSource = NestedScrollSource.INSTANCE.m19254b();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ScrollScope outerStateScope = ScrollableKt.f6790b;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ScrollingLogic$nestedScrollScope$1 nestedScrollScope = new NestedScrollScope() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1
        @Override // androidx.compose.foundation.gestures.NestedScrollScope
        /* JADX INFO: renamed from: a */
        public long mo4704a(long offset, int source) {
            this.f6880a.latestScrollSource = source;
            OverscrollEffect overscrollEffect = this.f6880a.overscrollEffect;
            if (overscrollEffect != null && this.f6880a.m4777o()) {
                return overscrollEffect.mo3809c(offset, this.f6880a.latestScrollSource, this.f6880a.performScrollForOverscroll);
            }
            return this.f6880a.m4778s(this.f6880a.outerStateScope, offset, source);
        }

        @Override // androidx.compose.foundation.gestures.NestedScrollScope
        /* JADX INFO: renamed from: b */
        public long mo4705b(long offset, int source) {
            return this.f6880a.m4778s(this.f6880a.outerStateScope, offset, source);
        }
    };

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Function1 performScrollForOverscroll = new Function1<Offset, Offset>() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$performScrollForOverscroll$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final long m4795b(long j3) {
            ScrollScope scrollScope = this.f6885g.outerStateScope;
            ScrollingLogic scrollingLogic = this.f6885g;
            return scrollingLogic.m4778s(scrollScope, j3, scrollingLogic.latestScrollSource);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Offset.m17453d(m4795b(((Offset) obj).getPackedValue()));
        }
    };

    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1] */
    public ScrollingLogic(ScrollableState scrollableState, OverscrollEffect overscrollEffect, FlingBehavior flingBehavior, Orientation orientation, boolean z2, NestedScrollDispatcher nestedScrollDispatcher) {
        this.scrollableState = scrollableState;
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        this.orientation = orientation;
        this.reverseDirection = z2;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final long m4763D(long j3, float f3) {
        return this.orientation == Orientation.Horizontal ? Velocity.m23688e(j3, f3, 0.0f, 2, null) : Velocity.m23688e(j3, 0.0f, f3, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final boolean m4777o() {
        return this.scrollableState.mo4233c() || this.scrollableState.mo4234d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final long m4778s(ScrollScope scrollScope, long j3, int i3) {
        long jM19224d = this.nestedScrollDispatcher.m19224d(j3, i3);
        long jM17466q = Offset.m17466q(j3, jM19224d);
        long jM4789u = m4789u(m4782B(scrollScope.mo4568a(m4781A(m4789u(m4792x(jM17466q))))));
        return Offset.m17467r(Offset.m17467r(jM19224d, jM4789u), this.nestedScrollDispatcher.m19222b(jM4789u, Offset.m17466q(jM17466q, jM4789u), i3));
    }

    /* JADX INFO: renamed from: y */
    private final long m4779y(long j3) {
        return this.orientation == Orientation.Horizontal ? Velocity.m23688e(j3, 0.0f, 0.0f, 1, null) : Velocity.m23688e(j3, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final float m4780z(long j3) {
        return this.orientation == Orientation.Horizontal ? Velocity.m23691h(j3) : Velocity.m23692i(j3);
    }

    /* JADX INFO: renamed from: A */
    public final float m4781A(long j3) {
        return this.orientation == Orientation.Horizontal ? Offset.m17462m(j3) : Offset.m17463n(j3);
    }

    /* JADX INFO: renamed from: B */
    public final long m4782B(float f3) {
        if (f3 == 0.0f) {
            return Offset.INSTANCE.m17474c();
        }
        return this.orientation == Orientation.Horizontal ? OffsetKt.m17475a(f3, 0.0f) : OffsetKt.m17475a(0.0f, f3);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m4783C(ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean reverseDirection, FlingBehavior flingBehavior, NestedScrollDispatcher nestedScrollDispatcher) {
        boolean z2;
        boolean z3 = true;
        if (Intrinsics.m151739e(this.scrollableState, scrollableState)) {
            z2 = false;
        } else {
            this.scrollableState = scrollableState;
            z2 = true;
        }
        this.overscrollEffect = overscrollEffect;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z2 = true;
        }
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z3 = z2;
        }
        this.flingBehavior = flingBehavior;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m4784n(long j3, Continuation continuation) {
        ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$1;
        Ref.LongRef longRef;
        if (continuation instanceof ScrollingLogic$doFlingAnimation$1) {
            scrollingLogic$doFlingAnimation$1 = (ScrollingLogic$doFlingAnimation$1) continuation;
            int i3 = scrollingLogic$doFlingAnimation$1.f6869o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scrollingLogic$doFlingAnimation$1.f6869o = i3 - Integer.MIN_VALUE;
            } else {
                scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuation);
            }
        } else {
            scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuation);
        }
        Object obj = scrollingLogic$doFlingAnimation$1.f6867m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = scrollingLogic$doFlingAnimation$1.f6869o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.f175968b = j3;
            MutatePriority mutatePriority = MutatePriority.Default;
            Function2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this, longRef2, j3, null);
            scrollingLogic$doFlingAnimation$1.f6866l = longRef2;
            scrollingLogic$doFlingAnimation$1.f6869o = 1;
            if (m4790v(mutatePriority, scrollingLogic$doFlingAnimation$2, scrollingLogic$doFlingAnimation$1) == objF) {
                return objF;
            }
            longRef = longRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) scrollingLogic$doFlingAnimation$1.f6866l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(longRef.f175968b);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m4785p() {
        return this.orientation == Orientation.Vertical;
    }

    /* JADX INFO: renamed from: q */
    public final Object m4786q(long j3, Continuation continuation) {
        long jM4779y = m4779y(j3);
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this, null);
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        if (overscrollEffect == null || !m4777o()) {
            Object objInvoke = scrollingLogic$onDragStopped$performFling$1.invoke(Velocity.m23685b(jM4779y), continuation);
            return objInvoke == IntrinsicsKt.m151432f() ? objInvoke : Unit.f175455a;
        }
        Object objMo3810d = overscrollEffect.mo3810d(jM4779y, scrollingLogic$onDragStopped$performFling$1, continuation);
        return objMo3810d == IntrinsicsKt.m151432f() ? objMo3810d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: r */
    public final long m4787r(long scroll) {
        return this.scrollableState.mo4232b() ? Offset.INSTANCE.m17474c() : m4782B(m4788t(this.scrollableState.mo4231a(m4788t(m4781A(scroll)))));
    }

    /* JADX INFO: renamed from: t */
    public final float m4788t(float f3) {
        return this.reverseDirection ? f3 * (-1) : f3;
    }

    /* JADX INFO: renamed from: u */
    public final long m4789u(long j3) {
        return this.reverseDirection ? Offset.m17468s(j3, -1.0f) : j3;
    }

    /* JADX INFO: renamed from: v */
    public final Object m4790v(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objMo4235e = this.scrollableState.mo4235e(mutatePriority, new ScrollingLogic$scroll$2(this, function2, null), continuation);
        return objMo4235e == IntrinsicsKt.m151432f() ? objMo4235e : Unit.f175455a;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m4791w() {
        if (!this.scrollableState.mo4232b()) {
            OverscrollEffect overscrollEffect = this.overscrollEffect;
            if (!(overscrollEffect != null ? overscrollEffect.mo3807a() : false)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final long m4792x(long j3) {
        return this.orientation == Orientation.Horizontal ? Offset.m17456g(j3, 0.0f, 0.0f, 1, null) : Offset.m17456g(j3, 0.0f, 0.0f, 2, null);
    }
}
