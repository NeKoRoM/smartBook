package com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.tN */
/* JADX INFO: loaded from: classes12.dex */
public class BinderC6876tN extends IFullScreenVideoAdInteractionListener.Stub {
    private InterfaceC6314Sg YFl;

    public BinderC6876tN(InterfaceC6314Sg interfaceC6314Sg) {
        this.YFl = interfaceC6314Sg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl() {
        this.YFl = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.tN.3
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC6876tN.this.YFl != null) {
                    BinderC6876tN.this.YFl.mo58039Sg();
                }
                BinderC6876tN.this.YFl();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.tN.1
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC6876tN.this.YFl != null) {
                    BinderC6876tN.this.YFl.YFl();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.tN.2
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC6876tN.this.YFl != null) {
                    BinderC6876tN.this.YFl.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
    }
}
