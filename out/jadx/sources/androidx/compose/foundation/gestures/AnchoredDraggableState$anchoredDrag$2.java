package androidx.compose.foundation.gestures;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2", m151441f = "AnchoredDraggable.kt", m151442l = {835}, m151443m = "invokeSuspend")
final class AnchoredDraggableState$anchoredDrag$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6301l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AnchoredDraggableState f6302m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function3 f6303n;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "latestAnchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2", m151441f = "AnchoredDraggable.kt", m151442l = {836}, m151443m = "invokeSuspend")
    static final class C06202<T> extends SuspendLambda implements Function2<DraggableAnchors<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6305l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f6306m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Function3 f6307n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AnchoredDraggableState f6308o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06202(Function3 function3, AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
            super(2, continuation);
            this.f6307n = function3;
            this.f6308o = anchoredDraggableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06202 c06202 = new C06202(this.f6307n, this.f6308o, continuation);
            c06202.f6306m = obj;
            return c06202;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(DraggableAnchors draggableAnchors, Continuation continuation) {
            return ((C06202) create(draggableAnchors, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6305l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                DraggableAnchors draggableAnchors = (DraggableAnchors) this.f6306m;
                Function3 function3 = this.f6307n;
                AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.f6308o.anchoredDragScope;
                this.f6305l = 1;
                if (function3.invoke(anchoredDraggableState$anchoredDragScope$1, draggableAnchors, this) == objF) {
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
    AnchoredDraggableState$anchoredDrag$2(AnchoredDraggableState anchoredDraggableState, Function3 function3, Continuation continuation) {
        super(1, continuation);
        this.f6302m = anchoredDraggableState;
        this.f6303n = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new AnchoredDraggableState$anchoredDrag$2(this.f6302m, this.f6303n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((AnchoredDraggableState$anchoredDrag$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6301l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final AnchoredDraggableState anchoredDraggableState = this.f6302m;
            Function0<DraggableAnchors<T>> function0 = new Function0<DraggableAnchors<T>>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DraggableAnchors invoke() {
                    return anchoredDraggableState.m4478m();
                }
            };
            C06202 c06202 = new C06202(this.f6303n, this.f6302m, null);
            this.f6301l = 1;
            if (AnchoredDraggableKt.m4428n(function0, c06202, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        Object objMo4664b = this.f6302m.m4478m().mo4664b(this.f6302m.m4483s());
        if (objMo4664b != null) {
            if (Math.abs(this.f6302m.m4483s() - this.f6302m.m4478m().mo4667e(objMo4664b)) < 0.5f && ((Boolean) this.f6302m.getConfirmValueChange().invoke(objMo4664b)).booleanValue()) {
                this.f6302m.m4461C(objMo4664b);
                this.f6302m.m4473y(objMo4664b);
            }
        }
        return Unit.f175455a;
    }
}
