package com.google.android.play.core.ktx;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a7\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0080@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"Lcom/google/android/play/core/appupdate/AppUpdateManager;", "Lcom/google/android/play/core/appupdate/AppUpdateInfo;", "a", "(Lcom/google/android/play/core/appupdate/AppUpdateManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/google/android/gms/tasks/Task;", "task", "Lkotlin/Function0;", "", "onCanceled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/android/gms/tasks/Task;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "Lkotlinx/coroutines/channels/SendChannel;", "element", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;)Z", "java.com.google.android.apps.play.store.sdk.playcore.ktx_playcore_app_update_ktx"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AppUpdateManagerKtxKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m79010a(AppUpdateManager appUpdateManager, Continuation continuation) {
        AppUpdateManagerKtxKt$requestAppUpdateInfo$1 appUpdateManagerKtxKt$requestAppUpdateInfo$1;
        if (continuation instanceof AppUpdateManagerKtxKt$requestAppUpdateInfo$1) {
            appUpdateManagerKtxKt$requestAppUpdateInfo$1 = (AppUpdateManagerKtxKt$requestAppUpdateInfo$1) continuation;
            int i3 = appUpdateManagerKtxKt$requestAppUpdateInfo$1.f85642m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                appUpdateManagerKtxKt$requestAppUpdateInfo$1.f85642m = i3 - Integer.MIN_VALUE;
            } else {
                appUpdateManagerKtxKt$requestAppUpdateInfo$1 = new AppUpdateManagerKtxKt$requestAppUpdateInfo$1(continuation);
            }
        } else {
            appUpdateManagerKtxKt$requestAppUpdateInfo$1 = new AppUpdateManagerKtxKt$requestAppUpdateInfo$1(continuation);
        }
        Object objM79012c = appUpdateManagerKtxKt$requestAppUpdateInfo$1.f85641l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = appUpdateManagerKtxKt$requestAppUpdateInfo$1.f85642m;
        if (i4 == 0) {
            ResultKt.m150695b(objM79012c);
            Task appUpdateInfo = appUpdateManager.mo78913a();
            Intrinsics.m151743i(appUpdateInfo, "appUpdateInfo");
            appUpdateManagerKtxKt$requestAppUpdateInfo$1.f85642m = 1;
            objM79012c = m79012c(appUpdateInfo, null, appUpdateManagerKtxKt$requestAppUpdateInfo$1, 2, null);
            if (objM79012c == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM79012c);
        }
        Intrinsics.m151743i(objM79012c, "runTask(appUpdateInfo)");
        return objM79012c;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m79011b(Task task, final Function0 function0, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$runTask$3$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                function0.invoke();
            }
        });
        if (!task.isComplete()) {
            task.addOnSuccessListener(new OnSuccessListener() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$runTask$3$2
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    cancellableContinuationImpl.resumeWith(Result.m150685b(obj));
                }
            });
            task.addOnFailureListener(new OnFailureListener() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$runTask$3$3
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exception) {
                    Intrinsics.m151744j(exception, "exception");
                    cancellableContinuationImpl.resumeWith(Result.m150685b(ResultKt.m150694a(exception)));
                }
            });
        } else if (task.isSuccessful()) {
            cancellableContinuationImpl.resumeWith(Result.m150685b(task.getResult()));
        } else {
            Exception exception = task.getException();
            Intrinsics.m151741g(exception);
            cancellableContinuationImpl.resumeWith(Result.m150685b(ResultKt.m150694a(exception)));
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m79012c(Task task, Function0 function0, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function0 = new Function0<Unit>() { // from class: com.google.android.play.core.ktx.AppUpdateManagerKtxKt$runTask$2
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    m168353invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168353invoke() {
                }
            };
        }
        return m79011b(task, function0, continuation);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m79013d(SendChannel sendChannel, Object obj) {
        Intrinsics.m151744j(sendChannel, "<this>");
        return ChannelResult.m158902k(sendChannel.mo147629A(obj));
    }
}
