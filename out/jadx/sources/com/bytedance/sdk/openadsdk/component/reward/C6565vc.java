package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6508Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg.BinderC6876tN;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.dXO;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.vc */
/* JADX INFO: loaded from: classes.dex */
class C6565vc extends PAGInterstitialAd {
    private boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.openadsdk.core.model.YFl f65945Sg;
    private final Context YFl;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private InterfaceC6314Sg f65946tN;

    /* JADX INFO: renamed from: wN */
    private final AtomicBoolean f65948wN = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vc */
    private boolean f65947vc = false;
    private boolean AlY = false;
    private final String DSW = C6958Ne.YFl();

    C6565vc(Context context, com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
        this.YFl = context;
        this.f65945Sg = yFl;
    }

    private void YFl(final int i3) {
        if (C6863Sg.m59812tN()) {
            C6979mn.m60182tN(new com.bytedance.sdk.component.qsH.qsH("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.vc.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.YFl YFl = com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl();
                    if (i3 != 1 || C6565vc.this.f65946tN == null) {
                        return;
                    }
                    BinderC6876tN binderC6876tN = new BinderC6876tN(C6565vc.this.f65946tN);
                    IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(YFl.YFl(1));
                    if (iListenerManagerAsInterface != null) {
                        try {
                            iListenerManagerAsInterface.registerFullVideoListener(C6565vc.this.DSW, binderC6876tN);
                        } catch (RemoteException e3) {
                            com.bytedance.sdk.component.utils.YoT.YFl("TTFullScreenVideoAdImpl", e3.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    private static boolean YFl(Wwa wwa) {
        if (wwa == null) {
            return false;
        }
        int iRkt = wwa.rkt();
        return (wwa.mo59266Ne() != 2 || iRkt == 5 || iRkt == 33 || iRkt == 6 || iRkt == 19 || iRkt == 12) ? false : true;
    }

    public void YFl() {
        if (this.f65948wN.get()) {
            return;
        }
        this.AlY = true;
    }

    public void YFl(boolean z2) {
        this.f65947vc = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.YFl yFl = this.f65945Sg;
        if (yFl == null || yFl.m59410wN() == null || this.f65945Sg.m59410wN().AfY() == null) {
            return null;
        }
        try {
            return this.f65945Sg.m59410wN().AfY().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTFullScreenVideoAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.YFl yFl = this.f65945Sg;
        if (yFl == null || yFl.m59410wN() == null) {
            return null;
        }
        return this.f65945Sg.m59410wN().AfY();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d3, String str, String str2) {
        if (this.NjR) {
            return;
        }
        dXO.YFl(this.f65945Sg.m59410wN(), d3, str, str2);
        this.NjR = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.f65946tN = new com.bytedance.sdk.openadsdk.component.p158tN.YFl(pAGInterstitialAdInteractionCallback);
        YFl(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.f65946tN = new com.bytedance.sdk.openadsdk.component.p158tN.YFl(pAGInterstitialAdInteractionListener);
        YFl(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity activity) {
        Intent intent;
        Intent intent2;
        if (activity != null && activity.isFinishing()) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.YFl yFl = this.f65945Sg;
        if (yFl == null || !yFl.AlY()) {
            return;
        }
        boolean zM59409vc = this.f65945Sg.m59409vc();
        final Wwa wwaM59410wN = this.f65945Sg.m59410wN();
        if (!com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            C6247tN.YFl(wwaM59410wN, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            com.bytedance.sdk.component.utils.YoT.YFl("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
        }
        List<Wwa> listM59407tN = this.f65945Sg.m59407tN();
        if (listM59407tN != null) {
            Iterator<Wwa> it = listM59407tN.iterator();
            while (it.hasNext()) {
                IPMiBroadcastReceiver.YFl(this.YFl, it.next());
            }
        }
        if (this.f65948wN.get()) {
            return;
        }
        this.f65948wN.set(true);
        if (wwaM59410wN == null || (wwaM59410wN.BPI() == null && wwaM59410wN.mo59284VB() == null)) {
            C6247tN.YFl(wwaM59410wN, "fullscreen_interstitial_ad", "materialMeta error ");
            return;
        }
        Context contextYFl = activity == null ? this.YFl : activity;
        if (contextYFl == null) {
            contextYFl = C6707lG.YFl();
        }
        if (rkt.JwO().IXB() && qsH.YFl(this.f65945Sg)) {
            intent = new Intent(contextYFl, (Class<?>) TTAdActivity.class);
        } else {
            if (zM59409vc) {
                intent2 = new Intent(contextYFl, (Class<?>) TTFullScreenExpressVideoActivity.class);
            } else if (!YFl(wwaM59410wN)) {
                intent = com.bytedance.sdk.openadsdk.component.reward.p157Sg.qsH.YFl(wwaM59410wN) ? new Intent(contextYFl, (Class<?>) TTInterstitialActivity.class) : new Intent(contextYFl, (Class<?>) TTFullScreenVideoActivity.class);
            } else if (com.bytedance.sdk.openadsdk.component.reward.p157Sg.qsH.YFl(wwaM59410wN)) {
                intent = new Intent(contextYFl, (Class<?>) TTInterstitialExpressActivity.class);
            } else {
                intent2 = new Intent(contextYFl, (Class<?>) TTFullScreenExpressVideoActivity.class);
            }
            intent = intent2;
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        C6508Sg.YFl(intent, activity, this.AlY, this.f65945Sg, this.DSW);
        intent.putExtra("is_verity_playable", this.f65947vc);
        if (!C6863Sg.m59812tN()) {
            C6679bZ.YFl().YFl(this.f65946tN);
            this.f65946tN = null;
        }
        C6125Sg.YFl(contextYFl, intent, new C6125Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.vc.1
            @Override // com.bytedance.sdk.component.utils.C6125Sg.YFl
            public void YFl() {
                if (C6565vc.this.f65947vc) {
                    try {
                        C6897tN.YFl().YFl(wwaM59410wN.BPI().m55739t());
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // com.bytedance.sdk.component.utils.C6125Sg.YFl
            public void YFl(Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTFullScreenVideoAdImpl", "show full screen video error: ", th);
                if (C6565vc.this.f65947vc) {
                    try {
                        C6897tN.YFl().YFl(wwaM59410wN.BPI().m55739t(), -1, th != null ? th.getMessage() : "playable tool error open");
                    } catch (Throwable unused) {
                    }
                }
                C6247tN.YFl(wwaM59410wN, "fullscreen_interstitial_ad", "activity start  fail ");
            }
        });
        if (zM59409vc) {
            return;
        }
        YFl.YFl(this.f65945Sg.m59410wN(), this.AlY, false);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d3) {
        if (this.qsH) {
            return;
        }
        dXO.YFl(this.f65945Sg.m59410wN(), d3);
        this.qsH = true;
    }
}
