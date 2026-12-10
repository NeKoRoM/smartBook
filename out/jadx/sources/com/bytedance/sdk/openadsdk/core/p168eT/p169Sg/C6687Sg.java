package com.bytedance.sdk.openadsdk.core.p168eT.p169Sg;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.AlY;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.sdk.openadsdk.core.widget.C6845wN;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.Sg.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C6687Sg extends AbstractViewOnTouchListenerC5858Sg<C6845wN> {
    protected ImageView.ScaleType Gnp;
    protected String YFl;

    public C6687Sg(Context context) {
        super(context);
        this.Gnp = ImageView.ScaleType.FIT_CENTER;
    }

    /* JADX INFO: renamed from: tN */
    private void m59116tN() {
        if (TextUtils.isEmpty(this.YFl)) {
            return;
        }
        if (!this.YFl.startsWith("local://")) {
            AlY.YFl().m56469Sg().YFl(this.NjR, this.YFl, (ImageView) this.f63561wN);
        } else {
            ((C6845wN) this.f63561wN).YFl(com.bytedance.adsdk.ugeno.DSW.AlY.YFl(this.f63523Sg, this.YFl.replace("local://", "")), false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: wN */
    private ImageView.ScaleType m59117wN(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    b3 = 0;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    b3 = 1;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    b3 = 2;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    b3 = 3;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    b3 = 4;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    b3 = 5;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    b3 = 6;
                }
                break;
        }
        switch (b3) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        m59116tN();
        ((C6845wN) this.f63561wN).setScaleType(this.Gnp);
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public C6845wN AlY() {
        C6845wN c6845wN = new C6845wN(this.f63523Sg);
        this.f63561wN = c6845wN;
        return c6845wN;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        super.YFl(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        if (str.equals("scaleType")) {
            this.Gnp = m59117wN(str2);
        } else if (str.equals("src")) {
            this.YFl = str2;
        }
    }
}
