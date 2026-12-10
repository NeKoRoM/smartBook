package com.kursx.smartbook.onboarding;

import com.json.C14170v8;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.EncrData;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.onboarding.SharedMethods_androidKt$initData$2", m151441f = "SharedMethods.android.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class SharedMethods_androidKt$initData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112103l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ List f112104m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Analytics f112105n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f112106o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Preferences f112107p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ EncrData f112108q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ int f112109r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function0 f112110s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedMethods_androidKt$initData$2(List list, Analytics analytics, Function1 function1, Preferences preferences, EncrData encrData, int i3, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f112104m = list;
        this.f112105n = analytics;
        this.f112106o = function1;
        this.f112107p = preferences;
        this.f112108q = encrData;
        this.f112109r = i3;
        this.f112110s = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SharedMethods_androidKt$initData$2(this.f112104m, this.f112105n, this.f112106o, this.f112107p, this.f112108q, this.f112109r, this.f112110s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SharedMethods_androidKt$initData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f112103l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        if (this.f112104m.isEmpty()) {
            this.f112105n.mo101014a("ONBOARDING_CLICK", TuplesKt.m150704a("button", "skip"));
        } else {
            this.f112105n.mo101014a("ONBOARDING_CLICK", TuplesKt.m150704a("button", C14170v8.h.f104198s));
        }
        String str = (String) CollectionsKt.m151152w0(this.f112104m);
        if (str != null) {
            this.f112105n.mo101016c(str);
        }
        this.f112106o.invoke(this.f112104m);
        Preferences preferences = this.f112107p;
        SBKey.PREFERRED_LANGUAGES preferred_languages = SBKey.PREFERRED_LANGUAGES.f112642c;
        if (!preferences.mo104940a(preferred_languages)) {
            SharedMethods_androidKt.m104603b(this.f112108q, this.f112107p, this.f112109r, this.f112110s);
        }
        this.f112107p.m104931C(preferred_languages, CollectionsKt.m151091E0(this.f112104m, StringUtils.COMMA, null, null, 0, null, null, 62, null));
        return Unit.f175455a;
    }
}
