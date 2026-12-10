package com.bytedance.adsdk.ugeno.NjR.p101vc;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.widget.TextView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.YFl;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.NjR.vc.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C5855Sg extends AbstractViewOnTouchListenerC5858Sg<TextView> {

    /* JADX INFO: renamed from: Af */
    private float f63483Af;
    private int ECi;
    private int Gmi;
    protected int Gnp;
    private int IXB;
    private float JwO;

    /* JADX INFO: renamed from: PT */
    private int f63484PT;
    private int VJb;
    protected String YFl;

    /* JADX INFO: renamed from: ZS */
    private float f63485ZS;

    /* JADX INFO: renamed from: dU */
    private int f63486dU;

    /* JADX INFO: renamed from: ni */
    private float f63487ni;

    /* JADX INFO: renamed from: pm */
    private float f63488pm;
    private float wqc;

    /* JADX INFO: renamed from: xg */
    @Deprecated
    private TextUtils.TruncateAt f63489xg;

    /* JADX INFO: renamed from: yn */
    private TextUtils.TruncateAt f63490yn;

    public C5855Sg(Context context) {
        super(context);
        this.Gnp = -16777216;
        this.f63487ni = 12.0f;
        this.f63486dU = Integer.MAX_VALUE;
        this.VJb = 2;
        this.f63483Af = -1.0f;
        this.f63485ZS = 400.0f;
    }

    private TextUtils.TruncateAt DSW(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private int NjR(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 17;
            case "left":
                return 3;
            case "right":
                return 5;
            default:
                return 2;
        }
    }

    /* JADX INFO: renamed from: nc */
    private int m56512nc(String str) {
        str.hashCode();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    private int qsH(String str) {
        byte b3;
        int iHashCode = str.hashCode();
        if (iHashCode != -1178781136) {
            if (iHashCode != -1039745817) {
                if (iHashCode == 3029637 && str.equals(TtmlNode.BOLD)) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
            } else if (str.equals("normal")) {
                b3 = 2;
            } else {
                b3 = -1;
            }
        } else if (str.equals(TtmlNode.ITALIC)) {
            b3 = 1;
        } else {
            b3 = -1;
        }
        if (b3 != 0) {
            return b3 != 1 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: vc */
    private TextUtils.TruncateAt m56513vc(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.f63489xg = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.f63489xg = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.f63489xg = TextUtils.TruncateAt.START;
                break;
            default:
                this.f63489xg = null;
                break;
        }
        return this.f63489xg;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        if (TextUtils.equals("null", this.YFl)) {
            this.YFl = "";
        }
        mo56514wN(this.YFl);
        ((TextView) this.f63561wN).setTextSize(1, this.f63487ni);
        ((TextView) this.f63561wN).setTextColor(this.Gnp);
        ((TextView) this.f63561wN).setLines(this.ECi);
        ((TextView) this.f63561wN).setMaxLines(this.f63486dU);
        ((TextView) this.f63561wN).setGravity(this.VJb);
        ((TextView) this.f63561wN).setIncludeFontPadding(false);
        YFl(this.IXB);
        if (m56523Ga()) {
            YFl(this.f63490yn);
        } else {
            YFl(this.f63489xg);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            float f3 = this.f63483Af;
            if (f3 >= 0.0f) {
                ((TextView) this.f63561wN).setLineSpacing(0.0f, f3);
            }
        }
        ((TextView) this.f63561wN).setShadowLayer(this.JwO, this.f63488pm, this.wqc, this.f63484PT);
        int i4 = this.Gmi;
        if (i4 == 1) {
            ((TextView) this.f63561wN).setTypeface(Typeface.DEFAULT, i4);
        } else if (i3 >= 28) {
            ((TextView) this.f63561wN).setTypeface(Typeface.create(Typeface.DEFAULT, (int) this.f63485ZS, i4 == 2));
        } else if (this.f63485ZS >= 500.0f) {
            ((TextView) this.f63561wN).setTypeface(Typeface.DEFAULT, 1);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public TextView AlY() {
        YFl yFl = new YFl(this.f63523Sg);
        yFl.YFl(this);
        return yFl;
    }

    public void YFl(int i3) {
        this.IXB = i3;
        if (i3 == Integer.MAX_VALUE) {
            return;
        }
        ((TextView) this.f63561wN).setPaintFlags(i3);
    }

    public void YFl(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((TextView) this.f63561wN).setEllipsize(truncateAt);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.YFl(str, str2);
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1621067310:
                if (str.equals("shadowRadius")) {
                    b3 = 0;
                }
                break;
            case -1589741021:
                if (str.equals("shadowColor")) {
                    b3 = 1;
                }
                break;
            case -1065511464:
                if (str.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                    b3 = 2;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    b3 = 3;
                }
                break;
            case -1048634236:
                if (str.equals("textStyle")) {
                    b3 = 4;
                }
                break;
            case -1021145689:
                if (str.equals("shadowBlur")) {
                    b3 = 5;
                }
                break;
            case -1003668786:
                if (str.equals("textSize")) {
                    b3 = 6;
                }
                break;
            case -879295043:
                if (str.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                    b3 = 7;
                }
                break;
            case -756368940:
                if (str.equals("shadowDx")) {
                    b3 = 8;
                }
                break;
            case -756368939:
                if (str.equals("shadowDy")) {
                    b3 = 9;
                }
                break;
            case -734428249:
                if (str.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                    b3 = 10;
                }
                break;
            case -515807685:
                if (str.equals("lineHeight")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 102977279:
                if (str.equals("lines")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 188702929:
                if (str.equals("ellipsis")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 390232059:
                if (str.equals("maxLines")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1554823821:
                if (str.equals("ellipsize")) {
                    b3 = Ascii.DLE;
                }
                break;
        }
        switch (b3) {
            case 0:
            case 5:
                this.JwO = C5843tN.YFl(str2, 0.0f);
                break;
            case 1:
                this.f63484PT = YFl.YFl(str2);
                break;
            case 2:
                this.VJb = NjR(str2);
                break;
            case 3:
                this.Gnp = YFl.YFl(str2);
                break;
            case 4:
                this.Gmi = qsH(str2);
                break;
            case 6:
                this.f63487ni = C5843tN.YFl(str2, 0.0f);
                break;
            case 7:
                this.IXB = m56512nc(str2);
                break;
            case 8:
                this.f63488pm = C5843tN.YFl(str2, 0.0f);
                break;
            case 9:
                this.wqc = C5843tN.YFl(str2, 0.0f);
                break;
            case 10:
                this.f63485ZS = C5843tN.YFl(str2, -1.0f);
                break;
            case 11:
                this.f63483Af = C5843tN.YFl(str2, 1.0f);
                break;
            case 12:
                this.YFl = str2;
                break;
            case 13:
                this.ECi = C5843tN.YFl(str2, 0);
                break;
            case 14:
                this.f63490yn = DSW(str2);
                break;
            case 15:
                this.f63486dU = Integer.parseInt(str2);
                break;
            case 16:
                this.f63489xg = m56513vc(str2);
                break;
        }
    }

    /* JADX INFO: renamed from: wN */
    public void mo56514wN(String str) {
        this.YFl = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.YFl = "";
        }
        ((TextView) this.f63561wN).setText(this.YFl);
    }
}
