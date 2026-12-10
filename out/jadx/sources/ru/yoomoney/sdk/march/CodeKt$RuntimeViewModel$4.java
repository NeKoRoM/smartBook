package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u0003\"\b\b\u0002\u0010\u0004*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "ACTION", "STATE", "", "EFFECT"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CodeKt$RuntimeViewModel$4", m151441f = "Code.kt", m151442l = {157}, m151443m = "invokeSuspend")
public final class CodeKt$RuntimeViewModel$4 extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: l */
    int f194158l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Channel f194159m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CodeKt$RuntimeViewModel$4(Channel channel, Continuation continuation) {
        super(1, continuation);
        this.f194159m = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new CodeKt$RuntimeViewModel$4(this.f194159m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((CodeKt$RuntimeViewModel$4) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194158l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Channel channel = this.f194159m;
            this.f194158l = 1;
            obj = channel.mo158816G(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
