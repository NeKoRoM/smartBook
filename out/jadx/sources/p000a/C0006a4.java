package p000a;

import android.app.Application;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import spay.sdk.C27904a;
import spay.sdk.SPaySdkApp;

/* JADX INFO: renamed from: a.a4 */
/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(m151440c = "spay.sdk.SPaySdkApp$getConfig$1", m151441f = "SPaySdkApp.kt", m151442l = {97}, m151443m = "invokeSuspend")
public final class C0006a4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f56l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ SPaySdkApp f57m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Application f58n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0006a4(SPaySdkApp sPaySdkApp, Application application, Continuation continuation) {
        super(2, continuation);
        this.f57m = sPaySdkApp;
        this.f58n = application;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0006a4(this.f57m, this.f58n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0006a4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f56l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SPaySdkApp sPaySdkApp = this.f57m;
            Application application = this.f58n;
            this.f56l = 1;
            obj = SPaySdkApp.access$requestConfig(sPaySdkApp, application, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        C27904a c27904aAccess$getConfigFromSharedPreferences = (C27904a) obj;
        SPaySdkApp sPaySdkApp2 = this.f57m;
        if (c27904aAccess$getConfigFromSharedPreferences != null) {
            SPaySdkApp.access$saveConfigToSharedPreferences(sPaySdkApp2, this.f58n, sPaySdkApp2.getConfig());
        } else {
            c27904aAccess$getConfigFromSharedPreferences = SPaySdkApp.access$getConfigFromSharedPreferences(sPaySdkApp2, this.f58n);
        }
        sPaySdkApp2.setConfig$SPaySDK_release(c27904aAccess$getConfigFromSharedPreferences);
        SPaySdkApp.access$initDynatrace(this.f57m, this.f58n);
        C27904a config = this.f57m.getConfig();
        if (config != null) {
            SPaySdkApp.access$processConfig(this.f57m, config, this.f58n);
        }
        return Unit.f175455a;
    }
}
