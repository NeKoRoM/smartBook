package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.common.InterfaceC6463wN;
import com.bytedance.sdk.openadsdk.component.p160wN.C6582Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.core.model.C6714bZ;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.aIu;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.core.qsH;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.p178lG.YFl.C6855Sg;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.json.adapters.pangle.PangleAdapter;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class DSW implements HandlerC6128bZ.YFl {
    private PAGAppOpenAdLoadListener DSW;

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC6741qO<com.bytedance.sdk.openadsdk.AlY.YFl> f65651Sg;
    private final Context YFl;

    /* JADX INFO: renamed from: eT */
    private boolean f65652eT;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private final C6579vc f65654tN;

    /* JADX INFO: renamed from: vc */
    private AdSlot f65655vc;
    private final AtomicBoolean AlY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: wN */
    private int f65656wN = 0;
    private volatile int NjR = 0;

    /* JADX INFO: renamed from: nc */
    private final C6714bZ f65653nc = new C6714bZ();

    public DSW(Context context) {
        if (context != null) {
            this.YFl = context.getApplicationContext();
        } else {
            this.YFl = C6707lG.YFl();
        }
        this.f65651Sg = C6707lG.m59192tN();
        this.f65654tN = C6579vc.YFl(this.YFl);
    }

    /* JADX INFO: renamed from: Sg */
    private void m58296Sg(@NonNull final AdSlot adSlot) {
        final C6987zB c6987zBYFl = C6987zB.YFl();
        this.NjR = 1;
        aIu aiu = new aIu();
        aiu.f66717nc = this.f65653nc;
        aiu.AlY = 1;
        aiu.qsH = 2;
        this.f65651Sg.YFl(adSlot, aiu, 3, new InterfaceC6741qO.YFl() { // from class: com.bytedance.sdk.openadsdk.component.DSW.1
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(int i3, String str) {
                DSW.this.NjR = 3;
                DSW.this.YFl(new C6582Sg(2, 100, i3, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, C6712Sg c6712Sg) {
                DSW.this.NjR = 2;
                if (yFl == null || yFl.m59407tN() == null || yFl.m59407tN().size() == 0) {
                    DSW.this.NjR = 3;
                    DSW.this.YFl(new C6582Sg(2, 100, PangleAdapter.PANGLE_NO_FILL_ERROR_CODE, qsH.YFl(PangleAdapter.PANGLE_NO_FILL_ERROR_CODE)));
                    c6712Sg.YFl(-3);
                    C6712Sg.YFl(c6712Sg);
                    return;
                }
                final Wwa wwa = yFl.m59407tN().get(0);
                long jPDU = wwa.pDU();
                DSW.this.f65653nc.f66721Sg = jPDU;
                boolean zM59382vc = Wwa.m59382vc(wwa);
                if (wwa.mo59293Zu()) {
                    DSW.this.YFl(new C6582Sg(1, 100, wwa));
                    return;
                }
                if (zM59382vc) {
                    DSW.this.YFl(new C6582Sg(1, 100, wwa));
                    if (Wwa.m59383wN(wwa)) {
                        DSW.this.YFl(wwa, adSlot, false);
                        return;
                    } else {
                        DSW.this.YFl(wwa, false);
                        return;
                    }
                }
                if (Wwa.m59383wN(wwa)) {
                    int iYoT = C6707lG.AlY().YoT();
                    if (iYoT == 1 || iYoT == 3) {
                        DSW.this.f65653nc.f66721Sg = -1L;
                        DSW.this.f65653nc.YFl(3);
                        DSW.this.YFl(new C6582Sg(1, 100, wwa));
                        DSW.this.YFl(wwa, adSlot, false);
                        return;
                    }
                    DSW dsw = DSW.this;
                    dsw.YFl(wwa, adSlot, !dsw.f65653nc.YFl);
                } else {
                    if (C6707lG.AlY().mo59653eT() == 1) {
                        DSW.this.f65653nc.f66721Sg = -1L;
                        DSW.this.f65653nc.YFl(3);
                        DSW.this.YFl(new C6582Sg(1, 100, wwa));
                        DSW.this.YFl(wwa, false);
                        return;
                    }
                    DSW dsw2 = DSW.this;
                    dsw2.YFl(wwa, !dsw2.f65653nc.YFl);
                }
                if (DSW.this.f65653nc.YFl) {
                    C6897tN.YFl(wwa, c6987zBYFl.m60195tN());
                    if (jPDU != 0) {
                        pDU.m59522Sg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.DSW.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DSW.this.f65653nc.YFl(2);
                                DSW.this.YFl(new C6582Sg(1, 100, wwa));
                            }
                        }, jPDU);
                    } else {
                        DSW.this.f65653nc.YFl(2);
                        DSW.this.YFl(new C6582Sg(1, 100, wwa));
                    }
                }
            }
        });
    }

    public static DSW YFl(Context context) {
        return new DSW(context);
    }

    private void YFl() {
        C6979mn.m60174Sg(new com.bytedance.sdk.component.qsH.qsH("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.DSW.2
            @Override // java.lang.Runnable
            public void run() {
                int iYoT;
                Wwa wwaM58627wN = DSW.this.f65654tN.m58627wN(DSW.this.f65656wN);
                if (wwaM58627wN == null) {
                    DSW.this.YFl(false);
                    return;
                }
                boolean zM59383wN = Wwa.m59383wN(wwaM58627wN);
                if (wwaM58627wN.mo59293Zu()) {
                    DSW.this.YFl(new C6582Sg(1, 101, wwaM58627wN));
                    return;
                }
                if (!zM59383wN && C6707lG.AlY().mo59653eT() == 1) {
                    DSW.this.YFl(new C6582Sg(1, 101, wwaM58627wN));
                    return;
                }
                if (zM59383wN && ((iYoT = C6707lG.AlY().YoT()) == 2 || iYoT == 3)) {
                    DSW.this.YFl(new C6582Sg(1, 101, wwaM58627wN));
                    return;
                }
                if (!DSW.this.f65654tN.m58623Sg(DSW.this.f65656wN) && !DSW.this.f65654tN.AlY(DSW.this.f65656wN)) {
                    DSW.this.YFl(true);
                    return;
                }
                if (rkt.JwO().UZM(DSW.this.f65655vc.getCodeId()) == 0) {
                    DSW.this.f65654tN.DSW(DSW.this.f65656wN);
                }
                if (!zM59383wN) {
                    if (DSW.this.f65654tN.m58624Sg(wwaM58627wN)) {
                        DSW.this.YFl(new C6582Sg(1, 101, wwaM58627wN));
                        return;
                    } else {
                        DSW.this.YFl(false);
                        com.bytedance.sdk.openadsdk.component.AlY.YFl.m58293Sg(wwaM58627wN);
                        return;
                    }
                }
                if (!TextUtils.isEmpty(DSW.this.f65654tN.YFl(wwaM58627wN)) || Build.VERSION.SDK_INT < 23) {
                    DSW.this.YFl(new C6582Sg(1, 101, wwaM58627wN));
                } else {
                    DSW.this.YFl(false);
                    com.bytedance.sdk.openadsdk.component.AlY.YFl.m58293Sg(wwaM58627wN);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(C6582Sg c6582Sg) {
        int iM58632Sg = c6582Sg.m58632Sg();
        int iM58633tN = c6582Sg.m58633tN();
        if (this.AlY.get()) {
            if (iM58632Sg == 1 && iM58633tN == 100 && c6582Sg.YFl()) {
                C6579vc.YFl(C6707lG.YFl()).YFl(new com.bytedance.sdk.openadsdk.component.p160wN.YFl(this.f65656wN, c6582Sg.AlY()));
                if (this.f65652eT) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(c6582Sg.AlY(), 1, this.f65653nc);
                return;
            }
            return;
        }
        if (iM58632Sg != 1) {
            if (iM58632Sg == 2 || iM58632Sg == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.DSW;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(c6582Sg.m58635wN(), c6582Sg.m58634vc());
                }
                this.AlY.set(true);
                if (iM58632Sg == 3) {
                    com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(this.NjR, this.qsH);
                    return;
                }
                return;
            }
            return;
        }
        if (this.DSW != null) {
            this.DSW.onAdLoaded(new AlY(this.YFl, c6582Sg.AlY(), iM58633tN == 101, this.f65655vc));
        }
        this.AlY.set(true);
        if (iM58633tN == 101) {
            com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(c6582Sg.AlY(), this.f65653nc.YFl().m60195tN());
            return;
        }
        if (iM58633tN == 100) {
            com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(c6582Sg.AlY(), 0, this.f65653nc);
            this.f65652eT = true;
            if (this.f65653nc.YFl || Wwa.m59382vc(c6582Sg.AlY())) {
                return;
            }
            if (rkt.JwO().UZM(this.f65655vc.getCodeId()) == 0) {
                this.f65654tN.YFl(this.f65655vc);
            } else {
                this.f65654tN.YFl(new com.bytedance.sdk.openadsdk.component.p160wN.YFl(this.f65656wN, c6582Sg.AlY()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(@NonNull final Wwa wwa, AdSlot adSlot, final boolean z2) {
        this.f65654tN.YFl(wwa, adSlot, this.f65653nc, new C6579vc.tN() { // from class: com.bytedance.sdk.openadsdk.component.DSW.3
            @Override // com.bytedance.sdk.openadsdk.component.C6579vc.tN
            public void YFl() {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: video load success");
                if (z2) {
                    DSW.this.NjR = 4;
                    C6582Sg c6582Sg = new C6582Sg(1, 100, wwa);
                    c6582Sg.YFl(true);
                    DSW.this.YFl(c6582Sg);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.C6579vc.tN
            public void YFl(int i3, String str) {
                if (z2) {
                    DSW.this.NjR = 5;
                    DSW.this.YFl(new C6582Sg(2, 100, GamesActivityResultCodes.RESULT_LICENSE_FAILED, qsH.YFl(GamesActivityResultCodes.RESULT_LICENSE_FAILED)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(@NonNull final Wwa wwa, final boolean z2) {
        this.f65654tN.YFl(wwa, this.f65653nc, new C6579vc.Sg() { // from class: com.bytedance.sdk.openadsdk.component.DSW.4
            @Override // com.bytedance.sdk.openadsdk.component.C6579vc.Sg
            public void YFl() {
                Log.d("TTAppOpenAdLoadManager", "preLoadFail: image load fail");
                if (z2) {
                    DSW.this.NjR = 5;
                    DSW.this.YFl(new C6582Sg(2, 100, GamesActivityResultCodes.RESULT_LICENSE_FAILED, qsH.YFl(GamesActivityResultCodes.RESULT_LICENSE_FAILED)));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.C6579vc.Sg
            public void YFl(C6855Sg c6855Sg) {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: image load success");
                if (z2) {
                    DSW.this.NjR = 4;
                    C6582Sg c6582Sg = new C6582Sg(1, 100, wwa);
                    c6582Sg.YFl(true);
                    DSW.this.YFl(c6582Sg);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(boolean z2) {
        if (z2) {
            this.f65654tN.DSW(this.f65656wN);
        }
        if (rkt.JwO().UZM(this.f65655vc.getCodeId()) == 1) {
            m58296Sg(this.f65655vc);
        }
    }

    public int YFl(@NonNull AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        if (message.what != 1 || this.AlY.get()) {
            return;
        }
        YFl(new C6582Sg(3, 102, GamesActivityResultCodes.RESULT_SIGN_IN_FAILED, qsH.YFl(GamesActivityResultCodes.RESULT_SIGN_IN_FAILED)));
    }

    public void YFl(@NonNull AdSlot adSlot, InterfaceC6463wN interfaceC6463wN, int i3) {
        if (interfaceC6463wN == null) {
            return;
        }
        if (i3 <= 0) {
            i3 = IronSourceConstants.BN_AUCTION_REQUEST;
        }
        this.f65655vc = adSlot;
        this.f65653nc.YFl = !TextUtils.isEmpty(adSlot.getBidAdm());
        if (interfaceC6463wN instanceof PAGAppOpenAdLoadListener) {
            this.DSW = (PAGAppOpenAdLoadListener) interfaceC6463wN;
        }
        this.f65656wN = YFl(this.f65655vc);
        this.qsH = i3;
        this.f65653nc.YFl(C6987zB.YFl());
        if (this.f65653nc.YFl || rkt.JwO().UZM(this.f65655vc.getCodeId()) == 0) {
            m58296Sg(this.f65655vc);
        }
        if (this.f65653nc.YFl) {
            return;
        }
        new HandlerC6128bZ(pDU.m59522Sg().getLooper(), this).sendEmptyMessageDelayed(1, i3);
        YFl();
    }
}
