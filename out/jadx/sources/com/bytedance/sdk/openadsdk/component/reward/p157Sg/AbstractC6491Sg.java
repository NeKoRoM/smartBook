package com.bytedance.sdk.openadsdk.component.reward.p157Sg;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.AlY.C6228Sg;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.activity.AbstractC6421vc;
import com.bytedance.sdk.openadsdk.activity.C6328Sg;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.YoT;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6535lG;
import com.bytedance.sdk.openadsdk.component.reward.YFl.pDU;
import com.bytedance.sdk.openadsdk.component.reward.top.C6564tN;
import com.bytedance.sdk.openadsdk.component.reward.view.C6572nc;
import com.bytedance.sdk.openadsdk.component.reward.view.C6573tN;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.qsH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6838eT;
import com.bytedance.sdk.openadsdk.core.widget.DSW;
import com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.Sg.Sg */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6491Sg extends com.bytedance.sdk.openadsdk.component.reward.p157Sg.YFl {

    /* JADX INFO: renamed from: EH */
    private InterfaceC6321wN f65709EH;

    /* JADX INFO: renamed from: GA */
    public DialogC6829Sg f65710GA;
    protected AbstractC6642wN YoT;

    /* JADX INFO: renamed from: eT */
    protected String f65711eT;
    public LinearLayout pDU;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.Sg.Sg$YFl */
    /* JADX INFO: loaded from: classes14.dex */
    public interface YFl {
        void YFl(boolean z2);
    }

    public AbstractC6491Sg(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        super(yFl);
    }

    protected static FrameLayout YFl(Context context) {
        C6824tN c6824tN = new C6824tN(context);
        c6824tN.setId(C6956GA.f67475eT);
        c6824tN.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        c6824tN.setLayoutParams(layoutParams);
        return c6824tN;
    }

    private void YFl(long j3, long j4) {
        Activity activity = this.YFl.f65810UI;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).YFl(j4 - j3, j4);
        }
    }

    static void YFl(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        final AlY alY;
        Context context = frameLayout.getContext();
        if (yFl.f65822in) {
            C6824tN c6824tN = new C6824tN(context);
            c6824tN.setId(C6956GA.f67495nc);
            frameLayout.addView(c6824tN, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutYFl = YFl(context);
            String strYFl = "";
            if (Wwa.m59383wN(yFl.f65809Sg)) {
                C5500Sg c5500SgBPI = yFl.f65809Sg.BPI();
                if (c5500SgBPI != null) {
                    strYFl = c5500SgBPI.m55743x();
                }
            } else {
                List<C6709EH> listMo59284VB = yFl.f65809Sg.mo59284VB();
                if (listMo59284VB != null && !listMo59284VB.isEmpty()) {
                    strYFl = listMo59284VB.get(0).YFl();
                }
            }
            if (TextUtils.isEmpty(strYFl)) {
                alY = null;
            } else {
                alY = new AlY(context);
                int i3 = C6956GA.rnG;
                alY.setId(i3);
                alY.setTag(i3, strYFl);
                alY.setScaleType(ImageView.ScaleType.CENTER_CROP);
                frameLayoutYFl.addView(alY);
            }
            c6824tN.addView(frameLayoutYFl);
            View c6573tN = new C6573tN(context);
            c6573tN.setId(C6956GA.YoT);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(c6573tN, layoutParams);
            c6573tN.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Sg.Sg.3
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                    int height = view.getHeight();
                    if (height <= 0) {
                        return;
                    }
                    View viewFindViewById = yFl.f65827mB.findViewById(520093757);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                        }
                    }
                    View viewFindViewById2 = yFl.f65827mB.findViewById(C6956GA.f67456Pj);
                    if (viewFindViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                        }
                    }
                    View viewFindViewById3 = yFl.f65827mB.findViewById(C6956GA.HaH);
                    if (viewFindViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams4 = viewFindViewById3.getLayoutParams();
                        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = height;
                        }
                    }
                    AlY alY2 = alY;
                    if (alY2 != null) {
                        ViewGroup.LayoutParams layoutParams5 = alY2.getLayoutParams();
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = height;
                            alY.setLayoutParams(layoutParams5);
                        }
                    }
                }
            });
            C6826wN c6826wN = new C6826wN(context);
            c6826wN.setId(C6956GA.f67442GA);
            c6826wN.setOrientation(1);
            c6826wN.setVisibility(8);
            frameLayout.addView(c6826wN, new FrameLayout.LayoutParams(-1, -1));
        }
        if (yFl.f65823ko) {
            View alY2 = new com.bytedance.sdk.component.NjR.AlY(context, true);
            alY2.setId(C6956GA.pDU);
            alY2.setLayerType(2, null);
            alY2.setVisibility(4);
            frameLayout.addView(alY2, new FrameLayout.LayoutParams(-1, -1));
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(C6956GA.f67440EH);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (C6711Ne.m59213Sg(yFl.f65809Sg)) {
                View c6824tN2 = new C6824tN(context);
                c6824tN2.setId(C6956GA.ynx);
                c6824tN2.setVisibility(4);
                frameLayout.addView(c6824tN2, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        View alY3 = new com.bytedance.sdk.component.NjR.AlY(context, true);
        alY3.setId(C6956GA.rkt);
        alY3.setVisibility(8);
        frameLayout.addView(alY3, new FrameLayout.LayoutParams(-1, -1));
    }

    public YFl AlY() {
        return null;
    }

    public abstract void DSW();

    /* JADX INFO: renamed from: EH */
    public void m58334EH() {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        if (yFl.DSW) {
            return;
        }
        yFl.Sco.m58500vc();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        if (yFl2.uGS && (yFl2.f65811UT instanceof com.bytedance.sdk.openadsdk.activity.YFl)) {
            return;
        }
        yFl2.f65826lu.mo58590wN(0);
    }

    /* JADX INFO: renamed from: GA */
    public void mo58335GA() {
    }

    /* JADX INFO: renamed from: Ga */
    public final void m58336Ga() {
        if (this.YFl.f65810UI.isFinishing()) {
            return;
        }
        this.YFl.f65828mn.m58426EH();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        String str = yFl.AlY ? "reward_endcard" : "fullscreen_endcard";
        yFl.f65828mn.YFl(this.f65709EH, str, yFl.f65815ZU);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        yFl2.UZM.YFl(this.f65709EH, yFl2.f65820iY);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        yFl3.f65828mn.YFl(str, yFl3.f65815ZU);
        this.YFl.f65828mn.m58452wN();
    }

    /* JADX INFO: renamed from: Ne */
    public void m58337Ne() {
        qsH qsh = this.YFl.f65813YI;
        if (qsh != null) {
            qsh.m58597vc();
        }
        C6572nc c6572nc = this.YFl.f65826lu;
        if (c6572nc != null) {
            c6572nc.pDU();
        }
        this.YFl.VOe.UZM();
        if (!mo58326wN()) {
            this.YFl.f65829nc.get();
        }
        this.YFl.f65828mn.rkt();
        this.YFl.UZM.DSW(com.bytedance.sdk.openadsdk.component.reward.YFl.qsH.YFl);
        this.YFl.f65826lu.YoT();
        this.YFl.f65803GS.m58537tN();
        this.YFl.f65804Ga.mo58373Sg();
        InterfaceC6975eT interfaceC6975eT = this.YFl.f65800Bn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.mo60168tN();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x00fd  */
    public View NjR() {
        C6824tN c6824tN = new C6824tN(this.YFl.f65810UI);
        c6824tN.setId(C6956GA.f67439CR);
        View viewM59747Sg = DSW.m59747Sg(this.YFl.f65810UI);
        viewM59747Sg.setId(520093708);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = C6957GS.m60090tN(this.YFl.f65810UI, 20.0f);
        layoutParams.rightMargin = C6957GS.m60090tN(this.YFl.f65810UI, 16.0f);
        viewM59747Sg.setLayoutParams(layoutParams);
        viewM59747Sg.setContentDescription(C6133qO.YFl(this.YFl.f65810UI, "tt_ad_close_text"));
        viewM59747Sg.setVisibility(8);
        View pAGLogoView = new PAGLogoView(this.YFl.f65810UI);
        pAGLogoView.setId(520093757);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, C6957GS.m60090tN(this.YFl.f65810UI, 14.0f));
        layoutParams2.gravity = 8388691;
        pAGLogoView.setLayoutParams(layoutParams2);
        AlY alY = new AlY(this.YFl.f65810UI);
        alY.setId(C6956GA.f67456Pj);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(C6957GS.m60090tN(this.YFl.f65810UI, 32.0f), C6957GS.m60090tN(this.YFl.f65810UI, 14.0f));
        layoutParams3.gravity = 8388693;
        alY.setLayoutParams(layoutParams3);
        alY.setPadding(C6957GS.m60090tN(this.YFl.f65810UI, 9.0f), 0, C6957GS.m60090tN(this.YFl.f65810UI, 9.0f), 0);
        alY.setScaleType(ImageView.ScaleType.FIT_CENTER);
        View c6838eT = new C6838eT(this.YFl.f65810UI);
        c6838eT.setId(C6956GA.f67447Ja);
        c6838eT.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        c6838eT.setClickable(true);
        c6838eT.setFocusable(true);
        c6824tN.addView(pAGLogoView);
        c6824tN.addView(alY);
        c6824tN.addView(c6838eT);
        if (this.YFl.f65809Sg.blt()) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
            if (!yFl.uGS || yFl.YFl != 1) {
                View c6564tN = new C6564tN(this.YFl.f65810UI);
                c6564tN.setId(C6956GA.f67498oc);
                c6564tN.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                c6824tN.addView(c6564tN);
            }
        } else {
            View c6564tN2 = new C6564tN(this.YFl.f65810UI);
            c6564tN2.setId(C6956GA.f67498oc);
            c6564tN2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            c6824tN.addView(c6564tN2);
        }
        c6824tN.addView(viewM59747Sg);
        return c6824tN;
    }

    public void UZM() {
        this.YoT = this.YFl.dXO.m58465tN();
    }

    public void VOe() {
        int iYFl;
        com.bytedance.sdk.openadsdk.component.reward.YFl.qsH qsh;
        pDU pdu;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        if (yFl.AlY) {
            iYFl = C6711Ne.m59219tN(yFl.f65809Sg) ? C6707lG.AlY().YFl(String.valueOf(this.YFl.f65834vc), true) : C6707lG.AlY().mo59668nc(String.valueOf(this.YFl.f65834vc));
        } else {
            iYFl = C6711Ne.m59219tN(yFl.f65809Sg) ? C6707lG.AlY().YFl(String.valueOf(this.YFl.f65834vc), false) : C6707lG.AlY().mo59674qO(String.valueOf(this.YFl.f65834vc));
        }
        C6572nc c6572nc = this.YFl.f65826lu;
        if (c6572nc != null && c6572nc.NjR()) {
            C6572nc c6572nc2 = this.YFl.f65826lu;
            if (c6572nc2 != null) {
                c6572nc2.mo58585nc().performClick();
                return;
            }
            return;
        }
        if ((!this.YFl.f65829nc.get() || C6711Ne.Wwa(this.YFl.f65809Sg)) && iYFl != -1) {
            C6535lG c6535lG = this.YFl.VOe;
            if (((c6535lG == null || c6535lG.qsH() < ((long) iYFl) * 1000) && ((qsh = this.YFl.UZM) == null || !qsh.AlY(iYFl))) || (pdu = this.YFl.Sco) == null) {
                return;
            }
            pdu.AlY();
        }
    }

    protected void Wwa() {
        int i3;
        if (this.YFl.f65829nc.get()) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
            if (!yFl.DSW && yFl.wXo.getAndSet(false) && ((i3 = this.YFl.qsH) >= 0 || i3 == -1)) {
                Message messageObtain = Message.obtain();
                messageObtain.what = IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED;
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
                messageObtain.arg1 = yFl2.qsH;
                yFl2.f65837zG.sendMessage(messageObtain);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        if (yFl3.NjR <= 0 || !yFl3.f65807Ne.getAndSet(false)) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 900;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = this.YFl;
        messageObtain2.arg1 = yFl4.NjR;
        yFl4.f65837zG.sendMessage(messageObtain2);
    }

    public void YFl(int i3) {
        this.f65717wN.m58474GA();
        YFl(false, true, false, i3);
        if (this.YFl.AlY) {
            this.NjR.YFl(10000);
        }
    }

    /* JADX WARN: Code duplicated, block: B:93:0x020d  */
    public void YFl(Message message) {
        int i3 = message.what;
        if (i3 == 1) {
            m58339bZ();
            return;
        }
        if (i3 == 300) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
            if (yFl.uGS) {
                AbstractC6421vc abstractC6421vc = yFl.f65811UT;
                if (abstractC6421vc instanceof com.bytedance.sdk.openadsdk.activity.YFl) {
                    ((com.bytedance.sdk.openadsdk.activity.YFl) abstractC6421vc).wXo();
                } else {
                    YFl(C6228Sg.Sg.f64940Sg);
                    C6535lG c6535lG = this.YFl.VOe;
                    c6535lG.YFl(!c6535lG.m58475Ga() ? 1 : 0, 1 ^ (this.YFl.VOe.m58475Ga() ? 1 : 0));
                }
            } else {
                YFl(C6228Sg.Sg.f64940Sg);
                C6535lG c6535lG2 = this.YFl.VOe;
                c6535lG2.YFl(!c6535lG2.m58475Ga() ? 1 : 0, 1 ^ (this.YFl.VOe.m58475Ga() ? 1 : 0));
            }
            if (this.YFl.f65809Sg.mo59235Af() == null || this.YFl.f65809Sg.mo59235Af().YFl() == null) {
                return;
            }
            this.YFl.f65809Sg.mo59235Af().YFl().YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.GENERAL_LINEAR_AD_ERROR);
            return;
        }
        if (i3 == 400) {
            this.YFl.VOe.m58474GA();
            YFl(false, true, false, 3);
            return;
        }
        if (i3 == 500) {
            if (!C6711Ne.DSW(this.YFl.f65809Sg)) {
                this.YFl.Sco.m58499tN(false);
            }
            com.bytedance.sdk.component.NjR.AlY alYM58445nc = this.YFl.f65828mn.m58445nc();
            if (alYM58445nc != null && alYM58445nc.getWebView() != null) {
                alYM58445nc.NjR();
                alYM58445nc.getWebView().resumeTimers();
            }
            if (this.YFl.f65828mn.m58445nc() != null) {
                this.YFl.f65828mn.YFl(1.0f);
                this.YFl.f65826lu.YFl(1.0f);
            }
            if (!this.YFl.f65809Sg.TMt() && this.YFl.VOe.m58479Sg() && this.YFl.Wwa.get()) {
                this.YFl.VOe.m58474GA();
                return;
            }
            return;
        }
        if (i3 == 600) {
            m58334EH();
            return;
        }
        if (i3 == 700) {
            int i4 = message.arg1;
            if (this.YFl.wXo.get()) {
                return;
            }
            if (i4 <= 0) {
                this.f65714nc.removeMessages(IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED);
                if (!C6711Ne.NjR(this.f65713Sg)) {
                    m58334EH();
                    return;
                } else if (this.YFl.UZM.DSW() || !this.YFl.f65828mn.Wwa()) {
                    m58334EH();
                    return;
                } else {
                    m58339bZ();
                    return;
                }
            }
            this.YFl.Sco.m58496Sg();
            this.YFl.Sco.YFl((i4 / 1000) + "s");
            this.YFl.Sco.m58502wN(false);
            Message messageObtain = Message.obtain();
            messageObtain.what = IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED;
            messageObtain.arg1 = i4 - 1000;
            this.YFl.qsH -= 1000;
            this.f65714nc.sendMessageDelayed(messageObtain, 1000L);
            return;
        }
        if (i3 == 800) {
            if (!C6711Ne.DSW(this.YFl.f65809Sg)) {
                this.YFl.Sco.m58499tN(false);
            }
            this.YFl.f65826lu.YFl(1.0f);
            if (!this.YFl.f65809Sg.TMt() && this.YFl.VOe.m58479Sg() && this.YFl.Wwa.get()) {
                this.YFl.VOe.m58474GA();
                return;
            }
            return;
        }
        if (i3 == 900 && !this.YFl.f65807Ne.get()) {
            int i5 = message.arg1;
            double dDXO = this.YFl.VOe.dXO();
            YFl(i5, (long) (1000.0d * dDXO));
            if (i5 <= 0) {
                this.f65714nc.removeMessages(900);
                m58334EH();
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
                AbstractC6421vc abstractC6421vc2 = yFl2.f65811UT;
                if (yFl2.uGS && (abstractC6421vc2 instanceof com.bytedance.sdk.openadsdk.activity.YFl)) {
                    abstractC6421vc2.VOe().YFl(abstractC6421vc2, new C6328Sg.wN(5));
                    return;
                }
                return;
            }
            this.YFl.Sco.m58496Sg();
            this.YFl.Sco.YFl((i5 / 1000) + "s");
            this.YFl.Sco.m58502wN(false);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 900;
            int i6 = i5 - 1000;
            messageObtain2.arg1 = i6;
            this.YFl.NjR = i6;
            this.f65714nc.sendMessageDelayed(messageObtain2, 1000L);
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
            if (yFl3.uGS) {
                AbstractC6421vc abstractC6421vc3 = yFl3.f65811UT;
                if (!(abstractC6421vc3 instanceof com.bytedance.sdk.openadsdk.activity.YFl) || dDXO <= 0.0d) {
                    return;
                }
                ((com.bytedance.sdk.openadsdk.activity.YFl) abstractC6421vc3).YFl((float) (1.0d - (((double) (i5 / 1000.0f)) / dDXO)));
            }
        }
    }

    public abstract void YFl(FrameLayout frameLayout);

    public void YFl(InterfaceC6321wN interfaceC6321wN) {
        this.f65709EH = interfaceC6321wN;
        m58343tN();
        if (!this.YFl.f65809Sg.mo59368yn() && dXO()) {
            m58336Ga();
        }
        if (dXO()) {
            this.YFl.f65803GS.m58535Sg();
        }
        if (rkt.m59493tN(this.YFl.f65809Sg) || rkt.AlY(this.YFl.f65809Sg)) {
            this.f65714nc.sendEmptyMessageDelayed(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        yFl.f65826lu.YFl(yFl.f65812VB == 100.0f);
        UZM();
        DSW();
    }

    public void YFl(com.bytedance.sdk.openadsdk.component.reward.view.DSW dsw) {
        YFl(dsw, this.YFl);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.YFl
    public void YFl(InterfaceC6596Sg interfaceC6596Sg, HandlerC6128bZ handlerC6128bZ) {
        super.YFl(interfaceC6596Sg, handlerC6128bZ);
        if (this.YFl.f65809Sg.YFl()) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
            if (yFl.f65822in) {
                yFl.f65828mn.YFl(false);
            }
        }
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            this.YFl.UZM.YoT();
        }
    }

    public void YFl(boolean z2, boolean z3, boolean z4, int i3) {
        this.YFl.f65803GS.YFl(z2, z3, z4, this, i3);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX INFO: renamed from: YI */
    public void mo58338YI() {
        Wwa wwa;
        if (!mo58325vc() && ((this instanceof DSW) || (this instanceof qsH))) {
            this.YFl.dXO.m58463Sg();
            return;
        }
        if (!this.NjR.YFl(this.f65717wN.NjR(), false)) {
            this.f65714nc.removeMessages(300);
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
            if (yFl.uGS) {
                AbstractC6421vc abstractC6421vc = yFl.f65811UT;
                if (abstractC6421vc instanceof com.bytedance.sdk.openadsdk.activity.YFl) {
                    ((com.bytedance.sdk.openadsdk.activity.YFl) abstractC6421vc).wXo();
                } else {
                    YFl(C6228Sg.Sg.YFl);
                    C6535lG c6535lG = this.f65717wN;
                    c6535lG.YFl(!c6535lG.m58475Ga() ? 1 : 0, 4);
                }
            } else {
                YFl(C6228Sg.Sg.YFl);
                C6535lG c6535lG2 = this.f65717wN;
                c6535lG2.YFl(!c6535lG2.m58475Ga() ? 1 : 0, 4);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        if (yFl2 == null || (wwa = yFl2.f65809Sg) == null || yFl2.f65800Bn == null || !wwa.mo59270Pj()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        yFl3.f65800Bn.YFl(yFl3.VOe.aIu());
    }

    public void YoT() {
        LinearLayout linearLayout = (LinearLayout) this.YFl.f65827mB.findViewById(C6956GA.f67442GA);
        this.pDU = linearLayout;
        C6957GS.YFl((View) linearLayout, 8);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        yFl.f65825lL = new YoT(yFl.f65810UI, yFl.f65809Sg, "landingpage_endcard");
        this.YFl.f65825lL.m58257tN().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Sg.Sg.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC6491Sg.this.YFl.f65826lu.mo58585nc().performClick();
            }
        });
        this.pDU.addView(this.YFl.f65825lL.m58258wN(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        yFl2.f65828mn.YFl(yFl2.f65825lL);
    }

    public void aIu() {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        if (yFl == null) {
            return;
        }
        yFl.f65799Bh = false;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        boolean z2 = yFl2.f65799Bh;
        boolean z3 = yFl2.f65820iY;
        if (!yFl2.f65818eT.get()) {
            this.YFl.VOe.m58486nc();
        }
        rkt();
        this.YFl.f65828mn.wXo();
        this.YFl.UZM.rkt();
        this.YFl.f65807Ne.set(true);
        if (this.YFl.f65829nc.get()) {
            this.YFl.wXo.set(true);
        }
        InterfaceC6975eT interfaceC6975eT = this.YFl.f65800Bn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.mo60167Sg();
        }
        this.YFl.m58456Sg();
    }

    /* JADX INFO: renamed from: bZ */
    public void m58339bZ() {
        this.YFl.Sco.m58498tN();
        this.YFl.Sco.m58502wN(true);
    }

    protected boolean dXO() {
        return true;
    }

    /* JADX INFO: renamed from: eT */
    public void m58340eT() {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        yFl.f65804Ga.YFl(yFl.AlY);
        this.YFl.f65826lu.mo58581Sg();
        this.YFl.f65803GS.YFl();
        if (!this.YFl.f65809Sg.mo59368yn()) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
            if (yFl2.DSW && TextUtils.isEmpty(Wwa.YFl(yFl2.BPI, this.f65713Sg))) {
                YoT();
            }
            this.YFl.f65828mn.YFl();
            this.YFl.f65836zB.YFl();
        }
        this.YFl.UZM.m58507EH();
        this.YFl.Sco.YFl();
        if (C6711Ne.DSW(this.YFl.f65809Sg)) {
            com.bytedance.sdk.component.NjR.AlY alYM58445nc = this.YFl.f65828mn.m58445nc();
            if (alYM58445nc != null) {
                alYM58445nc.setBackgroundColor(-16777216);
            }
            this.YFl.f65828mn.m58439eT().setBackgroundColor(-16777216);
            this.YFl.Sco.m58499tN(true);
            if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
                this.YFl.f65826lu.AlY();
                C6957GS.YFl((View) alYM58445nc, 4);
                C6957GS.YFl((View) this.YFl.f65828mn.m58439eT(), 0);
            }
        }
        if (C6711Ne.m59220vc(this.YFl.f65809Sg)) {
            this.YFl.f65826lu.AlY();
            C6957GS.YFl((View) this.YFl.f65828mn.m58445nc(), 4);
        }
        if (rkt.m59493tN(this.YFl.f65809Sg) || rkt.m59483Sg(this.YFl.f65809Sg) || rkt.AlY(this.YFl.f65809Sg)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        C6572nc c6572nc = yFl3.f65826lu;
        int iM60090tN = C6957GS.m60090tN(yFl3.BPI, yFl3.f65805Jc);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = this.YFl;
        c6572nc.YFl(iM60090tN, C6957GS.m60090tN(yFl4.BPI, yFl4.f65808RX));
        this.YFl.f65816bZ.YFl();
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            this.YFl.f65828mn.YFl(true);
            this.YFl.f65828mn.m58452wN();
            YFl(false, false, false, C6228Sg.Sg.f64941tN);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = this.YFl;
            if (yFl5.f65838zz) {
                yFl5.f65826lu.YFl(0);
            }
        }
    }

    /* JADX INFO: renamed from: lG */
    public void mo58332lG() {
        if (!C6711Ne.m59217nc(this.f65713Sg) || this.YFl.f65828mn.m58443mB()) {
            Wwa();
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        if (yFl == null) {
            return;
        }
        InterfaceC6975eT interfaceC6975eT = yFl.f65800Bn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.YFl();
        }
        this.YFl.YFl();
    }

    /* JADX INFO: renamed from: nc */
    public View m58341nc() {
        com.bytedance.sdk.openadsdk.core.p176wN.DSW dsw;
        if (this.f65713Sg.Cfr() != 5) {
            dsw = new com.bytedance.sdk.openadsdk.core.p176wN.DSW(this.YFl.f65810UI);
            dsw.setId(C6956GA.ivp);
        } else {
            dsw = null;
        }
        Objects.toString(dsw);
        return dsw;
    }

    public void pDU() {
        DialogC6829Sg dialogC6829Sg = this.f65710GA;
        if (dialogC6829Sg == null || !dialogC6829Sg.isShowing()) {
            return;
        }
        this.f65710GA.dismiss();
    }

    /* JADX INFO: renamed from: qO */
    public void mo58333qO() {
    }

    public RFEndCardBackUpLayout qsH() {
        return new RFEndCardBackUpLayout(this.YFl.BPI);
    }

    public void rkt() {
        this.f65714nc.removeMessages(300);
    }

    /* JADX INFO: renamed from: vc */
    public abstract boolean mo58325vc();

    /* JADX INFO: renamed from: wN */
    public abstract boolean mo58326wN();

    public void wXo() {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        if (yFl == null) {
            return;
        }
        C6572nc c6572nc = yFl.f65826lu;
        if (c6572nc != null) {
            c6572nc.rkt();
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        boolean z2 = yFl2.f65820iY;
        yFl2.f65830pq.YFl();
        DeviceUtils.DSW();
        this.YFl.f65828mn.aIu();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        if (yFl3.f65820iY) {
            yFl3.f65810UI.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Sg.Sg.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC6491Sg.this.YFl.f65830pq.YFl() > 0) {
                        AbstractC6491Sg.this.YFl.f65830pq.YFl(false);
                    }
                }
            });
        }
    }
}
