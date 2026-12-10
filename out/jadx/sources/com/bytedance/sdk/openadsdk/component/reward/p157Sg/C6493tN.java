package com.bytedance.sdk.openadsdk.component.reward.p157Sg;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.component.reward.YFl.YFl;
import com.bytedance.sdk.openadsdk.component.reward.view.C6572nc;
import com.bytedance.sdk.openadsdk.component.reward.view.DSW;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6838eT;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.Sg.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C6493tN extends AbstractC6491Sg {
    public C6493tN(YFl yFl) {
        super(yFl);
    }

    private static ImageView AlY(Context context) {
        AlY alY = new AlY(context);
        alY.setScaleType(ImageView.ScaleType.FIT_XY);
        alY.setImageResource(C6133qO.AlY(context, "tt_up_slide"));
        alY.setId(C6956GA.VOe);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 18.0f), C6957GS.m60090tN(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = C6957GS.m60090tN(context, 45.0f);
        alY.setLayoutParams(layoutParams);
        return alY;
    }

    /* JADX INFO: renamed from: Sg */
    private static com.bytedance.sdk.component.NjR.AlY m58345Sg(Context context) {
        com.bytedance.sdk.component.NjR.AlY alY = new com.bytedance.sdk.component.NjR.AlY(context, true);
        alY.setId(C6956GA.wXo);
        alY.setLayerType(2, null);
        alY.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return alY;
    }

    /* JADX INFO: renamed from: Sg */
    static void m58346Sg(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setOrientation(1);
        frameLayout.addView(c6826wN, new FrameLayout.LayoutParams(-1, -1));
        C6824tN c6824tN = new C6824tN(context);
        c6824tN.setId(C6956GA.f67512zB);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        c6826wN.addView(c6824tN, layoutParams);
        C6824tN c6824tN2 = new C6824tN(context);
        c6824tN2.setId(C6956GA.f67495nc);
        c6824tN.addView(c6824tN2, new FrameLayout.LayoutParams(-1, -1));
        c6824tN2.addView(AbstractC6491Sg.YFl(context));
        C6824tN c6824tN3 = new C6824tN(context);
        c6824tN3.setId(C6956GA.Wwa);
        c6824tN3.setVisibility(8);
        c6824tN3.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        c6824tN2.addView(c6824tN3, layoutParams2);
        AlY alY = new AlY(context);
        alY.setId(C6956GA.f67502qO);
        alY.setScaleType(ImageView.ScaleType.FIT_CENTER);
        c6824tN3.addView(alY, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.AlY.m58561Sg(c6824tN);
        C6824tN c6824tN4 = new C6824tN(context);
        c6824tN4.setId(C6956GA.aIu);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        c6826wN.addView(c6824tN4, layoutParams3);
        c6824tN4.addView(m58345Sg(context));
        LinearLayout linearLayoutM58347tN = m58347tN(context);
        linearLayoutM58347tN.setBackgroundColor(Color.parseColor("#70161823"));
        c6824tN4.addView(linearLayoutM58347tN);
        linearLayoutM58347tN.addView(AlY(context));
        com.bytedance.sdk.openadsdk.component.reward.view.AlY.YFl(c6824tN4);
    }

    public static void YFl(Wwa wwa, FrameLayout frameLayout, YFl yFl) {
        if (rkt.m59483Sg(wwa)) {
            m58346Sg(frameLayout);
        } else if (rkt.m59493tN(wwa) || rkt.AlY(wwa)) {
            m58348tN(frameLayout);
        } else {
            AbstractC6491Sg.YFl(frameLayout, yFl);
        }
    }

    public static boolean YFl(Wwa wwa) {
        return rkt.m59483Sg(wwa) || rkt.m59493tN(wwa) || rkt.AlY(wwa);
    }

    /* JADX INFO: renamed from: tN */
    private static LinearLayout m58347tN(Context context) {
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setId(C6956GA.f67454Ne);
        c6826wN.setOrientation(1);
        c6826wN.setVisibility(8);
        c6826wN.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return c6826wN;
    }

    /* JADX INFO: renamed from: tN */
    static void m58348tN(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        C6824tN c6824tN = new C6824tN(context);
        c6824tN.setId(C6956GA.aIu);
        frameLayout.addView(c6824tN, new FrameLayout.LayoutParams(-1, -1));
        c6824tN.addView(m58345Sg(context));
        LinearLayout linearLayoutM58347tN = m58347tN(context);
        linearLayoutM58347tN.setBackgroundColor(Color.parseColor("#99161823"));
        c6824tN.addView(linearLayoutM58347tN);
        linearLayoutM58347tN.addView(AlY(context));
        com.bytedance.sdk.openadsdk.component.reward.view.AlY.YFl(c6824tN);
        C6824tN c6824tN2 = new C6824tN(context);
        c6824tN2.setId(C6956GA.f67512zB);
        frameLayout.addView(c6824tN2, new FrameLayout.LayoutParams(-1, -1));
        C6824tN c6824tN3 = new C6824tN(context);
        c6824tN3.setId(C6956GA.f67495nc);
        c6824tN2.addView(c6824tN3, new FrameLayout.LayoutParams(-1, -1));
        c6824tN3.addView(AbstractC6491Sg.YFl(context));
        C6824tN c6824tN4 = new C6824tN(context);
        c6824tN4.setId(C6956GA.Wwa);
        c6824tN4.setVisibility(8);
        c6824tN4.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        c6824tN3.addView(c6824tN4, layoutParams);
        AlY alY = new AlY(context);
        alY.setId(C6956GA.f67502qO);
        alY.setScaleType(ImageView.ScaleType.FIT_CENTER);
        c6824tN4.addView(alY, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.AlY.m58561Sg(c6824tN2);
        View c6838eT = new C6838eT(context);
        c6838eT.setId(C6956GA.Sco);
        c6838eT.setClickable(true);
        c6838eT.setFocusable(true);
        frameLayout.addView(c6838eT, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void DSW() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: GA */
    public void mo58335GA() {
        C6572nc c6572nc;
        rkt rktVar;
        if (rkt.m59483Sg(this.YFl.f65809Sg) && (c6572nc = this.YFl.f65826lu) != null && (rktVar = c6572nc.f65960EH) != null) {
            if (rktVar.m59499tN()) {
                this.YFl.f65826lu.mo58582Sg(0);
                this.YFl.rkt.set(true);
            } else {
                this.YFl.f65824lG.set(true);
                YFl(true, false, true, 80);
            }
        }
        if (rkt.m59493tN(this.YFl.f65809Sg) || rkt.AlY(this.YFl.f65809Sg)) {
            YFl(true, false, true, 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void YFl(FrameLayout frameLayout) {
        YFl yFl;
        InterfaceC6975eT interfaceC6975eT;
        if (!rkt.m59493tN(this.YFl.f65809Sg) || (interfaceC6975eT = (yFl = this.YFl).f65800Bn) == null) {
            return;
        }
        interfaceC6975eT.YFl(yFl.f65809Sg.NjR().m59423Sg() * 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void YFl(DSW dsw) {
        YFl(this.f65713Sg, dsw, this.YFl);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public RFEndCardBackUpLayout qsH() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: vc */
    public boolean mo58325vc() {
        if (rkt.m59483Sg(this.YFl.f65809Sg)) {
            return true;
        }
        return (rkt.m59493tN(this.YFl.f65809Sg) || rkt.AlY(this.YFl.f65809Sg)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: wN */
    public boolean mo58326wN() {
        return true;
    }
}
