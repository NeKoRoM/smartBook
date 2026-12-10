package com.bytedance.adsdk.ugeno.NjR.p102wN;

import android.content.Context;
import android.graphics.Color;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.YFl;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.NjR.wN.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C5856Sg extends AbstractViewOnTouchListenerC5858Sg<YFl> {
    private static final int ECi = Color.parseColor("#FFC642");
    private static final int VJb = Color.parseColor("#e3e3e4");
    private float Gmi;
    private int Gnp;
    private int YFl;

    /* JADX INFO: renamed from: dU */
    private float f63493dU;

    /* JADX INFO: renamed from: ni */
    private float f63494ni;

    public C5856Sg(Context context) {
        super(context);
        this.YFl = ECi;
        this.Gnp = VJb;
        this.f63494ni = 4.0f;
        this.Gmi = 20.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        if (m56523Ga()) {
            ((YFl) this.f63561wN).YFl(this.f63494ni, this.YFl, this.Gnp, this.Gmi, (int) this.f63493dU);
        } else {
            ((YFl) this.f63561wN).YFl(this.f63494ni, this.YFl, this.Gnp, this.Gmi, 5);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public YFl AlY() {
        YFl yFl = new YFl(this.f63523Sg);
        yFl.YFl(this);
        return yFl;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        super.YFl(str, str2);
        str.hashCode();
        switch (str) {
            case "highLightColor":
            case "highlightColor":
                this.YFl = YFl.YFl(str2);
                break;
            case "lowLightColor":
            case "lowlightColor":
                this.Gnp = YFl.YFl(str2, VJb);
                break;
            case "gap":
                this.f63493dU = C5843tN.YFl(str2, 0.0f);
                break;
            case "size":
                this.Gmi = C5843tN.YFl(str2, 20.0f);
                break;
            case "score":
                this.f63494ni = C5843tN.YFl(str2, 4.0f);
                break;
        }
    }
}
