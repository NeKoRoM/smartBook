package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.EngagementSignalsCallback;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.pDU.YFl.C6894Sg;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class AdActAction {
    private String AlY;
    private CustomTabsSession DSW;

    /* JADX INFO: renamed from: EH */
    private Long f66449EH;

    /* JADX INFO: renamed from: Sg */
    private Context f66451Sg;
    private ActServiceConnection qsH;
    private BindCustomTabsServiceCallback rkt;

    /* JADX INFO: renamed from: tN */
    private Wwa f66455tN;

    /* JADX INFO: renamed from: wN */
    private String f66457wN;

    /* JADX INFO: renamed from: vc */
    private CustomTabsClient f66456vc = null;
    private boolean NjR = false;

    /* JADX INFO: renamed from: nc */
    private boolean f66454nc = false;

    /* JADX INFO: renamed from: eT */
    private boolean f66452eT = false;
    private boolean YoT = false;

    /* JADX INFO: renamed from: GA */
    private boolean f66450GA = false;
    private long pDU = 0;

    /* JADX INFO: renamed from: lG */
    private InterfaceC6676Sg f66453lG = new InterfaceC6676Sg() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1
        @Override // com.bytedance.sdk.openadsdk.core.act.InterfaceC6676Sg
        public void YFl() {
            AdActAction.this.f66456vc = null;
            AdActAction.this.qsH = null;
            AdActAction.this.DSW = null;
        }

        @Override // com.bytedance.sdk.openadsdk.core.act.InterfaceC6676Sg
        public void YFl(final CustomTabsClient customTabsClient) {
            if (C6979mn.m60185wN()) {
                AdActAction.this.YFl(customTabsClient);
            } else {
                C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdActAction.this.YFl(customTabsClient);
                    }
                });
            }
        }
    };
    public EngagementSignalsCallback YFl = new PAGEngagementSignalsCallback();
    private CustomTabsCallback Wwa = new PAGCustomTabsCallback();

    public interface BindCustomTabsServiceCallback {
        void onBindFail(int i3, String str);

        void onBindSuccess(CustomTabsSession customTabsSession);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public class PAGCustomTabsCallback extends CustomTabsCallback {
        public PAGCustomTabsCallback() {
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onNavigationEvent(int i3, @Nullable Bundle bundle) {
            if (i3 == 1) {
                AdActAction.this.f66449EH = Long.valueOf(SystemClock.elapsedRealtime());
                if (AdActAction.this.YoT || AdActAction.this.f66455tN == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    AdActAction.this.YFl("load_start", jSONObject, 0L);
                    AdActAction.this.YoT = true;
                    return;
                } catch (Throwable th) {
                    YoT.YFl("AdActAction", th.getMessage());
                    return;
                }
            }
            if (i3 == 2) {
                if (AdActAction.this.f66454nc || AdActAction.this.f66449EH == null || AdActAction.this.f66455tN == null) {
                    return;
                }
                long jLongValue = AdActAction.this.f66449EH.longValue() - SystemClock.elapsedRealtime();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("first_page", true);
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.put("url", AdActAction.this.f66457wN);
                    jSONObject2.put("preload_h5_type", AdActAction.this.f66455tN.rnG());
                    AdActAction.this.YFl("load_finish", jSONObject2, jLongValue);
                    AdActAction.this.f66454nc = true;
                    return;
                } catch (Throwable th2) {
                    YoT.YFl("AdActAction", th2.getMessage());
                    return;
                }
            }
            if (i3 != 3) {
                if (i3 != 6) {
                    return;
                }
                AdActAction.this.YFl();
                if (AdActAction.this.f66450GA || AdActAction.this.f66455tN == null || AdActAction.this.f66452eT || AdActAction.this.f66454nc || AdActAction.this.f66449EH == null) {
                    return;
                }
                C6247tN.YFl(AdActAction.this.f66455tN, Sco.YFl(AdActAction.this.f66455tN), SystemClock.elapsedRealtime() - AdActAction.this.f66449EH.longValue(), 0, 1);
                return;
            }
            if (AdActAction.this.f66452eT || AdActAction.this.f66455tN == null) {
                return;
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt("render_type", "h5");
                jSONObject3.putOpt("render_type_2", 0);
                jSONObject3.put("url", AdActAction.this.f66457wN);
                jSONObject3.put("preload_h5_type", AdActAction.this.f66455tN.rnG());
                AdActAction.this.YFl("load_fail", jSONObject3, 0L);
                AdActAction.this.f66452eT = true;
            } catch (Throwable th3) {
                YoT.YFl("AdActAction", th3.getMessage());
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public class PAGEngagementSignalsCallback implements EngagementSignalsCallback {
        public PAGEngagementSignalsCallback() {
        }

        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(int i3, @NonNull Bundle bundle) {
        }

        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onSessionEnded(boolean z2, @NonNull Bundle bundle) {
        }

        @Override // androidx.browser.customtabs.EngagementSignalsCallback
        public void onVerticalScrollEvent(boolean z2, @NonNull Bundle bundle) {
            AdActAction.this.pDU = System.currentTimeMillis();
            if (AdActAction.this.f66455tN == null || AdActAction.this.NjR) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", AdActAction.this.f66457wN);
                jSONObject.put("down_time", AdActAction.this.pDU);
                long jCurrentTimeMillis = System.currentTimeMillis();
                jSONObject.put("up_time", jCurrentTimeMillis);
                C6247tN.m57910Sg(AdActAction.this.f66455tN, Sco.YFl(AdActAction.this.f66455tN), "in_web_click", jSONObject, jCurrentTimeMillis - AdActAction.this.pDU);
            } catch (Throwable th) {
                YoT.YFl("AdActAction", th.getMessage());
            }
            if (!TextUtils.isEmpty(Wwa.YFl(AdActAction.this.f66451Sg, AdActAction.this.f66455tN))) {
                C6247tN.YFl("click", AdActAction.this.f66455tN, new C6717nc.YFl().m59440Sg(AdActAction.this.pDU).YFl(System.currentTimeMillis()).m59439Sg(NjR.m58904Sg().YFl() ? 1 : 2).m59444tN(C6957GS.DSW(AdActAction.this.f66451Sg)).YFl(C6957GS.m60096wN(AdActAction.this.f66451Sg)).m59438Sg(C6957GS.m60094vc(AdActAction.this.f66451Sg)).YFl(), Sco.YFl(AdActAction.this.f66455tN), true, (Map<String, Object>) new HashMap(), 2);
            }
            AdActAction.this.NjR = true;
        }
    }

    public AdActAction(Context context, Wwa wwa, String str, String str2) {
        this.f66451Sg = context;
        this.f66455tN = wwa;
        this.AlY = str;
        this.f66457wN = str2;
    }

    private C6894Sg YFl(int i3) {
        C6894Sg c6894Sg = new C6894Sg();
        c6894Sg.YFl(this.AlY);
        c6894Sg.YFl(this.f66455tN);
        c6894Sg.m59853Sg(Sco.YFl(this.f66455tN));
        c6894Sg.YFl(i3);
        c6894Sg.YFl(false);
        c6894Sg.m59852Sg(8);
        return c6894Sg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl() {
        try {
            ActServiceConnection actServiceConnection = this.qsH;
            if (actServiceConnection == null) {
                return;
            }
            this.f66451Sg.unbindService(actServiceConnection);
            this.f66456vc = null;
            this.DSW = null;
            this.qsH = null;
        } catch (Throwable th) {
            YoT.YFl("AdActAction", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(CustomTabsClient customTabsClient) {
        this.f66456vc = customTabsClient;
        this.DSW = customTabsClient.m2001e(this.Wwa);
        C6894Sg c6894SgYFl = YFl(9);
        try {
            CustomTabsSession customTabsSession = this.DSW;
            Bundle bundle = Bundle.EMPTY;
            if (customTabsSession.m2047h(bundle)) {
                boolean zM2052m = this.DSW.m2052m(this.YFl, bundle);
                c6894SgYFl.m59855tN(1);
                YFl.YFl(1);
                if (zM2052m) {
                    c6894SgYFl.AlY(1);
                    YFl.m59080Sg(1);
                } else {
                    YFl.m59080Sg(0);
                }
            } else {
                c6894SgYFl.m59855tN(0);
                YFl.YFl(0);
            }
            C6247tN.YFl(c6894SgYFl);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback = this.rkt;
            if (bindCustomTabsServiceCallback != null) {
                bindCustomTabsServiceCallback.onBindSuccess(this.DSW);
            }
        } catch (Throwable th) {
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.rkt;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(11, th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str, final JSONObject jSONObject, final long j3) {
        if (this.f66455tN == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Wwa wwa = this.f66455tN;
        C6247tN.YFl(jCurrentTimeMillis, wwa, Sco.YFl(wwa), str, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.2
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2;
                Throwable th;
                try {
                    jSONObject.put("is_playable", C6711Ne.m59213Sg(AdActAction.this.f66455tN) ? 1 : 0);
                    jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(AdActAction.this.f66455tN) ? 1 : 0);
                    jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                        long j4 = j3;
                        if (j4 > 0) {
                            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j4);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        YoT.YFl("AdActAction", th.getMessage());
                    }
                } catch (Throwable th3) {
                    jSONObject2 = null;
                    th = th3;
                }
                return jSONObject2;
            }
        });
    }

    public void YFl(BindCustomTabsServiceCallback bindCustomTabsServiceCallback) {
        this.rkt = bindCustomTabsServiceCallback;
        if (this.f66451Sg == null || this.f66455tN == null) {
            return;
        }
        try {
            C6247tN.YFl(YFl(8));
            String strYFl = YFl.YFl(this.f66451Sg);
            if (strYFl == null) {
                return;
            }
            ActServiceConnection actServiceConnection = new ActServiceConnection(this.f66453lG);
            this.qsH = actServiceConnection;
            CustomTabsClient.m1996a(this.f66451Sg, strYFl, actServiceConnection);
        } catch (Throwable th) {
            String message = th.getMessage();
            YoT.YFl("AdActAction", message);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.rkt;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(10, message);
            }
        }
    }
}
