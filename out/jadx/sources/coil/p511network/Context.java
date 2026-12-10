package coil.p511network;

import android.net.ConnectivityManager;
import androidx.core.content.ContextCompat;
import coil.p513util.Logger;
import coil.p513util.Logs;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: coil.network.NetworkObserverKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroid/content/Context;", "context", "Lcoil/network/NetworkObserver$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcoil/util/Logger;", "logger", "Lcoil/network/NetworkObserver;", "a", "(Landroid/content/Context;Lcoil/network/NetworkObserver$Listener;Lcoil/util/Logger;)Lcoil/network/NetworkObserver;", "coil-base_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Context {
    /* JADX INFO: renamed from: a */
    public static final NetworkObserver m43121a(android.content.Context context, NetworkObserver.Listener listener, Logger logger) {
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, ConnectivityManager.class);
        if (connectivityManager == null || !coil.p513util.Context.m43325e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (logger != null && logger.getLevel() <= 5) {
                logger.mo43368a("NetworkObserver", 5, "Unable to register network observer.", null);
            }
            return new EmptyNetworkObserver();
        }
        try {
            return new RealNetworkObserver(connectivityManager, listener);
        } catch (Exception e3) {
            if (logger != null) {
                Logs.m43331a(logger, "NetworkObserver", new RuntimeException("Failed to register network observer.", e3));
            }
            return new EmptyNetworkObserver();
        }
    }
}
