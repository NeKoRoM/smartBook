package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.AlY;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.BinderC6880Sg;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.BinderC6881tN;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.BinderC6882vc;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.BinderC6883wN;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.DSW;

/* JADX INFO: loaded from: classes.dex */
public class BinderPoolService extends Service {
    public static volatile boolean YFl;

    /* JADX INFO: renamed from: tN */
    private static boolean f67182tN;

    /* JADX INFO: renamed from: Sg */
    private final Binder f67183Sg = new YFl();

    /* JADX INFO: loaded from: classes4.dex */
    public static class YFl extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i3) throws RemoteException {
            if (i3 == 0) {
                return DSW.YFl();
            }
            if (i3 == 1) {
                return BinderC6883wN.YFl();
            }
            if (i3 == 4) {
                return BinderC6881tN.YFl();
            }
            if (i3 == 5) {
                return BinderC6882vc.m59827Sg();
            }
            if (i3 == 6) {
                return AlY.YFl();
            }
            if (i3 != 7) {
                return null;
            }
            return BinderC6880Sg.YFl();
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.f67183Sg;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C6707lG.m59191Sg(getApplicationContext());
        YFl = true;
        if (!f67182tN) {
            com.bytedance.sdk.component.utils.DSW.m57468Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService.1
                @Override // java.lang.Runnable
                public void run() {
                    rkt.JwO().YFl(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        f67182tN = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
