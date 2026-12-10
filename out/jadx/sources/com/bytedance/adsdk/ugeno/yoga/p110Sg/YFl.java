package com.bytedance.adsdk.ugeno.yoga.p110Sg;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.AlY;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.adsdk.ugeno.yoga.DSW;
import com.bytedance.adsdk.ugeno.yoga.EnumC5900EH;
import com.bytedance.adsdk.ugeno.yoga.EnumC5902Sg;
import com.bytedance.adsdk.ugeno.yoga.EnumC5908vc;
import com.bytedance.adsdk.ugeno.yoga.EnumC5909wN;
import com.bytedance.adsdk.ugeno.yoga.YoT;
import com.bytedance.adsdk.ugeno.yoga.qsH;
import com.bytedance.adsdk.ugeno.yoga.rkt;

/* JADX INFO: loaded from: classes.dex */
public class YFl extends com.bytedance.adsdk.ugeno.p103Sg.YFl<qsH> {
    private EnumC5902Sg ECi;
    private DSW Gmi;
    private EnumC5908vc Gnp;
    private YoT VJb;

    /* JADX INFO: renamed from: dU */
    private EnumC5902Sg f63797dU;

    /* JADX INFO: renamed from: ni */
    private rkt f63798ni;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.Sg.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C28270YFl extends com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl {
        public int Cfr;

        /* JADX INFO: renamed from: GS */
        private boolean f63800GS;
        private boolean Sco;

        /* JADX INFO: renamed from: UI */
        private boolean f63803UI;
        public int dXO;

        /* JADX INFO: renamed from: hQ */
        public int f63806hQ;

        /* JADX INFO: renamed from: lu */
        private boolean f63807lu;

        /* JADX INFO: renamed from: mB */
        private boolean f63808mB;

        /* JADX INFO: renamed from: mn */
        public float f63809mn;

        /* JADX INFO: renamed from: pq */
        public int f63810pq;

        /* JADX INFO: renamed from: zB */
        private boolean f63811zB;

        /* JADX INFO: renamed from: Ne */
        public int f63802Ne = 1;
        public float VOe = 0.0f;

        /* JADX INFO: renamed from: bZ */
        public float f63805bZ = 1.0f;
        public int UZM = EnumC5902Sg.AUTO.YFl();

        /* JADX INFO: renamed from: YI */
        public float f63804YI = -1.0f;

        /* JADX INFO: renamed from: Ga */
        public int f63801Ga = EnumC5900EH.RELATIVE.YFl();

        @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl
        /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
        public qsH.YFl YFl() {
            qsH.YFl yFl = new qsH.YFl((int) this.YFl, (int) this.f63573Sg);
            yFl.YoT((int) (this.f63575lG ? this.AlY : this.f63578tN));
            yFl.pDU((int) (this.Wwa ? this.f63580wN : this.f63578tN));
            yFl.m56712eT((int) (this.f63577qO ? this.f63579vc : this.f63578tN));
            yFl.m56710GA((int) (this.aIu ? this.DSW : this.f63578tN));
            yFl.YFl(this.f63802Ne);
            yFl.m56716wN(this.UZM);
            yFl.m56711Sg(this.VOe);
            yFl.m56714tN(this.f63805bZ);
            if (this.f63811zB) {
                yFl.AlY(this.f63804YI);
            }
            yFl.m56715vc(this.f63801Ga);
            if (this.Sco) {
                yFl.DSW(this.dXO);
            }
            if (this.f63800GS) {
                yFl.NjR(this.Cfr);
            }
            if (this.f63807lu) {
                yFl.qsH(this.f63806hQ);
            }
            if (this.f63808mB) {
                yFl.m56713nc(this.f63810pq);
            }
            if (this.f63803UI && m56691tN()) {
                float f3 = this.f63809mn;
                if (f3 > 0.0f) {
                    yFl.m56709EH(f3);
                }
            }
            return yFl;
        }

        @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl
        public void YFl(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.YFl(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasis":
                    this.f63811zB = true;
                    this.f63804YI = C5843tN.YFl(str2, -1.0f);
                    break;
                case "bottom":
                    this.f63800GS = true;
                    this.Cfr = (int) com.bytedance.adsdk.ugeno.DSW.qsH.YFl(context, C5843tN.YFl(str2, 0));
                    break;
                case "top":
                    this.Sco = true;
                    this.dXO = (int) com.bytedance.adsdk.ugeno.DSW.qsH.YFl(context, C5843tN.YFl(str2, 0));
                    break;
                case "left":
                    this.f63807lu = true;
                    this.f63806hQ = (int) com.bytedance.adsdk.ugeno.DSW.qsH.YFl(context, C5843tN.YFl(str2, 0));
                    break;
                case "order":
                    this.f63802Ne = C5843tN.YFl(str2, 1);
                    break;
                case "ratio":
                    this.f63803UI = true;
                    this.f63809mn = C5843tN.YFl(str2, 0.0f);
                    break;
                case "right":
                    this.f63808mB = true;
                    this.f63810pq = (int) com.bytedance.adsdk.ugeno.DSW.qsH.YFl(context, C5843tN.YFl(str2, 0));
                    break;
                case "position":
                    this.f63801Ga = EnumC5900EH.YFl(str2).YFl();
                    break;
                case "flexShrink":
                    this.f63805bZ = C5843tN.YFl(str2, 1.0f);
                    break;
                case "flexGrow":
                    this.VOe = C5843tN.YFl(str2, 0.0f);
                    break;
                case "alignSelf":
                    this.UZM = EnumC5902Sg.YFl(str2).YFl();
                    break;
            }
        }

        /* JADX INFO: renamed from: tN */
        public boolean m56691tN() {
            float f3 = this.YFl;
            if (f3 == -1.0f && this.f63573Sg == -1.0f) {
                return false;
            }
            return f3 == -2.0f || this.f63573Sg == -2.0f;
        }

        @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl
        public String toString() {
            return "LayoutParams{mOrder=" + this.f63802Ne + ", mFlexGrow=" + this.VOe + ", mFlexShrink=" + this.f63805bZ + ", mAlignSelf=" + this.UZM + ", mFlexBasis=" + this.f63804YI + ", mPosition=" + this.f63801Ga + ", mTop=" + this.dXO + ", mBottom=" + this.Cfr + ", mLeft=" + this.f63806hQ + ", mRight=" + this.f63810pq + '}';
        }
    }

