package com.bytedance.sdk.openadsdk.core.qsH;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5981EH;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.UZM;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.p188tN.C6947tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.tN */
/* JADX INFO: loaded from: classes11.dex */
public class C6767tN {
    private InterfaceC5981EH AlY;
    private int DSW;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private final Context f66913Sg;
    com.bytedance.sdk.openadsdk.core.model.Wwa YFl;
    private ScheduledFuture<?> qsH;

    /* JADX INFO: renamed from: tN */
    private YFl f66914tN;

    /* JADX INFO: renamed from: vc */
    private int f66915vc;

    /* JADX INFO: renamed from: wN */
    private C6766qO f66916wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.tN$Sg */
    /* JADX INFO: loaded from: classes.dex */
    private static class Sg implements Runnable {
        tN YFl;

        public Sg(tN tNVar) {
            this.YFl = tNVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            tN tNVar = this.YFl;
            if (tNVar != null) {
                tNVar.YFl(107, 107);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.tN$YFl */
    /* JADX INFO: loaded from: classes.dex */
    public static class YFl implements com.bytedance.sdk.component.adexpress.p116Sg.AlY<View>, C6769wN.Sg {
        private String AlY;
        private final int DSW;

        /* JADX INFO: renamed from: EH */
        private PAGExpressAdWrapperListener f66917EH;

        /* JADX INFO: renamed from: GA */
        private int f66918GA;
        private com.bytedance.sdk.openadsdk.core.model.Wwa NjR;

        /* JADX INFO: renamed from: Sg */
        private C6947tN f66919Sg;
        AtomicBoolean YFl = new AtomicBoolean(false);
        private C6769wN YoT;

        /* JADX INFO: renamed from: eT */
        private String f66920eT;

        /* JADX INFO: renamed from: nc */
        private final int f66921nc;
        private com.bytedance.sdk.component.adexpress.p116Sg.DSW pDU;
        private FrameLayout qsH;

        /* JADX INFO: renamed from: tN */
        private TTDislikeDialogAbstract f66922tN;

        /* JADX INFO: renamed from: vc */
        private final int f66923vc;

        /* JADX INFO: renamed from: wN */
        private final Context f66924wN;

        public YFl(Context context, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, int i4, String str, int i5) {
            this.f66920eT = str;
            if (wwa != null && wwa.mo59270Pj()) {
                this.f66920eT = "fullscreen_interstitial_ad";
            }
            this.f66924wN = context;
            this.f66923vc = i3;
            this.DSW = i4;
            this.NjR = wwa;
            this.f66921nc = C6957GS.m60090tN(context, 3.0f);
            this.f66918GA = i5;
            m59593vc();
        }

        private View DSW() {
            PAGLogoView pAGLogoView = new PAGLogoView(this.f66924wN);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.NjR;
            if (wwa == null || !wwa.mo59270Pj()) {
                int i3 = this.f66921nc;
                layoutParams.topMargin = i3;
                layoutParams.leftMargin = i3;
            } else {
                layoutParams.leftMargin = C6957GS.m60090tN(this.f66924wN, 20.0f);
                layoutParams.bottomMargin = C6957GS.m60090tN(this.f66924wN, 20.0f);
                layoutParams.gravity = 8388691;
            }
            pAGLogoView.setLayoutParams(layoutParams);
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.qsH.tN.YFl.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.YFl(YFl.this.f66924wN, YFl.this.NjR, YFl.this.f66920eT);
                }
            });
            return pAGLogoView;
        }

        @SuppressLint({"ClickableViewAccessibility"})
        private C6769wN qsH() {
            C6769wN c6769wNM59530Sg = AlY.YFl().m59530Sg();
            this.YoT = c6769wNM59530Sg;
            if (c6769wNM59530Sg == null) {
                this.YoT = new C6769wN(this.f66924wN);
            }
            AlY.YFl().m59533tN(this.YoT);
            this.YoT.YFl(this.NjR, this, this.f66920eT);
            this.YoT.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.YoT;
        }

