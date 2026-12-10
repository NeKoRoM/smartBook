package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.C6716lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.UZM;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.eT */
/* JADX INFO: loaded from: classes13.dex */
public class C6453eT extends C6824tN {
    private Runnable AlY;
    private int DSW;

    /* JADX INFO: renamed from: Sg */
    private int f65608Sg;
    protected C6455nc YFl;

    /* JADX INFO: renamed from: tN */
    private long f65609tN;

    /* JADX INFO: renamed from: vc */
    private com.bytedance.sdk.openadsdk.core.p176wN.AlY f65610vc;

    /* JADX INFO: renamed from: wN */
    private Runnable f65611wN;

    public C6453eT(@NonNull Context context) {
        super(context);
        this.f65609tN = 10L;
        this.DSW = 1;
        m58260tN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58259Sg(int i3) {
        C6455nc c6455nc = this.YFl;
        if (c6455nc != null) {
            c6455nc.YFl(i3);
        }
        if (i3 == 100) {
            m58262Sg();
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m58260tN() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    /* JADX INFO: renamed from: tN */
    private void m58261tN(int i3) {
        if (this.DSW != i3) {
            this.DSW = i3;
            com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = this.f65610vc;
            if (alY != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) alY.getLayoutParams();
                if (this.DSW == 1) {
                    marginLayoutParams.width = C6957GS.m60090tN(getContext(), 64.0f);
                    marginLayoutParams.height = C6957GS.m60090tN(getContext(), 24.0f);
                    marginLayoutParams.bottomMargin = C6957GS.m60090tN(getContext(), 60.0f);
                } else {
                    marginLayoutParams.width = C6957GS.m60090tN(getContext(), 41.0f);
                    marginLayoutParams.height = C6957GS.m60090tN(getContext(), 15.0f);
                    marginLayoutParams.bottomMargin = C6957GS.m60090tN(getContext(), 24.0f);
                }
                this.f65610vc.setLayoutParams(marginLayoutParams);
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58262Sg() {
        this.f65608Sg = 0;
        C6455nc c6455nc = this.YFl;
        if (c6455nc != null) {
            removeView(c6455nc.YFl);
            this.YFl.AlY();
        }
        setVisibility(8);
        this.YFl = null;
        Runnable runnable = this.AlY;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f65611wN;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.f65611wN = null;
        this.AlY = null;
    }

    public void YFl() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.eT.2
            @Override // java.lang.Runnable
            public void run() {
                C6453eT c6453eT = C6453eT.this;
                if (c6453eT.YFl != null) {
                    c6453eT.setVisibility(0);
                }
            }
        });
        if (this.AlY == null) {
            this.AlY = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.eT.3
                @Override // java.lang.Runnable
                public void run() {
                    C6453eT.this.m58262Sg();
                }
            };
        }
        postDelayed(this.AlY, this.f65609tN * 1000);
    }

    public void YFl(int i3) {
        if (i3 == 100 || Math.abs(i3 - this.f65608Sg) >= 7) {
            this.f65608Sg = i3;
            if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
                m58259Sg(this.f65608Sg);
                return;
            }
            if (this.f65611wN == null) {
                this.f65611wN = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.eT.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C6453eT c6453eT = C6453eT.this;
                        c6453eT.m58259Sg(c6453eT.f65608Sg);
                    }
                };
            }
            post(this.f65611wN);
        }
    }

    public void YFl(final Wwa wwa) {
        C6716lG c6716lGNjR;
        if (wwa != null && (c6716lGNjR = wwa.NjR()) != null) {
            this.f65609tN = c6716lGNjR.YFl();
        }
        C6455nc c6455nc = new C6455nc(getContext());
        this.YFl = c6455nc;
        View viewYFl = c6455nc.YFl();
        if (viewYFl.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewYFl.getParent()).removeView(viewYFl);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        viewYFl.setLayoutParams(layoutParams);
        if (wwa != null) {
            boolean zMo59311iY = wwa.mo59311iY();
            C6839lG c6839lGM58268Sg = this.YFl.m58268Sg();
            if (c6839lGM58268Sg != null) {
                if (zMo59311iY) {
                    c6839lGM58268Sg.setVisibility(8);
                } else {
                    C6709EH c6709ehDGX = (wwa.dGX() == null || TextUtils.isEmpty(wwa.dGX().YFl())) ? null : wwa.dGX();
                    if (c6709ehDGX == null || TextUtils.isEmpty(c6709ehDGX.YFl())) {
                        c6839lGM58268Sg.setVisibility(8);
                    } else {
                        try {
                            com.bytedance.sdk.openadsdk.NjR.AlY.YFl(c6709ehDGX).YFl(new C6277Sg(wwa, c6709ehDGX.YFl(), new UZM(c6839lGM58268Sg)));
                        } catch (Throwable unused) {
                            c6839lGM58268Sg.setVisibility(8);
                        }
                    }
                }
            }
            com.bytedance.sdk.openadsdk.core.p176wN.qsH qshM58269tN = this.YFl.m58269tN();
            if (qshM58269tN != null) {
                if (zMo59311iY) {
                    qshM58269tN.setText("Loading");
                } else if (TextUtils.isEmpty(wwa.Hjb())) {
                    qshM58269tN.setVisibility(8);
                } else {
                    qshM58269tN.setText(wwa.Hjb());
                }
            }
        }
        addView(viewYFl);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(getContext());
        this.f65610vc = alY;
        alY.setImageDrawable(C6133qO.m57505tN(getContext(), "tt_ad_logo_big"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C6957GS.m60090tN(getContext(), 64.0f), C6957GS.m60090tN(getContext(), 24.0f));
        layoutParams2.bottomMargin = C6957GS.m60090tN(getContext(), 60.0f);
        layoutParams2.gravity = 81;
        this.f65610vc.setLayoutParams(layoutParams2);
        addView(this.f65610vc);
        this.f65610vc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.eT.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Context context = C6453eT.this.getContext();
                Wwa wwa2 = wwa;
                TTWebsiteActivity.YFl(context, wwa2, Sco.YFl(wwa2));
            }
        });
        m58261tN(getResources().getConfiguration().orientation);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m58261tN(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.AlY;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.AlY = null;
        }
    }
}
