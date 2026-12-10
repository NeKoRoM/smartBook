package ru.yoomoney.sdk.march;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "EFFECT", "", "effect"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CoreKt$showEffect$1", m151441f = "Core.kt", m151442l = {196, 197}, m151443m = "invokeSuspend")
final class CoreKt$showEffect$1 extends SuspendLambda implements Function2<Object, Continuation<?>, Object> {

    /* JADX INFO: renamed from: l */
    int f194226l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194227m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SendChannel f194228n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreKt$showEffect$1(SendChannel sendChannel, Continuation continuation) {
        super(2, continuation);
        this.f194228n = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CoreKt$showEffect$1 coreKt$showEffect$1 = new CoreKt$showEffect$1(this.f194228n, continuation);
        coreKt$showEffect$1.f194227m = obj;
        return coreKt$showEffect$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Object obj, Continuation continuation) {
        return ((CoreKt$showEffect$1) create(obj, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194226l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            throw new KotlinNothingValueException();
        }
        ResultKt.m150695b(obj);
        Object obj2 = this.f194227m;
        SendChannel sendChannel = this.f194228n;
        this.f194226l = 1;
        if (sendChannel.mo147631H(obj2, this) == objF) {
            return objF;
        }
        this.f194226l = 2;
        if (CoreKt.m167228i(this) == objF) {
            return objF;
        }
        throw new KotlinNothingValueException();
    }
}
