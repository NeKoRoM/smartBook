package coil.p513util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import coil.RealImageLoader;
import coil.p511network.EmptyNetworkObserver;
import coil.p511network.NetworkObserver;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u00010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R.\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00030\u00030\u00198\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010\t\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010$R(\u0010,\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b+\u0010\t\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0018R\u0016\u0010.\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u0011\u0010\u0016\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010)¨\u00061"}, m150671d2 = {"Lcoil/util/SystemCallbacks;", "Landroid/content/ComponentCallbacks2;", "Lcoil/network/NetworkObserver$Listener;", "Lcoil/RealImageLoader;", "imageLoader", "<init>", "(Lcoil/RealImageLoader;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "c", "e", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", AppLovinEventTypes.USER_COMPLETED_LEVEL, "onTrimMemory", "(I)V", "onLowMemory", "", "isOnline", "a", "(Z)V", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/ref/WeakReference;", "getImageLoader", "()Ljava/lang/ref/WeakReference;", "getImageLoader$annotations", "Landroid/content/Context;", "Landroid/content/Context;", "application", "Lcoil/network/NetworkObserver;", "Lcoil/network/NetworkObserver;", "networkObserver", "f", "Z", "getShutdown", "()Z", "setShutdown", "getShutdown$annotations", "shutdown", "g", "_isOnline", "h", "Companion", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SystemCallbacks implements ComponentCallbacks2, NetworkObserver.Listener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WeakReference imageLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Context application;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private NetworkObserver networkObserver;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean shutdown;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean _isOnline = true;

    public SystemCallbacks(RealImageLoader realImageLoader) {
        this.imageLoader = new WeakReference(realImageLoader);
    }

    /* JADX INFO: renamed from: d */
    private final synchronized void m43383d() {
        Unit unit;
        try {
            RealImageLoader realImageLoader = (RealImageLoader) this.imageLoader.get();
            if (realImageLoader != null) {
                if (this.networkObserver == null) {
                    NetworkObserver networkObserverM43121a = realImageLoader.getOptions().getNetworkObserverEnabled() ? coil.p511network.Context.m43121a(realImageLoader.getContext(), this, realImageLoader.getLogger()) : new EmptyNetworkObserver();
                    this.networkObserver = networkObserverM43121a;
                    this._isOnline = networkObserverM43121a.mo43119a();
                }
                unit = Unit.f175455a;
            } else {
                unit = null;
            }
            if (unit == null) {
                m43386e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // coil.network.NetworkObserver.Listener
    /* JADX INFO: renamed from: a */
    public synchronized void mo43120a(boolean isOnline) {
        try {
            RealImageLoader realImageLoader = (RealImageLoader) this.imageLoader.get();
            Unit unit = null;
            if (realImageLoader != null) {
                Logger logger = realImageLoader.getLogger();
                if (logger != null && logger.getLevel() <= 4) {
                    logger.mo43368a("NetworkObserver", 4, isOnline ? "ONLINE" : "OFFLINE", null);
                }
                this._isOnline = isOnline;
                unit = Unit.f175455a;
            }
            if (unit == null) {
                m43386e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m43384b() {
        m43383d();
        return this._isOnline;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m43385c() {
        Unit unit;
        try {
            RealImageLoader realImageLoader = (RealImageLoader) this.imageLoader.get();
            if (realImageLoader != null) {
                if (this.application == null) {
                    Context context = realImageLoader.getContext();
                    this.application = context;
                    context.registerComponentCallbacks(this);
                }
                unit = Unit.f175455a;
            } else {
                unit = null;
            }
            if (unit == null) {
                m43386e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m43386e() {
        try {
            if (this.shutdown) {
                return;
            }
            this.shutdown = true;
            Context context = this.application;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            NetworkObserver networkObserver = this.networkObserver;
            if (networkObserver != null) {
                networkObserver.shutdown();
            }
            this.imageLoader.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onConfigurationChanged(Configuration newConfig) {
        try {
            if ((((RealImageLoader) this.imageLoader.get()) != null ? Unit.f175455a : null) == null) {
                m43386e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public synchronized void onTrimMemory(int level) {
        try {
            RealImageLoader realImageLoader = (RealImageLoader) this.imageLoader.get();
            Unit unit = null;
            if (realImageLoader != null) {
                Logger logger = realImageLoader.getLogger();
                if (logger != null && logger.getLevel() <= 2) {
                    logger.mo43368a("NetworkObserver", 2, "trimMemory, level=" + level, null);
                }
                realImageLoader.m42846n(level);
                unit = Unit.f175455a;
            }
            if (unit == null) {
                m43386e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
