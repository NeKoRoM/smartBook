package com.applovin.impl;

import android.app.Activity;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.adview.C4159l;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.v9 */
/* JADX INFO: loaded from: classes7.dex */
public class C5198v9 extends AbstractC4751n9 {
    public C5198v9(AbstractC4963b abstractC4963b, Activity activity, C5018j c5018j) {
        super(abstractC4963b, activity, c5018j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m53134a(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // com.applovin.impl.AbstractC4751n9
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo50220a(View view) {
        super.mo50220a(view);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009d  */
    /* JADX WARN: Code duplicated, block: B:20:0x010c  */
    /* JADX WARN: Code duplicated, block: B:23:0x012c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0142  */
    /* JADX WARN: Code duplicated, block: B:27:0x014a  */
    /* JADX WARN: Code duplicated, block: B:28:0x014e  */
    /* JADX WARN: Code duplicated, block: B:31:0x015d  */
    /* JADX WARN: Code duplicated, block: B:33:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:37:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:40:0x0214  */
    /* JADX WARN: Code duplicated, block: B:42:0x021e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0261  */
    /* JADX WARN: Code duplicated, block: B:48:0x026c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0272  */
    /* JADX INFO: renamed from: a */
    public void m53139a(ImageView imageView, C4149g c4149g, final C4159l c4159l, C4778o c4778o, ProgressBar progressBar, C4423h3 c4423h3, View view, AppLovinAdView appLovinAdView, C4157k c4157k, ImageView imageView2, ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams;
        C4186aq c4186aq;
        int i3;
        int i4;
        C4885qq c4885qqM51773k0;
        if (this.f56878c.m51785r0() == AbstractC4963b.e.TOP) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2, 48);
        } else {
            if (this.f56878c.m51785r0() != AbstractC4963b.e.BOTTOM) {
                if (this.f56878c.m51785r0() == AbstractC4963b.e.LEFT) {
                    layoutParams = new FrameLayout.LayoutParams(-2, -1, 3);
                } else {
                    layoutParams = this.f56878c.m51785r0() == AbstractC4963b.e.RIGHT ? new FrameLayout.LayoutParams(-2, -1, 5) : this.f56880e;
                }
                appLovinAdView.setLayoutParams(this.f56880e);
                this.f56879d.addView(appLovinAdView);
                View view2 = new View(this.f56877b);
                view2.setLayoutParams(this.f56880e);
                view2.setBackgroundColor(Color.argb(254, 0, 0, 0));
                view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.p70
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view3, MotionEvent motionEvent) {
                        return C5198v9.m53134a(view3, motionEvent);
                    }
                });
                this.f56879d.addView(view2);
                view.setLayoutParams(layoutParams);
                this.f56879d.addView(view);
                if (c4159l != null) {
                    c4885qqM51773k0 = this.f56878c.m51773k0();
                    LinearLayout linearLayout = new LinearLayout(this.f56877b);
                    linearLayout.setOrientation(1);
                    linearLayout.setWeightSum(100.0f);
                    linearLayout.setGravity(c4885qqM51773k0.m50907e());
                    ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    LinearLayout linearLayout2 = new LinearLayout(this.f56877b);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setWeightSum(100.0f);
                    linearLayout2.setGravity(c4885qqM51773k0.m50907e());
                    ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, 0, c4885qqM51773k0.m50908f());
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -1, c4885qqM51773k0.m50911i());
                    int iDpToPx = AppLovinSdkUtils.dpToPx(this.f56877b, c4885qqM51773k0.m50909g());
                    layoutParams4.setMargins(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
                    linearLayout2.addView(c4159l, layoutParams4);
                    linearLayout.addView(linearLayout2, layoutParams3);
                    this.f56879d.addView(linearLayout, layoutParams2);
                    if (c4885qqM51773k0.m50903a() > 0.0f) {
                        c4159l.setVisibility(4);
                        long jM54258c = AbstractC5325yp.m54258c(c4885qqM51773k0.m50903a());
                        final long jM50904b = c4885qqM51773k0.m50904b();
                        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.q70
                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC5363zq.m54537a(c4159l, jM50904b, (Runnable) null);
                            }
                        }, jM54258c);
                    }
                    if (c4885qqM51773k0.m50905c() > 0.0f) {
                        long jM54258c2 = AbstractC5325yp.m54258c(c4885qqM51773k0.m50905c());
                        final long jM50906d = c4885qqM51773k0.m50906d();
                        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.r70
                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC5363zq.m54543b(c4159l, jM50906d, null);
                            }
                        }, jM54258c2);
                    }
                }
                if (c4149g != null) {
                    if (this.f56878c.m51705I0()) {
                        i3 = 48;
                        i4 = 3;
                    } else {
                        i3 = 48;
                        i4 = 5;
                    }
                    m50222a(this.f56878c.m51774l(), i3 | i4, c4149g);
                }
                if (imageView != null) {
                    int iDpToPx2 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f59033q2)).intValue());
                    FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iDpToPx2, iDpToPx2, ((Integer) this.f56876a.m52027a(C5097sj.f59049s2)).intValue());
                    int iDpToPx3 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f59041r2)).intValue());
                    layoutParams5.setMargins(iDpToPx3, iDpToPx3, iDpToPx3, iDpToPx3);
                    this.f56879d.addView(imageView, layoutParams5);
                }
                if (c4778o != null) {
                    this.f56879d.addView(c4778o, this.f56880e);
                }
                if (c4423h3 != null) {
                    int iDpToPx4 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f58893Y1)).intValue());
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(iDpToPx4, iDpToPx4, ((Integer) this.f56876a.m52027a(C5097sj.f58886X1)).intValue());
                    int iDpToPx5 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f58879W1)).intValue());
                    layoutParams6.setMargins(iDpToPx5, iDpToPx5, iDpToPx5, iDpToPx5);
                    this.f56879d.addView(c4423h3, layoutParams6);
                }
                if (progressBar != null) {
                    FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, 20, 80);
                    layoutParams7.setMargins(0, 0, 0, ((Integer) this.f56876a.m52027a(C5097sj.f59073v2)).intValue());
                    this.f56879d.addView(progressBar, layoutParams7);
                }
                if (imageView2 != null) {
                    c4186aq = (C4186aq) this.f56878c;
                    if (c4186aq.m46274x1()) {
                        int iDpToPx6 = AppLovinSdkUtils.dpToPx(this.f56877b, c4186aq.m46268r1().m48353g());
                        int iDpToPx7 = AppLovinSdkUtils.dpToPx(this.f56877b, c4186aq.m46268r1().m48350d());
                        int iDpToPx8 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f58819N4)).intValue());
                        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(iDpToPx6, iDpToPx7, 83);
                        layoutParams8.setMargins(iDpToPx8, iDpToPx8, iDpToPx8, iDpToPx8);
                        this.f56879d.addView(imageView2, layoutParams8);
                    }
                }
                if (c4157k != null) {
                    this.f56879d.addView(c4157k, this.f56880e);
                }
                if (viewGroup != null) {
                    viewGroup.addView(this.f56879d);
                } else {
                    this.f56877b.setContentView(this.f56879d);
                }
            }
            layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        }
        appLovinAdView.setLayoutParams(this.f56880e);
        this.f56879d.addView(appLovinAdView);
        View view3 = new View(this.f56877b);
        view3.setLayoutParams(this.f56880e);
        view3.setBackgroundColor(Color.argb(254, 0, 0, 0));
        view3.setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.p70
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                return C5198v9.m53134a(view4, motionEvent);
            }
        });
        this.f56879d.addView(view3);
        view.setLayoutParams(layoutParams);
        this.f56879d.addView(view);
        if (c4159l != null) {
            c4885qqM51773k0 = this.f56878c.m51773k0();
            LinearLayout linearLayout3 = new LinearLayout(this.f56877b);
            linearLayout3.setOrientation(1);
            linearLayout3.setWeightSum(100.0f);
            linearLayout3.setGravity(c4885qqM51773k0.m50907e());
            ViewGroup.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
            LinearLayout linearLayout4 = new LinearLayout(this.f56877b);
            linearLayout4.setOrientation(0);
            linearLayout4.setWeightSum(100.0f);
            linearLayout4.setGravity(c4885qqM51773k0.m50907e());
            ViewGroup.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, 0, c4885qqM51773k0.m50908f());
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, -1, c4885qqM51773k0.m50911i());
            int iDpToPx9 = AppLovinSdkUtils.dpToPx(this.f56877b, c4885qqM51773k0.m50909g());
            layoutParams11.setMargins(iDpToPx9, iDpToPx9, iDpToPx9, iDpToPx9);
            linearLayout4.addView(c4159l, layoutParams11);
            linearLayout3.addView(linearLayout4, layoutParams10);
            this.f56879d.addView(linearLayout3, layoutParams9);
            if (c4885qqM51773k0.m50903a() > 0.0f) {
                c4159l.setVisibility(4);
                long jM54258c3 = AbstractC5325yp.m54258c(c4885qqM51773k0.m50903a());
                final long jM50904b2 = c4885qqM51773k0.m50904b();
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.q70
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC5363zq.m54537a(c4159l, jM50904b2, (Runnable) null);
                    }
                }, jM54258c3);
            }
            if (c4885qqM51773k0.m50905c() > 0.0f) {
                long jM54258c4 = AbstractC5325yp.m54258c(c4885qqM51773k0.m50905c());
                final long jM50906d2 = c4885qqM51773k0.m50906d();
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.r70
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC5363zq.m54543b(c4159l, jM50906d2, null);
                    }
                }, jM54258c4);
            }
        }
        if (c4149g != null) {
            if (this.f56878c.m51705I0()) {
                i3 = 48;
                i4 = 3;
            } else {
                i3 = 48;
                i4 = 5;
            }
            m50222a(this.f56878c.m51774l(), i3 | i4, c4149g);
        }
        if (imageView != null) {
            int iDpToPx10 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f59033q2)).intValue());
            FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams(iDpToPx10, iDpToPx10, ((Integer) this.f56876a.m52027a(C5097sj.f59049s2)).intValue());
            int iDpToPx11 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f59041r2)).intValue());
            layoutParams12.setMargins(iDpToPx11, iDpToPx11, iDpToPx11, iDpToPx11);
            this.f56879d.addView(imageView, layoutParams12);
        }
        if (c4778o != null) {
            this.f56879d.addView(c4778o, this.f56880e);
        }
        if (c4423h3 != null) {
            int iDpToPx12 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f58893Y1)).intValue());
            FrameLayout.LayoutParams layoutParams13 = new FrameLayout.LayoutParams(iDpToPx12, iDpToPx12, ((Integer) this.f56876a.m52027a(C5097sj.f58886X1)).intValue());
            int iDpToPx13 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f58879W1)).intValue());
            layoutParams13.setMargins(iDpToPx13, iDpToPx13, iDpToPx13, iDpToPx13);
            this.f56879d.addView(c4423h3, layoutParams13);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams14 = new FrameLayout.LayoutParams(-1, 20, 80);
            layoutParams14.setMargins(0, 0, 0, ((Integer) this.f56876a.m52027a(C5097sj.f59073v2)).intValue());
            this.f56879d.addView(progressBar, layoutParams14);
        }
        if (imageView2 != null) {
            c4186aq = (C4186aq) this.f56878c;
            if (c4186aq.m46274x1()) {
                int iDpToPx14 = AppLovinSdkUtils.dpToPx(this.f56877b, c4186aq.m46268r1().m48353g());
                int iDpToPx15 = AppLovinSdkUtils.dpToPx(this.f56877b, c4186aq.m46268r1().m48350d());
                int iDpToPx16 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f58819N4)).intValue());
                FrameLayout.LayoutParams layoutParams15 = new FrameLayout.LayoutParams(iDpToPx14, iDpToPx15, 83);
                layoutParams15.setMargins(iDpToPx16, iDpToPx16, iDpToPx16, iDpToPx16);
                this.f56879d.addView(imageView2, layoutParams15);
            }
        }
        if (c4157k != null) {
            this.f56879d.addView(c4157k, this.f56880e);
        }
        if (viewGroup != null) {
            viewGroup.addView(this.f56879d);
        } else {
            this.f56877b.setContentView(this.f56879d);
        }
    }

    @Override // com.applovin.impl.AbstractC4751n9
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo50221a(C4149g c4149g) {
        super.mo50221a(c4149g);
    }

    /* JADX INFO: renamed from: a */
    public void m53140a(C4149g c4149g, C4157k c4157k, View view, ProgressBar progressBar) {
        if (view != null) {
            view.setVisibility(0);
        }
        AbstractC4309e0.m47408a(this.f56879d, view);
        if (c4149g != null) {
            m50222a(this.f56878c.m51774l(), (this.f56878c.m51691A0() ? 3 : 5) | 48, c4149g);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 20, ((Boolean) this.f56876a.m52027a(C5097sj.f58747D2)).booleanValue() ? 80 : 48);
            layoutParams.setMargins(0, 0, 0, ((Integer) this.f56876a.m52027a(C5097sj.f58754E2)).intValue());
            this.f56879d.addView(progressBar, layoutParams);
        }
        if (c4157k != null) {
            this.f56879d.addView(c4157k, this.f56880e);
        }
    }
}
