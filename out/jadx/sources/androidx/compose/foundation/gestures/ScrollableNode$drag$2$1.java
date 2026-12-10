package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", m151441f = "Scrollable.kt", m151442l = {344}, m151443m = "invokeSuspend")
final class ScrollableNode$drag$2$1 extends SuspendLambda implements Function2<NestedScrollScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6825l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6826m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f6827n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ScrollingLogic f6828o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollableNode$drag$2$1(Function2 function2, ScrollingLogic scrollingLogic, Continuation continuation) {
        super(2, continuation);
        this.f6827n = function2;
        this.f6828o = scrollingLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollableNode$drag$2$1 scrollableNode$drag$2$1 = new ScrollableNode$drag$2$1(this.f6827n, this.f6828o, continuation);
        scrollableNode$drag$2$1.f6826m = obj;
        return scrollableNode$drag$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(NestedScrollScope nestedScrollScope, Continuation continuation) {
        return ((ScrollableNode$drag$2$1) create(nestedScrollScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6825l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final NestedScrollScope nestedScrollScope = (NestedScrollScope) this.f6826m;
            Function2 function2 = this.f6827n;
            final ScrollingLogic scrollingLogic = this.f6828o;
            Function1<DragEvent.DragDelta, Unit> function1 = new Function1<DragEvent.DragDelta, Unit>() { // from class: androidx.compose.foundation.gestures.ScrollableNode$drag$2$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4755b(DragEvent.DragDelta dragDelta) {
                    nestedScrollScope.mo4704a(scrollingLogic.m4792x(dragDelta.getDelta()), NestedScrollSource.INSTANCE.m19254b());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4755b((DragEvent.DragDelta) obj2);
                    return Unit.f175455a;
                }
            };
            this.f6825l = 1;
            if (function2.invoke(function1, this) == objF) {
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
