package androidx.core.content;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes2.dex */
class UnusedAppRestrictionsBackportServiceConnection implements ServiceConnection {

    /* JADX INFO: renamed from: b */
    IUnusedAppRestrictionsBackportService f35387b;

    /* JADX INFO: renamed from: c */
    ResolvableFuture f35388c;

    /* JADX INFO: renamed from: a */
    private IUnusedAppRestrictionsBackportCallback m26927a() {
        return new IUnusedAppRestrictionsBackportCallback.Stub() { // from class: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.1
            @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback
            /* JADX INFO: renamed from: M */
            public void mo26885M(boolean z2, boolean z3) {
                if (!z2) {
                    UnusedAppRestrictionsBackportServiceConnection.this.f35388c.mo23925q(0);
                    Log.e("PackageManagerCompat", "Unable to retrieve the permission revocation setting from the backport");
                } else if (z3) {
                    UnusedAppRestrictionsBackportServiceConnection.this.f35388c.mo23925q(3);
                } else {
                    UnusedAppRestrictionsBackportServiceConnection.this.f35388c.mo23925q(2);
                }
            }
        };
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IUnusedAppRestrictionsBackportService iUnusedAppRestrictionsBackportServiceM26888h0 = IUnusedAppRestrictionsBackportService.Stub.m26888h0(iBinder);
        this.f35387b = iUnusedAppRestrictionsBackportServiceM26888h0;
        try {
            iUnusedAppRestrictionsBackportServiceM26888h0.mo26887Q(m26927a());
        } catch (RemoteException unused) {
            this.f35388c.mo23925q(0);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f35387b = null;
    }
}
