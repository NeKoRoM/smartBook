package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.AlY;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.BinderC6880Sg;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.BinderC6882vc;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.BinderC6883wN;
import com.bytedance.sdk.openadsdk.multipro.aidl.YFl.DSW;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;

/* JADX INFO: loaded from: classes4.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private static final YFl f67189Sg = new YFl();
    private IBinderPool YFl;

    /* JADX INFO: renamed from: tN */
    private InterfaceC6866Sg f67190tN;
    private long AlY = 0;

    /* JADX INFO: renamed from: wN */
    private final ServiceConnection f67192wN = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.YFl.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            C6979mn.YFl(new qsH("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.YFl.2.1
                @Override // java.lang.Runnable
                public void run() {
                    YFl.this.YFl = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        YFl.this.YFl.asBinder().linkToDeath(YFl.this.f67191vc, 0);
                    } catch (RemoteException e3) {
                        YoT.YFl("TTAD.BinderPool", "onServiceConnected throws :", e3);
                    }
                    System.currentTimeMillis();
                    long unused = YFl.this.AlY;
                    if (YFl.this.f67190tN != null) {
                        YFl.this.f67190tN.onServiceConnected();
                    }
                }
            }, 5);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    /* JADX INFO: renamed from: vc */
    private final IBinder.DeathRecipient f67191vc = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.YFl.3
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            C6979mn.YFl(new qsH("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.YFl.3.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (YFl.this.YFl.asBinder().isBinderAlive()) {
                            YFl.this.YFl.asBinder().unlinkToDeath(YFl.this.f67191vc, 0);
                        }
                    } catch (Exception e3) {
                        YoT.YFl("TTAD.BinderPool", e3.getMessage());
                    }
                    YFl.this.YFl = null;
                    YFl.this.AlY();
                }
            }, 5);
        }
    };

    private YFl() {
        AlY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY() {
        if (C6863Sg.m59812tN()) {
            m59826tN();
        }
    }

    public static YFl YFl() {
        return f67189Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59825Sg() {
        try {
            Context contextYFl = C6707lG.YFl();
            contextYFl.startService(new Intent(contextYFl, (Class<?>) BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    public IBinder YFl(int i3) {
        try {
            if (C6863Sg.m59812tN()) {
                try {
                    IBinderPool iBinderPool = this.YFl;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i3);
                    }
                    return null;
                } catch (RemoteException e3) {
                    YoT.YFl("TTAD.BinderPool", e3.getMessage());
                    Sco.qsH("queryBinder error");
                    return null;
                }
            }
            if (i3 == 0) {
                return DSW.YFl();
            }
            if (i3 == 1) {
                return BinderC6883wN.YFl();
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
        } catch (Throwable unused) {
            return null;
        }
    }

    public void YFl(InterfaceC6866Sg interfaceC6866Sg) {
        this.f67190tN = interfaceC6866Sg;
        if (this.YFl != null) {
            C6979mn.YFl(new qsH("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    if (YFl.this.f67190tN != null) {
                        YFl.this.f67190tN.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m59826tN() {
        try {
            Context contextYFl = C6707lG.YFl();
            contextYFl.bindService(new Intent(contextYFl, (Class<?>) BinderPoolService.class), this.f67192wN, 1);
            this.AlY = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }
}
