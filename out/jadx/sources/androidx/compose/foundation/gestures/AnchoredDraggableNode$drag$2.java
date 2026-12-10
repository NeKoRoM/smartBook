package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "it", "Landroidx/compose/foundation/gestures/DraggableAnchors;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2", m151441f = "AnchoredDraggable.kt", m151442l = {251}, m151443m = "invokeSuspend")
final class AnchoredDraggableNode$drag$2<T> extends SuspendLambda implements Function3<AnchoredDragScope, DraggableAnchors<T>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6260l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6261m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f6262n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AnchoredDraggableNode f6263o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableNode$drag$2(Function2 function2, AnchoredDraggableNode anchoredDraggableNode, Continuation continuation) {
        super(3, continuation);
        this.f6262n = function2;
        this.f6263o = anchoredDraggableNode;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AnchoredDragScope anchoredDragScope, DraggableAnchors draggableAnchors, Continuation continuation) {
        AnchoredDraggableNode$drag$2 anchoredDraggableNode$drag$2 = new AnchoredDraggableNode$drag$2(this.f6262n, this.f6263o, continuation);
        anchoredDraggableNode$drag$2.f6261m = anchoredDragScope;
        return anchoredDraggableNode$drag$2.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6260l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.f6261m;
            Function2 function2 = this.f6262n;
            final AnchoredDraggableNode anchoredDraggableNode = this.f6263o;
            Function1<DragEvent.DragDelta, Unit> function1 = new Function1<DragEvent.DragDelta, Unit>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4456b(DragEvent.DragDelta dragDelta) {
                    if (anchoredDraggableNode.overscrollEffect == null) {
                        AnchoredDragScope anchoredDragScope2 = anchoredDragScope;
                        AnchoredDraggableState anchoredDraggableState = anchoredDraggableNode.state;
                        AnchoredDraggableNode anchoredDraggableNode2 = anchoredDraggableNode;
                        AbstractC0648a.m4874a(anchoredDragScope2, anchoredDraggableState.m4487w(anchoredDraggableNode2.m4447f3(anchoredDraggableNode2.m4445d3(dragDelta.getDelta()))), 0.0f, 2, null);
                        return;
                    }
                    OverscrollEffect overscrollEffect = anchoredDraggableNode.overscrollEffect;
                    Intrinsics.m151741g(overscrollEffect);
                    long jM4445d3 = anchoredDraggableNode.m4445d3(dragDelta.getDelta());
                    int iM19254b = NestedScrollSource.INSTANCE.m19254b();
                    final AnchoredDraggableNode anchoredDraggableNode3 = anchoredDraggableNode;
                    final AnchoredDragScope anchoredDragScope3 = anchoredDragScope;
                    overscrollEffect.mo3809c(jM4445d3, iM19254b, new Function1<Offset, Offset>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableNode.drag.2.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final long m4457b(long j3) {
                            float fM4487w = anchoredDraggableNode3.state.m4487w(anchoredDraggableNode3.m4447f3(j3));
                            AnchoredDraggableNode anchoredDraggableNode4 = anchoredDraggableNode3;
                            long jM4448g3 = anchoredDraggableNode4.m4448g3(fM4487w - anchoredDraggableNode4.state.m4488x());
                            AbstractC0648a.m4874a(anchoredDragScope3, fM4487w, 0.0f, 2, null);
                            return jM4448g3;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            return Offset.m17453d(m4457b(((Offset) obj2).getPackedValue()));
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4456b((DragEvent.DragDelta) obj2);
                    return Unit.f175455a;
                }
            };
            this.f6260l = 1;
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
