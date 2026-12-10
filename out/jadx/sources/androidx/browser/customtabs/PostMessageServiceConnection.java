package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.IPostMessageService;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PostMessageServiceConnection implements PostMessageBackend, ServiceConnection {

    /* JADX INFO: renamed from: b */
    private final Object f3768b;

    /* JADX INFO: renamed from: c */
    private final ICustomTabsCallback f3769c;

    /* JADX INFO: renamed from: d */
    private IPostMessageService f3770d;

    /* JADX INFO: renamed from: f */
    private boolean f3771f;

    /* JADX INFO: renamed from: a */
    private boolean m2070a(Bundle bundle) {
        if (this.f3770d == null) {
            return false;
        }
        synchronized (this.f3768b) {
            try {
                try {
                    this.f3770d.mo208i(this.f3769c, bundle);
                } catch (RemoteException unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m2071b() {
        if (this.f3771f) {
            m2070a(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m2072c() {
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f3770d = IPostMessageService.Stub.m209h0(iBinder);
        m2071b();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f3770d = null;
        m2072c();
    }
}
