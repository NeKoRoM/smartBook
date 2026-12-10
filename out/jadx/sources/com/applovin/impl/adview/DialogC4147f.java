package com.applovin.impl.adview;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.applovin.impl.C5097sj;
import com.applovin.impl.InterfaceC4939s6;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.adview.f */
/* JADX INFO: loaded from: classes4.dex */
class DialogC4147f extends Dialog implements InterfaceC4939s6 {

    /* JADX INFO: renamed from: a */
    private final Activity f53010a;

    /* JADX INFO: renamed from: b */
    private final C5018j f53011b;

    /* JADX INFO: renamed from: c */
    private final C5030n f53012c;

    /* JADX INFO: renamed from: d */
    private final C4139b f53013d;

    /* JADX INFO: renamed from: f */
    private final C4961a f53014f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f53015g;

    /* JADX INFO: renamed from: h */
    private AbstractC4145e f53016h;

    /* JADX INFO: renamed from: com.applovin.impl.adview.f$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            DialogC4147f.this.f53016h.setClickable(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    DialogC4147f(C4961a c4961a, C4139b c4139b, Activity activity, C5018j c5018j) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        if (c4961a == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (c4139b == null) {
            throw new IllegalArgumentException("No main view specified");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.f53011b = c5018j;
        this.f53012c = c5018j.m52003I();
        this.f53010a = activity;
        this.f53013d = c4139b;
        this.f53014f = c4961a;
        requestWindowFeature(1);
        setCancelable(false);
    }

    /* JADX INFO: renamed from: a */
    private int m45998a(int i3) {
        return AppLovinSdkUtils.dpToPx(this.f53010a, i3);
    }

    /* JADX INFO: renamed from: a */
    private void m46000a() {
        this.f53013d.m45978a("javascript:al_onCloseTapped();");
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m46001a(View view) {
        m46000a();
    }

    /* JADX INFO: renamed from: a */
    private void m46002a(AbstractC4145e.a aVar) {
        if (this.f53016h != null) {
            if (C5030n.m52216a()) {
                this.f53012c.m52234k("ExpandedAdDialog", "Attempting to create duplicate close button");
                return;
            }
            return;
        }
        AbstractC4145e abstractC4145eM45994a = AbstractC4145e.m45994a(aVar, this.f53010a);
        this.f53016h = abstractC4145eM45994a;
        abstractC4145eM45994a.setVisibility(8);
        this.f53016h.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53021b.m46001a(view);
            }
        });
        this.f53016h.setClickable(false);
        int iM45998a = m45998a(((Integer) this.f53011b.m52027a(C5097sj.f58774H1)).intValue());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM45998a, iM45998a);
        layoutParams.addRule(10);
        C5018j c5018j = this.f53011b;
        C5097sj c5097sj = C5097sj.f58795K1;
        layoutParams.addRule(((Boolean) c5018j.m52027a(c5097sj)).booleanValue() ? 9 : 11);
        this.f53016h.mo45995a(iM45998a);
        int iM45998a2 = m45998a(((Integer) this.f53011b.m52027a(C5097sj.f58788J1)).intValue());
        int iM45998a3 = m45998a(((Integer) this.f53011b.m52027a(C5097sj.f58781I1)).intValue());
        layoutParams.setMargins(iM45998a3, iM45998a2, iM45998a3, 0);
        this.f53015g.addView(this.f53016h, layoutParams);
        this.f53016h.bringToFront();
        int iM45998a4 = m45998a(((Integer) this.f53011b.m52027a(C5097sj.f58802L1)).intValue());
        View view = new View(this.f53010a);
        view.setBackgroundColor(0);
        int i3 = iM45998a + iM45998a4;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i3, i3);
        layoutParams2.addRule(10);
        layoutParams2.addRule(((Boolean) this.f53011b.m52027a(c5097sj)).booleanValue() ? 9 : 11);
        layoutParams2.setMargins(iM45998a3 - m45998a(5), iM45998a2 - m45998a(5), iM45998a3 - m45998a(5), 0);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f53024b.m46003b(view2);
            }
        });
        this.f53015g.addView(view, layoutParams2);
        view.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m46003b(View view) {
        if (this.f53016h.isClickable()) {
            this.f53016h.performClick();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m46006d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.f53013d.setLayoutParams(layoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(this.f53010a);
        this.f53015g = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f53015g.setBackgroundColor(-1157627904);
        this.f53015g.addView(this.f53013d);
        if (!this.f53014f.m51625r1()) {
            m46002a(this.f53014f.m51619k1());
            m46012g();
        }
        setContentView(this.f53015g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m46008e() {
        this.f53015g.removeView(this.f53013d);
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m46010f() {
        try {
            if (this.f53016h == null) {
                m46000a();
            }
            this.f53016h.setVisibility(0);
            this.f53016h.bringToFront();
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new a());
            this.f53016h.startAnimation(alphaAnimation);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f53012c.m52228a("ExpandedAdDialog", "Unable to fade in close button", th);
            }
            m46000a();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m46012g() {
        this.f53010a.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f53029b.m46010f();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public C4961a m46013b() {
        return this.f53014f;
    }

    /* JADX INFO: renamed from: c */
    public C4139b m46014c() {
        return this.f53013d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface, com.applovin.impl.InterfaceC4939s6
    public void dismiss() {
        this.f53010a.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f53032b.m46008e();
            }
        });
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f53013d.m45978a("javascript:al_onBackPressed();");
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m46006d();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        try {
            Window window = getWindow();
            if (window != null) {
                window.setFlags(this.f53010a.getWindow().getAttributes().flags, this.f53010a.getWindow().getAttributes().flags);
                window.addFlags(16777216);
            } else if (C5030n.m52216a()) {
                this.f53012c.m52230b("ExpandedAdDialog", "Unable to turn on hardware acceleration - window is null");
            }
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f53012c.m52228a("ExpandedAdDialog", "Setting window flags failed.", th);
            }
        }
    }
}
