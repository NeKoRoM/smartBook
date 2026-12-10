package ru.yoomoney.sdk.march;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003\"\b\b\u0002\u0010\u0005*\u00020\u0003*\u00020\u0006H\u008a@"}, m150671d2 = {"<anonymous>", "", "STATE", "", "ACTION", "EFFECT", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CodeKt$launchRuntime$3", m151441f = "Code.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "invokeSuspend")
final class CodeKt$launchRuntime$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f194179l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function6 f194180m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CoroutineDispatcher f194181n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Channel f194182o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function1 f194183p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Channel f194184q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Channel f194185r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CodeKt$launchRuntime$3(Function6 function6, CoroutineDispatcher coroutineDispatcher, Channel channel, Function1 function1, Channel channel2, Channel channel3, Continuation continuation) {
        super(2, continuation);
        this.f194180m = function6;
        this.f194181n = coroutineDispatcher;
        this.f194182o = channel;
        this.f194183p = function1;
        this.f194184q = channel2;
        this.f194185r = channel3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CodeKt$launchRuntime$3(this.f194180m, this.f194181n, this.f194182o, this.f194183p, this.f194184q, this.f194185r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CodeKt$launchRuntime$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194179l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function6 function6 = this.f194180m;
            CoroutineDispatcher coroutineDispatcher = this.f194181n;
            Channel channel = this.f194182o;
            Function1 function1 = this.f194183p;
            Channel channel2 = this.f194184q;
            Channel channel3 = this.f194185r;
            this.f194179l = 1;
            if (function6.invoke(coroutineDispatcher, channel, function1, channel2, channel3, this) == objF) {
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
