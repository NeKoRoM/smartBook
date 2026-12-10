package kotlinx.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlin/Result;", "result", "", "c", "(Lkotlinx/coroutines/CompletableDeferred;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/Job;", "parent", "a", "(Lkotlinx/coroutines/Job;)Lkotlinx/coroutines/CompletableDeferred;", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CompletableDeferredKt {
    /* JADX INFO: renamed from: a */
    public static final CompletableDeferred m158360a(Job job) {
        return new CompletableDeferredImpl(job);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CompletableDeferred m158361b(Job job, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            job = null;
        }
        return m158360a(job);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m158362c(CompletableDeferred completableDeferred, Object obj) {
        Throwable thM150688e = Result.m150688e(obj);
        return thM150688e == null ? completableDeferred.mo158355w(obj) : completableDeferred.mo158354e(thM150688e);
    }
}
