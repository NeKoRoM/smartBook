package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.AbstractC5506Sg;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.aIu;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.wN */
/* JADX INFO: loaded from: classes8.dex */
public class C6576wN {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile C6576wN YFl;

    /* JADX INFO: renamed from: Sg */
    private final Context f65990Sg;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.sdk.component.qsH.qsH f65993wN;

    /* JADX INFO: renamed from: tN */
    private final AtomicBoolean f65991tN = new AtomicBoolean(false);
    private final List<tN> AlY = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: vc */
    private final C6124Ne.YFl f65992vc = new C6124Ne.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.7
        @Override // com.bytedance.sdk.component.utils.C6124Ne.YFl
        public void YFl(Context context, Intent intent, boolean z2, int i3) {
            if (z2) {
                if (C6576wN.this.f65993wN == null) {
                    C6576wN c6576wN = C6576wN.this;
                    c6576wN.f65993wN = new C6490Sg("fsv net connect task", c6576wN.AlY);
                }
                com.bytedance.sdk.component.utils.DSW.YFl().post(C6576wN.this.f65993wN);
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.wN$Sg */
    /* JADX INFO: loaded from: classes6.dex */
    private static class Sg implements PAGInterstitialAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.YFl AlY;

        /* JADX INFO: renamed from: Sg */
        private final AtomicBoolean f66008Sg;
        private final PAGInterstitialAdLoadListener YFl;

        /* JADX INFO: renamed from: tN */
        private final AtomicInteger f66009tN;

        private Sg(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
            this.f66008Sg = new AtomicBoolean(false);
            this.YFl = pAGInterstitialAdLoadListener;
            this.AlY = yFl;
            this.f66009tN = new AtomicInteger(YFl());
        }

        private int YFl() {
            if (!this.AlY.AlY()) {
                return 0;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.AlY.m59407tN().size(); i4++) {
                Wwa wwa = this.AlY.m59407tN().get(i4);
                if (wwa != null && !C6711Ne.Wwa(wwa) && wwa.BPI() != null) {
                    i3++;
                }
            }
            return i3;
        }

        public void YFl(PAGInterstitialAd pAGInterstitialAd) {
            this.f66009tN.decrementAndGet();
            if (this.YFl == null || !this.f66008Sg.compareAndSet(false, true)) {
                return;
            }
            this.YFl.onAdLoaded(pAGInterstitialAd);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* synthetic */ void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
        public void onError(int i3, String str) {
            if (this.f66009tN.decrementAndGet() > 0 || !this.f66008Sg.compareAndSet(false, true)) {
                return;
            }
            this.YFl.onError(i3, str);
            C6897tN.YFl("choose_ad_load_error", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.Sg.1
                @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                @Nullable
                public InterfaceC6895tN getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", Sg.this.AlY.YFl());
                    return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("choose_ad_load_error").m59842Sg(jSONObject.toString());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.wN$YFl */
    /* JADX INFO: loaded from: classes9.dex */
    private static class YFl implements PAGInterstitialAdLoadListener {
        private final PAGInterstitialAdLoadListener AlY;

        /* JADX INFO: renamed from: Sg */
        private final AdSlot f66010Sg;
        private final Context YFl;

        /* JADX INFO: renamed from: tN */
        private final com.bytedance.sdk.openadsdk.core.model.YFl f66011tN;

        /* JADX INFO: renamed from: wN */
        private final boolean f66012wN;

        public YFl(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.YFl yFl, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z2) {
            this.YFl = context;
            this.f66010Sg = adSlot;
            this.f66011tN = yFl;
            this.AlY = pAGInterstitialAdLoadListener;
            this.f66012wN = z2;
        }

        public void YFl(PAGInterstitialAd pAGInterstitialAd) {
            C6576wN.YFl(this.YFl).YFl(this.f66010Sg, this.f66011tN, this.AlY, pAGInterstitialAd, this.f66012wN);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* synthetic */ void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
        public void onError(int i3, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.AlY;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i3, str);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.wN$tN */
    private static class tN extends com.bytedance.sdk.component.qsH.qsH {

        /* JADX INFO: renamed from: Sg */
        final AdSlot f66013Sg;
        final Wwa YFl;

        /* JADX INFO: renamed from: tN */
        final com.bytedance.sdk.openadsdk.core.model.YFl f66014tN;

        tN(Wwa wwa, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
            super("Fullscreen Task");
            this.YFl = wwa;
            this.f66013Sg = adSlot;
            this.f66014tN = yFl;
        }

        @Override // java.lang.Runnable
        public void run() {
            Wwa wwa = this.YFl;
            if (wwa == null) {
                return;
            }
            if (Build.VERSION.SDK_INT < 23) {
                AlY.YFl(C6707lG.YFl()).YFl(this.YFl, new AlY.YFl<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.tN.2
                    @Override // com.bytedance.sdk.openadsdk.component.reward.AlY.YFl
                    public void YFl(boolean z2, Object obj) {
                        if (z2) {
                            AlY alYYFl = AlY.YFl(C6707lG.YFl());
                            tN tNVar = tN.this;
                            alYYFl.YFl(tNVar.f66013Sg, tNVar.f66014tN);
                        }
                    }
                });
            } else if (wwa.BPI() != null) {
                C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(this.YFl.dBO()).YFl(), this.YFl);
                c6613SgYFl.YFl("material_meta", this.YFl);
                c6613SgYFl.YFl("ad_slot", this.f66013Sg);
                com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, new AbstractC5506Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.tN.1
                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    public void YFl(C5501tN c5501tN, int i3) {
                        AlY alYYFl = AlY.YFl(C6707lG.YFl());
                        tN tNVar = tN.this;
                        alYYFl.YFl(tNVar.f66013Sg, tNVar.f66014tN);
                    }

                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    public void YFl(C5501tN c5501tN, int i3, String str) {
                    }
                });
            }
        }
    }

    private C6576wN(Context context) {
        this.f65990Sg = context == null ? C6707lG.YFl() : context.getApplicationContext();
        m58613tN();
    }

    private void AlY() {
        if (this.f65991tN.get()) {
            this.f65991tN.set(false);
            try {
                C6124Ne.YFl(this.f65992vc);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static int m58608Sg() {
        return com.bytedance.sdk.openadsdk.aIu.YFl.YFl("ivrv_load_ad_cache_strategy", 0);
    }

    /* JADX INFO: renamed from: Sg */
    private void m58610Sg(AdSlot adSlot) {
        if (m58608Sg() != 2) {
            return;
        }
        AlY.YFl(this.f65990Sg).YFl(adSlot.getCodeId());
    }

    /* JADX INFO: renamed from: Sg */
    private void m58611Sg(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.YFl YFl2;
        C6987zB c6987zBYFl = C6987zB.YFl();
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) || (YFl2 = AlY.YFl(this.f65990Sg).YFl(adSlot.getCodeId(), true)) == null || !YFl2.AlY()) {
            YFl(adSlot, false, c6987zBYFl, pAGInterstitialAdLoadListener);
            return;
        }
        pDU pdu = new pDU(this.f65990Sg, YFl2);
        if (!YFl2.m59409vc() && !C6711Ne.Wwa(YFl2.m59410wN())) {
            pdu.m58549Sg();
        }
        if (pAGInterstitialAdLoadListener != null) {
            if (!YFl2.m59409vc() && C6707lG.AlY().mo59673qO() == 0) {
                YFl(adSlot, YFl2, pAGInterstitialAdLoadListener, pdu.YFl(), true);
            }
            Sg sg = new Sg(new YFl(this.f65990Sg, adSlot, YFl2, pAGInterstitialAdLoadListener, true), YFl2);
            for (int i3 = 0; i3 < YFl2.m59407tN().size(); i3++) {
                YFl(YFl2.m59407tN().get(i3), adSlot, sg, c6987zBYFl, pdu, YFl2.m59409vc());
                if (YFl2.m59405eT()) {
                    break;
                }
            }
        }
        for (int i4 = 0; i4 < YFl2.m59407tN().size(); i4++) {
            com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(YFl2.m59407tN().get(i4), new com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.InterfaceC28299YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.1
            });
        }
    }

    public static C6576wN YFl(Context context) {
        if (YFl == null) {
            synchronized (C6576wN.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6576wN(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.YFl yFl, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, boolean z2) {
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
        int iM58608Sg = m58608Sg();
        if (!z2) {
            if (iM58608Sg == 2) {
                AlY.YFl(this.f65990Sg).YFl(adSlot, yFl);
                m58610Sg(adSlot);
                return;
            }
            return;
        }
        if (iM58608Sg == 2) {
            m58610Sg(adSlot);
        } else if (iM58608Sg == 1) {
            AlY.YFl(this.f65990Sg).YFl(adSlot.getCodeId(), (Wwa) null);
        }
    }

    private void YFl(final AdSlot adSlot, final boolean z2, final C6987zB c6987zB, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        aIu aiu = new aIu();
        aiu.f66718tN = z2 ? 2 : 1;
        if (C6707lG.AlY().YoT(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            aiu.qsH = 2;
        }
        C6707lG.m59192tN().YFl(adSlot, aiu, 8, new InterfaceC6741qO.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.3
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(int i3, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2;
                if (z2 || (pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener) == null) {
                    return;
                }
                pAGInterstitialAdLoadListener2.onError(i3, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, C6712Sg c6712Sg) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2;
                if (yFl.m59407tN() == null || yFl.m59407tN().isEmpty()) {
                    if (z2 || (pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener) == null) {
                        return;
                    }
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.qsH.YFl(-3));
                    c6712Sg.YFl(-3);
                    C6712Sg.YFl(c6712Sg);
                    return;
                }
                pDU pdu = new pDU(C6576wN.this.f65990Sg, yFl);
                if (!z2) {
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        C6897tN.YFl(yFl.m59410wN(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (!yFl.m59409vc() && pAGInterstitialAdLoadListener != null && C6707lG.AlY().mo59673qO() == 0) {
                        C6576wN.this.YFl(adSlot, yFl, pAGInterstitialAdLoadListener, pdu.YFl(), false);
                    }
                }
                Sg sg = new Sg(new YFl(C6576wN.this.f65990Sg, adSlot, yFl, pAGInterstitialAdLoadListener, false), yFl);
                for (int i3 = 0; i3 < yFl.m59407tN().size(); i3++) {
                    C6576wN.this.YFl(yFl, yFl.m59407tN().get(i3), pdu, adSlot, z2, c6987zB, sg, yFl.m59409vc());
                    if (yFl.m59405eT()) {
                        return;
                    }
                }
            }
        });
    }

    private void YFl(tN tNVar) {
        if (tNVar == null) {
            return;
        }
        if (this.AlY.size() > 0) {
            this.AlY.remove(0);
        }
        this.AlY.add(tNVar);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    private void YFl(Wwa wwa, AdSlot adSlot, final Sg sg, C6987zB c6987zB, final pDU pdu, final boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (sg != null) {
            z3 = true;
            if (!z2 && C6707lG.AlY().mo59673qO() != 1) {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (C6711Ne.Wwa(wwa) || !Wwa.m59383wN(wwa) || Build.VERSION.SDK_INT < 23) {
            z4 = z3;
        } else {
            wwa.BPI();
            C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(wwa.dBO()).YFl(), wwa);
            c6613SgYFl.YFl("material_meta", wwa);
            c6613SgYFl.YFl("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, new AbstractC5506Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.2
                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                public void YFl(C5501tN c5501tN, int i3) {
                    if (sg != null) {
                        if (z2 || C6707lG.AlY().mo59673qO() == 1) {
                            sg.YFl(pdu.YFl());
                        }
                    }
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                public void YFl(C5501tN c5501tN, int i3, String str) {
                    if (sg != null) {
                        if (z2 || C6707lG.AlY().mo59673qO() == 1) {
                            sg.onError(i3, str);
                        }
                    }
                }
            });
        }
        if (z4) {
            sg.onAdLoaded(pdu.YFl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    public void YFl(final com.bytedance.sdk.openadsdk.core.model.YFl yFl, Wwa wwa, final pDU pdu, final AdSlot adSlot, final boolean z2, C6987zB c6987zB, final Sg sg, final boolean z3) {
        com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(wwa, new com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.InterfaceC28299YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.4
        });
        boolean z4 = true;
        if (z2 && !C6711Ne.Wwa(wwa) && Wwa.m59383wN(wwa) && C6707lG.AlY().mo59630Ga(adSlot.getCodeId()).AlY == 1 && !C6122EH.AlY(this.f65990Sg)) {
            YFl(new tN(wwa, adSlot, yFl));
            return;
        }
        boolean z5 = false;
        if (sg == null || (!z3 && C6707lG.AlY().mo59673qO() != 1)) {
            z4 = false;
        }
        if (C6711Ne.Wwa(wwa)) {
            if (z2) {
                AlY.YFl(this.f65990Sg).YFl(adSlot, yFl);
            }
        } else {
            if (Wwa.m59383wN(wwa)) {
                if (Build.VERSION.SDK_INT < 23) {
                    AlY.YFl(this.f65990Sg).YFl(wwa, new AlY.YFl<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.6
                        @Override // com.bytedance.sdk.openadsdk.component.reward.AlY.YFl
                        public void YFl(boolean z6, Object obj) {
                            if (z6) {
                                pdu.m58549Sg();
                            }
                            if (z2) {
                                if (z6) {
                                    AlY.YFl(C6576wN.this.f65990Sg).YFl(adSlot, yFl);
                                }
                            } else {
                                if (z6) {
                                    if (sg != null) {
                                        if (z3 || C6707lG.AlY().mo59673qO() == 1) {
                                            sg.YFl(pdu.YFl());
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (sg != null) {
                                    if (z3 || C6707lG.AlY().mo59673qO() == 1) {
                                        sg.onError(-1, "");
                                    }
                                }
                            }
                        }
                    });
                } else if (wwa.BPI() != null) {
                    C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(wwa.dBO()).YFl(), wwa);
                    c6613SgYFl.YFl("material_meta", wwa);
                    c6613SgYFl.YFl("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, new AbstractC5506Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.wN.5
                        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                        public void YFl(C5501tN c5501tN, int i3) {
                            pdu.m58549Sg();
                            if (z2) {
                                AlY.YFl(C6576wN.this.f65990Sg).YFl(adSlot, yFl);
                            } else if (sg != null) {
                                if (z3 || C6707lG.AlY().mo59673qO() == 1) {
                                    sg.YFl(pdu.YFl());
                                }
                            }
                        }

                        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                        public void YFl(C5501tN c5501tN, int i3, String str) {
                            if (sg != null) {
                                if (z3 || C6707lG.AlY().mo59673qO() == 1) {
                                    sg.onError(i3, str);
                                }
                            }
                        }
                    });
                }
                if (z5) {
                    sg.onAdLoaded(pdu.YFl());
                }
            }
            if (z2) {
                AlY.YFl(this.f65990Sg).YFl(adSlot, yFl);
            }
        }
        z5 = z4;
        if (z5) {
            sg.onAdLoaded(pdu.YFl());
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m58613tN() {
        if (this.f65991tN.get()) {
            return;
        }
        this.f65991tN.set(true);
        C6124Ne.YFl(this.f65992vc, this.f65990Sg);
    }

    public void YFl() {
        try {
            AlY.YFl(this.f65990Sg).YFl();
        } catch (Throwable unused) {
        }
    }

    public void YFl(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm()) || AlY.YFl(this.f65990Sg).YFl(adSlot.getCodeId(), false) != null) {
            return;
        }
        YFl(adSlot, true, C6987zB.YFl(), null);
    }

    public void YFl(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        m58611Sg(adSlot, pAGInterstitialAdLoadListener);
    }

    public void YFl(String str, Wwa wwa) {
        AlY.YFl(this.f65990Sg).YFl(str, wwa);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.f65993wN != null) {
            try {
                com.bytedance.sdk.component.utils.DSW.YFl().removeCallbacks(this.f65993wN);
            } catch (Exception unused) {
            }
            this.f65993wN = null;
        }
        AlY();
    }
}
