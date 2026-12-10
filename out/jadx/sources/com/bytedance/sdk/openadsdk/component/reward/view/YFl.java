package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.NjR.C6278tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.pDU;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.p149GA.C6269Sg;
import com.bytedance.sdk.openadsdk.p149GA.C6272tN;
import com.bytedance.sdk.openadsdk.p149GA.C6273vc;
import com.bytedance.sdk.openadsdk.p149GA.C6274wN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class YFl extends com.bytedance.sdk.openadsdk.core.qsH.YFl {

    /* JADX INFO: renamed from: EH */
    private int f65956EH;

    /* JADX INFO: renamed from: GA */
    private boolean f65957GA;
    private View Wwa;
    private float YFl;
    private AbstractC6642wN aIu;

    /* JADX INFO: renamed from: lG */
    private View f65958lG;
    private int pDU;

    /* JADX INFO: renamed from: qO */
    private FrameLayout f65959qO;
    private int rkt;

    public YFl(@NonNull Context context, String str) {
        super(context, str);
        this.rkt = 1;
        this.f66857Sg = context;
    }

    private void AlY() {
        this.f65959qO = (FrameLayout) this.f65958lG.findViewById(C6956GA.f67436Af);
        ImageView imageView = (ImageView) this.f65958lG.findViewById(C6956GA.f67511yn);
        C6839lG c6839lG = (C6839lG) this.f65958lG.findViewById(C6956GA.f67496ni);
        TextView textView = (TextView) this.f65958lG.findViewById(C6956GA.IXB);
        TextView textView2 = (TextView) this.f65958lG.findViewById(C6956GA.Gmi);
        View viewFindViewById = this.f65958lG.findViewById(520093739);
        if (!TextUtils.isEmpty(this.f66860tN.mo59325lL())) {
            textView2.setText(this.f66860tN.mo59325lL());
        }
        YFl(this.f65959qO, imageView);
        if (this.f66860tN.dGX() != null && !TextUtils.isEmpty(this.f66860tN.dGX().YFl())) {
            C6859tN.YFl().YFl(this.f66860tN.dGX().YFl(), this.f66860tN.dGX().m59200Sg(), this.f66860tN.dGX().m59203tN(), c6839lG, this.f66860tN);
        }
        textView.setText(getTitle());
        m58574tN(this.f65959qO);
        m58574tN(imageView);
        m58574tN(c6839lG);
        m58574tN(textView);
        m58574tN(textView2);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.YFl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.YFl(((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66857Sg, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66860tN, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66861vc);
                } catch (Throwable th) {
                    YoT.YFl("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void DSW() {
        C6269Sg c6269Sg = new C6269Sg(this.f66857Sg);
        this.f65958lG = c6269Sg;
        m58569Sg(c6269Sg);
        AlY();
        m58576vc();
    }

    /* JADX INFO: renamed from: GA */
    private void m58566GA() {
        com.bytedance.sdk.openadsdk.p149GA.NjR njR = new com.bytedance.sdk.openadsdk.p149GA.NjR(this.f66857Sg);
        this.f65958lG = njR;
        m58569Sg(njR);
        AlY();
        m58576vc();
    }

    private void NjR() {
        C6273vc c6273vc = new C6273vc(this.f66857Sg);
        this.f65958lG = c6273vc;
        m58569Sg(c6273vc);
        AlY();
        m58576vc();
    }

    /* JADX INFO: renamed from: Sg */
    private void m58568Sg() {
        this.DSW = C6957GS.m60090tN(this.f66857Sg, this.pDU);
        this.qsH = C6957GS.m60090tN(this.f66857Sg, this.f65956EH);
        int i3 = (int) (this.YFl * 1000.0f);
        if (this.rkt == 1) {
            if (i3 == 666) {
                m58578wN();
                return;
            }
            if (i3 == 1000) {
                m58573tN();
                return;
            }
            if (i3 == 1500) {
                m58570eT();
                return;
            } else if (i3 == 1777) {
                m58566GA();
                return;
            } else {
                YFl(0.562f);
                YoT();
                return;
            }
        }
        if (i3 == 562) {
            NjR();
            return;
        }
        if (i3 == 666) {
            DSW();
            return;
        }
        if (i3 == 1000) {
            m58573tN();
        } else if (i3 == 1500) {
            qsH();
        } else {
            YFl(1.777f);
            m58571nc();
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m58569Sg(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private InterfaceC6291vc YFl(Wwa wwa, Context context) {
        if (wwa != null && wwa.mo59320ko() == 4) {
            return new com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY(context, wwa, this.f66861vc);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    private void YFl(float f3) {
        float fMin;
        float fMax;
        int iMax;
        int i3;
        int iMax2;
        float heightDp = getHeightDp();
        float widthDp = getWidthDp();
        if (this.rkt == 2) {
            fMin = Math.max(heightDp, widthDp);
            fMax = Math.min(heightDp, widthDp);
        } else {
            fMin = Math.min(heightDp, widthDp);
            fMax = Math.max(heightDp, widthDp);
        }
        if (this.rkt != 2 && C6957GS.m60092tN((Activity) this.f66857Sg)) {
            fMax -= C6957GS.AlY(this.f66857Sg, C6957GS.YFl());
        }
        int i4 = 20;
        if (this.rkt != 2) {
            if (f3 == 0.0f || f3 == 100.0f) {
                i4 = 0;
                iMax2 = 0;
                iMax = 0;
                i3 = 0;
            } else {
                iMax2 = (int) Math.max((fMax - (((fMin - 20.0f) - 20.0f) / f3)) / 2.0f, 0.0f);
                i4 = iMax2;
                iMax = 20;
                i3 = 20;
            }
        } else if (f3 == 0.0f || f3 == 100.0f) {
            i4 = 0;
            iMax2 = 0;
            iMax = 0;
            i3 = 0;
        } else {
            iMax = (int) Math.max((fMin - (((fMax - 20.0f) - 20.0f) * f3)) / 2.0f, 0.0f);
            i3 = iMax;
            iMax2 = 20;
        }
        ((Activity) this.f66857Sg).getWindow().getDecorView().setPadding(C6957GS.m60090tN(this.f66857Sg, iMax), C6957GS.m60090tN(this.f66857Sg, i4), C6957GS.m60090tN(this.f66857Sg, i3), C6957GS.m60090tN(this.f66857Sg, iMax2));
    }

    private void YFl(FrameLayout frameLayout, ImageView imageView) {
        Wwa wwa = this.f66860tN;
        if (wwa == null) {
            return;
        }
        boolean zM59383wN = Wwa.m59383wN(wwa);
        if (this.f66860tN.BPI() != null && zM59383wN) {
            C6957GS.YFl((View) imageView, 8);
            C6957GS.YFl((View) frameLayout, 0);
        } else {
            YFl(imageView);
            C6957GS.YFl((View) imageView, 0);
            C6957GS.YFl((View) frameLayout, 8);
        }
    }

    private void YFl(ImageView imageView) {
        List<C6709EH> listMo59284VB;
        C6709EH c6709eh;
        Wwa wwa = this.f66860tN;
        if (wwa == null || (listMo59284VB = wwa.mo59284VB()) == null || listMo59284VB.size() <= 0 || (c6709eh = listMo59284VB.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.NjR.AlY.YFl(c6709eh).mo57738tN(2).YFl(C6278tN.YFl(this.f66860tN, c6709eh.YFl(), imageView));
    }

    private void YoT() {
        com.bytedance.sdk.openadsdk.p149GA.DSW dsw = new com.bytedance.sdk.openadsdk.p149GA.DSW(this.f66857Sg);
        this.f65958lG = dsw;
        m58569Sg(dsw);
        AlY();
    }

    /* JADX INFO: renamed from: eT */
    private void m58570eT() {
        View c6274wN = new C6274wN(this.f66857Sg);
        this.f65958lG = c6274wN;
        m58569Sg(c6274wN);
        this.f65959qO = (FrameLayout) this.f65958lG.findViewById(C6956GA.f67436Af);
        ImageView imageView = (ImageView) this.f65958lG.findViewById(C6956GA.f67465ZS);
        TextView textView = (TextView) this.f65958lG.findViewById(C6956GA.f67455PT);
        View viewFindViewById = this.f65958lG.findViewById(520093739);
        YFl(this.f65959qO, imageView);
        textView.setText(getDescription());
        m58574tN(this.f65959qO);
        m58574tN(imageView);
        m58574tN(textView);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.YFl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.YFl(((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66857Sg, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66860tN, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66861vc);
                } catch (Throwable th) {
                    YoT.YFl("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private float getHeightDp() {
        return C6957GS.AlY(this.f66857Sg, C6957GS.NjR(this.f66857Sg));
    }

    private float getWidthDp() {
        return C6957GS.AlY(this.f66857Sg, C6957GS.m60088nc(this.f66857Sg));
    }

    /* JADX INFO: renamed from: nc */
    private void m58571nc() {
        com.bytedance.sdk.openadsdk.p149GA.qsH qsh = new com.bytedance.sdk.openadsdk.p149GA.qsH(this.f66857Sg);
        this.f65958lG = qsh;
        m58569Sg(qsh);
        AlY();
    }

    private void qsH() {
        com.bytedance.sdk.openadsdk.p149GA.AlY alY = new com.bytedance.sdk.openadsdk.p149GA.AlY(this.f66857Sg);
        this.f65958lG = alY;
        m58569Sg(alY);
        AlY();
    }

    /* JADX INFO: renamed from: tN */
    private void m58573tN() {
        com.bytedance.sdk.openadsdk.p149GA.YFl yFl = new com.bytedance.sdk.openadsdk.p149GA.YFl(this.f66857Sg);
        this.f65958lG = yFl;
        m58569Sg(yFl);
        AlY();
        m58576vc();
    }

    /* JADX INFO: renamed from: tN */
    private void m58574tN(View view) {
        if (view == null) {
            return;
        }
        C6639Sg yFl = this.aIu;
        if (yFl == null) {
            Context context = this.f66857Sg;
            Wwa wwa = this.f66860tN;
            String str = this.f66861vc;
            yFl = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(context, wwa, str, Sco.YFl(str));
            yFl.YFl(YFl(this.f66860tN, this.f66857Sg));
        }
        view.setOnTouchListener(yFl);
        view.setOnClickListener(yFl);
    }

    /* JADX INFO: renamed from: vc */
    private void m58576vc() {
        TextView textView = (TextView) this.f65958lG.findViewById(C6956GA.f67510xg);
        if (textView != null) {
            textView.setText(getDescription());
            m58574tN(textView);
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m58578wN() {
        C6272tN c6272tN = new C6272tN(this.f66857Sg);
        this.f65958lG = c6272tN;
        m58569Sg(c6272tN);
        AlY();
        m58576vc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.YFl
    protected void YFl(View view, int i3, pDU pdu) {
    }

    public void YFl(Wwa wwa, float f3, int i3, int i4, int i5) {
        this.YFl = f3;
        this.rkt = i3;
        this.f66860tN = wwa;
        this.f66861vc = "fullscreen_interstitial_ad";
        this.pDU = i4;
        this.f65956EH = i5;
        YFl(this.NjR);
        m58568Sg();
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public FrameLayout getVideoContainer() {
        return this.f65959qO;
    }

    public void setDownloadListener(AbstractC6642wN abstractC6642wN) {
        this.aIu = abstractC6642wN;
    }

    public void setIsMute(boolean z2) {
        this.f65957GA = z2;
        View view = this.Wwa;
        if (view != null && (view instanceof C6611vc)) {
            ((C6611vc) view).setIsQuiet(z2);
        }
    }
}
