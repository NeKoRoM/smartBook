package com.mbridge.msdk.video.module;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import com.mbridge.msdk.video.module.p334a.p335a.C17371e;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MBridgeClickCTAView extends MBridgeClickCTAViewDiff {
    public InterfaceC17302a ctaClickCallBack;

    /* JADX INFO: renamed from: m */
    private ViewGroup f126306m;

    /* JADX INFO: renamed from: n */
    private ImageView f126307n;

    /* JADX INFO: renamed from: o */
    private TextView f126308o;

    /* JADX INFO: renamed from: p */
    private TextView f126309p;

    /* JADX INFO: renamed from: q */
    private String f126310q;

    /* JADX INFO: renamed from: r */
    private float f126311r;

    /* JADX INFO: renamed from: s */
    private float f126312s;

    /* JADX INFO: renamed from: t */
    private int f126313t;

    /* JADX INFO: renamed from: u */
    private ObjectAnimator f126314u;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeClickCTAView$a */
    /* JADX INFO: loaded from: classes8.dex */
    public interface InterfaceC17302a {
        void ctaClick();
    }

    public MBridgeClickCTAView(Context context) {
        super(context);
    }

    public MBridgeClickCTAView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m115311a() {
        ImageView imageView = this.f126307n;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m115313b(MBridgeClickCTAView mBridgeClickCTAView) {
        JSONObject jSONObject;
        JSONException e3;
        CampaignEx campaignEx = mBridgeClickCTAView.f126295b;
        if (campaignEx != null && campaignEx.isDynamicView()) {
            try {
                CampaignEx.C16376c rewardTemplateMode = mBridgeClickCTAView.f126295b.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.m112256f() + "";
                }
                C16466i.m112824a(C16315c.m112030m().m111984c(), "cta_click", mBridgeClickCTAView.f126295b.getCampaignUnitId(), mBridgeClickCTAView.f126295b.isBidCampaign(), mBridgeClickCTAView.f126295b.getRequestId(), mBridgeClickCTAView.f126295b.getRequestIdNotice(), mBridgeClickCTAView.f126295b.getId(), str);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(C16393a.f123086j, mBridgeClickCTAView.m115307a(0));
            } catch (JSONException e5) {
                e3 = e5;
                e3.printStackTrace();
            }
        } catch (JSONException e6) {
            jSONObject = null;
            e3 = e6;
        }
        mBridgeClickCTAView.f126295b.setTriggerClickSource(1);
        mBridgeClickCTAView.f126295b.setClickTempSource(1);
        mBridgeClickCTAView.notifyListener.mo115024a(105, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m115314b() {
        this.f126306m = (ViewGroup) findViewById(findID("mbridge_viewgroup_ctaroot"));
        this.f126307n = (ImageView) findViewById(findID("mbridge_iv_appicon"));
        this.f126308o = (TextView) findViewById(findID("mbridge_tv_title"));
        TextView textView = (TextView) findViewById(findID("mbridge_tv_install"));
        this.ctaTv = textView;
        return isNotNULL(this.f126306m, this.f126307n, this.f126308o, textView);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* JADX INFO: renamed from: c */
    protected final void mo115308c() {
        super.mo115308c();
        if (this.f126298e) {
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.2
                    @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                    protected final void onNoDoubleClick(View view) {
                        MBridgeClickCTAView mBridgeClickCTAView = MBridgeClickCTAView.this;
                        InterfaceC17302a interfaceC17302a = mBridgeClickCTAView.ctaClickCallBack;
                        if (interfaceC17302a != null) {
                            interfaceC17302a.ctaClick();
                        } else {
                            MBridgeClickCTAView.m115313b(mBridgeClickCTAView);
                        }
                    }
                });
            }
            this.ctaTv.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.3
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view) {
                    MBridgeClickCTAView mBridgeClickCTAView = MBridgeClickCTAView.this;
                    InterfaceC17302a interfaceC17302a = mBridgeClickCTAView.ctaClickCallBack;
                    if (interfaceC17302a != null) {
                        interfaceC17302a.ctaClick();
                    } else {
                        MBridgeClickCTAView.m115313b(mBridgeClickCTAView);
                    }
                }
            });
            ImageView imageView = this.f126307n;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                    }
                });
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeClickCTAViewDiff, com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ObjectAnimator objectAnimator = this.f126314u;
        if (objectAnimator != null) {
            try {
                objectAnimator.start();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.f126314u;
        if (objectAnimator != null) {
            try {
                objectAnimator.cancel();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f126311r = motionEvent.getRawX();
        this.f126312s = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.f126313t = configuration.orientation;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeClickCTAViewDiff
    public void preLoadData(C17503b c17503b) {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx != null) {
            if (campaignEx.isDynamicView()) {
                C17249b.m115109a().m115110a(new C17276c().m115276b(this, this.f126295b), new InterfaceC17262h() { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.1
                    @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
                    public final void viewInflaterFail(EnumC17253a enumC17253a) {
                        C16489af.m112967b(MBridgeBaseView.TAG, "errorMsg:" + enumC17253a.m115168b());
                    }

                    @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
                    public final void viewInflaterSuccess(C17247a c17247a) {
                        if (c17247a != null) {
                            this.addView(c17247a.m115103a());
                            MBridgeClickCTAView mBridgeClickCTAView = MBridgeClickCTAView.this;
                            mBridgeClickCTAView.f126298e = mBridgeClickCTAView.m115314b();
                            MBridgeClickCTAView mBridgeClickCTAView2 = MBridgeClickCTAView.this;
                            mBridgeClickCTAView2.f126309p = (TextView) mBridgeClickCTAView2.findViewById(mBridgeClickCTAView2.findID("mbridge_tv_desc"));
                            MBridgeClickCTAView.this.mo115308c();
                        }
                    }
                });
            } else {
                int iFindLayout = findLayout("mbridge_reward_clickable_cta");
                if (iFindLayout >= 0) {
                    this.f126296c.inflate(iFindLayout, this);
                    this.f126298e = m115314b();
                    mo115308c();
                    setWrapContent();
                }
            }
            if (this.f126298e) {
                if (C16299b.m111872a()) {
                    setChinaCTAData();
                }
                this.ctaTv.setText(this.f126295b.getAdCall());
                if (TextUtils.isEmpty(this.f126295b.getIconUrl())) {
                    m115311a();
                } else {
                    C16404b.m112516a(this.f126294a.getApplicationContext()).m112518a(this.f126295b.getIconUrl(), new C17371e(this.f126307n, this.f126295b, this.f126310q) { // from class: com.mbridge.msdk.video.module.MBridgeClickCTAView.5
                        @Override // com.mbridge.msdk.video.module.p334a.p335a.C17371e, com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                        public final void onFailedLoad(String str, String str2) {
                            super.onFailedLoad(str, str2);
                            MBridgeClickCTAView.this.m115311a();
                        }
                    });
                }
                if (this.f126308o != null && !TextUtils.isEmpty(this.f126295b.getAppName())) {
                    this.f126308o.setText(this.f126295b.getAppName());
                }
                if (this.f126309p == null || TextUtils.isEmpty(this.f126295b.getAppDesc())) {
                    return;
                }
                this.f126309p.setText(this.f126295b.getAppDesc());
            }
        }
    }

    public void setCtaClickCallBack(InterfaceC17302a interfaceC17302a) {
        this.ctaClickCallBack = interfaceC17302a;
    }

    public void setObjectAnimator(ObjectAnimator objectAnimator) {
        this.f126314u = objectAnimator;
    }

    public void setUnitId(String str) {
        this.f126310q = str;
    }
}
