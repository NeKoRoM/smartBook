package com.bytedance.adsdk.ugeno.p109wN;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.wN.vc */
/* JADX INFO: loaded from: classes.dex */
public class C5898vc extends com.bytedance.adsdk.ugeno.p103Sg.YFl<C5899wN> {
    private int ECi;
    private int Gmi;
    private int Gnp;

    /* JADX INFO: renamed from: dU */
    private int f63759dU;

    /* JADX INFO: renamed from: ni */
    private int f63760ni;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.wN.vc$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    public static class YFl extends com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl {

        /* JADX INFO: renamed from: Ne */
        public int f63762Ne = 1;
        public float VOe = 0.0f;

        /* JADX INFO: renamed from: bZ */
        public float f63764bZ = 0.0f;
        public int UZM = -1;

        /* JADX INFO: renamed from: YI */
        public float f63763YI = -1.0f;

        /* JADX INFO: renamed from: Ga */
        public int f63761Ga = -1;
        public int dXO = -1;
        public int Cfr = 16777215;

        /* JADX INFO: renamed from: hQ */
        public int f63765hQ = 16777215;

        private float AlY(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        /* JADX INFO: renamed from: Sg */
        private float m56672Sg(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private int YFl(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }

        /* JADX INFO: renamed from: tN */
        private float m56673tN(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:4:0x0010  */
        /* JADX INFO: renamed from: wN */
        private int m56674wN(String str) {
            str.hashCode();
            switch (str) {
                case "stretch":
                    return 4;
                case "baseline":
                    return 3;
                case "center":
                    return 2;
                case "flex_start":
                    return 0;
                case "flex_end":
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl
        /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
        public C5899wN.YFl YFl() {
            C5899wN.YFl yFl = new C5899wN.YFl((int) this.YFl, (int) this.f63573Sg);
            ((ViewGroup.MarginLayoutParams) yFl).leftMargin = (int) this.AlY;
            ((ViewGroup.MarginLayoutParams) yFl).rightMargin = (int) this.f63580wN;
            ((ViewGroup.MarginLayoutParams) yFl).topMargin = (int) this.f63579vc;
            ((ViewGroup.MarginLayoutParams) yFl).bottomMargin = (int) this.DSW;
            yFl.m56687tN(this.f63762Ne);
            yFl.AlY(this.UZM);
            yFl.YFl(this.VOe);
            yFl.m56685Sg(this.f63764bZ);
            yFl.m56686tN(this.f63763YI);
            return yFl;
        }

        @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl
        public void YFl(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.YFl(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasisPercent":
                    this.f63763YI = AlY(str2);
                    break;
                case "order":
                    this.f63762Ne = YFl(str2);
                    break;
                case "flexShrink":
                    this.f63764bZ = m56673tN(str2);
                    break;
                case "flexGrow":
                    this.VOe = m56672Sg(str2);
                    break;
                case "alignSelf":
                    this.UZM = m56674wN(str2);
                    break;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl
        public String toString() {
            return "LayoutParams{mWidth=" + this.YFl + ", mHeight=" + this.f63573Sg + ", mMargin=" + this.f63578tN + ", mMarginLeft=" + this.AlY + ", mMarginRight=" + this.f63580wN + ", mMarginTop=" + this.f63579vc + ", mMarginBottom=" + this.DSW + ", mParams=" + this.wXo + ", mOrder=" + this.f63762Ne + ", mFlexGrow=" + this.VOe + ", mFlexShrink=" + this.f63764bZ + ", mAlignSelf=" + this.UZM + ", mFlexBasisPercent=" + this.f63763YI + ", mMinWidth=" + this.f63761Ga + ", mMinHeight=" + this.dXO + ", mMaxWidth=" + this.Cfr + ", mMaxHeight=" + this.f63765hQ + "} " + super.toString();
        }
    }

    public C5898vc(Context context) {
        super(context);
    }

    private int DSW(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    private int NjR(String str) {
        byte b3;
        switch (str) {
            case "stretch":
                b3 = 5;
                break;
            case "center":
                b3 = 2;
                break;
            case "space_around":
                b3 = 3;
                break;
            case "flex_start":
                b3 = 0;
                break;
            case "space_between":
                b3 = 4;
                break;
            case "flex_end":
                b3 = 1;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            return 0;
        }
        if (b3 == 1) {
            return 1;
        }
        if (b3 == 2) {
            return 2;
        }
        if (b3 != 3) {
            return b3 != 4 ? 5 : 3;
        }
        return 4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    private int qsH(String str) {
        byte b3;
        switch (str) {
            case "stretch":
                b3 = 4;
                break;
            case "baseline":
                b3 = 3;
                break;
            case "center":
                b3 = 2;
                break;
            case "flex_start":
                b3 = 0;
                break;
            case "flex_end":
                b3 = 1;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            return 0;
        }
        if (b3 == 1) {
            return 1;
        }
        if (b3 != 2) {
            return b3 != 3 ? 4 : 3;
        }
        return 2;
    }

    /* JADX INFO: renamed from: vc */
    private int m56669vc(String str) {
        str.hashCode();
        return !str.equals("wrap") ? 0 : 1;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        ((C5899wN) this.f63561wN).setFlexDirection(this.Gnp);
        ((C5899wN) this.f63561wN).setFlexWrap(this.f63760ni);
        ((C5899wN) this.f63561wN).setJustifyContent(this.Gmi);
        ((C5899wN) this.f63561wN).setAlignItems(this.f63759dU);
        ((C5899wN) this.f63561wN).setAlignContent(this.ECi);
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.YFl(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.f63759dU = qsH(str2);
                break;
            case "flexDirection":
                this.Gnp = m56671wN(str2);
                break;
            case "alignContent":
                this.ECi = NjR(str2);
                break;
            case "flexWrap":
                this.f63760ni = m56669vc(str2);
                break;
            case "justifyContent":
                this.Gmi = DSW(str2);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: ZU, reason: merged with bridge method [inline-methods] */
    public C5899wN AlY() {
        C5899wN c5899wN = new C5899wN(this.f63523Sg);
        c5899wN.YFl(this);
        return c5899wN;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl
    /* JADX INFO: renamed from: tN */
    public com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl mo56504tN() {
        return new YFl();
    }

    /* JADX INFO: renamed from: wN */
    int m56671wN(String str) {
        str.hashCode();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }
}
