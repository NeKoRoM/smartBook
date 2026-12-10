package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.utils.MainThreadAssertKt;
import com.arkivanov.mvikotlin.core.view.ViewRenderer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Model", "", "it"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.mvikotlin.extensions.coroutines.BuilderBinder$bindTo$1", m151441f = "Binder.kt", m151442l = {}, m151443m = "invokeSuspend")
final class BuilderBinder$bindTo$1 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61902l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f61903m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ViewRenderer f61904n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuilderBinder$bindTo$1(ViewRenderer viewRenderer, Continuation continuation) {
        super(2, continuation);
        this.f61904n = viewRenderer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BuilderBinder$bindTo$1 builderBinder$bindTo$1 = new BuilderBinder$bindTo$1(this.f61904n, continuation);
        builderBinder$bindTo$1.f61903m = obj;
        return builderBinder$bindTo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Object obj, Continuation continuation) {
        return ((BuilderBinder$bindTo$1) create(obj, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f61902l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Object obj2 = this.f61903m;
        MainThreadAssertKt.m55260a();
        this.f61904n.mo55256b(obj2);
        return Unit.f175455a;
    }
}
