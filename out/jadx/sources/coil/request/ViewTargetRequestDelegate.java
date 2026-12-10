package coil.request;

import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import coil.ImageLoader;
import coil.p513util.Lifecycles;
import coil.p513util.Utils;
import coil.target.ViewTarget;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcoil/request/ViewTargetRequestDelegate;", "Lcoil/request/RequestDelegate;", "Lcoil/ImageLoader;", "imageLoader", "Lcoil/request/ImageRequest;", "initialRequest", "Lcoil/target/ViewTarget;", "target", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lkotlinx/coroutines/Job;", "job", "<init>", "(Lcoil/ImageLoader;Lcoil/request/ImageRequest;Lcoil/target/ViewTarget;Landroidx/lifecycle/Lifecycle;Lkotlinx/coroutines/Job;)V", "", "c", "()V", "j", "start", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", TtmlNode.TAG_P, "(Landroidx/lifecycle/LifecycleOwner;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcoil/ImageLoader;", "Lcoil/request/ImageRequest;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcoil/target/ViewTarget;", "f", "Landroidx/lifecycle/Lifecycle;", "g", "Lkotlinx/coroutines/Job;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ViewTargetRequestDelegate implements RequestDelegate {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ImageLoader imageLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ImageRequest initialRequest;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ViewTarget target;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Job job;

    public ViewTargetRequestDelegate(ImageLoader imageLoader, ImageRequest imageRequest, ViewTarget viewTarget, Lifecycle lifecycle, Job job) {
        this.imageLoader = imageLoader;
        this.initialRequest = imageRequest;
        this.target = viewTarget;
        this.lifecycle = lifecycle;
        this.job = job;
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31504f(this, lifecycleOwner);
    }

    /* JADX INFO: renamed from: a */
    public void m43270a() {
        Job.DefaultImpls.m158513a(this.job, null, 1, null);
        ViewTarget viewTarget = this.target;
        if (viewTarget instanceof LifecycleObserver) {
            this.lifecycle.mo31330d((LifecycleObserver) viewTarget);
        }
        this.lifecycle.mo31330d(this);
    }

    @Override // coil.request.RequestDelegate
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo43126b() {
        AbstractC3821b.m43280b(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m43271c() {
        this.imageLoader.mo42823a(this.initialRequest);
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
    public void mo43127j() {
        if (this.target.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().isAttachedToWindow()) {
            return;
        }
        Utils.m43353m(this.target.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String()).m43274c(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: p */
    public void mo17052p(LifecycleOwner owner) {
        Utils.m43353m(this.target.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String()).m43272a();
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
        ViewTarget viewTarget = this.target;
        if (viewTarget instanceof LifecycleObserver) {
            Lifecycles.m43330b(this.lifecycle, (LifecycleObserver) viewTarget);
        }
        Utils.m43353m(this.target.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String()).m43274c(this);
    }
}
