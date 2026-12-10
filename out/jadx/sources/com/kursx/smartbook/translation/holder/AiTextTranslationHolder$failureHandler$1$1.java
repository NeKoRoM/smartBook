package com.kursx.smartbook.translation.holder;

import com.json.InterfaceC13347c3;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.UpdatesManager;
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
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.holder.AiTextTranslationHolder$failureHandler$1$1", m151441f = "AiTextTranslationHolder.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS}, m151443m = "invokeSuspend")
final class AiTextTranslationHolder$failureHandler$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f120497l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Throwable f120498m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EncrDataImpl f120499n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ UpdatesManager f120500o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Router f120501p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiTextTranslationHolder$failureHandler$1$1(Throwable th, EncrDataImpl encrDataImpl, UpdatesManager updatesManager, Router router, Continuation continuation) {
        super(2, continuation);
        this.f120498m = th;
        this.f120499n = encrDataImpl;
        this.f120500o = updatesManager;
        this.f120501p = router;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiTextTranslationHolder$failureHandler$1$1(this.f120498m, this.f120499n, this.f120500o, this.f120501p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AiTextTranslationHolder$failureHandler$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f120497l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            HttpException httpException = (HttpException) this.f120498m;
            EncrDataImpl encrDataImpl = this.f120499n;
            UpdatesManager updatesManager = this.f120500o;
            Router router = this.f120501p;
            this.f120497l = 1;
            if (ServerImplKt.m106105b(httpException, encrDataImpl, updatesManager, router, this) == objF) {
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
