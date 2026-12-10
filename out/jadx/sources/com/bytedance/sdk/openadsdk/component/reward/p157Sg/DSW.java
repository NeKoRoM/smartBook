package com.bytedance.sdk.openadsdk.component.reward.p157Sg;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.NjR.AlY;
import com.bytedance.sdk.openadsdk.NjR.C6278tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.component.reward.YFl.YFl;
import com.bytedance.sdk.openadsdk.component.reward.view.C6575wN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DSW extends AbstractC6491Sg {

    /* JADX INFO: renamed from: EH */
    private final int f65707EH;
    private String Wwa;

    /* JADX INFO: renamed from: lG */
    private C6575wN f65708lG;
    private ViewGroup rkt;

    public DSW(YFl yFl) {
        super(yFl);
        this.Wwa = "fullscreen_interstitial_ad";
        this.f65707EH = this.f65713Sg.ZLB();
    }

    private void Cfr() {
        FrameLayout frameLayout = new FrameLayout(this.YFl.f65810UI);
        this.rkt = frameLayout;
        frameLayout.setId(C6956GA.HaH);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.rkt.setLayoutParams(layoutParams);
        View viewMo58584eT = this.YFl.f65826lu.mo58584eT();
        if (viewMo58584eT != null) {
            layoutParams.bottomMargin = viewMo58584eT.getHeight();
        }
        C6575wN c6575wN = new C6575wN(this.YFl.f65810UI);
        this.f65708lG = c6575wN;
        c6575wN.setId(C6956GA.f67471dU);
        FrameLayout.LayoutParams layoutParams2 = this.YFl.f65809Sg.SVa() == 1 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.f65708lG.setLayoutParams(layoutParams2);
        this.rkt.addView(this.f65708lG);
        m58328hQ();
    }

    /* JADX INFO: renamed from: Sg */
    private void m58327Sg(Wwa wwa) {
        C6575wN c6575wN;
        if (wwa == null || (c6575wN = this.f65708lG) == null) {
            return;
        }
        int i3 = this.f65707EH;
        if (i3 == 33) {
            c6575wN.setRatio(1.0f);
        } else if (i3 == 3) {
            c6575wN.setRatio(1.91f);
        } else if (i3 == 1004) {
            m58330pq();
        } else {
            c6575wN.setRatio(0.56f);
        }
        YFl((ImageView) this.f65708lG);
    }

    private void YFl(ImageView imageView) {
        List<C6709EH> listMo59284VB;
        C6709EH c6709eh;
        Wwa wwa = this.f65713Sg;
        if (wwa == null || (listMo59284VB = wwa.mo59284VB()) == null || listMo59284VB.size() <= 0 || (c6709eh = listMo59284VB.get(0)) == null) {
            return;
        }
        AlY.YFl(listMo59284VB.get(0)).mo57738tN(2).YFl(C6278tN.YFl(this.f65713Sg, c6709eh.YFl(), imageView));
    }

    public static boolean YFl(Wwa wwa) {
        return !Wwa.m59383wN(wwa) && wwa.qjy() == 100.0f;
    }

    /* JADX INFO: renamed from: hQ */
    private void m58328hQ() {
        if (this.rkt == null) {
            return;
        }
        YFl((View) this.f65708lG);
    }

    /* JADX INFO: renamed from: mn */
    private boolean m58329mn() {
        Wwa wwa = this.f65713Sg;
        return wwa != null && wwa.mo59266Ne() == 2;
    }

    /* JADX INFO: renamed from: pq */
    private void m58330pq() {
        C6709EH c6709eh;
        List<C6709EH> listMo59284VB = this.f65713Sg.mo59284VB();
        if (listMo59284VB == null || listMo59284VB.size() <= 0 || (c6709eh = listMo59284VB.get(0)) == null) {
            return;
        }
        try {
            this.f65708lG.setRatio(c6709eh.m59200Sg() / c6709eh.m59203tN());
        } catch (Exception e3) {
            YoT.YFl("TTAD.RFTI", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: tN */
    private InterfaceC6291vc m58331tN(Wwa wwa) {
        if (wwa.mo59320ko() == 4) {
            return new com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY(C6707lG.YFl(), wwa, this.Wwa);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void DSW() {
        if (rkt.m59483Sg(this.f65713Sg)) {
            this.f65716vc.mo58582Sg(8);
        }
        this.qsH.m58499tN(false);
        this.qsH.AlY(false);
        if (this.f65713Sg.mo59266Ne() == 2) {
            this.qsH.YFl(false);
            this.f65716vc.mo58590wN(8);
            return;
        }
        this.qsH.YFl(this.f65713Sg.Gnp());
        if (this.YFl.f65822in) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            YFl yFl = this.YFl;
            int iDXO = (int) (yFl.VOe.dXO() * 1000.0d);
            yFl.NjR = iDXO;
            messageObtain.arg1 = iDXO;
            this.YFl.f65837zG.sendMessage(messageObtain);
        }
    }

    protected void YFl(View view) {
        if (view == null || this.YFl.f65810UI == null || this.f65713Sg == null) {
            return;
        }
        C6639Sg yFl = this.YoT;
        if (yFl == null) {
            Activity activity = this.YFl.f65810UI;
            Wwa wwa = this.f65713Sg;
            String str = this.Wwa;
            yFl = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(activity, wwa, str, Sco.YFl(str));
            yFl.YFl(m58331tN(this.f65713Sg));
            HashMap map = new HashMap();
            if (C6711Ne.Wwa(this.f65713Sg)) {
                map.put("click_scence", 3);
            } else {
                map.put("click_scence", 1);
            }
            yFl.YFl(map);
        }
        Activity activity2 = this.YFl.f65810UI;
        if (activity2 != null) {
            yFl.YFl(activity2);
        }
        view.setOnTouchListener(yFl);
        view.setOnClickListener(yFl);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void YFl(FrameLayout frameLayout) {
        try {
            Cfr();
            m58327Sg(this.f65713Sg);
            frameLayout.addView(this.rkt);
        } catch (Exception e3) {
            Log.e("TTAD.RFTI", "bindAd: ", e3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void YFl(com.bytedance.sdk.openadsdk.component.reward.view.DSW dsw) {
        if (rkt.m59483Sg(this.f65713Sg)) {
            C6493tN.m58346Sg(dsw);
            YFl yFl = this.YFl;
            yFl.f65800Bn.YFl((long) (yFl.VOe.dXO() * 1000.0d));
        } else {
            if (!rkt.m59493tN(this.f65713Sg) && !rkt.AlY(this.f65713Sg)) {
                super.YFl(dsw);
                return;
            }
            C6493tN.m58348tN(dsw);
            YFl yFl2 = this.YFl;
            yFl2.f65800Bn.YFl((long) (yFl2.VOe.dXO() * 1000.0d));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: vc */
    public boolean mo58325vc() {
        return m58329mn();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: wN */
    public boolean mo58326wN() {
        return m58329mn() || C6711Ne.DSW(this.f65713Sg);
    }
}
