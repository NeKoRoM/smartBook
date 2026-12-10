package com.bytedance.sdk.openadsdk.DSW;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p040vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.p040vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.p040vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.p040vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.DSW.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6263Sg {
    private static final String[] YFl = {"gecko-pangle-sg.byteoversea.com"};

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.DSW.Sg$YFl */
    /* JADX INFO: loaded from: classes12.dex */
    private static class YFl {
        private static final C6263Sg YFl = new C6263Sg();
    }

    private C6263Sg() {
        try {
            GeckoHubImp.inst(C6707lG.YFl());
        } catch (Throwable th) {
            YoT.YFl("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    private static String AlY() {
        String[] strArrMo59657ib = C6707lG.AlY().mo59657ib();
        if (strArrMo59657ib == null) {
            strArrMo59657ib = YFl;
        }
        String str = strArrMo59657ib[new SecureRandom().nextInt(strArrMo59657ib.length)];
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        SecureRandom secureRandom = new SecureRandom();
        String[] strArr = YFl;
        return strArr[secureRandom.nextInt(strArr.length)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m57968Sg(Map<String, Wwa> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            Iterator<Wwa> it = map.values().iterator();
            while (it.hasNext()) {
                C6897tN.YFl(it.next(), jSONObject);
            }
        } catch (Throwable th) {
            YoT.YFl("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    public static C6263Sg YFl() {
        return YFl.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public static void m57969tN() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() { // from class: com.bytedance.sdk.openadsdk.DSW.Sg.2
                @Override // com.bykv.p040vk.openvk.preload.geckox.IThreadPoolCallback
                public ExecutorService getThreadPool() {
                    return C6979mn.AlY();
                }
            });
        } catch (Throwable th) {
            YoT.YFl("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public ILoader m57970Sg() {
        try {
            return GeckoHubImp.inst(C6707lG.YFl()).getGeckoResLoader();
        } catch (Throwable th) {
            YoT.YFl("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    public int YFl(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(C6707lG.YFl()).getResCount(iLoader, str);
        } catch (Throwable th) {
            YoT.YFl("GeckoHub", "getResCount error", th);
            return 0;
        }
    }

    public WebResourceResponseModel YFl(ILoader iLoader, String str, String str2) {
        if (iLoader == null) {
            return null;
        }
        try {
            return GeckoHubImp.inst(C6707lG.YFl()).findResAndMsg(iLoader, str, str2);
        } catch (Throwable th) {
            YoT.YFl("GeckoHub", "findRes error", th);
            return null;
        }
    }

    public void YFl(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(C6707lG.YFl()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                YoT.YFl("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    public void YFl(final Map<String, Wwa> map) {
        try {
            String strYFl = com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl());
            if (TextUtils.isEmpty(strYFl)) {
                return;
            }
            Iterator<Wwa> it = map.values().iterator();
            while (it.hasNext()) {
                C6897tN.m59897Sg(it.next());
            }
            GeckoHubImp.setRandomHost(AlY());
            GeckoHubImp.inst(C6707lG.YFl()).preload(strYFl, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.DSW.Sg.1
                @Override // com.bykv.p040vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if (!"geckosdk_update_stats".equals(str)) {
                        if ("download_gecko_end".equals(str)) {
                            C6263Sg.m57968Sg(map, jSONObject, "");
                        }
                    } else {
                        Wwa wwa = (Wwa) map.get(jSONObject.optString("channel"));
                        if (wwa != null) {
                            C6247tN.YFl.YFl(str, jSONObject, wwa);
                        }
                    }
                }
            }, map.keySet(), new com.bytedance.sdk.openadsdk.DSW.YFl());
        } catch (Throwable th) {
            m57968Sg(map, null, th.toString());
            YoT.YFl("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }
}
