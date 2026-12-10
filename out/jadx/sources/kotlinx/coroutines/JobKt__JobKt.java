package kotlinx.coroutines;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0016\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u000f*\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001f\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b!\u0010\u0017\"\u0015\u0010$\u001a\u00020\u0001*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u0015\u0010'\u001a\u00020\u0000*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lkotlinx/coroutines/Job;", "", "invokeImmediately", "Lkotlinx/coroutines/JobNode;", "handler", "Lkotlinx/coroutines/DisposableHandle;", C13832nb.f102296q, "(Lkotlinx/coroutines/Job;ZLkotlinx/coroutines/JobNode;)Lkotlinx/coroutines/DisposableHandle;", "parent", "Lkotlinx/coroutines/CompletableJob;", "a", "(Lkotlinx/coroutines/Job;)Lkotlinx/coroutines/CompletableJob;", "handle", "j", "(Lkotlinx/coroutines/Job;Lkotlinx/coroutines/DisposableHandle;)Lkotlinx/coroutines/DisposableHandle;", "", "g", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "c", "(Lkotlin/coroutines/CoroutineContext;Ljava/util/concurrent/CancellationException;)V", "l", "(Lkotlinx/coroutines/Job;)V", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/coroutines/CoroutineContext;)V", "", PglCryptUtils.KEY_MESSAGE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/Job;Ljava/lang/String;Ljava/lang/Throwable;)V", "h", TtmlNode.TAG_P, "(Lkotlin/coroutines/CoroutineContext;)Z", "isActive", "m", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/Job;", "job", "kotlinx-coroutines-core"}, m150672k = 5, m150673mv = {2, 0, 0}, m150675xi = 48, m150676xs = "kotlinx/coroutines/JobKt")
@SourceDebugExtension
public final /* synthetic */ class JobKt__JobKt {
    /* JADX INFO: renamed from: a */
    public static final CompletableJob m158540a(Job job) {
        return new JobImpl(job);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CompletableJob m158541b(Job job, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            job = null;
        }
        return JobKt.m158522a(job);
    }

    /* JADX INFO: renamed from: c */
    public static final void m158542c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        Job job = (Job) coroutineContext.get(Job.INSTANCE);
        if (job != null) {
            job.mo148631c(cancellationException);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m158543d(Job job, String str, Throwable th) {
        job.mo148631c(ExceptionsKt.m158499a(str, th));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m158544e(CoroutineContext coroutineContext, CancellationException cancellationException, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            cancellationException = null;
        }
        JobKt.m158524c(coroutineContext, cancellationException);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m158545f(Job job, String str, Throwable th, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            th = null;
        }
        JobKt.m158525d(job, str, th);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m158546g(Job job, Continuation continuation) {
        Job.DefaultImpls.m158513a(job, null, 1, null);
        Object objMo148636r0 = job.mo148636r0(continuation);
        return objMo148636r0 == IntrinsicsKt.m151432f() ? objMo148636r0 : Unit.f175455a;
    }

    /* JADX INFO: renamed from: h */
    public static final void m158547h(CoroutineContext coroutineContext, CancellationException cancellationException) {
        Sequence sequenceMo148629a;
        Job job = (Job) coroutineContext.get(Job.INSTANCE);
        if (job == null || (sequenceMo148629a = job.mo148629a()) == null) {
            return;
        }
        Iterator it = sequenceMo148629a.getF180295a();
        while (it.hasNext()) {
            ((Job) it.next()).mo148631c(cancellationException);
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m158548i(CoroutineContext coroutineContext, CancellationException cancellationException, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            cancellationException = null;
        }
        JobKt.m158529h(coroutineContext, cancellationException);
    }

    /* JADX INFO: renamed from: j */
    public static final DisposableHandle m158549j(Job job, DisposableHandle disposableHandle) {
        return m158554o(job, false, new DisposeOnCompletion(disposableHandle), 1, null);
    }

    /* JADX INFO: renamed from: k */
    public static final void m158550k(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.get(Job.INSTANCE);
        if (job != null) {
            JobKt.m158534m(job);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m158551l(Job job) {
        if (!job.isActive()) {
            throw job.mo148633i0();
        }
    }

    /* JADX INFO: renamed from: m */
    public static final Job m158552m(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.get(Job.INSTANCE);
        if (job != null) {
            return job;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    /* JADX INFO: renamed from: n */
    public static final DisposableHandle m158553n(Job job, boolean z2, JobNode jobNode) {
        return job instanceof JobSupport ? ((JobSupport) job).m158603T0(z2, jobNode) : job.mo148630b0(jobNode.mo158268u(), z2, new JobKt__JobKt$invokeOnCompletion$1(jobNode));
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ DisposableHandle m158554o(Job job, boolean z2, JobNode jobNode, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return JobKt.m158536o(job, z2, jobNode);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m158555p(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.get(Job.INSTANCE);
        if (job != null) {
            return job.isActive();
        }
        return true;
    }
}
