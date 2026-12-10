package com.bytedance.sdk.openadsdk.multipro.aidl.YFl;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import java.util.HashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.YFl.tN */
/* JADX INFO: loaded from: classes3.dex */
public class BinderC6881tN extends YFl {

    /* JADX INFO: renamed from: Sg */
    private static volatile BinderC6881tN f67197Sg;
    private static final HashMap<String, RemoteCallbackList<ICommonPermissionListener>> YFl = new HashMap<>();

    public static BinderC6881tN YFl() {
        if (f67197Sg == null) {
            synchronized (BinderC6881tN.class) {
                try {
                    if (f67197Sg == null) {
                        f67197Sg = new BinderC6881tN();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f67197Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastPermissionListener(String str, String str2) throws RemoteException {
        RemoteCallbackList<ICommonPermissionListener> remoteCallbackListRemove = YFl.remove(str);
        if (remoteCallbackListRemove == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
        for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
            ICommonPermissionListener iCommonPermissionListener = (ICommonPermissionListener) remoteCallbackListRemove.getBroadcastItem(i3);
            if (iCommonPermissionListener != null) {
                if (str2 == null) {
                    iCommonPermissionListener.onGranted();
                } else {
                    iCommonPermissionListener.onDenied(str2);
                }
            }
        }
        remoteCallbackListRemove.finishBroadcast();
        remoteCallbackListRemove.kill();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
        if (iCommonPermissionListener == null) {
            return;
        }
        RemoteCallbackList<ICommonPermissionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iCommonPermissionListener);
        YFl.put(str, remoteCallbackList);
    }
}
