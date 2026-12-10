package com.bytedance.sdk.openadsdk.multipro.aidl.YFl;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.json.C13337bt;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.YFl.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class BinderC6880Sg extends YFl {

    /* JADX INFO: renamed from: Sg */
    private static volatile BinderC6880Sg f67196Sg;
    private static final Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> YFl = Collections.synchronizedMap(new HashMap());

    public static BinderC6880Sg YFl() {
        if (f67196Sg == null) {
            synchronized (BinderC6880Sg.class) {
                try {
                    if (f67196Sg == null) {
                        f67196Sg = new BinderC6880Sg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f67196Sg;
    }

    private synchronized void YFl(String str, String str2) {
        try {
            Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> map = YFl;
            if (map != null) {
                RemoteCallbackList<IAppOpenAdInteractionListener> remoteCallbackListRemove = "recycleRes".equals(str2) ? map.remove(str) : map.get(str);
                if (remoteCallbackListRemove != null) {
                    int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
                    for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                        try {
                            IAppOpenAdInteractionListener iAppOpenAdInteractionListener = (IAppOpenAdInteractionListener) remoteCallbackListRemove.getBroadcastItem(i3);
                            if (iAppOpenAdInteractionListener != null) {
                                if ("onAdShow".equals(str2)) {
                                    iAppOpenAdInteractionListener.onAdShow();
                                } else if (C13337bt.f99459f.equals(str2)) {
                                    iAppOpenAdInteractionListener.onAdClicked();
                                } else if ("onAdSkip".equals(str2)) {
                                    iAppOpenAdInteractionListener.onAdSkip();
                                } else if ("onAdTimeOver".equals(str2)) {
                                    iAppOpenAdInteractionListener.onAdTimeOver();
                                } else if ("recycleRes".equals(str2)) {
                                    iAppOpenAdInteractionListener.onDestroy();
                                }
                            }
                        } catch (Throwable th) {
                            YoT.YFl("MultiProcess", "appOpenAd2 method " + str2 + " throws Exception :", th);
                        }
                    }
                    remoteCallbackListRemove.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackListRemove.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            YoT.YFl("MultiProcess", "appOpenAd1 method " + str2 + " throws Exception :", th2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeAppOpenAdCallback(String str, String str2) throws RemoteException {
        YFl(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerAppOpenAdListener(String str, IAppOpenAdInteractionListener iAppOpenAdInteractionListener) throws RemoteException {
        RemoteCallbackList<IAppOpenAdInteractionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iAppOpenAdInteractionListener);
        YFl.put(str, remoteCallbackList);
    }
}
