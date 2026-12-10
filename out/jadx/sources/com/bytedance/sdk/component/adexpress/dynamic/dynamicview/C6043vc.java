package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.AlY.C5976nc;
import com.bytedance.sdk.component.adexpress.AlY.C5978vc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6002nc;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p124vc.C6077GA;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.InterfaceC6199nc;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc */
/* JADX INFO: loaded from: classes4.dex */
public class C6043vc extends AbstractC6044wN {
    private static String aIu = "";

    /* JADX INFO: renamed from: Ne */
    private ImageView f64335Ne;

    /* JADX INFO: renamed from: Sg */
    private Runnable f64336Sg;
    private Runnable YFl;

    /* JADX INFO: renamed from: qO */
    protected com.bytedance.sdk.component.adexpress.dynamic.p120tN.NjR f64337qO;
    private volatile boolean wXo;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc$Sg */
    /* JADX INFO: loaded from: classes11.dex */
    private static class Sg implements com.bytedance.sdk.component.p138wN.rkt<Bitmap> {

        /* JADX INFO: renamed from: Sg */
        private final WeakReference<AbstractC6044wN> f64341Sg;
        private final WeakReference<View> YFl;

        public Sg(View view, AbstractC6044wN abstractC6044wN) {
            this.YFl = new WeakReference<>(view);
            this.f64341Sg = new WeakReference<>(abstractC6044wN);
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(int i3, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
            Bitmap bitmapMo57732Sg;
            AbstractC6044wN abstractC6044wN;
            View view = this.YFl.get();
            if (view == null || (bitmapMo57732Sg = interfaceC6197eT.mo57732Sg()) == null || interfaceC6197eT.mo57733tN() == null || (abstractC6044wN = this.f64341Sg.get()) == null) {
                return;
            }
            view.setBackground(abstractC6044wN.YFl(bitmapMo57732Sg));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc$YFl */
    /* JADX INFO: loaded from: classes7.dex */
    private static class YFl implements com.bytedance.sdk.component.p138wN.rkt<Bitmap> {

        /* JADX INFO: renamed from: Sg */
        private final WeakReference<DynamicRootView> f64342Sg;
        private final WeakReference<View> YFl;

        /* JADX INFO: renamed from: tN */
        private final com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH f64343tN;

        public YFl(View view, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
            this.YFl = new WeakReference<>(view);
            this.f64342Sg = new WeakReference<>(dynamicRootView);
            this.f64343tN = qsh;
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(int i3, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
            View view = this.YFl.get();
            if (!com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                DynamicRootView dynamicRootView = this.f64342Sg.get();
                if (dynamicRootView == null) {
                    return;
                }
                if ("open_ad".equals(dynamicRootView.getRenderRequest().AlY()) || "splash_ad".equals(dynamicRootView.getRenderRequest().AlY())) {
                    view.setBackground(new BitmapDrawable(interfaceC6197eT.mo57732Sg()));
                    return;
                } else {
                    view.setBackground(new BitmapDrawable(interfaceC6197eT.mo57732Sg()));
                    return;
                }
            }
            if (view == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(interfaceC6197eT.mo57732Sg()));
            com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh = this.f64343tN;
            if (qsh == null || qsh.m57167nc() == null || 6 != this.f64343tN.m57167nc().YFl() || view.getBackground() == null) {
                return;
            }
            view.getBackground().setAutoMirrored(true);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc$tN */
    /* JADX INFO: loaded from: classes9.dex */
    private static class tN implements com.bytedance.sdk.component.p138wN.qsH {

        /* JADX INFO: renamed from: Sg */
        private final int f64344Sg;
        private final WeakReference<Context> YFl;

        public tN(Context context, int i3) {
            this.YFl = new WeakReference<>(context);
            this.f64344Sg = i3;
        }

        @Override // com.bytedance.sdk.component.p138wN.qsH
        public Bitmap YFl(Bitmap bitmap) {
            Context context = this.YFl.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.AlY.YFl.YFl(context, bitmap, this.f64344Sg);
            }
            return null;
        }
    }

    public C6043vc(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.wXo = true;
        setTag(Integer.valueOf(getClickArea()));
        String strM57288Sg = qsh.m57167nc().m57288Sg();
        if ("logo-union".equals(strM57288Sg)) {
            dynamicRootView.setLogoUnionHeight(this.qsH - ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(context, this.YoT.m57096Sg() + this.YoT.YFl())));
        } else if ("scoreCountWithIcon".equals(strM57288Sg)) {
            dynamicRootView.setScoreCountWithIcon(this.qsH - ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(context, this.YoT.m57096Sg() + this.YoT.YFl())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public Drawable m57313Sg(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String string = "";
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                if (jSONArray.getString(i3).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i3));
                } else if (jSONArray.getString(i3).endsWith("deg")) {
                    string = jSONArray.getString(i3);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                iArr[i4] = com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW.YFl(((String) arrayList.get(i4)).substring(0, 7));
            }
            GradientDrawable gradientDrawableYFl = YFl(YFl(string), iArr);
            gradientDrawableYFl.setShape(0);
            gradientDrawableYFl.setCornerRadius(com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57088EH()));
            return gradientDrawableYFl;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String YFl(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return YFl(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return YFl((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private void YFl() {
        if (this.wXo) {
            int iM57086Bh = this.YoT.m57086Bh();
            int iDGX = this.YoT.dGX();
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc.6
                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = C6043vc.this.pDU;
                    if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                        C6043vc c6043vc = C6043vc.this;
                        C6043vc c6043vc2 = C6043vc.this;
                        c6043vc.f64337qO = new com.bytedance.sdk.component.adexpress.dynamic.p120tN.NjR(c6043vc2.f64349eT, c6043vc2, c6043vc2.YoT);
                    } else {
                        C5982GA renderRequest = C6043vc.this.pDU.getRenderRequest();
                        C6002nc c6002nc = new C6002nc();
                        c6002nc.YFl(renderRequest.m56941EH());
                        c6002nc.m57149Sg(renderRequest.rkt());
                        c6002nc.m57152tN(renderRequest.m56947lG());
                        c6002nc.YFl(renderRequest.Wwa());
                        c6002nc.m57150Sg(renderRequest.m56949qO());
                        c6002nc.m57153tN(renderRequest.aIu());
                        c6002nc.AlY(renderRequest.wXo());
                        c6002nc.m57156wN(renderRequest.m56943Ne());
                        C6043vc c6043vc3 = C6043vc.this;
                        C6043vc c6043vc4 = C6043vc.this;
                        c6043vc3.f64337qO = new com.bytedance.sdk.component.adexpress.dynamic.p120tN.NjR(c6043vc4.f64349eT, c6043vc4, c6043vc4.YoT, c6002nc, renderRequest);
                    }
                    C6043vc c6043vc5 = C6043vc.this;
                    c6043vc5.m57315Sg(c6043vc5.f64337qO);
                    if (C6043vc.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) C6043vc.this.getParent()).setClipChildren(false);
                    }
                    C6043vc.this.setClipChildren(false);
                    C6043vc.this.f64337qO.setTag(2);
                    C6043vc c6043vc6 = C6043vc.this;
                    c6043vc6.YFl((ViewGroup) c6043vc6);
                    C6043vc c6043vc7 = C6043vc.this;
                    c6043vc7.addView(c6043vc7.f64337qO, new FrameLayout.LayoutParams(-1, -1));
                    C6043vc.this.f64337qO.m57323tN();
                }
            };
            this.YFl = runnable;
            postDelayed(runnable, ((long) iM57086Bh) * 1000);
            if (this.YoT.m57093Ld() || iDGX >= Integer.MAX_VALUE || iM57086Bh >= iDGX) {
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc.7
                @Override // java.lang.Runnable
                public void run() {
                    C6043vc c6043vc = C6043vc.this;
                    if (c6043vc.f64337qO != null) {
                        c6043vc.wXo = false;
                        C6043vc.this.f64337qO.AlY();
                        C6043vc.this.f64337qO.setVisibility(4);
                        C6043vc c6043vc2 = C6043vc.this;
                        c6043vc2.removeView(c6043vc2.f64337qO);
                    }
                }
            };
            this.f64336Sg = runnable2;
            postDelayed(runnable2, ((long) iDGX) * 1000);
        }
    }

    private void YFl(double d3, final View view) {
        if (d3 > 0.0d) {
            com.bytedance.sdk.component.utils.DSW.m57468Sg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C6043vc.this.f64347GA.m57167nc().m57294wN().m57217ZS() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    C6043vc.this.setVisibility(0);
                }
            }, (long) (d3 * 1000.0d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            if (viewGroup.getChildAt(i3) instanceof com.bytedance.sdk.component.adexpress.dynamic.p120tN.NjR) {
                viewGroup.removeViewAt(i3);
            }
        }
    }

    private static void YFl(InterfaceC6199nc interfaceC6199nc) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            interfaceC6199nc.YFl(Bitmap.Config.ARGB_8888);
        }
    }

