package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.common.InterfaceC6463wN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;
import com.bytedance.sdk.openadsdk.core.p174tN.C6819vc;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.json.InterfaceC13347c3;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class DSW {

    /* JADX INFO: renamed from: nc */
    private static final Set<DSW> f66827nc = Collections.synchronizedSet(new HashSet());
    private PAGBannerAdLoadListener AlY;
    private List<com.bytedance.sdk.openadsdk.core.model.Wwa> DSW;
    private AdSlot YFl;
    private YFl qsH;

    /* JADX INFO: renamed from: tN */
    private final Context f66831tN;

    /* JADX INFO: renamed from: vc */
    private List<com.bytedance.sdk.openadsdk.core.model.Wwa> f66832vc;

    /* JADX INFO: renamed from: wN */
    private final AtomicBoolean f66833wN = new AtomicBoolean(false);
    private int NjR = 5;

    /* JADX INFO: renamed from: eT */
    private final ScheduledFuture<?> f66830eT = null;
    private ScheduledFuture<?> YoT = null;

    /* JADX INFO: renamed from: GA */
    private ScheduledFuture<?> f66828GA = null;
    private final C6987zB pDU = C6987zB.m60194Sg();

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC6741qO f66829Sg = C6707lG.m59192tN();

    /* JADX INFO: loaded from: classes8.dex */
    public interface YFl {
    }

    private DSW(Context context) {
        if (context != null) {
            this.f66831tN = context.getApplicationContext();
        } else {
            this.f66831tN = C6707lG.YFl();
        }
        f66827nc.add(this);
    }

    /* JADX INFO: renamed from: Sg */
    private void m59536Sg() {
        f66827nc.remove(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59538Sg(C6987zB c6987zB) {
        if (this.AlY != null) {
            Iterator<com.bytedance.sdk.openadsdk.core.model.Wwa> it = this.DSW.iterator();
            PAGBannerAd pAGBannerAdYFl = null;
            while (it.hasNext() && (pAGBannerAdYFl = YFl(it.next())) == null) {
            }
            if (pAGBannerAdYFl == null) {
                this.AlY.onError(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, com.bytedance.sdk.openadsdk.core.qsH.YFl(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS));
                YFl(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS);
            } else {
                if (!TextUtils.isEmpty(this.YFl.getBidAdm())) {
                    C6897tN.YFl(this.DSW.get(0), this.pDU.m60195tN());
                }
                this.AlY.onAdLoaded(pAGBannerAdYFl);
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m59539Sg(boolean z2) {
        try {
            ScheduledFuture<?> scheduledFuture = this.f66828GA;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f66828GA.cancel(z2);
        } catch (Throwable unused) {
        }
    }

    private PAGBannerAd YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (this.NjR == 1) {
            return wwa.BPI() != null ? new C6819vc(this.f66831tN, wwa, this.YFl) : new com.bytedance.sdk.openadsdk.core.p174tN.AlY(this.f66831tN, wwa, this.YFl);
        }
        return null;
    }

    public static DSW YFl(Context context) {
        return new DSW(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl() {
        List<com.bytedance.sdk.openadsdk.core.model.Wwa> list = this.f66832vc;
        if (list != null) {
            list.clear();
        }
        List<com.bytedance.sdk.openadsdk.core.model.Wwa> list2 = this.DSW;
        if (list2 != null) {
            list2.clear();
        }
        YFl(true);
        m59539Sg(true);
        m59541tN(true);
        m59536Sg();
    }

    private void YFl(int i3) {
        List<com.bytedance.sdk.openadsdk.core.model.Wwa> list = this.f66832vc;
        C6897tN.YFl().YFl(com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl(this.NjR).m59845tN(this.YFl.getCodeId()).m59849wN((list == null || list.size() <= 0) ? "" : this.f66832vc.get(0).ivp()).m59841Sg(i3).m59847vc(com.bytedance.sdk.openadsdk.core.qsH.YFl(i3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(int i3, String str) {
        if (this.f66833wN.getAndSet(false)) {
            PAGBannerAdLoadListener pAGBannerAdLoadListener = this.AlY;
            if (pAGBannerAdLoadListener != null) {
                pAGBannerAdLoadListener.onError(i3, str);
            }
            YFl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(AdSlot adSlot) {
        List<com.bytedance.sdk.openadsdk.core.model.Wwa> list = this.f66832vc;
        if (list == null) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.core.model.Wwa wwa : list) {
            if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(wwa) && wwa.BPI() != null && wwa.BPI().m55741v() != null) {
                if (C6707lG.AlY().mo59683wN(String.valueOf(wwa.mo59319kU())) && C6707lG.AlY().Cqy()) {
                    C6613Sg c6613SgYFl = com.bytedance.sdk.openadsdk.core.model.Wwa.YFl(CacheDirFactory.getICacheDir(wwa.dBO()).mo55623tN(), wwa);
                    c6613SgYFl.YFl("material_meta", wwa);
                    c6613SgYFl.YFl("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, null);
                }
            }
        }
    }

    private void YFl(final AdSlot adSlot, InterfaceC6463wN interfaceC6463wN) {
        if (adSlot == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.aIu aiu = new com.bytedance.sdk.openadsdk.core.model.aIu();
        aiu.qsH = 2;
        this.f66829Sg.YFl(adSlot, aiu, this.NjR, new InterfaceC6741qO.YFl() { // from class: com.bytedance.sdk.openadsdk.core.qsH.DSW.1
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(int i3, String str) {
                DSW.this.YFl(i3, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, C6712Sg c6712Sg) {
                if (yFl.m59407tN() == null || yFl.m59407tN().isEmpty()) {
                    DSW.this.YFl(-3, com.bytedance.sdk.openadsdk.core.qsH.YFl(-3));
                    c6712Sg.YFl(-3);
                    C6712Sg.YFl(c6712Sg);
                    return;
                }
                DSW.this.f66832vc = yFl.m59407tN();
                DSW.this.DSW = yFl.m59407tN();
                DSW.this.YFl(adSlot);
                DSW dsw = DSW.this;
                dsw.YFl(dsw.pDU);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final C6987zB c6987zB) {
        if (this.f66833wN.getAndSet(false)) {
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.DSW.2
                @Override // java.lang.Runnable
                public void run() {
                    if (DSW.this.DSW != null && DSW.this.DSW.size() > 0) {
                        DSW.this.m59538Sg(c6987zB);
                        if (DSW.this.qsH != null) {
                            YFl unused = DSW.this.qsH;
                            List unused2 = DSW.this.DSW;
                        }
                    } else if (DSW.this.qsH != null) {
                        YFl unused3 = DSW.this.qsH;
                    }
                    DSW.this.YFl();
                }
            });
        }
    }

    private void YFl(boolean z2) {
        try {
            ScheduledFuture<?> scheduledFuture = this.YoT;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            com.bytedance.sdk.component.utils.YoT.YFl("ExpressAdLoadManager", "CheckValidFutureTask-->cancel......success=".concat(String.valueOf(this.YoT.cancel(z2))));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m59541tN(boolean z2) {
        try {
            ScheduledFuture<?> scheduledFuture = this.f66830eT;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            com.bytedance.sdk.component.utils.YoT.YFl("ExpressAdLoadManager", "TimeOutFutureTask-->cancel......success=".concat(String.valueOf(this.f66830eT.cancel(z2))));
        } catch (Throwable unused) {
        }
    }

    public void YFl(AdSlot adSlot, int i3, @NonNull InterfaceC6463wN interfaceC6463wN, int i4) {
        YFl(adSlot, i3, interfaceC6463wN, null, i4);
    }

    public void YFl(AdSlot adSlot, int i3, @Nullable InterfaceC6463wN interfaceC6463wN, @Nullable YFl yFl, int i4) {
        this.pDU.AlY();
        if (this.f66833wN.get()) {
            com.bytedance.sdk.component.utils.YoT.YFl("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.NjR = i3;
        this.f66833wN.set(true);
        this.YFl = adSlot;
        if (interfaceC6463wN instanceof PAGBannerAdLoadListener) {
            this.AlY = (PAGBannerAdLoadListener) interfaceC6463wN;
        }
        this.qsH = yFl;
        YFl(adSlot, interfaceC6463wN);
    }
}
