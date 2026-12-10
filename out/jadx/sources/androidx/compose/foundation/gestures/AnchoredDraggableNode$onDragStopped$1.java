package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.p005ui.unit.Velocity;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1", m151441f = "AnchoredDraggable.kt", m151442l = {275, 277}, m151443m = "invokeSuspend")
final class AnchoredDraggableNode$onDragStopped$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f6268l;

    /* JADX INFO: renamed from: m */
    int f6269m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AnchoredDraggableNode f6270n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f6271o;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "availableVelocity"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1", m151441f = "AnchoredDraggable.kt", m151442l = {280}, m151443m = "invokeSuspend")
    static final class C06161 extends SuspendLambda implements Function2<Velocity, Continuation<? super Velocity>, Object> {

        /* JADX INFO: renamed from: l */
        Object f6272l;

        /* JADX INFO: renamed from: m */
        int f6273m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ long f6274n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AnchoredDraggableNode f6275o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06161(AnchoredDraggableNode anchoredDraggableNode, Continuation continuation) {
            super(2, continuation);
            this.f6275o = anchoredDraggableNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06161 c06161 = new C06161(this.f6275o, continuation);
            c06161.f6274n = ((Velocity) obj).getPackedValue();
            return c06161;
        }

        /* JADX INFO: renamed from: g */
        public final Object m4458g(long j3, Continuation continuation) {
            return ((C06161) create(Velocity.m23685b(j3), continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m4458g(((Velocity) obj).getPackedValue(), (Continuation) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnchoredDraggableNode anchoredDraggableNode;
            long j3;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6273m;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                long j4 = this.f6274n;
                AnchoredDraggableNode anchoredDraggableNode2 = this.f6275o;
                AnchoredDraggableState anchoredDraggableState = anchoredDraggableNode2.state;
                float fM4446e3 = this.f6275o.m4446e3(j4);
                this.f6272l = anchoredDraggableNode2;
                this.f6274n = j4;
                this.f6273m = 1;
                Object objM4475D = anchoredDraggableState.m4475D(fM4446e3, this);
                if (objM4475D == objF) {
                    return objF;
                }
                anchoredDraggableNode = anchoredDraggableNode2;
                obj = objM4475D;
                j3 = j4;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = this.f6274n;
                anchoredDraggableNode = (AnchoredDraggableNode) this.f6272l;
                ResultKt.m150695b(obj);
            }
            long jM4449h3 = anchoredDraggableNode.m4449h3(((Number) obj).floatValue());
            float fM4488x = this.f6275o.state.m4488x();
            float fMo4666d = this.f6275o.state.m4478m().mo4666d();
            if (fM4488x >= this.f6275o.state.m4478m().mo4668f() || fM4488x <= fMo4666d) {
                j3 = jM4449h3;
            }
            return Velocity.m23685b(j3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableNode$onDragStopped$1(AnchoredDraggableNode anchoredDraggableNode, long j3, Continuation continuation) {
        super(2, continuation);
        this.f6270n = anchoredDraggableNode;
        this.f6271o = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AnchoredDraggableNode$onDragStopped$1(this.f6270n, this.f6271o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AnchoredDraggableNode$onDragStopped$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnchoredDraggableNode anchoredDraggableNode;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6269m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (this.f6270n.overscrollEffect == null) {
                AnchoredDraggableNode anchoredDraggableNode2 = this.f6270n;
                AnchoredDraggableState anchoredDraggableState = anchoredDraggableNode2.state;
                AnchoredDraggableNode anchoredDraggableNode3 = this.f6270n;
                float fM4446e3 = anchoredDraggableNode3.m4446e3(anchoredDraggableNode3.m4444c3(this.f6271o));
                this.f6268l = anchoredDraggableNode2;
                this.f6269m = 1;
                Object objM4475D = anchoredDraggableState.m4475D(fM4446e3, this);
                if (objM4475D == objF) {
                    return objF;
                }
                anchoredDraggableNode = anchoredDraggableNode2;
                obj = objM4475D;
                anchoredDraggableNode.m4449h3(((Number) obj).floatValue());
            } else {
                OverscrollEffect overscrollEffect = this.f6270n.overscrollEffect;
                Intrinsics.m151741g(overscrollEffect);
                long jM4444c3 = this.f6270n.m4444c3(this.f6271o);
                C06161 c06161 = new C06161(this.f6270n, null);
                this.f6269m = 2;
                if (overscrollEffect.mo3810d(jM4444c3, c06161, this) == objF) {
                    return objF;
                }
            }
        } else if (i3 == 1) {
            anchoredDraggableNode = (AnchoredDraggableNode) this.f6268l;
            ResultKt.m150695b(obj);
            anchoredDraggableNode.m4449h3(((Number) obj).floatValue());
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
