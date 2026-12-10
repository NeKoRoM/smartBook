package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes12.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* JADX INFO: renamed from: b */
    private IUnusedAppRestrictionsBackportService.Stub f35385b;

    /* JADX INFO: renamed from: androidx.core.content.UnusedAppRestrictionsBackportService$1 */
    /* JADX INFO: loaded from: classes13.dex */
    class BinderC19571 extends IUnusedAppRestrictionsBackportService.Stub {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ UnusedAppRestrictionsBackportService f35386b;

        @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService
        /* JADX INFO: renamed from: Q */
        public void mo26887Q(IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback) {
            if (iUnusedAppRestrictionsBackportCallback == null) {
                return;
            }
            this.f35386b.m26926a(new UnusedAppRestrictionsBackportCallback(iUnusedAppRestrictionsBackportCallback));
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void m26926a(UnusedAppRestrictionsBackportCallback unusedAppRestrictionsBackportCallback);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f35385b;
    }
}
