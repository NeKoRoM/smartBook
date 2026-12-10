package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.util.concurrent.ListenableFuture;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/Deferred;", "", "tag", "Lcom/google/common/util/concurrent/ListenableFuture;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/Deferred;Ljava/lang/Object;)Lcom/google/common/util/concurrent/ListenableFuture;", "ads-adservices-java_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CoroutineAdapterKt {
    /* JADX INFO: renamed from: b */
    public static final ListenableFuture m39315b(final Deferred deferred, final Object obj) {
        Intrinsics.m151744j(deferred, "<this>");
        ListenableFuture listenableFutureM23935a = CallbackToFutureAdapter.m23935a(new CallbackToFutureAdapter.Resolver() { // from class: androidx.privacysandbox.ads.adservices.java.internal.a
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            /* JADX INFO: renamed from: a */
            public final Object mo23941a(CallbackToFutureAdapter.Completer completer) {
                return CoroutineAdapterKt.m39317d(deferred, obj, completer);
            }
        });
        Intrinsics.m151743i(listenableFutureM23935a, "getFuture { completer ->…        }\n    }\n    tag\n}");
        return listenableFutureM23935a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ListenableFuture m39316c(Deferred deferred, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return m39315b(deferred, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Object m39317d(final Deferred this_asListenableFuture, Object obj, final CallbackToFutureAdapter.Completer completer) {
        Intrinsics.m151744j(this_asListenableFuture, "$this_asListenableFuture");
        Intrinsics.m151744j(completer, "completer");
        this_asListenableFuture.mo148635r(new Function1<Throwable, Unit>() { // from class: androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt$asListenableFuture$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                if (th == null) {
                    completer.m23938b(this_asListenableFuture.mo158358i());
                } else if (th instanceof CancellationException) {
                    completer.m23939c();
                } else {
                    completer.m23940e(th);
                }
            }
        });
        return obj;
    }
}
