package com.kursx.smartbook.server;

import com.kursx.smartbook.shared.routing.Router;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.TranslateInspector$showTranslationLimitDialog$2", m151441f = "TranslateInspector.kt", m151442l = {}, m151443m = "invokeSuspend")
final class TranslateInspector$showTranslationLimitDialog$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114628l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslateInspector f114629m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslateInspector$showTranslationLimitDialog$2(TranslateInspector translateInspector, Continuation continuation) {
        super(2, continuation);
        this.f114629m = translateInspector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslateInspector$showTranslationLimitDialog$2(this.f114629m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslateInspector$showTranslationLimitDialog$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f114628l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Router.DefaultImpls.m108935d(this.f114629m.router, Router.BottomSheet.TranslationLimit.f118312a, null, 2, null);
        return Unit.f175455a;
    }
}
