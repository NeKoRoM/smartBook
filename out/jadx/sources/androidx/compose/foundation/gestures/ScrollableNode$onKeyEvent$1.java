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

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", m151441f = "Scrollable.kt", m151442l = {477}, m151443m = "invokeSuspend")
final class ScrollableNode$onKeyEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6834l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ScrollableNode f6835m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f6836n;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", m151441f = "Scrollable.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C06391 extends SuspendLambda implements Function2<NestedScrollScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6837l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f6838m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ long f6839n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06391(long j3, Continuation continuation) {
            super(2, continuation);
            this.f6839n = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06391 c06391 = new C06391(this.f6839n, continuation);
            c06391.f6838m = obj;
            return c06391;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NestedScrollScope nestedScrollScope, Continuation continuation) {
            return ((C06391) create(nestedScrollScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f6837l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            ((NestedScrollScope) this.f6838m).mo4705b(this.f6839n, NestedScrollSource.INSTANCE.m19254b());
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollableNode$onKeyEvent$1(ScrollableNode scrollableNode, long j3, Continuation continuation) {
        super(2, continuation);
        this.f6835m = scrollableNode;
        this.f6836n = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScrollableNode$onKeyEvent$1(this.f6835m, this.f6836n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ScrollableNode$onKeyEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6834l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ScrollingLogic scrollingLogic = this.f6835m.scrollingLogic;
            MutatePriority mutatePriority = MutatePriority.UserInput;
            C06391 c06391 = new C06391(this.f6836n, null);
            this.f6834l = 1;
            if (scrollingLogic.m4790v(mutatePriority, c06391, this) == objF) {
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
