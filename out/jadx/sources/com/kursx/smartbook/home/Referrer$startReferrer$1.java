package com.kursx.smartbook.home;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.dto.ReferrerDto;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.Referrer$startReferrer$1", m151441f = "Referrer.kt", m151442l = {184}, m151443m = "invokeSuspend")
final class Referrer$startReferrer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f109807l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Referrer f109808m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReferrerDto f109809n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Referrer$startReferrer$1(Referrer referrer, ReferrerDto referrerDto, Continuation continuation) {
        super(2, continuation);
        this.f109808m = referrer;
        this.f109809n = referrerDto;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Referrer$startReferrer$1(this.f109808m, this.f109809n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Referrer$startReferrer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f109807l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                this.f109808m.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "referrer"));
                Api api = this.f109808m.api;
                ReferrerDto referrerDto = this.f109809n;
                this.f109807l = 1;
                if (api.m106204h(referrerDto, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            Preferences preferences = this.f109808m.prefs;
            SBKey.REFERRER referrer = SBKey.REFERRER.f112657c;
            String installReferrer = this.f109809n.getInstallReferrer();
            if (installReferrer == null) {
                installReferrer = "";
            }
            preferences.m104931C(referrer, installReferrer);
            this.f109808m.prefs.m104937I(SBKey.NOT_SENT_REFERRER.f112636c);
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (HttpException e4) {
            LoggerKt.m108356c(new SmartBookHttpException(e4, "referrer"), null, 2, null);
        }
        return Unit.f175455a;
    }
}
