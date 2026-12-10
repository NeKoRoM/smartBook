package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1", m151441f = "Scrollable.kt", m151442l = {549}, m151443m = "invokeSuspend")
final class ScrollableNode$processMouseWheelEvent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6840l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ScrollableNode f6841m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f6842n;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1$1", m151441f = "Scrollable.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C06401 extends SuspendLambda implements Function2<NestedScrollScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6843l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f6844m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ long f6845n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06401(long j3, Continuation continuation) {
            super(2, continuation);
            this.f6845n = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06401 c06401 = new C06401(this.f6845n, continuation);
            c06401.f6844m = obj;
            return c06401;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NestedScrollScope nestedScrollScope, Continuation continuation) {
            return ((C06401) create(nestedScrollScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f6843l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            ((NestedScrollScope) this.f6844m).mo4705b(this.f6845n, NestedScrollSource.INSTANCE.m19254b());
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollableNode$processMouseWheelEvent$2$1(ScrollableNode scrollableNode, long j3, Continuation continuation) {
        super(2, continuation);
        this.f6841m = scrollableNode;
        this.f6842n = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScrollableNode$processMouseWheelEvent$2$1(this.f6841m, this.f6842n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ScrollableNode$processMouseWheelEvent$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6840l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ScrollingLogic scrollingLogic = this.f6841m.scrollingLogic;
            MutatePriority mutatePriority = MutatePriority.UserInput;
            C06401 c06401 = new C06401(this.f6842n, null);
            this.f6840l = 1;
            if (scrollingLogic.m4790v(mutatePriority, c06401, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
