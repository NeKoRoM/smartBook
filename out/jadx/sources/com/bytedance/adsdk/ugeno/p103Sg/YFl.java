package com.bytedance.adsdk.ugeno.p103Sg;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class YFl<E extends ViewGroup> extends AbstractViewOnTouchListenerC5858Sg {
    protected List<AbstractViewOnTouchListenerC5858Sg<View>> YFl;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.Sg.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes5.dex */
    public static class C28263YFl {
        protected float AlY;
        protected float DSW;

        /* JADX INFO: renamed from: EH */
        protected boolean f63571EH;

        /* JADX INFO: renamed from: GA */
        protected boolean f63572GA;
        protected float NjR;
        protected boolean Wwa;
        protected float YoT;
        protected boolean aIu;

        /* JADX INFO: renamed from: eT */
        protected float f63574eT;

        /* JADX INFO: renamed from: lG */
        protected boolean f63575lG;

        /* JADX INFO: renamed from: nc */
        protected float f63576nc;
        protected boolean pDU;

        /* JADX INFO: renamed from: qO */
        protected boolean f63577qO;
        protected float qsH;
        protected boolean rkt;

        /* JADX INFO: renamed from: tN */
        protected float f63578tN;

        /* JADX INFO: renamed from: vc */
        protected float f63579vc;

        /* JADX INFO: renamed from: wN */
        protected float f63580wN;
        protected ViewGroup.LayoutParams wXo;
        protected float YFl = -2.0f;

        /* JADX INFO: renamed from: Sg */
        protected float f63573Sg = -2.0f;

        public ViewGroup.LayoutParams YFl() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.YFl, (int) this.f63573Sg);
            marginLayoutParams.leftMargin = (int) (this.f63575lG ? this.AlY : this.f63578tN);
            marginLayoutParams.rightMargin = (int) (this.Wwa ? this.f63580wN : this.f63578tN);
            marginLayoutParams.topMargin = (int) (this.f63577qO ? this.f63579vc : this.f63578tN);
            marginLayoutParams.bottomMargin = (int) (this.aIu ? this.DSW : this.f63578tN);
            return marginLayoutParams;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public void YFl(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            str.hashCode();
            byte b3 = -1;
            switch (str.hashCode()) {
                case -1501175880:
                    if (str.equals("paddingLeft")) {
                        b3 = 0;
                    }
                    break;
                case -1221029593:
                    if (str.equals("height")) {
                        b3 = 1;
                    }
                    break;
                case -1081309778:
                    if (str.equals("margin")) {
                        b3 = 2;
                    }
                    break;
                case -1044792121:
                    if (str.equals("marginTop")) {
                        b3 = 3;
                    }
                    break;
                case -806339567:
                    if (str.equals("padding")) {
                        b3 = 4;
                    }
                    break;
                case -289173127:
                    if (str.equals("marginBottom")) {
                        b3 = 5;
                    }
                    break;
                case 90130308:
                    if (str.equals("paddingTop")) {
                        b3 = 6;
                    }
                    break;
                case 113126854:
                    if (str.equals("width")) {
                        b3 = 7;
                    }
                    break;
                case 202355100:
                    if (str.equals("paddingBottom")) {
                        b3 = 8;
                    }
                    break;
                case 713848971:
                    if (str.equals("paddingRight")) {
                        b3 = 9;
                    }
                    break;
                case 975087886:
                    if (str.equals("marginRight")) {
                        b3 = 10;
                    }
                    break;
                case 1970934485:
                    if (str.equals("marginLeft")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    this.NjR = qsH.YFl(context, str2);
                    this.f63572GA = true;
                    break;
                case 1:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.f63573Sg = -1.0f;
                    } else if (!TextUtils.equals(str2, "wrap_content")) {
                        this.f63573Sg = qsH.YFl(context, str2);
                    } else {
                        this.f63573Sg = -2.0f;
                    }
                    break;
                case 2:
                    this.f63578tN = qsH.YFl(context, str2);
                    break;
                case 3:
                    this.f63579vc = qsH.YFl(context, str2);
                    this.f63577qO = true;
                    break;
                case 4:
                    this.qsH = qsH.YFl(context, str2);
                    break;
                case 5:
                    this.DSW = qsH.YFl(context, str2);
                    this.aIu = true;
                    break;
                case 6:
                    this.f63576nc = qsH.YFl(context, str2);
                    this.f63571EH = true;
                    break;
                case 7:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.YFl = -1.0f;
                    } else if (!TextUtils.equals(str2, "wrap_content")) {
                        this.YFl = qsH.YFl(context, str2);
                    } else {
                        this.YFl = -2.0f;
                    }
                    break;
                case 8:
                    this.YoT = qsH.YFl(context, str2);
                    this.rkt = true;
                    break;
                case 9:
                    this.f63574eT = qsH.YFl(context, str2);
                    this.pDU = true;
                    break;
                case 10:
                    this.f63580wN = qsH.YFl(context, str2);
                    this.Wwa = true;
                    break;
                case 11:
                    this.AlY = qsH.YFl(context, str2);
                    this.f63575lG = true;
                    break;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.YFl + ", mHeight=" + this.f63573Sg + ", mMargin=" + this.f63578tN + ", mMarginLeft=" + this.AlY + ", mMarginRight=" + this.f63580wN + ", mMarginTop=" + this.f63579vc + ", mMarginBottom=" + this.DSW + ", mParams=" + this.wXo + '}';
        }
    }

    public YFl(Context context) {
        this(context, null);
    }

    public YFl(Context context, YFl yFl) {
        super(context, yFl);
        this.YFl = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public AbstractViewOnTouchListenerC5858Sg YFl(String str) {
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.f63536eT)) {
            return this;
        }
        for (AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg : this.YFl) {
            if (abstractViewOnTouchListenerC5858Sg != null && (abstractViewOnTouchListenerC5858SgM56526Sg = abstractViewOnTouchListenerC5858Sg.m56526Sg(str)) != 0) {
                return abstractViewOnTouchListenerC5858SgM56526Sg;
            }
        }
        return null;
    }

    public List<AbstractViewOnTouchListenerC5858Sg<View>> YFl() {
        return this.YFl;
    }

    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        if (abstractViewOnTouchListenerC5858Sg == null) {
            return;
        }
        this.YFl.add(abstractViewOnTouchListenerC5858Sg);
        View viewNjR = abstractViewOnTouchListenerC5858Sg.NjR();
        if (viewNjR != null) {
            ((ViewGroup) this.f63561wN).addView(viewNjR);
        }
    }

    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, ViewGroup.LayoutParams layoutParams) {
        if (abstractViewOnTouchListenerC5858Sg == null) {
            return;
        }
        this.YFl.add(abstractViewOnTouchListenerC5858Sg);
        View viewNjR = abstractViewOnTouchListenerC5858Sg.NjR();
        if (viewNjR != null) {
            ((ViewGroup) this.f63561wN).addView(viewNjR, layoutParams);
        }
    }

    /* JADX INFO: renamed from: tN */
    public C28263YFl mo56504tN() {
        return new C28263YFl();
    }
}
