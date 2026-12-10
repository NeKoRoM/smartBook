package com.google.android.play.core.ktx;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.install.InstallException;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, m150671d2 = {"Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/google/android/play/core/ktx/AppUpdateResult;", "", "<anonymous>"}, m150672k = 3, m150673mv = {1, 8, 0})
@DebugMetadata(m151440c = "com.google.android.play.core.ktx.AppUpdateManagerKtxKt$requestUpdateFlow$1", m151441f = "AppUpdateManagerKtx.kt", m151442l = {90}, m151443m = "invokeSuspend")
final class AppUpdateManagerKtxKt$requestUpdateFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super AppUpdateResult>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f85643l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f85644m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AppUpdateManager f85645n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppUpdateManagerKtxKt$requestUpdateFlow$1(AppUpdateManager appUpdateManager, Continuation continuation) {
        super(2, continuation);
        this.f85645n = appUpdateManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AppUpdateManagerKtxKt$requestUpdateFlow$1 appUpdateManagerKtxKt$requestUpdateFlow$1 = new AppUpdateManagerKtxKt$requestUpdateFlow$1(this.f85645n, continuation);
        appUpdateManagerKtxKt$requestUpdateFlow$1.f85644m = obj;
        return appUpdateManagerKtxKt$requestUpdateFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((AppUpdateManagerKtxKt$requestUpdateFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f85643l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final ProducerScope producerScope = (ProducerScope) this.f85644m;
            final AppUpdateManager appUpdateManager = this.f85645n;
            final AppUpdatePassthroughListener appUpdatePassthroughListener = new AppUpdatePassthroughListener(new InstallStateUpdatedListener() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$requestUpdateFlow$1$globalUpdateListener$1
                @Override // com.google.android.play.core.listener.StateUpdatedListener
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final void mo79008a(InstallState installState) {
                    Intrinsics.m151744j(installState, "installState");
                    if (installState.mo79005c() == 11) {
                        AppUpdateManagerKtxKt.m79013d(producerScope, new AppUpdateResult.Downloaded(appUpdateManager));
                    } else {
                        AppUpdateManagerKtxKt.m79013d(producerScope, new AppUpdateResult.InProgress(installState));
                    }
                }
            }, new Function1<AppUpdatePassthroughListener, Unit>() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$requestUpdateFlow$1$globalUpdateListener$2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m79016b(AppUpdatePassthroughListener $receiver) {
                    Intrinsics.m151744j($receiver, "$this$$receiver");
                    SendChannel.DefaultImpls.m158990a(producerScope, null, 1, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m79016b((AppUpdatePassthroughListener) obj2);
                    return Unit.f175455a;
                }
            });
            Task taskMo78913a = this.f85645n.mo78913a();
            final AppUpdateManager appUpdateManager2 = this.f85645n;
            taskMo78913a.addOnSuccessListener(new OnSuccessListener() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$requestUpdateFlow$1.1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final void onSuccess(AppUpdateInfo updateInfo) {
                    int iM78909e = updateInfo.m78909e();
                    if (iM78909e == 0) {
                        producerScope.mo147634f(new InstallException(-2));
                        return;
                    }
                    if (iM78909e == 1) {
                        AppUpdateManagerKtxKt.m79013d(producerScope, AppUpdateResult.NotAvailable.f85666a);
                        SendChannel.DefaultImpls.m158990a(producerScope, null, 1, null);
                    } else if (iM78909e == 2 || iM78909e == 3) {
                        Intrinsics.m151743i(updateInfo, "updateInfo");
                        if (updateInfo.m78906b() == 11) {
                            AppUpdateManagerKtxKt.m79013d(producerScope, new AppUpdateResult.Downloaded(appUpdateManager2));
                            SendChannel.DefaultImpls.m158990a(producerScope, null, 1, null);
                        } else {
                            appUpdateManager2.mo78915c(appUpdatePassthroughListener);
                            AppUpdateManagerKtxKt.m79013d(producerScope, new AppUpdateResult.Available(appUpdateManager2, updateInfo));
                        }
                    }
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$requestUpdateFlow$1.2
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exception) {
                    Intrinsics.m151744j(exception, "exception");
                    producerScope.mo147634f(exception);
                }
            });
            final AppUpdateManager appUpdateManager3 = this.f85645n;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$requestUpdateFlow$1.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    m168352invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168352invoke() {
                    appUpdateManager3.mo78916d(appUpdatePassthroughListener);
                }
            };
            this.f85643l = 1;
            if (ProduceKt.m158981a(producerScope, function0, this) == objF) {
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
