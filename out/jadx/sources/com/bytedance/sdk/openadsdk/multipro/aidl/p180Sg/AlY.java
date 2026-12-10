package com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.YFl.p155wN.YFl;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: loaded from: classes6.dex */
public class AlY extends IRewardAdInteractionListener.Stub {
    private YFl YFl;

    public AlY(YFl yFl) {
        this.YFl = yFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl() {
        this.YFl = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.AlY.3
            @Override // java.lang.Runnable
            public void run() {
                if (AlY.this.YFl != null) {
                    AlY.this.YFl.mo58040Sg();
                }
                AlY.this.YFl();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.AlY.1
            @Override // java.lang.Runnable
            public void run() {
                if (AlY.this.YFl != null) {
                    AlY.this.YFl.YFl();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.AlY.2
            @Override // java.lang.Runnable
            public void run() {
                if (AlY.this.YFl != null) {
                    AlY.this.YFl.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean z2, final int i3, final String str, final int i4, final String str2) throws RemoteException {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.AlY.4
            @Override // java.lang.Runnable
            public void run() {
                if (AlY.this.YFl != null) {
                    AlY.this.YFl.YFl(z2, i3, str, i4, str2);
                }
            }
        });
    }
}
