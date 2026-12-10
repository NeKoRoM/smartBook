package androidx.compose.material;

import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.mediation.LevelPlayAdError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;", "velocity", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SwipeableKt$swipeable$3$4$1", m151441f = "Swipeable.kt", m151442l = {}, m151443m = "invokeSuspend")
final class SwipeableKt$swipeable$3$4$1 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f14638l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f14639m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ float f14640n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SwipeableState f14641o;

    /* JADX INFO: renamed from: androidx.compose.material.SwipeableKt$swipeable$3$4$1$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.SwipeableKt$swipeable$3$4$1$1", m151441f = "Swipeable.kt", m151442l = {LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID}, m151443m = "invokeSuspend")
    static final class C11101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f14642l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ SwipeableState f14643m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ float f14644n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11101(SwipeableState swipeableState, float f3, Continuation continuation) {
            super(2, continuation);
            this.f14643m = swipeableState;
            this.f14644n = f3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C11101(this.f14643m, this.f14644n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C11101) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f14642l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SwipeableState swipeableState = this.f14643m;
                float f3 = this.f14644n;
                this.f14642l = 1;
                if (swipeableState.m10261z(f3, this) == objF) {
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
    SwipeableKt$swipeable$3$4$1(SwipeableState swipeableState, Continuation continuation) {
        super(3, continuation);
        this.f14641o = swipeableState;
    }

    /* JADX INFO: renamed from: g */
    public final Object m10226g(CoroutineScope coroutineScope, float f3, Continuation continuation) {
        SwipeableKt$swipeable$3$4$1 swipeableKt$swipeable$3$4$1 = new SwipeableKt$swipeable$3$4$1(this.f14641o, continuation);
        swipeableKt$swipeable$3$4$1.f14639m = coroutineScope;
        swipeableKt$swipeable$3$4$1.f14640n = f3;
        return swipeableKt$swipeable$3$4$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m10226g((CoroutineScope) obj, ((Number) obj2).floatValue(), (Continuation) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f14638l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        BuildersKt__Builders_commonKt.m158294d((CoroutineScope) this.f14639m, null, null, new C11101(this.f14641o, this.f14640n, null), 3, null);
        return Unit.f175455a;
    }
}
