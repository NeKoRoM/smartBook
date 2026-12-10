package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003\"\b\b\u0002\u0010\u0005*\u00020\u0003*\u00020\u0006H\u008a@"}, m150671d2 = {"<anonymous>", "", "STATE", "", "ACTION", "EFFECT", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CodeKt$launchRuntime$4", m151441f = "Code.kt", m151442l = {85}, m151443m = "invokeSuspend")
final class CodeKt$launchRuntime$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f194186l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Channel f194187m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Triple f194188n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CodeKt$launchRuntime$4(Channel channel, Triple triple, Continuation continuation) {
        super(2, continuation);
        this.f194187m = channel;
        this.f194188n = triple;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CodeKt$launchRuntime$4(this.f194187m, this.f194188n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CodeKt$launchRuntime$4) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194186l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Channel channel = this.f194187m;
            Triple triple = this.f194188n;
            this.f194186l = 1;
            if (channel.mo147631H(triple, this) == objF) {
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
