package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5848a;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5849b;
import com.bytedance.sdk.component.adexpress.AlY.C5976nc;
import com.bytedance.sdk.component.adexpress.AlY.C5978vc;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.C6022Sg;
import com.bytedance.sdk.component.adexpress.p124vc.C6077GA;
import com.bytedance.sdk.component.adexpress.p124vc.C6090nc;
import com.bytedance.sdk.component.p138wN.InterfaceC6189EH;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.InterfaceC6199nc;
import com.bytedance.sdk.component.utils.C6133qO;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eT */
/* JADX INFO: loaded from: classes6.dex */
public class C6035eT extends C6043vc {
    private String YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eT$Sg */
    /* JADX INFO: loaded from: classes8.dex */
    private static class Sg implements com.bytedance.sdk.component.p138wN.rkt<Bitmap> {

        /* JADX INFO: renamed from: Sg */
        private Resources f64322Sg;
        private WeakReference<View> YFl;

        public Sg(View view, Resources resources) {
            this.YFl = new WeakReference<>(view);
            this.f64322Sg = resources;
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(int i3, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
            Bitmap bitmapMo57732Sg;
            View view = this.YFl.get();
            if (view == null || (bitmapMo57732Sg = interfaceC6197eT.mo57732Sg()) == null || interfaceC6197eT.mo57733tN() == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(this.f64322Sg, bitmapMo57732Sg));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eT$YFl */
    /* JADX INFO: loaded from: classes.dex */
    private static class YFl implements com.bytedance.sdk.component.p138wN.qsH {
        private final WeakReference<Context> YFl;

        public YFl(Context context) {
            this.YFl = new WeakReference<>(context);
        }

        @Override // com.bytedance.sdk.component.p138wN.qsH
        public Bitmap YFl(Bitmap bitmap) {
            Context context = this.YFl.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.AlY.YFl.YFl(context, bitmap, 25);
            }
            return null;
        }
    }

    public C6035eT(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        if (!TextUtils.isEmpty(this.YoT.m57087Bn()) && qsh.m57168qO()) {
            C6090nc c6090nc = new C6090nc(context);
            c6090nc.setAnimationsLoop(this.YoT.uGS());
            c6090nc.setImageLottieTosPath(this.YoT.m57087Bn());
            c6090nc.setLottieAppNameMaxLength(this.YoT.DjU());
            c6090nc.setLottieAdTitleMaxLength(this.YoT.m57098UT());
            c6090nc.setLottieAdDescMaxLength(this.YoT.ZLB());
            c6090nc.setData(qsh.aIu());
            this.f64346EH = c6090nc;
        } else if (this.YoT.m57088EH() > 0.0f) {
            com.bytedance.sdk.component.adexpress.p124vc.UZM uzm = new com.bytedance.sdk.component.adexpress.p124vc.UZM(context);
            this.f64346EH = uzm;
            uzm.setXRound((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(context, this.YoT.m57088EH()));
            ((com.bytedance.sdk.component.adexpress.p124vc.UZM) this.f64346EH).setYRound((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(context, this.YoT.m57088EH()));
        } else if (!qsH() && "arrowButton".equals(qsh.m57167nc().m57288Sg())) {
            C6022Sg c6022Sg = new C6022Sg(context);
            c6022Sg.setBrickNativeValue(this.YoT);
            this.f64346EH = c6022Sg;
        } else if (C5976nc.m56893Sg(this.YoT.m57105eT())) {
            this.f64346EH = new C6077GA(context);
        } else {
            this.f64346EH = new ImageView(context);
        }
        this.YFl = getImageKey();
        this.f64346EH.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(qsh.m57167nc().m57288Sg())) {
            if (this.YoT.m57096Sg() > 0 || this.YoT.YFl() > 0) {
                int iMin = Math.min(this.DSW, this.qsH);
                this.DSW = iMin;
                this.qsH = Math.min(iMin, this.qsH);
                this.NjR = (int) (this.NjR + com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(context, this.YoT.m57096Sg() + (this.YoT.YFl() / 2) + 0.5f));
            } else {
                int iMax = Math.max(this.DSW, this.qsH);
                this.DSW = iMax;
                this.qsH = Math.max(iMax, this.qsH);
            }
            this.YoT.YFl(this.DSW / 2);
        }
        addView(this.f64346EH, new FrameLayout.LayoutParams(this.DSW, this.qsH));
    }

    private void YFl(InterfaceC6199nc interfaceC6199nc) {
        interfaceC6199nc.mo57738tN(3).YFl(new com.bytedance.sdk.component.p138wN.rkt() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eT.1
            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(int i3, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(InterfaceC6197eT interfaceC6197eT) {
                Object objMo57732Sg = interfaceC6197eT.mo57732Sg();
                if (objMo57732Sg instanceof byte[]) {
                    C6035eT c6035eT = C6035eT.this;
                    View view = c6035eT.f64346EH;
                    if (view instanceof ImageView) {
                        C5978vc.m56898Sg((ImageView) view, (byte[]) objMo57732Sg, c6035eT.DSW, c6035eT.qsH);
                    }
                }
            }
        });
    }

    private boolean YFl() {
        String strYoT = this.YoT.YoT();
        if (this.YoT.aIu()) {
            return true;
        }
        if (TextUtils.isEmpty(strYoT)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strYoT);
            return Math.abs((((float) this.DSW) / (((float) this.qsH) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private String getImageKey() {
        Map<String, String> mapM56946eT = this.pDU.getRenderRequest().m56946eT();
        if (mapM56946eT == null || mapM56946eT.size() <= 0) {
            return null;
        }
        return mapM56946eT.get(this.YoT.m57105eT());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        if (!TextUtils.isEmpty(this.YoT.m57087Bn())) {
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        if ("arrowButton".equals(this.f64347GA.m57167nc().m57288Sg())) {
            ((ImageView) this.f64346EH).setImageResource(C6133qO.AlY(this.f64349eT, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.f64346EH).getDrawable() != null) {
                ((ImageView) this.f64346EH).getDrawable().setAutoMirrored(true);
            }
            this.f64346EH.setPadding(0, 0, 0, 0);
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.f64346EH.setBackgroundColor(this.YoT.dXO());
        String strM57291tN = this.f64347GA.m57167nc().m57291tN();
        if ("user".equals(strM57291tN)) {
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f64346EH).setColorFilter(this.YoT.DSW());
            ((ImageView) this.f64346EH).setImageDrawable(C6133qO.m57505tN(getContext(), "tt_user"));
            ImageView imageView = (ImageView) this.f64346EH;
            int i3 = this.DSW;
            imageView.setPadding(i3 / 10, this.qsH / 5, i3 / 10, 0);
        } else if (strM57291tN != null && strM57291tN.startsWith("@")) {
            try {
                ((ImageView) this.f64346EH).setImageResource(Integer.parseInt(strM57291tN.substring(1)));
            } catch (Exception unused) {
            }
        }
        InterfaceC6189EH interfaceC6189EHM57050wN = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57050wN();
        String strM57105eT = this.YoT.m57105eT();
        if (!TextUtils.isEmpty(strM57105eT) && !strM57105eT.startsWith("http:") && !strM57105eT.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.pDU;
            strM57105eT = com.bytedance.sdk.component.adexpress.dynamic.p122wN.NjR.m57330Sg(strM57105eT, (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) ? null : this.pDU.getRenderRequest().m56945bZ());
        }
        InterfaceC6199nc interfaceC6199ncYFl = interfaceC6189EHM57050wN.YFl(strM57105eT).YFl(this.YFl);
        String strPDU = this.pDU.getRenderRequest().pDU();
        if (!TextUtils.isEmpty(strPDU)) {
            interfaceC6199ncYFl.mo57737Sg(strPDU);
        }
        if (YFl()) {
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.FIT_CENTER);
            interfaceC6199ncYFl.YFl(Bitmap.Config.ARGB_4444).mo57738tN(2).YFl(new YFl(this.f64349eT)).YFl(new Sg(this.f64346EH, getResources()));
        } else {
            if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                interfaceC6199ncYFl.YFl((ImageView) this.f64346EH);
            }
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.f64346EH instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        if (!com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            YFl(interfaceC6199ncYFl);
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = ((ImageView) this.f64346EH).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !AbstractC5848a.m56489a(drawable)) {
            return;
        }
        AbstractC5849b.m56490a(drawable).start();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = ((ImageView) this.f64346EH).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !AbstractC5848a.m56489a(drawable)) {
            return;
        }
        AbstractC5849b.m56490a(drawable).stop();
    }
}
