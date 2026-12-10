package com.kursx.smartbook.p214di;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.di.KoinInitializer$init$1$1$5$1$initOnboarding$2$1", m151441f = "KoinInitializer.kt", m151442l = {161}, m151443m = "invokeSuspend")
final class KoinInitializer$init$1$1$5$1$initOnboarding$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f108307l;

    /* JADX INFO: renamed from: m */
    int f108308m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f108309n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ KoinInitializer f108310o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KoinInitializer$init$1$1$5$1$initOnboarding$2$1(List list, KoinInitializer koinInitializer, Continuation continuation) {
        super(2, continuation);
        this.f108309n = list;
        this.f108310o = koinInitializer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KoinInitializer$init$1$1$5$1$initOnboarding$2$1(this.f108309n, this.f108310o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KoinInitializer$init$1$1$5$1$initOnboarding$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00b3 -> B:13:0x0028). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108308m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            it = this.f108309n.iterator();
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f108307l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        while (it.hasNext()) {
            String str = (String) it.next();
            ((AnalyticsImpl) this.f108310o.analytics.get()).mo101014a("API_CALL", TuplesKt.m150704a("path", "onboarding"));
            Api api = (Api) this.f108310o.api.get();
            String language = Locale.getDefault().getLanguage();
            Intrinsics.m151743i(language, "getLanguage(...)");
            String strM104959v = ((Preferences) this.f108310o.prefs.get()).m104959v();
            String id = TimeZone.getDefault().getID();
            Intrinsics.m151743i(id, "getID(...)");
            String country = Locale.getDefault().getCountry();
            Intrinsics.m151743i(country, "getCountry(...)");
            String androidId = ((DeviceIds) this.f108310o.deviceIds.get()).getAndroidId();
            this.f108307l = it;
            this.f108308m = 1;
            if (api.m106215s(str, language, strM104959v, id, country, androidId, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
