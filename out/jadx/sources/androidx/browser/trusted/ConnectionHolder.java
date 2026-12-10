package androidx.browser.trusted;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
class ConnectionHolder implements ServiceConnection {

    /* JADX INFO: renamed from: b */
    private final Runnable f3792b;

    /* JADX INFO: renamed from: c */
    private final WrapperFactory f3793c;

    /* JADX INFO: renamed from: d */
    private int f3794d;

    /* JADX INFO: renamed from: f */
    private TrustedWebActivityServiceConnection f3795f;

    /* JADX INFO: renamed from: g */
    private List f3796g;

    /* JADX INFO: renamed from: h */
    private Exception f3797h;

    /* JADX INFO: loaded from: classes8.dex */
    static class WrapperFactory {
        /* JADX INFO: renamed from: a */
        TrustedWebActivityServiceConnection m2074a(ComponentName componentName, IBinder iBinder) {
            return new TrustedWebActivityServiceConnection(ITrustedWebActivityService.Stub.m225h0(iBinder), componentName);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2073a(Exception exc) {
        Iterator it = this.f3796g.iterator();
        while (it.hasNext()) {
            ((CallbackToFutureAdapter.Completer) it.next()).m23940e(exc);
        }
        this.f3796g.clear();
        this.f3792b.run();
        this.f3794d = 3;
        this.f3797h = exc;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f3795f = this.f3793c.m2074a(componentName, iBinder);
        Iterator it = this.f3796g.iterator();
        while (it.hasNext()) {
            ((CallbackToFutureAdapter.Completer) it.next()).m23938b(this.f3795f);
        }
        this.f3796g.clear();
        this.f3794d = 1;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f3795f = null;
        this.f3792b.run();
        this.f3794d = 2;
    }
}
