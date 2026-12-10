package com.kursx.smartbook.server;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.api.PingApi;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Response;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.Backends$ping$2", m151441f = "Backends.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class Backends$ping$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114464l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Backends f114465m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Backends$ping$2(Backends backends, Continuation continuation) {
        super(2, continuation);
        this.f114465m = backends;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Backends$ping$2(this.f114465m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Backends$ping$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f114464l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        List list = this.f114465m.pingApis;
        Backends backends = this.f114465m;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                Response responseM165523g = ((PingApi) it.next()).m106220a().execute().m165523g();
                Intrinsics.m151743i(responseM165523g, "raw(...)");
                backends.m106044m(responseM165523g);
            } catch (IOException e3) {
                e3.printStackTrace();
            } catch (HttpException e4) {
                LoggerKt.m108356c(new SmartBookHttpException(e4, "ping"), null, 2, null);
            }
        }
        Preferences preferences = this.f114465m.prefs;
        SBKey.PING ping = SBKey.PING.f112640c;
        String strM106038k = this.f114465m.m106038k();
        Intrinsics.m151743i(strM106038k, "access$pingsJson(...)");
        preferences.m104931C(ping, strM106038k);
        return Unit.f175455a;
    }
}
