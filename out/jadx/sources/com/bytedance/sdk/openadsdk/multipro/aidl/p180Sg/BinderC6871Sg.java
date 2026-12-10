package com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.core.p174tN.AlY;
import com.bytedance.sdk.openadsdk.p188tN.C6945nc;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC6871Sg extends IDislikeClosedListener.Stub {

    /* JADX INFO: renamed from: Sg */
    private final String f67188Sg;
    private final AlY.YFl YFl;

    public BinderC6871Sg(String str, AlY.YFl yFl) {
        this.f67188Sg = str;
        this.YFl = yFl;
    }

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() throws RemoteException {
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.Sg.Sg.1
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC6871Sg.this.YFl != null) {
                    BinderC6871Sg.this.YFl.YFl();
                    C6945nc.YFl(6, BinderC6871Sg.this.f67188Sg);
                }
            }
        });
    }
}
