package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.annotation.RequiresApi;
import androidx.work.Logger;
import androidx.work.impl.constraints.NetworkState;
import androidx.work.impl.utils.NetworkApi21;
import androidx.work.impl.utils.NetworkApi24;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0013\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Landroidx/work/impl/constraints/trackers/NetworkStateTracker24;", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "Landroidx/work/impl/constraints/NetworkState;", "Landroid/content/Context;", "context", "Landroidx/work/impl/utils/taskexecutor/TaskExecutor;", "taskExecutor", "<init>", "(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;)V", CampaignEx.JSON_KEY_AD_K, "()Landroidx/work/impl/constraints/NetworkState;", "", "h", "()V", "i", "Landroid/net/ConnectivityManager;", "f", "Landroid/net/ConnectivityManager;", "connectivityManager", "androidx/work/impl/constraints/trackers/NetworkStateTracker24$networkCallback$1", "g", "Landroidx/work/impl/constraints/trackers/NetworkStateTracker24$networkCallback$1;", "networkCallback", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NetworkStateTracker24 extends ConstraintTracker<NetworkState> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final NetworkStateTracker24$networkCallback$1 networkCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.work.impl.constraints.trackers.NetworkStateTracker24$networkCallback$1] */
    public NetworkStateTracker24(Context context, TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(taskExecutor, "taskExecutor");
        Object systemService = getAppContext().getSystemService("connectivity");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        this.networkCallback = new ConnectivityManager.NetworkCallback() { // from class: androidx.work.impl.constraints.trackers.NetworkStateTracker24$networkCallback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
                Intrinsics.m151744j(network, "network");
                Intrinsics.m151744j(capabilities, "capabilities");
                Logger.m41904e().mo41907a(NetworkStateTrackerKt.f49094a, "Network capabilities changed: " + capabilities);
                NetworkStateTracker24 networkStateTracker24 = this.f49093a;
                networkStateTracker24.m42248g(NetworkStateTrackerKt.m42254c(networkStateTracker24.connectivityManager));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.m151744j(network, "network");
                Logger.m41904e().mo41907a(NetworkStateTrackerKt.f49094a, "Network connection lost");
                NetworkStateTracker24 networkStateTracker24 = this.f49093a;
                networkStateTracker24.m42248g(NetworkStateTrackerKt.m42254c(networkStateTracker24.connectivityManager));
            }
        };
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    /* JADX INFO: renamed from: h */
    public void mo42240h() {
        try {
            Logger.m41904e().mo41907a(NetworkStateTrackerKt.f49094a, "Registering network callback");
            NetworkApi24.m42478a(this.connectivityManager, this.networkCallback);
        } catch (IllegalArgumentException e3) {
            Logger.m41904e().mo41910d(NetworkStateTrackerKt.f49094a, "Received exception while registering network callback", e3);
        } catch (SecurityException e4) {
            Logger.m41904e().mo41910d(NetworkStateTrackerKt.f49094a, "Received exception while registering network callback", e4);
        }
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    /* JADX INFO: renamed from: i */
    public void mo42241i() {
        try {
            Logger.m41904e().mo41907a(NetworkStateTrackerKt.f49094a, "Unregistering network callback");
            NetworkApi21.m42476c(this.connectivityManager, this.networkCallback);
        } catch (IllegalArgumentException e3) {
            Logger.m41904e().mo41910d(NetworkStateTrackerKt.f49094a, "Received exception while unregistering network callback", e3);
        } catch (SecurityException e4) {
            Logger.m41904e().mo41910d(NetworkStateTrackerKt.f49094a, "Received exception while unregistering network callback", e4);
        }
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public NetworkState mo42233e() {
        return NetworkStateTrackerKt.m42254c(this.connectivityManager);
    }
}
