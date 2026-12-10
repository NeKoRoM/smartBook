package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5495Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.AbstractC5506Sg;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class YoT {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile YoT YFl;

    /* JADX INFO: renamed from: Sg */
    private final Context f65897Sg;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.sdk.component.qsH.qsH f65900wN;

    /* JADX INFO: renamed from: tN */
    private final AtomicBoolean f65898tN = new AtomicBoolean(false);
    private final List<C6550Sg> AlY = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: vc */
    private final C6124Ne.YFl f65899vc = new C6124Ne.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.7
        @Override // com.bytedance.sdk.component.utils.C6124Ne.YFl
        public void YFl(Context context, Intent intent, boolean z2, int i3) {
            if (z2) {
                if (YoT.this.f65900wN == null) {
                    YoT yoT = YoT.this;
                    yoT.f65900wN = new C6490Sg("net connect task", yoT.AlY);
                }
                com.bytedance.sdk.component.utils.DSW.YFl().post(YoT.this.f65900wN);
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YoT$Sg */
    /* JADX INFO: loaded from: classes13.dex */
    public static class C6550Sg extends com.bytedance.sdk.component.qsH.qsH {

        /* JADX INFO: renamed from: Sg */
        final AdSlot f65914Sg;
        final Wwa YFl;

        /* JADX INFO: renamed from: tN */
        final com.bytedance.sdk.openadsdk.core.model.YFl f65915tN;

        C6550Sg(Wwa wwa, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
            super("Reward Task");
            this.YFl = wwa;
            this.f65914Sg = adSlot;
            this.f65915tN = yFl;
        }

        @Override // java.lang.Runnable
        public void run() {
            Wwa wwa = this.YFl;
            if (wwa == null) {
                return;
            }
            if (Build.VERSION.SDK_INT < 23) {
                C6553eT.YFl(C6707lG.YFl()).YFl(this.YFl, new C6553eT.YFl<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.Sg.2
                    @Override // com.bytedance.sdk.openadsdk.component.reward.C6553eT.YFl
                    public void YFl(boolean z2, Object obj) {
                        if (z2) {
                            C6553eT c6553eTYFl = C6553eT.YFl(C6707lG.YFl());
                            C6550Sg c6550Sg = C6550Sg.this;
                            c6553eTYFl.YFl(c6550Sg.f65914Sg, c6550Sg.f65915tN);
                        }
                    }
                });
            } else if (wwa.BPI() != null) {
                C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(this.YFl.dBO()).YFl(), this.YFl);
                c6613SgYFl.YFl("material_meta", this.YFl);
                c6613SgYFl.YFl("ad_slot", this.f65914Sg);
                com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, new AbstractC5506Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.Sg.1
                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    public void YFl(C5501tN c5501tN, int i3) {
                        C6553eT c6553eTYFl = C6553eT.YFl(C6707lG.YFl());
                        C6550Sg c6550Sg = C6550Sg.this;
                        c6553eTYFl.YFl(c6550Sg.f65914Sg, c6550Sg.f65915tN);
                    }

                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    public void YFl(C5501tN c5501tN, int i3, String str) {
                    }
                });
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class YFl implements PAGRewardedAdLoadListener {
        private final PAGRewardedAdLoadListener AlY;

        /* JADX INFO: renamed from: Sg */
        private final AdSlot f65916Sg;
        private final Context YFl;

        /* JADX INFO: renamed from: tN */
        private final com.bytedance.sdk.openadsdk.core.model.YFl f65917tN;

        /* JADX INFO: renamed from: wN */
        private final boolean f65918wN;

        public YFl(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.YFl yFl, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z2) {
            this.YFl = context;
            this.f65916Sg = adSlot;
            this.f65917tN = yFl;
            this.AlY = pAGRewardedAdLoadListener;
            this.f65918wN = z2;
        }

        public void YFl(PAGRewardedAd pAGRewardedAd) {
            YoT.YFl(this.YFl).YFl(this.f65916Sg, this.f65917tN, this.AlY, pAGRewardedAd, this.f65918wN);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* synthetic */ void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
        public void onError(int i3, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.AlY;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i3, str);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YoT$tN */
    /* JADX INFO: loaded from: classes6.dex */
    private static class C6551tN implements PAGRewardedAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.YFl AlY;

        /* JADX INFO: renamed from: Sg */
        private final AtomicBoolean f65919Sg;
        private final PAGRewardedAdLoadListener YFl;

        /* JADX INFO: renamed from: tN */
        private final AtomicInteger f65920tN;

        private C6551tN(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
            this.f65919Sg = new AtomicBoolean(false);
            this.YFl = pAGRewardedAdLoadListener;
            this.AlY = yFl;
            this.f65920tN = new AtomicInteger(YFl());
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

        public void YFl(PAGRewardedAd pAGRewardedAd) {
            this.f65920tN.decrementAndGet();
            if (this.YFl == null || !this.f65919Sg.compareAndSet(false, true)) {
                return;
            }
            this.YFl.onAdLoaded(pAGRewardedAd);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* synthetic */ void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
        public void onError(int i3, String str) {
            if (this.f65920tN.decrementAndGet() > 0 || this.YFl == null || !this.f65919Sg.compareAndSet(false, true)) {
                return;
            }
            this.YFl.onError(i3, str);
            C6897tN.YFl("choose_ad_load_error", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.tN.1
                @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                @Nullable
                public InterfaceC6895tN getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", C6551tN.this.AlY.YFl());
                    return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("choose_ad_load_error").m59842Sg(jSONObject.toString());
                }
            });
        }
    }

    private YoT(Context context) {
        this.f65897Sg = context == null ? C6707lG.YFl() : context.getApplicationContext();
        m58542Sg();
    }

    /* JADX INFO: renamed from: Sg */
    private void m58542Sg() {
        if (this.f65898tN.get()) {
            return;
        }
        this.f65898tN.set(true);
        C6124Ne.YFl(this.f65899vc, this.f65897Sg);
    }

    /* JADX INFO: renamed from: Sg */
    private void m58543Sg(AdSlot adSlot) {
        if (C6576wN.m58608Sg() != 2) {
            return;
        }
        C6553eT.YFl(this.f65897Sg).YFl(adSlot.getCodeId());
    }

    /* JADX INFO: renamed from: Sg */
    private void m58544Sg(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.YFl YFl2;
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) || (YFl2 = C6553eT.YFl(this.f65897Sg).YFl(adSlot.getCodeId(), true)) == null || !YFl2.AlY()) {
            YFl(adSlot, false, pAGRewardedAdLoadListener);
            return;
        }
        C6488EH c6488eh = new C6488EH(this.f65897Sg, YFl2, adSlot);
        if (!YFl2.m59409vc() && !C6711Ne.Wwa(YFl2.m59410wN())) {
            c6488eh.m58320Sg();
        }
        if (pAGRewardedAdLoadListener != null) {
            if (!YFl2.m59409vc() && C6707lG.AlY().mo59673qO() == 0) {
                YFl(adSlot, YFl2, pAGRewardedAdLoadListener, (PAGRewardedAd) c6488eh.YFl(), true);
            }
            C6551tN c6551tN = new C6551tN(new YFl(this.f65897Sg, adSlot, YFl2, pAGRewardedAdLoadListener, true), YFl2);
            for (int i3 = 0; i3 < YFl2.m59407tN().size(); i3++) {
                YFl(YFl2.m59407tN().get(i3), adSlot, c6551tN, c6488eh, YFl2.m59409vc());
                if (YFl2.m59405eT()) {
                    break;
                }
            }
        }
        for (int i4 = 0; i4 < YFl2.m59407tN().size(); i4++) {
            com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(YFl2.m59407tN().get(i4), new com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.InterfaceC28299YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.1
            });
        }
    }

    public static YoT YFl(Context context) {
        if (YFl == null) {
            synchronized (YoT.class) {
                try {
                    if (YFl == null) {
                        YFl = new YoT(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.YFl yFl, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, boolean z2) {
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
        int iM58608Sg = C6576wN.m58608Sg();
        if (!z2) {
            if (iM58608Sg == 2) {
                C6553eT.YFl(this.f65897Sg).YFl(adSlot, yFl);
                m58543Sg(adSlot);
                return;
            }
            return;
        }
        if (iM58608Sg == 2) {
            m58543Sg(adSlot);
        } else if (iM58608Sg == 1) {
            C6553eT.YFl(this.f65897Sg).YFl(adSlot.getCodeId(), (Wwa) null);
        }
    }

    private void YFl(final AdSlot adSlot, final boolean z2, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.YoT.AlY()) {
            C5495Sg.m55679a(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        aIu aiu = new aIu();
        aiu.f66716Sg = z2 ? 2 : 1;
        if (C6707lG.AlY().YoT(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            aiu.qsH = 2;
        }
        C6707lG.m59192tN().YFl(adSlot, aiu, 7, new InterfaceC6741qO.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.3
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(int i3, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
                if (z2 || (pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener) == null) {
                    return;
                }
                pAGRewardedAdLoadListener2.onError(i3, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, C6712Sg c6712Sg) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
                if (yFl.m59407tN() == null || yFl.m59407tN().isEmpty()) {
                    if (z2 || (pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener) == null) {
                        return;
                    }
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.qsH.YFl(-3));
                    c6712Sg.YFl(-3);
                    C6712Sg.YFl(c6712Sg);
                    return;
                }
                C6488EH c6488eh = new C6488EH(YoT.this.f65897Sg, yFl, adSlot);
                if (!z2) {
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        C6897tN.YFl(yFl.m59410wN(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (!yFl.m59409vc() && pAGRewardedAdLoadListener != null && C6707lG.AlY().mo59673qO() == 0) {
                        YoT.this.YFl(adSlot, yFl, pAGRewardedAdLoadListener, (PAGRewardedAd) c6488eh.YFl(), false);
                    }
                }
                C6551tN c6551tN = new C6551tN(new YFl(YoT.this.f65897Sg, adSlot, yFl, pAGRewardedAdLoadListener, false), yFl);
                for (int i3 = 0; i3 < yFl.m59407tN().size(); i3++) {
                    YoT.this.YFl(yFl, yFl.m59407tN().get(i3), c6488eh, adSlot, z2, c6551tN, yFl.m59409vc());
                    if (yFl.m59405eT()) {
                        return;
                    }
                }
            }
        });
    }

    private void YFl(C6550Sg c6550Sg) {
        if (c6550Sg == null) {
            return;
        }
        if (this.AlY.size() > 0) {
            this.AlY.remove(0);
        }
        this.AlY.add(c6550Sg);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    private void YFl(Wwa wwa, AdSlot adSlot, final C6551tN c6551tN, final C6488EH c6488eh, final boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (c6551tN != null) {
            z3 = true;
            if (!z2 && C6707lG.AlY().mo59673qO() != 1) {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (C6711Ne.Wwa(wwa) || Build.VERSION.SDK_INT < 23) {
            z4 = z3;
        } else {
            C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(wwa.dBO()).YFl(), wwa);
            c6613SgYFl.YFl("material_meta", wwa);
            c6613SgYFl.YFl("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, new AbstractC5506Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.2
                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                public void YFl(C5501tN c5501tN, int i3) {
                    Log.d("RewardVideoLoadManager", "onVideoPreloadSuccess: ");
                    if (c6551tN != null) {
                        if (z2 || C6707lG.AlY().mo59673qO() == 1) {
                            c6551tN.YFl(c6488eh.YFl());
                        }
                    }
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                public void YFl(C5501tN c5501tN, int i3, String str) {
                    if (c6551tN != null) {
                        if (z2 || C6707lG.AlY().mo59673qO() == 1) {
                            c6551tN.onError(i3, str);
                        }
                    }
                }
            });
        }
        if (z4) {
            c6551tN.onAdLoaded(c6488eh.YFl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public void YFl(final com.bytedance.sdk.openadsdk.core.model.YFl yFl, Wwa wwa, final C6488EH c6488eh, final AdSlot adSlot, final boolean z2, final C6551tN c6551tN, final boolean z3) {
        com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(wwa, new com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.InterfaceC28299YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.4
        });
        boolean z4 = true;
        if (z2 && !C6711Ne.Wwa(wwa) && C6707lG.AlY().mo59630Ga(adSlot.getCodeId()).AlY == 1 && !C6122EH.AlY(this.f65897Sg)) {
            YFl(new C6550Sg(wwa, adSlot, yFl));
            return;
        }
        boolean z5 = false;
        if (c6551tN == null || (!z3 && C6707lG.AlY().mo59673qO() != 1)) {
            z4 = false;
        }
        if (!C6711Ne.Wwa(wwa)) {
            if (Build.VERSION.SDK_INT < 23) {
                C6553eT.YFl(this.f65897Sg).YFl(wwa, new C6553eT.YFl<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.6
                    @Override // com.bytedance.sdk.openadsdk.component.reward.C6553eT.YFl
                    public void YFl(boolean z6, Object obj) {
                        if (z6) {
                            c6488eh.m58320Sg();
                        }
                        if (z2) {
                            if (z6) {
                                C6553eT.YFl(YoT.this.f65897Sg).YFl(adSlot, yFl);
                            }
                        } else {
                            if (z6) {
                                if (c6551tN != null) {
                                    if (z3 || C6707lG.AlY().mo59673qO() == 1) {
                                        c6551tN.YFl(c6488eh.YFl());
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (c6551tN != null) {
                                if (z3 || C6707lG.AlY().mo59673qO() == 1) {
                                    c6551tN.onError(-1, "");
                                }
                            }
                        }
                    }
                });
            } else if (wwa.BPI() != null) {
                C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(wwa.dBO()).YFl(), wwa);
                c6613SgYFl.YFl("material_meta", wwa);
                c6613SgYFl.YFl("ad_slot", adSlot);
                com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, new AbstractC5506Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YoT.5
                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    public void YFl(C5501tN c5501tN, int i3) {
                        c6488eh.m58320Sg();
                        if (z2) {
                            C6553eT.YFl(YoT.this.f65897Sg).YFl(adSlot, yFl);
                        } else if (c6551tN != null) {
                            if (z3 || C6707lG.AlY().mo59673qO() == 1) {
                                c6551tN.YFl(c6488eh.YFl());
                            }
                        }
                    }

                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    public void YFl(C5501tN c5501tN, int i3, String str) {
                        if (c6551tN != null) {
                            if (z3 || C6707lG.AlY().mo59673qO() == 1) {
                                c6551tN.onError(i3, str);
                            }
                        }
                    }
                });
            }
            if (z5) {
                c6551tN.onAdLoaded(c6488eh.YFl());
            }
        }
        if (z2) {
            C6553eT.YFl(this.f65897Sg).YFl(adSlot, yFl);
        }
        z5 = z4;
        if (z5) {
            c6551tN.onAdLoaded(c6488eh.YFl());
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m58546tN() {
        if (this.f65898tN.get()) {
            this.f65898tN.set(false);
            try {
                C6124Ne.YFl(this.f65899vc);
            } catch (Exception unused) {
            }
        }
    }

    public void YFl() {
        try {
            C6553eT.YFl(this.f65897Sg).YFl();
        } catch (Throwable unused) {
        }
    }

    public void YFl(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm()) || C6553eT.YFl(this.f65897Sg).YFl(adSlot.getCodeId(), false) != null) {
            return;
        }
        YFl(adSlot, true, null);
    }

    public void YFl(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        m58544Sg(adSlot, pAGRewardedAdLoadListener);
    }

    public void YFl(String str, Wwa wwa) {
        C6553eT.YFl(this.f65897Sg).YFl(str, wwa);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.f65900wN != null) {
            try {
                com.bytedance.sdk.component.utils.DSW.YFl().removeCallbacks(this.f65900wN);
            } catch (Exception unused) {
            }
            this.f65900wN = null;
        }
        m58546tN();
    }
}
