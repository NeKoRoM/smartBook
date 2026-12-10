package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import com.google.api.Service;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.DefaultStackAnimator$invoke$1", m151441f = "DefaultStackAnimator.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class DefaultStackAnimator$invoke$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61260l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AnimationState f61261m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DefaultStackAnimator f61262n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function0 f61263o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultStackAnimator$invoke$1(AnimationState animationState, DefaultStackAnimator defaultStackAnimator, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f61261m = animationState;
        this.f61262n = defaultStackAnimator;
        this.f61263o = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultStackAnimator$invoke$1(this.f61261m, this.f61262n, this.f61263o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultStackAnimator$invoke$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f61260l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AnimationState animationState = this.f61261m;
            Float fM151436d = Boxing.m151436d(0.0f);
            FiniteAnimationSpec finiteAnimationSpec = this.f61262n.animationSpec;
            boolean z2 = !AnimationStateKt.m3279j(this.f61261m);
            this.f61260l = 1;
            if (SuspendAnimationKt.m3556k(animationState, fM151436d, finiteAnimationSpec, z2, null, this, 8, null) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f61263o.invoke();
        return Unit.f175455a;
    }
}
