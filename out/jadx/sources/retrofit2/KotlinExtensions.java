package retrofit2;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.KotlinNullPointerException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a$\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a(\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\u0087@¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001a\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00060\u0002H\u0087@¢\u0006\u0004\b\u0007\u0010\u0004\u001a&\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\t\u0010\u0004\u001a\u0014\u0010\f\u001a\u00020\u000b*\u00020\nH\u0080@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lretrofit2/Call;", "a", "(Lretrofit2/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lretrofit2/Response;", "c", "", "", "e", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrofit"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class KotlinExtensions {
    /* JADX INFO: renamed from: a */
    public static final Object m165465a(final Call call, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: retrofit2.KotlinExtensions$await$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                call.cancel();
            }
        });
        call.mo165438k(new Callback<Object>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: a */
            public void mo165444a(Call call2, Throwable t2) {
                Intrinsics.m151744j(call2, "call");
                Intrinsics.m151744j(t2, "t");
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(ResultKt.m150694a(t2)));
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: b */
            public void mo165445b(Call call2, Response response) {
                Intrinsics.m151744j(call2, "call");
                Intrinsics.m151744j(response, "response");
                if (!response.m165521e()) {
                    CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(ResultKt.m150694a(new HttpException(response))));
                    return;
                }
                Object objM165518a = response.m165518a();
                if (objM165518a != null) {
                    cancellableContinuationImpl.resumeWith(Result.m150685b(objM165518a));
                    return;
                }
                Object objTag = call2.request().tag(Invocation.class);
                Intrinsics.m151741g(objTag);
                Invocation invocation = (Invocation) objTag;
                KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException("Response from " + invocation.m165464b().getName() + '.' + invocation.m165463a().getName() + " was null but response body type was declared as non-null");
                CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m150685b(ResultKt.m150694a(kotlinNullPointerException)));
            }
        });
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m165466b(final Call call, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: retrofit2.KotlinExtensions$await$4$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                call.cancel();
            }
        });
        call.mo165438k(new Callback<Object>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: a */
            public void mo165444a(Call call2, Throwable t2) {
                Intrinsics.m151744j(call2, "call");
                Intrinsics.m151744j(t2, "t");
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(ResultKt.m150694a(t2)));
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: b */
            public void mo165445b(Call call2, Response response) {
                Intrinsics.m151744j(call2, "call");
                Intrinsics.m151744j(response, "response");
                if (response.m165521e()) {
                    CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(response.m165518a()));
                } else {
                    CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m150685b(ResultKt.m150694a(new HttpException(response))));
                }
            }
        });
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m165467c(final Call call, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                call.cancel();
            }
        });
        call.mo165438k(new Callback<Object>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: a */
            public void mo165444a(Call call2, Throwable t2) {
                Intrinsics.m151744j(call2, "call");
                Intrinsics.m151744j(t2, "t");
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(ResultKt.m150694a(t2)));
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: b */
            public void mo165445b(Call call2, Response response) {
                Intrinsics.m151744j(call2, "call");
                Intrinsics.m151744j(response, "response");
                cancellableContinuationImpl.resumeWith(Result.m150685b(response));
            }
        });
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m165468d(Call call, Continuation continuation) {
        Intrinsics.m151742h(call, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
        return m165466b(call, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m165469e(final Throwable th, Continuation continuation) {
        final KotlinExtensions$suspendAndThrow$1 kotlinExtensions$suspendAndThrow$1;
        if (continuation instanceof KotlinExtensions$suspendAndThrow$1) {
            kotlinExtensions$suspendAndThrow$1 = (KotlinExtensions$suspendAndThrow$1) continuation;
            int i3 = kotlinExtensions$suspendAndThrow$1.f187642n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kotlinExtensions$suspendAndThrow$1.f187642n = i3 - Integer.MIN_VALUE;
            } else {
                kotlinExtensions$suspendAndThrow$1 = new KotlinExtensions$suspendAndThrow$1(continuation);
            }
        } else {
            kotlinExtensions$suspendAndThrow$1 = new KotlinExtensions$suspendAndThrow$1(continuation);
        }
        Object obj = kotlinExtensions$suspendAndThrow$1.f187641m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = kotlinExtensions$suspendAndThrow$1.f187642n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            kotlinExtensions$suspendAndThrow$1.f187640l = th;
            kotlinExtensions$suspendAndThrow$1.f187642n = 1;
            Dispatchers.m158453a().mo21117Q(kotlinExtensions$suspendAndThrow$1.getF175397b(), new Runnable() { // from class: retrofit2.KotlinExtensions$suspendAndThrow$2$1
                @Override // java.lang.Runnable
                public final void run() {
                    Continuation continuationC = IntrinsicsKt.m151429c(kotlinExtensions$suspendAndThrow$1);
                    Result.Companion companion = Result.INSTANCE;
                    continuationC.resumeWith(Result.m150685b(ResultKt.m150694a(th)));
                }
            });
            Object objF2 = IntrinsicsKt.m151432f();
            if (objF2 == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(kotlinExtensions$suspendAndThrow$1);
            }
            if (objF2 == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
