package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.ugeno.DSW.C5842Sg;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.core.NjR;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.adsdk.ugeno.p107vc.C5889Sg;
import com.bytedance.adsdk.ugeno.p107vc.InterfaceC5893tN;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.Sg */
/* JADX INFO: loaded from: classes7.dex */
public class C5857Sg extends com.bytedance.adsdk.ugeno.p103Sg.YFl<C5889Sg> {

    /* JADX INFO: renamed from: Af */
    private float f63499Af;
    private float ECi;
    private boolean Gmi;
    private String Gnp;
    private boolean IXB;
    private float JwO;

    /* JADX INFO: renamed from: PT */
    private AbstractViewOnTouchListenerC5858Sg f63500PT;
    private String VJb;

    /* JADX INFO: renamed from: ZS */
    private JSONArray f63501ZS;

    /* JADX INFO: renamed from: dU */
    private float f63502dU;

    /* JADX INFO: renamed from: ni */
    private boolean f63503ni;

    /* JADX INFO: renamed from: pm */
    private float f63504pm;
    private float wqc;

    /* JADX INFO: renamed from: xg */
    private int f63505xg;

    /* JADX INFO: renamed from: yn */
    private int f63506yn;

    public C5857Sg(Context context) {
        super(context);
        this.f63503ni = true;
        this.Gmi = true;
        this.f63502dU = 0.0f;
        this.ECi = 2000.0f;
        this.VJb = "normal";
        this.IXB = true;
        this.f63505xg = Color.parseColor("#666666");
        this.f63506yn = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public View AlY() {
        C5889Sg c5889Sg = new C5889Sg(this.f63523Sg);
        this.f63561wN = c5889Sg;
        c5889Sg.YFl((InterfaceC5887tN) this);
        return this.f63561wN;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        JSONArray jSONArray = this.f63501ZS;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((C5889Sg) this.f63561wN).AlY((int) this.f63504pm).m56637wN((int) this.wqc).m56636vc((int) this.JwO).m56631Sg(this.IXB).m56630Sg(this.f63506yn).m56633tN(this.f63505xg).YFl(this.VJb).m56634tN(this.f63503ni).YFl(this.f63499Af).YFl(this.Gmi).YFl((int) this.ECi).m56631Sg(this.IXB);
        for (int i3 = 0; i3 < this.f63501ZS.length(); i3++) {
            NjR njR = new NjR(this.f63523Sg);
            njR.YFl(this.AfY);
            AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858SgM56572Sg = njR.m56572Sg(this.f63500PT.m56532YI(), null);
            njR.m56573Sg(this.f63501ZS.optJSONObject(i3));
            ((C5889Sg) this.f63561wN).YFl(abstractViewOnTouchListenerC5858SgM56572Sg);
        }
        if (this.Gmi) {
            ((C5889Sg) this.f63561wN).YFl();
        }
    }

    public void YFl(int i3) {
        T t2 = this.f63561wN;
        if (t2 != 0) {
            ((C5889Sg) t2).NjR(i3);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        this.f63500PT = abstractViewOnTouchListenerC5858Sg;
    }

    public void YFl(InterfaceC5893tN interfaceC5893tN) {
        T t2 = this.f63561wN;
        if (t2 != 0) {
            ((C5889Sg) t2).setOnPageChangeListener(interfaceC5893tN);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        super.YFl(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1657957217:
                if (str.equals("delayStart")) {
                    b3 = 0;
                }
                break;
            case -1575751020:
                if (str.equals("indicatorColor")) {
                    b3 = 1;
                }
                break;
            case -1453344127:
                if (str.equals("nextMargin")) {
                    b3 = 2;
                }
                break;
            case -1306084975:
                if (str.equals("effect")) {
                    b3 = 3;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    b3 = 4;
                }
                break;
            case -711999985:
                if (str.equals("indicator")) {
                    b3 = 5;
                }
                break;
            case -202057851:
                if (str.equals("previousMargin")) {
                    b3 = 6;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    b3 = 7;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    b3 = 8;
                }
                break;
            case 857882560:
                if (str.equals("pageCount")) {
                    b3 = 9;
                }
                break;
            case 1097821469:
                if (str.equals("pageMargin")) {
                    b3 = 10;
                }
                break;
            case 1196931001:
                if (str.equals("indicatorSelectedColor")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 1788817256:
                if (str.equals("dataList")) {
                    b3 = Ascii.f52480CR;
                }
                break;
        }
        switch (b3) {
            case 0:
                this.f63502dU = C5843tN.YFl(str2, 0.0f);
                break;
            case 1:
                this.f63505xg = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(str2);
                break;
            case 2:
                this.JwO = qsH.YFl(this.f63523Sg, C5843tN.YFl(str2, 0.0f));
                break;
            case 3:
                this.VJb = str2;
                break;
            case 4:
                this.Gnp = str2;
                break;
            case 5:
                this.IXB = C5843tN.YFl(str2, true);
                break;
            case 6:
                this.wqc = qsH.YFl(this.f63523Sg, C5843tN.YFl(str2, 0.0f));
                break;
            case 7:
                this.f63503ni = C5843tN.YFl(str2, true);
                break;
            case 8:
                this.ECi = C5843tN.YFl(str2, 500.0f);
                break;
            case 9:
                this.f63499Af = C5843tN.YFl(str2, 1.0f);
                break;
            case 10:
                this.f63504pm = qsH.YFl(this.f63523Sg, C5843tN.YFl(str2, 0.0f));
                break;
            case 11:
                this.f63506yn = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(str2);
                break;
            case 12:
                this.Gmi = C5843tN.YFl(str2, true);
                break;
            case 13:
                this.f63501ZS = C5842Sg.YFl(str2, (JSONArray) null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(JSONObject jSONObject) {
    }
}
