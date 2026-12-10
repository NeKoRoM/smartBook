package com.kursx.smartbook.shared;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.DialogBuilder$showAboutDialog$2$1$1", m151441f = "DialogBuilder.kt", m151442l = {94}, m151443m = "invokeSuspend")
final class DialogBuilder$showAboutDialog$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f117296l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ UpdatesManager f117297m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DialogBuilder$showAboutDialog$2$1$1(UpdatesManager updatesManager, Continuation continuation) {
        super(2, continuation);
        this.f117297m = updatesManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DialogBuilder$showAboutDialog$2$1$1(this.f117297m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DialogBuilder$showAboutDialog$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f117296l;
        if (i3 == 0) {
            kotlin.ResultKt.m150695b(obj);
            UpdatesManager updatesManager = this.f117297m;
            this.f117296l = 1;
            obj = updatesManager.m108564h(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.m150695b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.f117297m.m108567l();
        }
        return Unit.f175455a;
    }
}
