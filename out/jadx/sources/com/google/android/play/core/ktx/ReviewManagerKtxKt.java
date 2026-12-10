package com.google.android.play.core.ktx;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewManager;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a4\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0080@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/google/android/play/core/review/ReviewManager;", "Lcom/google/android/play/core/review/ReviewInfo;", "a", "(Lcom/google/android/play/core/review/ReviewManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/google/android/gms/tasks/Task;", "task", "Lkotlin/Function0;", "", "onCanceled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/android/gms/tasks/Task;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "java.com.google.android.apps.play.store.sdk.review.ktx_playcore_review_ktx"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReviewManagerKtxKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m79018a(ReviewManager reviewManager, Continuation continuation) {
        ReviewManagerKtxKt$requestReview$1 reviewManagerKtxKt$requestReview$1;
        if (continuation instanceof ReviewManagerKtxKt$requestReview$1) {
            reviewManagerKtxKt$requestReview$1 = (ReviewManagerKtxKt$requestReview$1) continuation;
            int i3 = reviewManagerKtxKt$requestReview$1.f85668m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                reviewManagerKtxKt$requestReview$1.f85668m = i3 - Integer.MIN_VALUE;
            } else {
                reviewManagerKtxKt$requestReview$1 = new ReviewManagerKtxKt$requestReview$1(continuation);
            }
        } else {
            reviewManagerKtxKt$requestReview$1 = new ReviewManagerKtxKt$requestReview$1(continuation);
        }
        Object objM79020c = reviewManagerKtxKt$requestReview$1.f85667l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = reviewManagerKtxKt$requestReview$1.f85668m;
        if (i4 == 0) {
            ResultKt.m150695b(objM79020c);
            Task taskMo79024a = reviewManager.mo79024a();
            Intrinsics.m151743i(taskMo79024a, "requestReviewFlow(...)");
            reviewManagerKtxKt$requestReview$1.f85668m = 1;
            objM79020c = m79020c(taskMo79024a, null, reviewManagerKtxKt$requestReview$1, 2, null);
            if (objM79020c == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM79020c);
        }
        Intrinsics.m151741g(objM79020c);
        return objM79020c;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m79019b(Task task, final Function0 function0, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: com.google.android.play.core.ktx.ReviewManagerKtxKt$runTask$3$1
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
            final Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.google.android.play.core.ktx.ReviewManagerKtxKt$runTask$3$2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m79021b(Object obj) {
                    cancellableContinuationImpl.resumeWith(Result.m150685b(obj));
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m79021b(obj);
                    return Unit.f175455a;
                }
            };
            task.addOnSuccessListener(new OnSuccessListener(function1) { // from class: com.google.android.play.core.ktx.ReviewManagerKtxKt$sam$com_google_android_gms_tasks_OnSuccessListener$0

                /* JADX INFO: renamed from: a */
                private final /* synthetic */ Function1 f85673a;

                {
                    Intrinsics.m151744j(function1, "function");
                    this.f85673a = function1;
                }

                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj) {
                    this.f85673a.invoke(obj);
                }
            });
            task.addOnFailureListener(new OnFailureListener() { // from class: com.google.android.play.core.ktx.ReviewManagerKtxKt$runTask$3$3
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
    public static /* synthetic */ Object m79020c(Task task, Function0 function0, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function0 = new Function0<Unit>() { // from class: com.google.android.play.core.ktx.ReviewManagerKtxKt$runTask$2
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    m168354invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168354invoke() {
                }
            };
        }
        return m79019b(task, function0, continuation);
    }
}
