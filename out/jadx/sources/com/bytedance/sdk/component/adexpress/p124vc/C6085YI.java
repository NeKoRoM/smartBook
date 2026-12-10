package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.p085Sg.C5767vc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6002nc;
import com.bytedance.sdk.component.utils.aIu;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.YI */
/* JADX INFO: loaded from: classes13.dex */
public class C6085YI extends LinearLayout {
    private YFl AlY;
    private C6002nc DSW;

    /* JADX INFO: renamed from: Sg */
    private aIu f64490Sg;
    private TextView YFl;

    /* JADX INFO: renamed from: tN */
    private TextView f64491tN;

    /* JADX INFO: renamed from: vc */
    private C5767vc f64492vc;

    /* JADX INFO: renamed from: wN */
    private LinearLayout f64493wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.YI$YFl */
    /* JADX INFO: loaded from: classes8.dex */
    public interface YFl {
    }

    public C6085YI(Context context, View view, C6002nc c6002nc) {
        super(context);
        this.DSW = c6002nc;
        YFl(context, view);
    }

    private void YFl(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.f64493wN = (LinearLayout) findViewById(2097610722);
        this.YFl = (TextView) findViewById(2097610719);
        this.f64491tN = (TextView) findViewById(2097610718);
        C5767vc c5767vc = (C5767vc) findViewById(2097610706);
        this.f64492vc = c5767vc;
        c5767vc.setAnimation("lottie_json/twist_multi_angle.json");
        this.f64492vc.setImageAssetsFolder("images/");
        this.f64492vc.YFl(true);
    }

    public void YFl() {
        postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.YI.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6085YI.this.f64492vc.YFl();
                } catch (Throwable unused) {
                }
            }
        }, 500L);
    }

    public TextView getTopTextView() {
        return this.YFl;
    }

    public LinearLayout getWriggleLayout() {
        return this.f64493wN;
    }

    public View getWriggleProgressIv() {
        return this.f64492vc;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.f64490Sg == null) {
                this.f64490Sg = new aIu(getContext().getApplicationContext(), 2);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.vc.YI.2
            };
            C6002nc c6002nc = this.DSW;
            if (c6002nc != null) {
                c6002nc.m57151tN();
                this.DSW.m57155wN();
                this.DSW.m57154vc();
                this.DSW.qsH();
            }
            this.f64490Sg.onResume();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            C5767vc c5767vc = this.f64492vc;
            if (c5767vc != null) {
                c5767vc.m56404wN();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        aIu aiu = this.f64490Sg;
        if (aiu == null || !z2) {
            return;
        }
        aiu.onResume();
    }

    public void setOnShakeViewListener(YFl yFl) {
        this.AlY = yFl;
    }

    public void setShakeText(String str) {
        this.f64491tN.setText(str);
    }
}
