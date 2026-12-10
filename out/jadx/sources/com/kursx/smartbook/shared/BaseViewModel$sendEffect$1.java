package com.kursx.smartbook.shared;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.BaseViewModel$sendEffect$1", m151441f = "BaseViewModel.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class BaseViewModel$sendEffect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f117244l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BaseViewModel f117245m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ UiEffect f117246n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseViewModel$sendEffect$1(BaseViewModel baseViewModel, UiEffect uiEffect, Continuation continuation) {
        super(2, continuation);
        this.f117245m = baseViewModel;
        this.f117246n = uiEffect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BaseViewModel$sendEffect$1(this.f117245m, this.f117246n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseViewModel$sendEffect$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f117244l;
        if (i3 == 0) {
            kotlin.ResultKt.m150695b(obj);
            Channel channel = this.f117245m._effects;
            UiEffect uiEffect = this.f117246n;
            this.f117244l = 1;
            if (channel.mo147631H(uiEffect, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
