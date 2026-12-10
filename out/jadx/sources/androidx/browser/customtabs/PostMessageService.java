package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.IPostMessageService;

/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {

    /* JADX INFO: renamed from: b */
    private IPostMessageService.Stub f3767b;

    /* JADX INFO: renamed from: androidx.browser.customtabs.PostMessageService$1 */
    /* JADX INFO: loaded from: classes8.dex */
    class BinderC04931 extends IPostMessageService.Stub {
        @Override // android.support.customtabs.IPostMessageService
        /* JADX INFO: renamed from: U */
        public void mo207U(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
            iCustomTabsCallback.mo170a0(str, bundle);
        }

        @Override // android.support.customtabs.IPostMessageService
        /* JADX INFO: renamed from: i */
        public void mo208i(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            iCustomTabsCallback.mo172c0(bundle);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f3767b;
    }
}
