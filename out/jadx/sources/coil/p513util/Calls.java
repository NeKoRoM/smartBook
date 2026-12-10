package coil.p513util;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;

/* JADX INFO: renamed from: coil.util.-Calls, reason: invalid class name */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lokhttp3/Call;", "Lokhttp3/Response;", "a", "(Lokhttp3/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-base_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class Calls {
    /* JADX INFO: renamed from: a */
    public static final Object m43318a(Call call, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        ContinuationCallback continuationCallback = new ContinuationCallback(call, cancellableContinuationImpl);
        FirebasePerfOkHttpClient.enqueue(call, continuationCallback);
        cancellableContinuationImpl.mo158298O(continuationCallback);
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }
}