    public YFl(Context context) {
        super(context);
        this.Gnp = EnumC5908vc.ROW;
        this.f63798ni = rkt.NO_WRAP;
        this.Gmi = DSW.FLEX_START;
        EnumC5902Sg enumC5902Sg = EnumC5902Sg.STRETCH;
        this.f63797dU = enumC5902Sg;
        this.ECi = enumC5902Sg;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl
    /* JADX INFO: renamed from: BPI, reason: merged with bridge method [inline-methods] */
    public C28270YFl mo56504tN() {
        return new C28270YFl();
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        this.VJb.YFl(this.Gnp);
        this.VJb.YFl(this.f63798ni);
        this.VJb.YFl(this.Gmi);
        this.VJb.YFl(this.f63797dU);
        this.VJb.mo56700tN(this.ECi);
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    protected void YFl(Drawable drawable) {
        ImageView.ScaleType scaleType;
        ImageView imageView = new ImageView(this.f63523Sg);
        imageView.setImageDrawable(drawable);
        if (!this.f63524UI || (scaleType = this.f63512GS) == ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            imageView.setScaleType(scaleType);
        }
        qsH.YFl yFl = new qsH.YFl(-1, -1);
        yFl.m56715vc(EnumC5900EH.ABSOLUTE.YFl());
        T t2 = this.f63561wN;
        if (t2 instanceof qsH) {
            ((qsH) t2).addView(imageView, 0, yFl);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        super.YFl(abstractViewOnTouchListenerC5858Sg);
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, ViewGroup.LayoutParams layoutParams) {
        if (abstractViewOnTouchListenerC5858Sg == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.p103Sg.YFl) this).YFl.add(abstractViewOnTouchListenerC5858Sg);
        View viewNjR = abstractViewOnTouchListenerC5858Sg.NjR();
        if (viewNjR != null) {
            ((qsH) this.f63561wN).addView(viewNjR, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        super.YFl(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.f63797dU = EnumC5902Sg.YFl(str2);
                break;
            case "flexDirection":
                this.Gnp = EnumC5908vc.YFl(str2);
                break;
            case "alignContent":
                this.ECi = EnumC5902Sg.YFl(str2);
                break;
            case "flexWrap":
                this.f63798ni = rkt.YFl(str2);
                break;
            case "justifyContent":
                this.Gmi = DSW.YFl(str2);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: ZU, reason: merged with bridge method [inline-methods] */
    public qsH AlY() {
        qsH qsh = new qsH(this.f63523Sg);
        qsh.YFl(this);
        this.VJb = qsh.getYogaNode();
        return qsh;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: bZ */
    protected void mo56533bZ() {
        ImageView.ScaleType scaleType;
        if (this.f63548mB) {
            AlY.YFl().m56469Sg().YFl(this.NjR, this.Sco, new com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl() { // from class: com.bytedance.adsdk.ugeno.yoga.Sg.YFl.1
                @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl
                public void YFl(Bitmap bitmap) {
                    final Bitmap bitmapYFl;
                    if (bitmap == null || (bitmapYFl = com.bytedance.adsdk.ugeno.DSW.qsH.YFl(((AbstractViewOnTouchListenerC5858Sg) YFl.this).f63523Sg, bitmap, (int) ((AbstractViewOnTouchListenerC5858Sg) YFl.this).f63547lu)) == null) {
                        return;
                    }
                    com.bytedance.adsdk.ugeno.DSW.qsH.YFl(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.Sg.YFl.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            YFl.this.YFl(new BitmapDrawable(bitmapYFl));
                        }
                    });
                }
            });
            return;
        }
        ImageView imageView = new ImageView(this.f63523Sg);
        AlY.YFl().m56469Sg().YFl(this.NjR, this.Sco, imageView, this.f63561wN.getWidth(), this.f63561wN.getHeight());
        if (!this.f63524UI || (scaleType = this.f63512GS) == ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            imageView.setScaleType(scaleType);
        }
        qsH.YFl yFl = new qsH.YFl(-1, -1);
        yFl.m56715vc(EnumC5900EH.ABSOLUTE.YFl());
        T t2 = this.f63561wN;
        if (t2 instanceof qsH) {
            ((qsH) t2).addView(imageView, 0, yFl);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: eT */
    protected void mo56534eT() {
        float f3 = this.Cfr ? this.UZM : this.f63532bZ;
        float f4 = this.f63538hQ ? this.f63528YI : this.f63532bZ;
        float f5 = this.f63554pq ? this.f63513Ga : this.f63532bZ;
        float f6 = this.f63549mn ? this.dXO : this.f63532bZ;
        this.VJb.mo56696Sg(EnumC5909wN.LEFT, f3);
        this.VJb.mo56696Sg(EnumC5909wN.RIGHT, f4);
        this.VJb.mo56696Sg(EnumC5909wN.TOP, f5);
        this.VJb.mo56696Sg(EnumC5909wN.BOTTOM, f6);
    }
}
