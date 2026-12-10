package com.bytedance.adsdk.ugeno.NjR.p099Sg;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.NjR.Sg.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C5853Sg extends com.bytedance.adsdk.ugeno.p103Sg.YFl<com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl> {
    private com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl Gnp;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.NjR.Sg.Sg$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    public static class YFl extends com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl {

        /* JADX INFO: renamed from: Ne */
        protected int f63475Ne = -1;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:4:0x000e  */
        /* JADX INFO: renamed from: Sg */
        private int m56505Sg(String str) {
            str.hashCode();
            switch (str) {
                case "bottom":
                    return 80;
                case "center":
                    return 17;
                case "center_vertical":
                    return 16;
                case "top":
                    return 48;
                case "left":
                    return 3;
                case "right":
                    return 5;
                case "center_horizontal":
                    return 1;
                default:
                    return -1;
            }
        }

        private int YFl(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) {
                return -1;
            }
            int iM56505Sg = 0;
            for (String str2 : strArrSplit) {
                iM56505Sg |= m56505Sg(str2);
            }
            return iM56505Sg;
        }

        @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl
        /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
        public FrameLayout.LayoutParams YFl() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.YFl, (int) this.f63573Sg);
            layoutParams.leftMargin = (int) this.AlY;
            layoutParams.rightMargin = (int) this.f63580wN;
            layoutParams.topMargin = (int) this.f63579vc;
            layoutParams.bottomMargin = (int) this.DSW;
            layoutParams.gravity = this.f63475Ne;
            return layoutParams;
        }

        @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl
        public void YFl(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.YFl(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.f63475Ne = YFl(str2);
            }
        }
    }

    public C5853Sg(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        this.Gnp.setEventMap(this.SVa);
        super.mo56466Sg();
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: ZU, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl AlY() {
        com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl yFl = new com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl(this.f63523Sg);
        this.Gnp = yFl;
        yFl.YFl(this);
        return this.Gnp;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl
    /* JADX INFO: renamed from: tN */
    public com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl mo56504tN() {
        return new YFl();
    }
}
