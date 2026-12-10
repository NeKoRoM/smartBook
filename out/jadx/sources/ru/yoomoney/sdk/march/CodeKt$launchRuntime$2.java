package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003\"\b\b\u0002\u0010\u0005*\u00020\u0003*\u00020\u0006H\u008a@"}, m150671d2 = {"<anonymous>", "", "STATE", "", "ACTION", "EFFECT", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CodeKt$launchRuntime$2", m151441f = "Code.kt", m151442l = {80}, m151443m = "invokeSuspend")
final class CodeKt$launchRuntime$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f194173l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function5 f194174m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Channel f194175n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Channel f194176o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Channel f194177p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f194178q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CodeKt$launchRuntime$2(Function5 function5, Channel channel, Channel channel2, Channel channel3, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f194174m = function5;
        this.f194175n = channel;
        this.f194176o = channel2;
        this.f194177p = channel3;
        this.f194178q = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CodeKt$launchRuntime$2(this.f194174m, this.f194175n, this.f194176o, this.f194177p, this.f194178q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CodeKt$launchRuntime$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194173l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function5 function5 = this.f194174m;
            Channel channel = this.f194175n;
            Channel channel2 = this.f194176o;
            Channel channel3 = this.f194177p;
            Function2 function2 = this.f194178q;
            this.f194173l = 1;
            if (function5.mo15299w(channel, channel2, channel3, function2, this) == objF) {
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
