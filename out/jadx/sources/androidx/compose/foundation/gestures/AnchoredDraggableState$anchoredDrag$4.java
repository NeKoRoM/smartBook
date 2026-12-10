package androidx.compose.foundation.gestures;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", m151441f = "AnchoredDraggable.kt", m151442l = {882}, m151443m = "invokeSuspend")
final class AnchoredDraggableState$anchoredDrag$4 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6313l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AnchoredDraggableState f6314m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f6315n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function4 f6316o;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "<name for destructuring parameter 0>", "Lkotlin/Pair;", "Landroidx/compose/foundation/gestures/DraggableAnchors;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", m151441f = "AnchoredDraggable.kt", m151442l = {885}, m151443m = "invokeSuspend")
    static final class C06222<T> extends SuspendLambda implements Function2<Pair<? extends DraggableAnchors<T>, ? extends T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6318l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f6319m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Function4 f6320n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AnchoredDraggableState f6321o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06222(Function4 function4, AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
            super(2, continuation);
            this.f6320n = function4;
            this.f6321o = anchoredDraggableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06222 c06222 = new C06222(this.f6320n, this.f6321o, continuation);
            c06222.f6319m = obj;
            return c06222;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair pair, Continuation continuation) {
            return ((C06222) create(pair, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6318l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Pair pair = (Pair) this.f6319m;
                DraggableAnchors draggableAnchors = (DraggableAnchors) pair.getFirst();
                Object second = pair.getSecond();
                Function4 function4 = this.f6320n;
                AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.f6321o.anchoredDragScope;
                this.f6318l = 1;
                if (function4.mo2346z(anchoredDraggableState$anchoredDragScope$1, draggableAnchors, second, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$4(AnchoredDraggableState anchoredDraggableState, Object obj, Function4 function4, Continuation continuation) {
        super(1, continuation);
        this.f6314m = anchoredDraggableState;
        this.f6315n = obj;
        this.f6316o = function4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new AnchoredDraggableState$anchoredDrag$4(this.f6314m, this.f6315n, this.f6316o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((AnchoredDraggableState$anchoredDrag$4) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6313l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            this.f6314m.m4474z(this.f6315n);
            final AnchoredDraggableState anchoredDraggableState = this.f6314m;
            Function0<Pair<? extends DraggableAnchors<T>, ? extends T>> function0 = new Function0<Pair<? extends DraggableAnchors<T>, ? extends T>>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Pair invoke() {
                    return TuplesKt.m150704a(anchoredDraggableState.m4478m(), anchoredDraggableState.m4486v());
                }
            };
            C06222 c06222 = new C06222(this.f6316o, this.f6314m, null);
            this.f6313l = 1;
            if (AnchoredDraggableKt.m4428n(function0, c06222, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        if (((Boolean) this.f6314m.getConfirmValueChange().invoke(this.f6315n)).booleanValue()) {
            this.f6314m.anchoredDragScope.mo4412a(this.f6314m.m4478m().mo4667e(this.f6315n), this.f6314m.m4482r());
            this.f6314m.m4461C(this.f6315n);
            this.f6314m.m4473y(this.f6315n);
        }
        return Unit.f175455a;
    }
}
