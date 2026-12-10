package com.mbridge.msdk.video.dynview.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.moffer.C17286a;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17256b;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17257c;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import com.mbridge.msdk.video.module.MBridgeBaseView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.p315bt.module.p318b.C17244f;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class MBridgeOrderCampView extends MBridgeBaseView {

    /* JADX INFO: renamed from: m */
    private MBridgeOrderCampView f126267m;

    /* JADX INFO: renamed from: n */
    private List<CampaignEx> f126268n;

    /* JADX INFO: renamed from: o */
    private int f126269o;

    /* JADX INFO: renamed from: p */
    private int f126270p;

    /* JADX INFO: renamed from: q */
    private int f126271q;

    /* JADX INFO: renamed from: r */
    private int f126272r;

    /* JADX INFO: renamed from: s */
    private String f126273s;

    /* JADX INFO: renamed from: t */
    private FeedBackButton f126274t;

    /* JADX INFO: renamed from: u */
    private ImageView f126275u;

    /* JADX INFO: renamed from: v */
    private boolean f126276v;

    /* JADX INFO: renamed from: w */
    private InterfaceC17257c f126277w;

    /* JADX INFO: renamed from: x */
    private InterfaceC17256b f126278x;

    /* JADX INFO: renamed from: y */
    private boolean f126279y;

    public MBridgeOrderCampView(Context context) {
        super(context);
        this.f126276v = false;
        this.f126277w = new InterfaceC17257c() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.1
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17257c
            /* JADX INFO: renamed from: a */
            public final void mo115174a() {
                MBridgeOrderCampView.m115296a(MBridgeOrderCampView.this);
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17257c
            /* JADX INFO: renamed from: a */
            public final void mo115175a(CampaignEx campaignEx, int i3) {
                if (campaignEx != null) {
                    try {
                        MBridgeOrderCampView.this.setCampaign(campaignEx);
                        campaignEx.setClickTempSource(2);
                        campaignEx.setTriggerClickSource(2);
                        MBridgeOrderCampView.m115297a(MBridgeOrderCampView.this, campaignEx, 0, i3);
                    } catch (Exception e3) {
                        C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                    }
                }
            }
        };
        this.f126279y = false;
    }

    public MBridgeOrderCampView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126276v = false;
        this.f126277w = new InterfaceC17257c() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.1
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17257c
            /* JADX INFO: renamed from: a */
            public final void mo115174a() {
                MBridgeOrderCampView.m115296a(MBridgeOrderCampView.this);
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17257c
            /* JADX INFO: renamed from: a */
            public final void mo115175a(CampaignEx campaignEx, int i3) {
                if (campaignEx != null) {
                    try {
                        MBridgeOrderCampView.this.setCampaign(campaignEx);
                        campaignEx.setClickTempSource(2);
                        campaignEx.setTriggerClickSource(2);
                        MBridgeOrderCampView.m115297a(MBridgeOrderCampView.this, campaignEx, 0, i3);
                    } catch (Exception e3) {
                        C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                    }
                }
            }
        };
        this.f126279y = false;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115296a(MBridgeOrderCampView mBridgeOrderCampView) {
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("type", 2);
            C16457d.m112733a().m112746a("2000152", c16458e);
            C16457d.m112733a().m112741a("2000134", mBridgeOrderCampView.f126295b);
        } catch (Throwable th) {
            C16489af.m112964a(MBridgeBaseView.TAG, th.getMessage());
        }
        try {
            C17286a.m115280a().m115287b();
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
        InterfaceC17366a interfaceC17366a = mBridgeOrderCampView.notifyListener;
        if (interfaceC17366a != null) {
            interfaceC17366a.mo115024a(104, "");
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115297a(MBridgeOrderCampView mBridgeOrderCampView, CampaignEx campaignEx, int i3, int i4) {
        JSONObject jSONObject;
        JSONException e3;
        if (campaignEx != null && campaignEx.isDynamicView()) {
            try {
                CampaignEx.C16376c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.m112256f() + "";
                }
                String str2 = str;
                C16466i.m112824a(C16315c.m112030m().m111984c(), "order_view_click" + str2, campaignEx.getCampaignUnitId(), campaignEx.isBidCampaign(), campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str2);
            } catch (Exception e4) {
                C16489af.m112967b(MBridgeBaseView.TAG, e4.getMessage());
            }
        }
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(C16393a.f123086j, mBridgeOrderCampView.m115307a(i3));
                jSONObject.put("camp_position", i4);
            } catch (JSONException e5) {
                e3 = e5;
                e3.printStackTrace();
            }
        } catch (JSONException e6) {
            jSONObject = null;
            e3 = e6;
        }
        InterfaceC17366a interfaceC17366a = mBridgeOrderCampView.notifyListener;
        if (interfaceC17366a != null) {
            interfaceC17366a.mo115024a(105, jSONObject);
        }
    }

    public void createView(final ViewGroup viewGroup) {
        if (this.f126268n == null) {
            InterfaceC17256b interfaceC17256b = this.f126278x;
            if (interfaceC17256b != null) {
                interfaceC17256b.mo115173b();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("order_view_callback", this.f126277w);
        C17249b.m115109a().m115111a(new C17276c().m115275b(C16315c.m112030m().m111984c(), this.f126268n), new InterfaceC17262h() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.2
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public final void viewInflaterFail(EnumC17253a enumC17253a) {
                try {
                    C17244f.m115101a(C16315c.m112030m().m111984c(), (List<CampaignEx>) MBridgeOrderCampView.this.f126268n, ((CampaignEx) MBridgeOrderCampView.this.f126268n.get(0)).getCampaignUnitId(), enumC17253a.m115168b());
                    if (MBridgeOrderCampView.this.f126278x != null) {
                        MBridgeOrderCampView.this.f126278x.mo115173b();
                    }
                } catch (Exception e3) {
                    C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                }
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public final void viewInflaterSuccess(C17247a c17247a) {
                if (c17247a != null) {
                    try {
                        MBridgeOrderCampView.this.f126267m.addView(c17247a.m115103a());
                        MBridgeOrderCampView.this.f126276v = c17247a.m115108c();
                        viewGroup.removeAllViews();
                        viewGroup.addView(MBridgeOrderCampView.this.f126267m);
                        C17244f.m115100a(C16315c.m112030m().m111984c(), (List<CampaignEx>) MBridgeOrderCampView.this.f126268n, ((CampaignEx) MBridgeOrderCampView.this.f126268n.get(0)).getCampaignUnitId());
                        MBridgeOrderCampView.this.setViewStatus();
                        if (MBridgeOrderCampView.this.f126278x != null) {
                            MBridgeOrderCampView.this.f126278x.mo115172a();
                        }
                    } catch (Exception e3) {
                        C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                    }
                }
            }
        }, map);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        this.f126267m = this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        JSONObject jSONObject;
        JSONException e3;
        super.onAttachedToWindow();
        if (this.f126268n == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f126268n.size(); i3++) {
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("camp_position", i3);
                } catch (JSONException e4) {
                    e3 = e4;
                    e3.printStackTrace();
                }
            } catch (JSONException e5) {
                jSONObject = null;
                e3 = e5;
            }
            InterfaceC17366a interfaceC17366a = this.notifyListener;
            if (interfaceC17366a != null) {
                interfaceC17366a.mo115024a(InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, jSONObject);
            }
        }
    }

    public void setCampOrderViewBuildCallback(InterfaceC17256b interfaceC17256b) {
        this.f126278x = interfaceC17256b;
    }

    public void setCampaignExes(List<CampaignEx> list) {
        this.f126268n = list;
    }

    public void setNotchPadding(int i3, int i4, int i5, int i6) {
        this.f126269o = i3;
        this.f126270p = i4;
        this.f126271q = i5;
        this.f126272r = i6;
        setViewStatus();
    }

    public void setRewarded(boolean z2) {
        this.f126279y = z2;
    }

    public void setViewStatus() {
        MBridgeOrderCampView mBridgeOrderCampView = this.f126267m;
        if (mBridgeOrderCampView == null || !this.f126279y) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) mBridgeOrderCampView.findViewById(filterFindViewId(this.f126276v, "mbridge_native_order_camp_controller"));
        this.f126274t = (FeedBackButton) this.f126267m.findViewById(filterFindViewId(this.f126276v, "mbridge_native_order_camp_feed_btn"));
        this.f126275u = (ImageView) this.f126267m.findViewById(filterFindViewId(this.f126276v, "mbridge_iv_link"));
        if (relativeLayout != null) {
            relativeLayout.setPadding(this.f126269o, this.f126271q, this.f126270p, this.f126272r);
        }
        if (this.f126274t != null) {
            try {
                List<CampaignEx> list = this.f126268n;
                if (list == null || list.get(0) == null) {
                    FeedBackButton feedBackButton = this.f126274t;
                    if (feedBackButton != null) {
                        feedBackButton.setVisibility(8);
                    }
                } else {
                    this.f126273s = this.f126268n.get(0).getCampaignUnitId();
                    this.f126295b = this.f126268n.get(0);
                    C16320b.m112084a().m112096a(this.f126273s + "_2", this.f126295b);
                    if (this.f126274t != null) {
                        if (C16320b.m112084a().m112102b()) {
                            C16320b.m112084a().m112095a(this.f126273s + "_2", new InterfaceC16318a() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.3
                                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                                public final void close() {
                                }

                                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                                public final void showed() {
                                }

                                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                                public final void summit(String str) {
                                }
                            });
                            C16320b.m112084a().m112097a(this.f126273s + "_2", this.f126274t);
                        } else {
                            this.f126274t.setVisibility(8);
                        }
                    }
                }
            } catch (Exception e3) {
                C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
            }
        }
        ImageView imageView = this.f126275u;
        if (imageView == null || imageView == null) {
            return;
        }
        try {
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                this.f126275u.setVisibility(8);
                return;
            }
            final String strM111359j = c16180gM111490b.m111359j();
            if (TextUtils.isEmpty(strM111359j)) {
                this.f126275u.setVisibility(8);
            }
            this.f126275u.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C16191c.m111611f(((MBridgeBaseView) MBridgeOrderCampView.this).f126294a, strM111359j);
                }
            });
        } catch (Exception e4) {
            C16489af.m112967b(MBridgeBaseView.TAG, e4.getMessage());
        }
    }

    public void startAlphaAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        this.f126267m.startAnimation(alphaAnimation);
    }

    public void startTranslateAnimation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        translateAnimation.setDuration(500L);
        this.f126267m.startAnimation(translateAnimation);
    }
}