        /* JADX INFO: renamed from: vc */
        private void m59593vc() {
            FrameLayout frameLayout = new FrameLayout(this.f66924wN);
            this.qsH = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.f66923vc, this.DSW);
            }
            layoutParams.width = this.f66923vc;
            layoutParams.height = this.DSW;
            layoutParams.gravity = 17;
            this.qsH.setLayoutParams(layoutParams);
            C6769wN c6769wNQsH = qsH();
            this.qsH.addView(c6769wNQsH);
            View viewDSW = DSW();
            this.qsH.addView(viewDSW);
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.NjR;
            if (wwa != null && wwa.mo59270Pj()) {
                c6769wNQsH.setBackgroundColor(-16777216);
                c6769wNQsH.YFl(((Activity) this.f66924wN).findViewById(C6956GA.VRF), FriendlyObstructionPurpose.OTHER);
            }
            c6769wNQsH.YFl(viewDSW, FriendlyObstructionPurpose.OTHER);
        }

        public void AlY() {
            this.qsH = null;
            this.f66919Sg = null;
            this.f66922tN = null;
            this.pDU = null;
            this.NjR = null;
            C6769wN c6769wN = this.YoT;
            if (c6769wN != null) {
                c6769wN.YoT();
                AlY.YFl().YFl(this.YoT);
            }
            this.YFl.set(true);
        }

        @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
        /* JADX INFO: renamed from: Sg */
        public View mo58307Sg() {
            FrameLayout frameLayout = this.qsH;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
        public View YFl() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
        public void YFl(int i3, int i4) {
            com.bytedance.sdk.component.adexpress.p116Sg.DSW dsw = this.pDU;
            if (dsw != null) {
                dsw.YFl(i3, "render fail");
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
        public void YFl(View view, int i3) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.f66917EH;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
        public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.DSW dsw) {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa;
            if (this.YFl.get()) {
                return;
            }
            if (this.f66924wN == null || (wwa = this.NjR) == null) {
                dsw.YFl(106, "material null");
                return;
            }
            this.pDU = dsw;
            if (TextUtils.isEmpty(wwa.mo59269PT())) {
                dsw.YFl(106, "dsp data is null");
            } else {
                this.YoT.rkt();
            }
        }

        public void YFl(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa;
            if (tTDislikeDialogAbstract != null && (wwa = this.NjR) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(wwa.uGS(), this.NjR.mo59282UT());
            }
            this.f66922tN = tTDislikeDialogAbstract;
        }

        public void YFl(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.f66917EH = pAGExpressAdWrapperListener;
        }

        public void YFl(UZM uzm) {
            if (uzm instanceof C6947tN) {
                this.f66919Sg = (C6947tN) uzm;
            }
        }

        public void YFl(String str) {
            this.AlY = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.qsH.C6769wN.Sg
        @SuppressLint({"ClickableViewAccessibility"})
        /* JADX INFO: renamed from: e_ */
        public void mo58308e_() {
            if (this.pDU != null) {
                com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu = new com.bytedance.sdk.component.adexpress.p116Sg.pDU();
                pdu.YFl(true);
                pdu.YFl(C6957GS.AlY(this.f66924wN, this.f66923vc));
                pdu.m56996Sg(C6957GS.AlY(this.f66924wN, this.DSW));
                this.pDU.YFl(this.qsH, pdu);
            }
        }

        @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
        /* JADX INFO: renamed from: tN */
        public int mo56938tN() {
            return 5;
        }

        @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
        /* JADX INFO: renamed from: wN */
        public View mo56939wN() {
            return this.qsH;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.tN$tN */
    interface tN {
        /* JADX INFO: renamed from: Sg */
        void mo59594Sg(String str);

        void YFl();

        void YFl(int i3, int i4);

        void YFl(String str);
    }

    public C6767tN(Context context, C6766qO c6766qO, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str) {
        this.YFl = wwa;
        this.f66913Sg = context;
        this.f66916wN = c6766qO;
        YFl(c6766qO);
        this.f66914tN = new YFl(context, wwa, this.f66915vc, this.DSW, str, this.NjR);
    }

    private void YFl(C6766qO c6766qO) {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl;
        if (wwa != null && wwa.mo59270Pj()) {
            this.f66915vc = -1;
            this.DSW = -1;
            return;
        }
        C6764lG c6764lGYFl = com.bytedance.sdk.openadsdk.core.p174tN.YFl.YFl(c6766qO.getExpectExpressWidth(), c6766qO.getExpectExpressHeight());
        this.NjR = c6764lGYFl.YFl;
        if (c6766qO.getExpectExpressWidth() <= 0 || c6766qO.getExpectExpressHeight() <= 0) {
            int iM60089tN = C6957GS.m60089tN(this.f66913Sg);
            this.f66915vc = iM60089tN;
            this.DSW = Float.valueOf(iM60089tN / c6764lGYFl.f66869Sg).intValue();
        } else {
            this.f66915vc = C6957GS.m60090tN(this.f66913Sg, c6766qO.getExpectExpressWidth());
            this.DSW = C6957GS.m60090tN(this.f66913Sg, c6766qO.getExpectExpressHeight());
        }
        int i3 = this.f66915vc;
        if (i3 <= 0 || i3 <= C6957GS.m60089tN(this.f66913Sg)) {
            return;
        }
        float fM60089tN = C6957GS.m60089tN(this.f66913Sg) / this.f66915vc;
        this.f66915vc = C6957GS.m60089tN(this.f66913Sg);
        this.DSW = Float.valueOf(this.DSW * fM60089tN).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m59589tN() {
        try {
            ScheduledFuture<?> scheduledFuture = this.qsH;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.qsH.cancel(false);
            this.qsH = null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m59590Sg() {
        YFl yFl = this.f66914tN;
        if (yFl != null) {
            yFl.AlY();
            this.f66914tN = null;
        }
        m59589tN();
        this.AlY = null;
        this.f66916wN = null;
    }

    public void YFl() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl;
        if (wwa != null && wwa.mo59270Pj()) {
            this.qsH = C6979mn.YFl().schedule(new Sg(this.f66914tN.YoT), C6707lG.AlY().mo59629Ga(), TimeUnit.MILLISECONDS);
        }
        YFl yFl = this.f66914tN;
        if (yFl == null) {
            InterfaceC5981EH interfaceC5981EH = this.AlY;
            if (interfaceC5981EH != null) {
                interfaceC5981EH.mo56940a_(106);
                return;
            }
            return;
        }
        yFl.YFl(new com.bytedance.sdk.component.adexpress.p116Sg.DSW() { // from class: com.bytedance.sdk.openadsdk.core.qsH.tN.1
            @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
            public void YFl(int i3, String str) {
                if (C6767tN.this.AlY != null) {
                    C6767tN.this.AlY.mo56940a_(106);
                }
                C6767tN.this.m59589tN();
            }

            @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
            public void YFl(View view, com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
                if (C6767tN.this.f66916wN == null || view == null) {
                    if (C6767tN.this.AlY != null) {
                        C6767tN.this.AlY.mo56940a_(106);
                    }
                } else if (C6767tN.this.AlY != null) {
                    C6767tN.this.AlY.YFl(C6767tN.this.f66914tN, pdu);
                }
                C6767tN.this.m59589tN();
            }
        });
        View viewMo56939wN = this.f66914tN.mo56939wN();
        this.f66916wN.removeView(viewMo56939wN);
        if (viewMo56939wN.getParent() != null) {
            ((ViewGroup) viewMo56939wN.getParent()).removeView(viewMo56939wN);
        }
        this.f66916wN.addView(viewMo56939wN, new ViewGroup.LayoutParams(-1, -1));
    }

    public void YFl(InterfaceC5981EH interfaceC5981EH) {
        this.AlY = interfaceC5981EH;
    }

    public void YFl(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        YFl yFl = this.f66914tN;
        if (yFl != null) {
            yFl.YFl(tTDislikeDialogAbstract);
        }
    }

    public void YFl(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        YFl yFl = this.f66914tN;
        if (yFl != null) {
            yFl.YFl(pAGExpressAdWrapperListener);
        }
    }

    public void YFl(UZM uzm) {
        YFl yFl = this.f66914tN;
        if (yFl != null) {
            yFl.YFl(uzm);
        }
    }

    public void YFl(String str) {
        YFl yFl = this.f66914tN;
        if (yFl != null) {
            yFl.YFl(str);
        }
    }
}
