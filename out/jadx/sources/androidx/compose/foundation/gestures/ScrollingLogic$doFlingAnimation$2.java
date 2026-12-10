package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", m151441f = "Scrollable.kt", m151442l = {782}, m151443m = "invokeSuspend")
final class ScrollingLogic$doFlingAnimation$2 extends SuspendLambda implements Function2<NestedScrollScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f6870l;

    /* JADX INFO: renamed from: m */
    Object f6871m;

    /* JADX INFO: renamed from: n */
    long f6872n;

    /* JADX INFO: renamed from: o */
    int f6873o;

    /* JADX INFO: renamed from: p */
    private /* synthetic */ Object f6874p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ScrollingLogic f6875q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Ref.LongRef f6876r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ long f6877s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$doFlingAnimation$2(ScrollingLogic scrollingLogic, Ref.LongRef longRef, long j3, Continuation continuation) {
        super(2, continuation);
        this.f6875q = scrollingLogic;
        this.f6876r = longRef;
        this.f6877s = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.f6875q, this.f6876r, this.f6877s, continuation);
        scrollingLogic$doFlingAnimation$2.f6874p = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(NestedScrollScope nestedScrollScope, Continuation continuation) {
        return ((ScrollingLogic$doFlingAnimation$2) create(nestedScrollScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScrollingLogic scrollingLogic;
        Ref.LongRef longRef;
        ScrollingLogic scrollingLogic2;
        long j3;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6873o;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final NestedScrollScope nestedScrollScope = (NestedScrollScope) this.f6874p;
            final ScrollingLogic scrollingLogic3 = this.f6875q;
            ScrollScope scrollScope = new ScrollScope() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$reverseScope$1
                @Override // androidx.compose.foundation.gestures.ScrollScope
                /* JADX INFO: renamed from: a */
                public float mo4568a(float pixels) {
                    ScrollingLogic scrollingLogic4 = scrollingLogic3;
                    return scrollingLogic4.m4788t(scrollingLogic4.m4781A(nestedScrollScope.mo4704a(scrollingLogic4.m4789u(scrollingLogic4.m4782B(pixels)), NestedScrollSource.INSTANCE.m19253a())));
                }
            };
            scrollingLogic = this.f6875q;
            Ref.LongRef longRef2 = this.f6876r;
            long j4 = this.f6877s;
            FlingBehavior flingBehavior = scrollingLogic.flingBehavior;
            long j5 = longRef2.f175968b;
            float fM4788t = scrollingLogic.m4788t(scrollingLogic.m4780z(j4));
            this.f6874p = scrollingLogic;
            this.f6870l = scrollingLogic;
            this.f6871m = longRef2;
            this.f6872n = j5;
            this.f6873o = 1;
            Object objMo4555b = flingBehavior.mo4555b(scrollScope, fM4788t, this);
            if (objMo4555b == objF) {
                return objF;
            }
            longRef = longRef2;
            obj = objMo4555b;
            scrollingLogic2 = scrollingLogic;
            j3 = j5;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = this.f6872n;
            longRef = (Ref.LongRef) this.f6871m;
            scrollingLogic = (ScrollingLogic) this.f6870l;
            scrollingLogic2 = (ScrollingLogic) this.f6874p;
            ResultKt.m150695b(obj);
        }
        longRef.f175968b = scrollingLogic.m4763D(j3, scrollingLogic2.m4788t(((Number) obj).floatValue()));
        return Unit.f175455a;
    }
}
