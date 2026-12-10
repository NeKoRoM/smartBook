package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.animation.core.Animatable;
import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$finish$2", m151441f = "MaterialPredictiveBackAnimatable.kt", m151442l = {BuildConfig.API_LEVEL}, m151443m = "invokeSuspend")
final class MaterialPredictiveBackAnimatable$finish$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61430l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f61431m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MaterialPredictiveBackAnimatable f61432n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ float f61433o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ float f61434p;

    /* JADX INFO: renamed from: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$finish$2$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$finish$2$1", m151441f = "MaterialPredictiveBackAnimatable.kt", m151442l = {116}, m151443m = "invokeSuspend")
    static final class C54051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f61435l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ MaterialPredictiveBackAnimatable f61436m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ float f61437n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ float f61438o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C54051(MaterialPredictiveBackAnimatable materialPredictiveBackAnimatable, float f3, float f4, Continuation continuation) {
            super(2, continuation);
            this.f61436m = materialPredictiveBackAnimatable;
            this.f61437n = f3;
            this.f61438o = f4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C54051(this.f61436m, this.f61437n, this.f61438o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C54051) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f61435l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Animatable animatable = this.f61436m.progressAnimatable;
                float f3 = this.f61437n;
                Float fM151436d = Boxing.m151436d(f3 + ((1.0f - f3) * this.f61438o));
                this.f61435l = 1;
                if (Animatable.m3181f(animatable, fM151436d, null, null, null, this, 14, null) == objF) {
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

    /* JADX INFO: renamed from: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$finish$2$2 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$finish$2$2", m151441f = "MaterialPredictiveBackAnimatable.kt", m151442l = {117}, m151443m = "invokeSuspend")
    static final class C54062 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f61439l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ MaterialPredictiveBackAnimatable f61440m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C54062(MaterialPredictiveBackAnimatable materialPredictiveBackAnimatable, Continuation continuation) {
            super(2, continuation);
            this.f61440m = materialPredictiveBackAnimatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C54062(this.f61440m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C54062) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f61439l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Animatable animatable = this.f61440m.finishProgressAnimatable;
                Float fM151436d = Boxing.m151436d(0.0f);
                this.f61439l = 1;
                if (Animatable.m3181f(animatable, fM151436d, null, null, null, this, 14, null) == objF) {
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
    MaterialPredictiveBackAnimatable$finish$2(MaterialPredictiveBackAnimatable materialPredictiveBackAnimatable, float f3, float f4, Continuation continuation) {
        super(2, continuation);
        this.f61432n = materialPredictiveBackAnimatable;
        this.f61433o = f3;
        this.f61434p = f4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MaterialPredictiveBackAnimatable$finish$2 materialPredictiveBackAnimatable$finish$2 = new MaterialPredictiveBackAnimatable$finish$2(this.f61432n, this.f61433o, this.f61434p, continuation);
        materialPredictiveBackAnimatable$finish$2.f61431m = obj;
        return materialPredictiveBackAnimatable$finish$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MaterialPredictiveBackAnimatable$finish$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f61430l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f61431m;
            Job[] jobArr = {BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C54051(this.f61432n, this.f61433o, this.f61434p, null), 3, null), BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C54062(this.f61432n, null), 3, null)};
            this.f61430l = 1;
            if (AwaitKt.m158277d(jobArr, this) == objF) {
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
