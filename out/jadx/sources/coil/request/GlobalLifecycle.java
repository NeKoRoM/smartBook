package coil.request;

import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcoil/request/GlobalLifecycle;", "Landroidx/lifecycle/Lifecycle;", "<init>", "()V", "Landroidx/lifecycle/LifecycleObserver;", "observer", "", "a", "(Landroidx/lifecycle/LifecycleObserver;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "toString", "()Ljava/lang/String;", "coil/request/GlobalLifecycle$owner$1", "c", "Lcoil/request/GlobalLifecycle$owner$1;", "owner", "Landroidx/lifecycle/Lifecycle$State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/lifecycle/Lifecycle$State;", "currentState", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class GlobalLifecycle extends Lifecycle {

    /* JADX INFO: renamed from: b */
    public static final GlobalLifecycle f50279b = new GlobalLifecycle();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final GlobalLifecycle$owner$1 owner = new LifecycleOwner() { // from class: coil.request.GlobalLifecycle$owner$1
        @Override // androidx.p504lifecycle.LifecycleOwner
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GlobalLifecycle getLifecycle() {
            return GlobalLifecycle.f50279b;
        }
    };

    private GlobalLifecycle() {
    }

    @Override // androidx.p504lifecycle.Lifecycle
    /* JADX INFO: renamed from: a */
    public void mo31327a(LifecycleObserver observer) {
        if (!(observer instanceof DefaultLifecycleObserver)) {
            throw new IllegalArgumentException((observer + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) observer;
        GlobalLifecycle$owner$1 globalLifecycle$owner$1 = owner;
        defaultLifecycleObserver.mo17054r(globalLifecycle$owner$1);
        defaultLifecycleObserver.mo17053q(globalLifecycle$owner$1);
        defaultLifecycleObserver.mo17047g(globalLifecycle$owner$1);
    }

    @Override // androidx.p504lifecycle.Lifecycle
    /* JADX INFO: renamed from: b */
    public Lifecycle.State getState() {
        return Lifecycle.State.RESUMED;
    }

    @Override // androidx.p504lifecycle.Lifecycle
    /* JADX INFO: renamed from: d */
    public void mo31330d(LifecycleObserver observer) {
    }

    public String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
