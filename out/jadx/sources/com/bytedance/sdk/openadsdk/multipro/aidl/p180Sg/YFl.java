package com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.YFl.AlY.InterfaceC6293Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: loaded from: classes11.dex */
public class YFl extends IAppOpenAdInteractionListener.Stub {
    private InterfaceC6293Sg YFl;

    public YFl(InterfaceC6293Sg interfaceC6293Sg) {
        this.YFl = interfaceC6293Sg;
    }

    private void YFl() {
        this.YFl = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdClicked() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                if (YFl.this.YFl != null) {
                    YFl.this.YFl.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.YFl.1
            @Override // java.lang.Runnable
            public void run() {
                if (YFl.this.YFl != null) {
                    YFl.this.YFl.YFl();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdSkip() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.YFl.3
            @Override // java.lang.Runnable
            public void run() {
                if (YFl.this.YFl != null) {
                    YFl.this.YFl.mo58015Sg();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdTimeOver() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.YFl.4
            @Override // java.lang.Runnable
            public void run() {
                if (YFl.this.YFl != null) {
                    YFl.this.YFl.mo58016tN();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onDestroy() throws RemoteException {
        YFl();
    }
}
