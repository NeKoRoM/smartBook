package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6508Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.dXO;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
class qsH extends PAGRewardedAd {
    private com.bytedance.sdk.openadsdk.YFl.p155wN.YFl AlY;
    private boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.openadsdk.core.model.YFl f65929Sg;
    private final Context YFl;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private final AdSlot f65930tN;

    /* JADX INFO: renamed from: wN */
    private boolean f65932wN;

    /* JADX INFO: renamed from: vc */
    private final AtomicBoolean f65931vc = new AtomicBoolean(false);
    private final String DSW = C6958Ne.YFl();

    qsH(Context context, com.bytedance.sdk.openadsdk.core.model.YFl yFl, AdSlot adSlot) {
        this.YFl = context;
        this.f65929Sg = yFl;
        this.f65930tN = adSlot;
    }

    private void YFl(final int i3) {
        if (C6863Sg.m59812tN()) {
            C6979mn.m60182tN(new com.bytedance.sdk.component.qsH.qsH("Reward_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.qsH.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.YFl YFl = com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl();
                    if (i3 != 0 || qsH.this.AlY == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg.AlY alY = new com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg.AlY(qsH.this.AlY);
                    IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(YFl.YFl(0));
                    if (iListenerManagerAsInterface != null) {
                        try {
                            iListenerManagerAsInterface.registerRewardVideoListener(qsH.this.DSW, alY);
                        } catch (RemoteException e3) {
                            com.bytedance.sdk.component.utils.YoT.YFl("TTRewardVideoAdImpl", e3.getMessage());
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

    public static boolean YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
        Wwa wwaM59410wN;
        C5500Sg c5500SgBPI;
        String strM55739t;
        if (yFl == null || (wwaM59410wN = yFl.m59410wN()) == null) {
            return false;
        }
        String strYFl = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("rviv_new_arch_not_support_style", (String) null);
        if (TextUtils.isEmpty(strYFl)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(strYFl);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                int i4 = jSONArray.getInt(i3);
                if (i4 != 0) {
                    if (wwaM59410wN.rkt() == i4) {
                        return false;
                    }
                    if (i4 == 8 && (c5500SgBPI = wwaM59410wN.BPI()) != null && (strM55739t = c5500SgBPI.m55739t()) != null && Uri.parse(strM55739t).getQueryParameterNames().contains("show_landingpage")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public void YFl() {
        if (this.f65931vc.get()) {
            return;
        }
        this.f65932wN = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.YFl yFl = this.f65929Sg;
        if (yFl == null || yFl.m59410wN() == null || this.f65929Sg.m59410wN().AfY() == null) {
            return null;
        }
        try {
            return this.f65929Sg.m59410wN().AfY().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTRewardVideoAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.YFl yFl = this.f65929Sg;
        if (yFl == null || yFl.m59410wN() == null) {
            return null;
        }
        return this.f65929Sg.m59410wN().AfY();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d3, String str, String str2) {
        if (this.NjR) {
            return;
        }
        dXO.YFl(this.f65929Sg.m59410wN(), d3, str, str2);
        this.NjR = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.AlY = new NjR(pAGRewardedAdInteractionCallback);
        YFl(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.AlY = new NjR(pAGRewardedAdInteractionListener);
        YFl(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity) {
        Intent intent;
        if (activity != null && activity.isFinishing()) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.YFl yFl = this.f65929Sg;
        if (yFl == null || !yFl.AlY()) {
            return;
        }
        boolean zM59409vc = this.f65929Sg.m59409vc();
        final Wwa wwaM59410wN = this.f65929Sg.m59410wN();
        if (!com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
            C6247tN.YFl(wwaM59410wN, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            com.bytedance.sdk.component.utils.YoT.YFl("TTRewardVideoAdImpl", "showRewardVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd");
        }
        List<Wwa> listM59407tN = this.f65929Sg.m59407tN();
        if (listM59407tN != null) {
            Iterator<Wwa> it = listM59407tN.iterator();
            while (it.hasNext()) {
                IPMiBroadcastReceiver.YFl(this.YFl, it.next());
            }
        }
        if (this.f65931vc.compareAndSet(false, true)) {
            if (wwaM59410wN == null || wwaM59410wN.BPI() == null) {
                C6247tN.YFl(wwaM59410wN, "fullscreen_interstitial_ad", "materialMeta error ");
                return;
            }
            Context contextYFl = activity == null ? this.YFl : activity;
            if (contextYFl == null) {
                contextYFl = C6707lG.YFl();
            }
            if (rkt.JwO().IXB() && YFl(this.f65929Sg)) {
                intent = new Intent(contextYFl, (Class<?>) TTAdActivity.class);
            } else if (zM59409vc || YFl(wwaM59410wN)) {
                Intent intent2 = new Intent(contextYFl, (Class<?>) TTRewardExpressVideoActivity.class);
                intent = intent2;
            } else {
                intent = new Intent(contextYFl, (Class<?>) TTRewardVideoActivity.class);
            }
            C6508Sg.YFl(intent, activity, this.f65932wN, this.f65929Sg, this.DSW);
            intent.putExtra("media_extra", this.f65930tN.getMediaExtra());
            intent.putExtra("user_id", this.f65930tN.getUserID());
            intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
            if (!C6863Sg.m59812tN()) {
                C6679bZ.YFl().YFl(this.AlY);
                this.AlY = null;
            }
            C6125Sg.YFl(contextYFl, intent, new C6125Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.qsH.1
                @Override // com.bytedance.sdk.component.utils.C6125Sg.YFl
                public void YFl() {
                }

                @Override // com.bytedance.sdk.component.utils.C6125Sg.YFl
                public void YFl(Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTRewardVideoAdImpl", "show reward video error: ", th);
                    C6247tN.YFl(wwaM59410wN, "fullscreen_interstitial_ad", "activity start  fail ");
                }
            });
            if (zM59409vc) {
                return;
            }
            YFl.YFl(this.f65929Sg.m59410wN(), this.f65932wN, true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d3) {
        if (this.qsH) {
            return;
        }
        dXO.YFl(this.f65929Sg.m59410wN(), d3);
        this.qsH = true;
    }
}
