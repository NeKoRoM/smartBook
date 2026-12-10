package coil.request;

import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcoil/request/BaseRequestDelegate;", "Lcoil/request/RequestDelegate;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lkotlinx/coroutines/Job;", "job", "<init>", "(Landroidx/lifecycle/Lifecycle;Lkotlinx/coroutines/Job;)V", "", "start", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", TtmlNode.TAG_P, "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/Lifecycle;", "c", "Lkotlinx/coroutines/Job;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class BaseRequestDelegate implements RequestDelegate {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Job job;

    public BaseRequestDelegate(Lifecycle lifecycle, Job job) {
        this.lifecycle = lifecycle;
        this.job = job;
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31504f(this, lifecycleOwner);
    }

    /* JADX INFO: renamed from: a */
    public void m43125a() {
        Job.DefaultImpls.m158513a(this.job, null, 1, null);
    }

    @Override // coil.request.RequestDelegate
    /* JADX INFO: renamed from: b */
    public void mo43126b() {
        this.lifecycle.mo31330d(this);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void mo17047g(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31502d(this, lifecycleOwner);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31501c(this, lifecycleOwner);
    }

    @Override // coil.request.RequestDelegate
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo43127j() {
        AbstractC3821b.m43279a(this);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: p */
    public void mo17052p(LifecycleOwner owner) {
        m43125a();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void mo17053q(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31503e(this, lifecycleOwner);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31499a(this, lifecycleOwner);
    }

    @Override // coil.request.RequestDelegate
    public void start() {
        this.lifecycle.mo31327a(this);
    }
}