    private void YFl(InterfaceC6199nc interfaceC6199nc, final View view) {
        interfaceC6199nc.YFl(new com.bytedance.sdk.component.p138wN.rkt<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc.3
            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(int i3, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
                DynamicRootView dynamicRootView = C6043vc.this.pDU;
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().AlY()) && !"splash_ad".equals(C6043vc.this.pDU.getRenderRequest().AlY())) {
                    view.setBackground(new BitmapDrawable(interfaceC6197eT.mo57732Sg()));
                } else {
                    if (!com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                        view.setBackground(new BitmapDrawable(interfaceC6197eT.mo57732Sg()));
                        return;
                    }
                    view.setBackground(new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YFl(interfaceC6197eT.mo57732Sg(), ((Wwa) C6043vc.this.pDU.getChildAt(0)).YFl));
                }
            }
        });
    }

    private static String getBuildModel() {
        try {
            aIu = com.bytedance.sdk.component.utils.wXo.YFl();
        } catch (Throwable unused) {
            aIu = Build.MODEL;
        }
        if (TextUtils.isEmpty(aIu)) {
            aIu = Build.MODEL;
        }
        return aIu;
    }

    public boolean NjR() {
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject jSONObjectOptJSONObject;
        View view = this.f64346EH;
        final View view2 = view;
        if (view == null) {
            view2 = this;
        }
        setContentDescription(this.f64347GA.YFl(this.YoT.m57091Ga()));
        String strM57119rE = this.YoT.m57119rE();
        String strM56945bZ = null;
        String strYFl = (TextUtils.isEmpty(strM57119rE) || (dynamicRootView = this.pDU) == null || dynamicRootView.getRenderRequest() == null || this.pDU.getRenderRequest().m56950tN() == null || (jSONObjectOptJSONObject = this.pDU.getRenderRequest().m56950tN().optJSONObject("creative")) == null) ? null : YFl(jSONObjectOptJSONObject.opt(strM57119rE));
        if (TextUtils.isEmpty(strYFl)) {
            strYFl = this.YoT.wXo();
        }
        if (this.YoT.aIu()) {
            com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57050wN().YFl(this.YoT.f64173Sg).mo57738tN(2).YFl(new tN(this.f64349eT, this.YoT.m57118qO())).YFl(new Sg(view2, this));
        } else if (!TextUtils.isEmpty(strYFl)) {
            if (!strYFl.startsWith("http:") && !strYFl.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.pDU;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    strM56945bZ = this.pDU.getRenderRequest().m56945bZ();
                }
                strYFl = com.bytedance.sdk.component.adexpress.dynamic.p122wN.NjR.m57330Sg(strYFl, strM56945bZ);
            }
            InterfaceC6199nc interfaceC6199ncMo57738tN = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57050wN().YFl(strYFl).mo57738tN(2);
            YFl(interfaceC6199ncMo57738tN);
            if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                interfaceC6199ncMo57738tN.YFl(new YFl(view2, this.pDU, this.f64347GA));
            } else if ((view2 instanceof FrameLayout) && TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "vessel")) {
                if (C5976nc.m56893Sg(strYFl)) {
                    this.f64335Ne = new C6077GA(this.f64349eT);
                } else {
                    this.f64335Ne = new ImageView(this.f64349eT);
                }
                ((FrameLayout) view2).addView(this.f64335Ne, new FrameLayout.LayoutParams(-1, -1));
                interfaceC6199ncMo57738tN.mo57738tN(3).YFl(new com.bytedance.sdk.component.p138wN.rkt() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc.1
                    @Override // com.bytedance.sdk.component.p138wN.rkt
                    public void YFl(int i3, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.p138wN.rkt
                    public void YFl(InterfaceC6197eT interfaceC6197eT) {
                        Object objMo57732Sg = interfaceC6197eT.mo57732Sg();
                        if (objMo57732Sg instanceof byte[]) {
                            C6043vc c6043vc = C6043vc.this;
                            C5978vc.m56898Sg(C6043vc.this.f64335Ne, (byte[]) objMo57732Sg, c6043vc.DSW, c6043vc.qsH);
                        }
                    }
                });
            } else {
                YFl(interfaceC6199ncMo57738tN, view2);
            }
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view2.setBackground(backgroundDrawable);
        }
        if (this.YoT.Cfr() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C6043vc.this.YoT.Sco() > 0) {
                            C6043vc c6043vc = C6043vc.this;
                            Drawable drawableM57313Sg = c6043vc.m57313Sg(c6043vc.pDU.getBgMaterialCenterCalcColor().get(Integer.valueOf(C6043vc.this.YoT.Sco())));
                            if (drawableM57313Sg == null) {
                                C6043vc c6043vc2 = C6043vc.this;
                                drawableM57313Sg = c6043vc2.YFl(true, c6043vc2.pDU.getBgMaterialCenterCalcColor().get(Integer.valueOf(C6043vc.this.YoT.Sco())));
                            }
                            if (drawableM57313Sg != null) {
                                view2.setBackground(drawableM57313Sg);
                                return;
                            }
                            View view3 = view2;
                            C6043vc c6043vc3 = C6043vc.this;
                            view3.setBackground(c6043vc3.YFl(true, c6043vc3.pDU.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.YoT.Cfr() * 1000.0d));
        }
        View view3 = this.f64346EH;
        if (view3 != null) {
            view3.setPadding((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57120tN()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57096Sg()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.AlY()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.YFl()));
        }
        if (this.rkt || this.YoT.pDU() > 0.0d) {
            setShouldInvisible(true);
            view2.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.DSW, this.qsH);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        View view = this.f64346EH;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        double dAIu = this.f64347GA.m57167nc().m57294wN().aIu();
        if (dAIu < 90.0d && dAIu > 0.0d) {
            com.bytedance.sdk.component.utils.DSW.m57468Sg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vc.4
                @Override // java.lang.Runnable
                public void run() {
                    C6043vc.this.setVisibility(8);
                }
            }, (long) (dAIu * 1000.0d));
        }
        YFl(this.f64347GA.m57167nc().m57294wN().m57255qO(), view2);
        if (!TextUtils.isEmpty(this.YoT.BPI())) {
            YFl();
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.YFl);
            removeCallbacks(this.f64336Sg);
        } catch (Exception unused) {
        }
    }
}
