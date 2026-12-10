package com.mbridge.msdk.video.module;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.shake.AbstractC17064b;
import com.mbridge.msdk.shake.C17063a;
import com.mbridge.msdk.shake.MBShakeView;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.moffer.C17286a;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.module.p334a.p335a.C17376j;
import com.mbridge.msdk.video.module.p336b.C17382a;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.videocommon.view.StarLevelView;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MBridgeNativeEndCardView extends MBridgeNativeEndCardViewDiff {

    /* JADX INFO: renamed from: A */
    private LinearLayout f126410A;

    /* JADX INFO: renamed from: B */
    private Runnable f126411B;

    /* JADX INFO: renamed from: C */
    private Runnable f126412C;

    /* JADX INFO: renamed from: D */
    private RelativeLayout f126413D;

    /* JADX INFO: renamed from: E */
    private C17503b f126414E;

    /* JADX INFO: renamed from: F */
    private boolean f126415F;

    /* JADX INFO: renamed from: G */
    private boolean f126416G;

    /* JADX INFO: renamed from: H */
    private boolean f126417H;

    /* JADX INFO: renamed from: I */
    private boolean f126418I;

    /* JADX INFO: renamed from: J */
    private int f126419J;

    /* JADX INFO: renamed from: K */
    private AlphaAnimation f126420K;

    /* JADX INFO: renamed from: L */
    private int f126421L;

    /* JADX INFO: renamed from: M */
    private int f126422M;

    /* JADX INFO: renamed from: N */
    private int f126423N;

    /* JADX INFO: renamed from: O */
    private int f126424O;

    /* JADX INFO: renamed from: P */
    private Bitmap f126425P;

    /* JADX INFO: renamed from: Q */
    private View f126426Q;

    /* JADX INFO: renamed from: R */
    private FeedBackButton f126427R;

    /* JADX INFO: renamed from: S */
    private String f126428S;

    /* JADX INFO: renamed from: T */
    private CampaignUnit f126429T;

    /* JADX INFO: renamed from: U */
    private MBShakeView f126430U;

    /* JADX INFO: renamed from: V */
    private AbstractC17064b f126431V;

    /* JADX INFO: renamed from: W */
    private MBridgeBaitClickView f126432W;

    /* JADX INFO: renamed from: aa */
    private boolean f126433aa;

    /* JADX INFO: renamed from: ab */
    private int f126434ab;

    /* JADX INFO: renamed from: ac */
    private String f126435ac;

    /* JADX INFO: renamed from: m */
    private ViewGroup f126436m;

    /* JADX INFO: renamed from: n */
    private ViewGroup f126437n;

    /* JADX INFO: renamed from: o */
    private RelativeLayout f126438o;

    /* JADX INFO: renamed from: p */
    private ImageView f126439p;

    /* JADX INFO: renamed from: q */
    private ImageView f126440q;

    /* JADX INFO: renamed from: r */
    private ImageView f126441r;

    /* JADX INFO: renamed from: s */
    private ImageView f126442s;

    /* JADX INFO: renamed from: t */
    private TextView f126443t;

    /* JADX INFO: renamed from: u */
    private ImageView f126444u;

    /* JADX INFO: renamed from: v */
    private ImageView f126445v;

    /* JADX INFO: renamed from: w */
    private TextView f126446w;

    /* JADX INFO: renamed from: x */
    private TextView f126447x;

    /* JADX INFO: renamed from: y */
    private TextView f126448y;

    /* JADX INFO: renamed from: z */
    private LinearLayout f126449z;

    public MBridgeNativeEndCardView(Context context) {
        super(context);
        this.f126415F = false;
        this.f126416G = false;
        this.f126417H = false;
        this.f126418I = false;
        this.f126419J = 0;
        this.f126433aa = false;
        this.f126434ab = 1;
    }

    public MBridgeNativeEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126415F = false;
        this.f126416G = false;
        this.f126417H = false;
        this.f126418I = false;
        this.f126419J = 0;
        this.f126433aa = false;
        this.f126434ab = 1;
    }

    public MBridgeNativeEndCardView(Context context, AttributeSet attributeSet, boolean z2, int i3, boolean z3, int i4, int i5) {
        super(context, attributeSet, z2, i3, z3, i4, i5);
        this.f126415F = false;
        this.f126416G = false;
        this.f126417H = false;
        this.f126418I = false;
        this.f126419J = 0;
        this.f126433aa = false;
        this.f126434ab = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m115346a() {
        int iM115361e = m115361e();
        if (iM115361e > 0) {
            this.f126298e = m115354b(iM115361e);
            m115353b();
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx != null) {
                campaignEx.setECTemplateRenderSucc(false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m115347a(View view) {
        if (view == null) {
            setLayout();
            preLoadData(this.f126414E);
        } else {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            addView(view);
            m115355b(view);
            mo115308c();
        }
        m115364f();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115348a(MBridgeNativeEndCardView mBridgeNativeEndCardView, int i3) {
        JSONObject jSONObject;
        CampaignEx campaignEx = mBridgeNativeEndCardView.f126295b;
        if (campaignEx != null && campaignEx.isDynamicView()) {
            try {
                CampaignEx.C16376c rewardTemplateMode = mBridgeNativeEndCardView.f126295b.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.m112256f() + "";
                }
                C16466i.m112824a(C16315c.m112030m().m111984c(), "end_card_click", mBridgeNativeEndCardView.f126295b.getCampaignUnitId(), mBridgeNativeEndCardView.f126295b.isBidCampaign(), mBridgeNativeEndCardView.f126295b.getRequestId(), mBridgeNativeEndCardView.f126295b.getRequestIdNotice(), mBridgeNativeEndCardView.f126295b.getId(), str);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(C16393a.f123086j, mBridgeNativeEndCardView.m115307a(i3));
                if (mBridgeNativeEndCardView.f126295b.getDynamicTempCode() == 5) {
                    jSONObject.put("camp_position", 0);
                }
            } catch (JSONException e4) {
                e = e4;
                jSONObject2 = jSONObject;
                e.printStackTrace();
                jSONObject = jSONObject2;
            }
        } catch (JSONException e5) {
            e = e5;
        }
        mBridgeNativeEndCardView.f126295b.setClickTempSource(2);
        mBridgeNativeEndCardView.notifyListener.mo115024a(105, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115349a(MBridgeNativeEndCardView mBridgeNativeEndCardView, final Bitmap bitmap) {
        try {
            C16416a.m112555d().execute(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.13
                @Override // java.lang.Runnable
                public final void run() {
                    MBridgeNativeEndCardView mBridgeNativeEndCardView2 = MBridgeNativeEndCardView.this;
                    mBridgeNativeEndCardView2.f126425P = mBridgeNativeEndCardView2.blurBitmap(bitmap);
                    if (MBridgeNativeEndCardView.this.f126425P == null || MBridgeNativeEndCardView.this.f126425P.isRecycled() || MBridgeNativeEndCardView.this.f126439p == null) {
                        return;
                    }
                    MBridgeNativeEndCardView.this.f126439p.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.13.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            MBridgeNativeEndCardView mBridgeNativeEndCardView3 = MBridgeNativeEndCardView.this;
                            if (mBridgeNativeEndCardView3.f126301h) {
                                mBridgeNativeEndCardView3.f126439p.setBackground(null);
                            }
                            C16489af.m112967b("async", "执行异步加载图");
                            MBridgeNativeEndCardView.this.f126439p.setImageBitmap(MBridgeNativeEndCardView.this.f126425P);
                        }
                    });
                }
            });
        } catch (Exception e3) {
            C16489af.m112964a(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m115353b() {
        mo115308c();
        if (!this.f126298e) {
            this.notifyListener.mo115024a(104, "");
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.f126420K = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    /* JADX INFO: renamed from: b */
    private boolean m115354b(int i3) {
        if (isLandscape()) {
            ViewGroup viewGroup = (ViewGroup) this.f126296c.inflate(i3, (ViewGroup) null);
            this.f126437n = viewGroup;
            addView(viewGroup);
            return m115355b(this.f126437n);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f126296c.inflate(i3, (ViewGroup) null);
        this.f126436m = viewGroup2;
        addView(viewGroup2);
        return m115355b(this.f126436m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m115355b(View view) {
        try {
            this.f126438o = (RelativeLayout) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_native_ec_layout"));
            this.f126440q = (ImageView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_iv_adbanner"));
            this.f126441r = (ImageView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_iv_icon"));
            this.f126442s = (ImageView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_iv_flag"));
            this.f126443t = (TextView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_tv_flag"));
            this.f126444u = (ImageView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_iv_logo"));
            this.f126445v = (ImageView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_iv_link"));
            this.f126446w = (TextView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_tv_apptitle"));
            this.f126449z = (LinearLayout) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_sv_starlevel"));
            this.f126410A = (LinearLayout) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_sv_heat_count_level"));
            this.f126426Q = view.findViewById(filterFindViewId(this.f126433aa, "mbridge_iv_close"));
            this.ctaView = (TextView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_tv_cta"));
            this.f126427R = (FeedBackButton) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_native_endcard_feed_btn"));
            this.f126413D = (RelativeLayout) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_native_ec_controller"));
            this.f126439p = (ImageView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_iv_adbanner_bg"));
            this.f126432W = (MBridgeBaitClickView) findViewById(filterFindViewId(this.f126433aa, "mbridge_animation_click_view"));
            this.f126447x = (TextView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_tv_appdesc"));
            if (!this.f126301h) {
                TextView textView = (TextView) view.findViewById(filterFindViewId(this.f126433aa, "mbridge_tv_number"));
                this.f126448y = textView;
                return isNotNULL(this.f126440q, this.f126441r, this.f126446w, this.f126447x, textView, this.f126449z, this.f126426Q, this.ctaView);
            }
            ImageView imageView = this.f126440q;
            if (imageView != null && (imageView instanceof RoundImageView)) {
                ((RoundImageView) imageView).setBorderRadius(10);
            }
            ImageView imageView2 = this.f126441r;
            if (imageView2 != null && (imageView2 instanceof RoundImageView)) {
                ((RoundImageView) imageView2).setBorderRadius(10);
            }
            return isNotNULL(this.f126440q, this.f126441r, this.f126446w, this.f126449z, this.f126426Q, this.ctaView);
        } catch (Throwable th) {
            C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX INFO: renamed from: e */
    private int m115361e() {
        int i3 = this.f126304k;
        String str = "mbridge_reward_endcard_native_land";
        String str2 = "mbridge_reward_endcard_native_hor";
        if (i3 == 0) {
            str2 = this.f126303j ? "mbridge_reward_endcard_native_half_portrait" : "mbridge_reward_endcard_native_hor";
            if (isLandscape()) {
                if (this.f126303j) {
                    str = "mbridge_reward_endcard_native_half_landscape";
                }
                str2 = str;
            }
        } else {
            if (i3 != 1) {
                str2 = "";
            } else if (this.f126303j) {
                str2 = "mbridge_reward_endcard_native_half_portrait";
            }
            if (i3 == 2) {
                if (this.f126303j) {
                    str = "mbridge_reward_endcard_native_half_landscape";
                }
                str2 = str;
            }
        }
        return findLayout(str2);
    }

    /* JADX INFO: renamed from: f */
    private void m115364f() {
        RelativeLayout relativeLayout;
        if (!this.f126298e || (relativeLayout = this.f126413D) == null) {
            return;
        }
        relativeLayout.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeNativeEndCardView.this.f126413D != null) {
                    CampaignEx campaignEx = MBridgeNativeEndCardView.this.f126295b;
                    if (campaignEx != null && !campaignEx.isDynamicView() && MBridgeNativeEndCardView.this.f126295b.getAdSpaceT() != 2) {
                        MBridgeNativeEndCardView.this.f126413D.setPadding(MBridgeNativeEndCardView.this.f126421L, MBridgeNativeEndCardView.this.f126423N, MBridgeNativeEndCardView.this.f126422M, MBridgeNativeEndCardView.this.f126424O);
                        MBridgeNativeEndCardView.this.f126413D.startAnimation(MBridgeNativeEndCardView.this.f126420K);
                    }
                    MBridgeNativeEndCardView.this.f126413D.setVisibility(0);
                }
                if (MBridgeNativeEndCardView.this.f126426Q != null && MBridgeNativeEndCardView.this.f126426Q.getVisibility() != 0 && MBridgeNativeEndCardView.this.f126416G) {
                    MBridgeNativeEndCardView.this.f126426Q.setVisibility(0);
                }
                MBridgeNativeEndCardView.m115374p(MBridgeNativeEndCardView.this);
            }
        }, 200L);
    }

    /* JADX INFO: renamed from: p */
    static /* synthetic */ void m115374p(MBridgeNativeEndCardView mBridgeNativeEndCardView) {
        CampaignEx campaignEx = mBridgeNativeEndCardView.f126295b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(mBridgeNativeEndCardView.f126428S);
            C16320b.m112084a().m112096a(mBridgeNativeEndCardView.f126428S + "_2", mBridgeNativeEndCardView.f126295b);
        }
        if (!C16320b.m112084a().m112102b()) {
            FeedBackButton feedBackButton = mBridgeNativeEndCardView.f126427R;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
                return;
            }
            return;
        }
        C16320b.m112084a().m112095a(mBridgeNativeEndCardView.f126428S + "_2", new InterfaceC16318a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.4
            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public final void close() {
                MBridgeNativeEndCardView.this.f126418I = false;
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public final void showed() {
                MBridgeNativeEndCardView.this.f126418I = true;
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public final void summit(String str) {
                MBridgeNativeEndCardView.this.f126418I = false;
            }
        });
        C16320b.m112084a().m112103c(mBridgeNativeEndCardView.f126428S + "_1");
        if (mBridgeNativeEndCardView.f126427R != null) {
            C16320b.m112084a().m112097a(mBridgeNativeEndCardView.f126428S + "_2", mBridgeNativeEndCardView.f126427R);
        }
    }

    @TargetApi(17)
    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
            RenderScript renderScriptCreate = RenderScript.create(this.f126294a.getApplicationContext());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(25.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            renderScriptCreate.destroy();
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* JADX INFO: renamed from: c */
    protected final void mo115308c() {
        if (this.f126298e) {
            this.f126438o.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeNativeEndCardView.this.f126415F) {
                        MBridgeNativeEndCardView.this.f126295b.setTriggerClickSource(2);
                        MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 1);
                    }
                }
            });
            this.f126426Q.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeNativeEndCardView.this.f126301h) {
                        try {
                            C17286a.m115280a().m115287b();
                        } catch (Exception e3) {
                            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
                        }
                        try {
                            CampaignEx campaignEx = MBridgeNativeEndCardView.this.f126295b;
                            if (campaignEx != null) {
                                String strM113098a = C16500aq.m113098a(campaignEx.getendcard_url(), "ecid");
                                String strM113098a2 = C16500aq.m113098a(MBridgeNativeEndCardView.this.f126295b.getendcard_url(), "mof");
                                C16458e c16458e = new C16458e();
                                c16458e.m112758a("type", "choseFromTwoClose");
                                c16458e.m112758a("endcard_id", strM113098a);
                                c16458e.m112758a("mof", strM113098a2);
                                C17382a.m115501a("2000103", MBridgeNativeEndCardView.this.f126295b, c16458e);
                            }
                        } catch (Exception e4) {
                            if (MBridgeConstans.DEBUG) {
                                e4.printStackTrace();
                            }
                        }
                    }
                    try {
                        C16458e c16458e2 = new C16458e();
                        c16458e2.m112758a("type", 2);
                        C16457d.m112733a().m112746a("2000152", c16458e2);
                        C16457d.m112733a().m112741a("2000134", MBridgeNativeEndCardView.this.f126295b);
                    } catch (Throwable th) {
                        if (MBridgeConstans.DEBUG) {
                            th.printStackTrace();
                        }
                    }
                    MBridgeNativeEndCardView.this.notifyListener.mo115024a(104, "");
                }
            });
            TextView textView = this.ctaView;
            if (textView != null) {
                textView.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.16
                    @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                    protected final void onNoDoubleClick(View view) {
                        MBridgeNativeEndCardView.this.f126295b.setTriggerClickSource(1);
                        MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 0);
                    }
                });
            }
            this.f126441r.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.17
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view) {
                    if (MBridgeNativeEndCardView.this.ctaView != null) {
                        if (!C16299b.m111872a() || MBridgeNativeEndCardView.this.checkProgressBarIntercepted()) {
                            MBridgeNativeEndCardView.this.f126295b.setTriggerClickSource(2);
                            MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 0);
                        }
                    }
                }
            });
            this.f126440q.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.2
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view) {
                    if (MBridgeNativeEndCardView.this.ctaView != null) {
                        if (!C16299b.m111872a() || MBridgeNativeEndCardView.this.checkProgressBarIntercepted()) {
                            MBridgeNativeEndCardView.this.f126295b.setTriggerClickSource(2);
                            MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 0);
                        }
                    }
                }
            });
        }
    }

    public boolean canBackPress() {
        View view = this.f126426Q;
        return view != null && view.getVisibility() == 0;
    }

    public void clearMoreOfferBitmap() {
        CampaignUnit campaignUnit;
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || !campaignEx.isDynamicView() || (campaignUnit = this.f126429T) == null || campaignUnit.getAds() == null || this.f126429T.getAds().size() <= 0) {
            return;
        }
        for (CampaignEx campaignEx2 : this.f126429T.getAds()) {
            if (!TextUtils.isEmpty(campaignEx2.getIconUrl())) {
                C16404b.m112516a(C16315c.m112030m().m111984c());
                campaignEx2.getIconUrl();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    public boolean isDyXmlSuccess() {
        return this.f126433aa;
    }

    public void notifyShowListener() {
        this.notifyListener.mo115024a(InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, "");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        int i3;
        int i4;
        int i5;
        MBridgeBaitClickView mBridgeBaitClickView;
        super.onAttachedToWindow();
        if (this.f126411B == null) {
            this.f126411B = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.1
                @Override // java.lang.Runnable
                public final void run() {
                    MBridgeNativeEndCardView.this.f126416G = true;
                    if (MBridgeNativeEndCardView.this.f126426Q != null) {
                        MBridgeNativeEndCardView.this.f126426Q.setVisibility(0);
                    }
                }
            };
        }
        Runnable runnable = this.f126411B;
        if (runnable != null) {
            postDelayed(runnable, this.f126419J * 1000);
            if (!this.f126417H) {
                this.f126417H = true;
            }
            try {
                CampaignEx campaignEx = this.f126295b;
                if (campaignEx != null && campaignEx.isDynamicView()) {
                    String endScreenUrl = this.f126295b.getendcard_url();
                    if (TextUtils.isEmpty(endScreenUrl)) {
                        endScreenUrl = this.f126295b.getEndScreenUrl();
                    }
                    String strM113098a = C16500aq.m113098a(endScreenUrl, "alac");
                    if (!TextUtils.isEmpty(strM113098a) && strM113098a.equals("1") && this.f126295b.getAutoShowStoreMiniCard() != 1) {
                        postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.8
                            @Override // java.lang.Runnable
                            public final void run() {
                                MBridgeNativeEndCardView.this.f126295b.setTriggerClickSource(2);
                                MBridgeNativeEndCardView.this.f126295b.setClickType(1);
                                MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 2);
                            }
                        }, 1000L);
                    }
                }
            } catch (Throwable th) {
                C16489af.m112967b(MBridgeBaseView.TAG, th.getMessage());
            }
        }
        try {
            CampaignEx campaignEx2 = this.f126295b;
            if (campaignEx2 != null && campaignEx2.isDynamicView()) {
                String endScreenUrl2 = this.f126295b.getendcard_url();
                if (TextUtils.isEmpty(endScreenUrl2)) {
                    endScreenUrl2 = this.f126295b.getEndScreenUrl();
                }
                String strM113098a2 = C16500aq.m113098a(endScreenUrl2, "bait_click");
                try {
                    i5 = Integer.parseInt(strM113098a2);
                } catch (Throwable th2) {
                    C16489af.m112967b(MBridgeBaseView.TAG, th2.getMessage());
                    i5 = 1;
                }
                if (!TextUtils.isEmpty(strM113098a2) && i5 != 0 && (mBridgeBaitClickView = this.f126432W) != null) {
                    mBridgeBaitClickView.setVisibility(0);
                    this.f126432W.init(1342177280, i5);
                    if (this.f126295b.getEcTemplateId() == 1302) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(1342177280);
                        gradientDrawable.setStroke(0, -65536);
                        gradientDrawable.setCornerRadius(25.0f);
                        this.f126432W.setBackground(gradientDrawable);
                    }
                    this.f126432W.startAnimation();
                    this.f126432W.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MBridgeNativeEndCardView.this.f126295b.setTriggerClickSource(2);
                            MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 0);
                        }
                    });
                }
            }
        } catch (Throwable th3) {
            C16489af.m112967b(MBridgeBaseView.TAG, th3.getMessage());
        }
        try {
            CampaignEx campaignEx3 = this.f126295b;
            if (campaignEx3 != null && campaignEx3.isDynamicView()) {
                String endScreenUrl3 = this.f126295b.getendcard_url();
                if (TextUtils.isEmpty(endScreenUrl3)) {
                    endScreenUrl3 = this.f126295b.getEndScreenUrl();
                }
                String strM113098a3 = C16500aq.m113098a(endScreenUrl3, "shake_show");
                String strM113098a4 = C16500aq.m113098a(endScreenUrl3, "shake_strength");
                String strM113098a5 = C16500aq.m113098a(endScreenUrl3, "shake_time");
                if (!TextUtils.isEmpty(strM113098a3) && strM113098a3.equals("1") && this.f126430U == null) {
                    MBridgeBaitClickView mBridgeBaitClickView2 = this.f126432W;
                    if (mBridgeBaitClickView2 != null) {
                        mBridgeBaitClickView2.setVisibility(8);
                    }
                    MBShakeView mBShakeView = new MBShakeView(getContext());
                    this.f126430U = mBShakeView;
                    mBShakeView.initView(this.f126295b.getAdCall(), true);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    if (isLandscape()) {
                        layoutParams.addRule(13);
                    } else {
                        layoutParams.addRule(2, filterFindViewId(this.f126433aa, "mbridge_iv_logo"));
                        layoutParams.addRule(14);
                        this.f126430U.setPadding(0, 0, 0, C16494ak.m113019a(getContext(), 20.0f));
                    }
                    this.f126430U.setLayoutParams(layoutParams);
                    RelativeLayout relativeLayout = this.f126438o;
                    if (relativeLayout != null && relativeLayout.isShown()) {
                        this.f126438o.addView(this.f126430U);
                        TextView textView = this.ctaView;
                        if (textView != null) {
                            textView.setVisibility(4);
                        }
                        this.f126430U.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MBridgeNativeEndCardView.this.f126295b.setTriggerClickSource(5);
                                MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 0);
                            }
                        });
                        int i6 = 10;
                        if (!TextUtils.isEmpty(strM113098a4) && (i4 = Integer.parseInt(strM113098a4)) > 0) {
                            i6 = i4;
                        }
                        int i7 = 5000;
                        if (!TextUtils.isEmpty(strM113098a5) && (i3 = Integer.parseInt(strM113098a5)) > 0) {
                            i7 = i3 * 1000;
                        }
                        this.f126431V = new AbstractC17064b(i6, i7) { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.6
                            @Override // com.mbridge.msdk.shake.AbstractC17064b
                            /* JADX INFO: renamed from: a */
                            public final void mo111803a() {
                                if ((C16299b.m111872a() && MBridgeNativeEndCardView.this.checkChinaShakeState()) || MBridgeNativeEndCardView.this.f126418I || !MBridgeNativeEndCardView.this.f126417H) {
                                    return;
                                }
                                MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                                mBridgeNativeEndCardView.f126299f = 0.0f;
                                mBridgeNativeEndCardView.f126300g = 0.0f;
                                mBridgeNativeEndCardView.f126295b.setTriggerClickSource(5);
                                MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 4);
                            }
                        };
                        C17063a.m114540a().m114541a(this.f126431V);
                    }
                }
            }
        } catch (Throwable th4) {
            C16489af.m112967b(MBridgeBaseView.TAG, th4.getMessage());
        }
        try {
            CampaignEx campaignEx4 = this.f126295b;
            if (campaignEx4 != null && campaignEx4.getAutoShowStoreMiniCard() != 0 && !TextUtils.isEmpty(this.f126295b.getDeepLinkURL())) {
                long showStoreMiniCardDelayTime = this.f126295b.getShowStoreMiniCardDelayTime();
                if (showStoreMiniCardDelayTime == 0) {
                    showStoreMiniCardDelayTime = 1;
                }
                if (this.f126412C == null) {
                    this.f126412C = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.9
                        @Override // java.lang.Runnable
                        public final void run() {
                            MBridgeNativeEndCardView.this.f126295b.setTriggerClickSource(2);
                            MBridgeNativeEndCardView.this.f126295b.setClickType(1);
                            MBridgeNativeEndCardView.m115348a(MBridgeNativeEndCardView.this, 2);
                        }
                    };
                }
                postDelayed(this.f126412C, showStoreMiniCardDelayTime * 1000);
            }
        } catch (Throwable th5) {
            C16489af.m112967b(MBridgeBaseView.TAG, th5.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f126411B;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f126412C;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        if (this.f126431V != null) {
            C17063a.m114540a().m114542b(this.f126431V);
            this.f126431V = null;
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || !campaignEx.isDynamicView()) {
            RelativeLayout relativeLayout = this.f126413D;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(4);
            }
            int i3 = configuration.orientation;
            this.f126297d = i3;
            if (i3 == 2) {
                removeView(this.f126436m);
                m115347a(this.f126437n);
            } else {
                removeView(this.f126437n);
                m115347a(this.f126436m);
            }
        }
    }

    public void preLoadData(C17503b c17503b) {
        this.f126414E = c17503b;
        try {
            if (this.f126295b == null || !this.f126298e) {
                return;
            }
            C16404b.m112516a(this.f126294a.getApplicationContext()).m112518a(this.f126295b.getImageUrl(), new InterfaceC16405c() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.11
                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public final void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public final void onSuccessLoad(Bitmap bitmap, String str) {
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    try {
                        if (MBridgeNativeEndCardView.this.f126440q != null) {
                            MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                            if (mBridgeNativeEndCardView.f126301h) {
                                mBridgeNativeEndCardView.f126440q.setBackground(null);
                            }
                            MBridgeNativeEndCardView.this.f126440q.setImageBitmap(bitmap);
                        }
                        MBridgeNativeEndCardView.m115349a(MBridgeNativeEndCardView.this, bitmap);
                    } catch (Throwable unused) {
                        if (MBridgeNativeEndCardView.this.f126439p != null) {
                            MBridgeNativeEndCardView.this.f126439p.setVisibility(4);
                        }
                    }
                }
            });
            C16404b.m112516a(this.f126294a.getApplicationContext()).m112518a(this.f126295b.getIconUrl(), new C17376j(this.f126441r, C16494ak.m113019a(C16315c.m112030m().m111984c(), 8.0f)));
            this.f126446w.setText(this.f126295b.getAppName());
            TextView textView = this.ctaView;
            if (textView != null) {
                textView.setText(this.f126295b.getAdCall());
            }
            TextView textView2 = this.f126447x;
            if (textView2 != null) {
                textView2.setText(this.f126295b.getAppDesc());
            }
            TextView textView3 = this.f126448y;
            if (textView3 != null) {
                textView3.setText(this.f126295b.getNumberRating() + ")");
            }
            this.f126449z.removeAllViews();
            double rating = this.f126295b.getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            LinearLayout linearLayout = this.f126449z;
            if (linearLayout instanceof StarLevelView) {
                ((StarLevelView) linearLayout).initScore(rating);
            }
            LinearLayout linearLayout2 = this.f126449z;
            if (linearLayout2 instanceof MBridgeLevelLayoutView) {
                ((MBridgeLevelLayoutView) linearLayout2).setRatingAndUser(rating, this.f126295b.getNumberRating());
            }
            LinearLayout linearLayout3 = this.f126449z;
            if (linearLayout3 instanceof MBStarLevelLayoutView) {
                ((MBStarLevelLayoutView) linearLayout3).setRating((int) rating);
            }
            LinearLayout linearLayout4 = this.f126410A;
            if (linearLayout4 != null && (linearLayout4 instanceof MBHeatLevelLayoutView)) {
                ((MBHeatLevelLayoutView) linearLayout4).setHeatCount(this.f126295b.getNumberRating());
            }
            if (!TextUtils.isEmpty(this.f126295b.getendcard_url()) && this.f126295b.getendcard_url().contains("alecfc=1")) {
                this.f126415F = true;
            }
            String language = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.f126442s.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_en", "drawable", C16315c.m112030m().m111993g())));
                this.f126435ac = "AD";
            } else {
                this.f126442s.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", C16315c.m112030m().m111993g())));
                this.f126435ac = "广告";
            }
            if (this.f126434ab == 0) {
                ImageView imageView = this.f126442s;
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
                ImageView imageView2 = this.f126444u;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                }
                TextView textView4 = this.f126443t;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    this.f126443t.setText(this.f126435ac);
                }
            }
            C16494ak.m113033a(2, this.f126445v, this.f126295b, this.f126294a, true, new InterfaceC16318a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.12
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                    MBridgeNativeEndCardView.this.f126418I = false;
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                    MBridgeNativeEndCardView.this.f126418I = true;
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str) {
                    MBridgeNativeEndCardView.this.f126418I = false;
                }
            });
            if (this.f126416G) {
                return;
            }
            this.f126426Q.setVisibility(8);
        } catch (Throwable th) {
            C16489af.m112964a(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void release() {
        try {
            removeAllViews();
            AlphaAnimation alphaAnimation = this.f126420K;
            if (alphaAnimation != null) {
                alphaAnimation.cancel();
            }
            this.f126411B = null;
        } catch (Exception e3) {
            C16489af.m112967b(MBridgeBaseView.TAG, e3.getMessage());
        }
    }

    public void setCloseBtnDelay(int i3) {
        this.f126419J = i3;
    }

    public void setLayout() {
        if (!this.f126301h) {
            m115346a();
            return;
        }
        C17252c c17252cM115270a = new C17276c().m115270a(getContext(), this.f126295b, this.f126302i, C16299b.m111872a() ? "cn_" : "en_");
        this.f126434ab = c17252cM115270a.m115130n();
        C17249b.m115109a().m115110a(c17252cM115270a, new InterfaceC17262h() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.10
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public final void viewInflaterFail(EnumC17253a enumC17253a) {
                C16489af.m112967b(MBridgeBaseView.TAG, "errorMsg:" + enumC17253a.m115168b());
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public final void viewInflaterSuccess(C17247a c17247a) {
                if (c17247a != null) {
                    MBridgeNativeEndCardView.this.addView(c17247a.m115103a());
                    MBridgeNativeEndCardView.this.f126433aa = c17247a.m115108c();
                    if (MBridgeNativeEndCardView.this.ctaViewCanGet(c17247a.m115103a(), MBridgeNativeEndCardView.this.f126433aa)) {
                        MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                        mBridgeNativeEndCardView.f126298e = mBridgeNativeEndCardView.m115355b(c17247a.m115103a());
                        MBridgeNativeEndCardView.this.m115353b();
                    } else {
                        MBridgeNativeEndCardView.this.f126433aa = false;
                        MBridgeNativeEndCardView mBridgeNativeEndCardView2 = MBridgeNativeEndCardView.this;
                        mBridgeNativeEndCardView2.f126301h = false;
                        mBridgeNativeEndCardView2.m115346a();
                    }
                    MBridgeNativeEndCardView mBridgeNativeEndCardView3 = MBridgeNativeEndCardView.this;
                    CampaignEx campaignEx = mBridgeNativeEndCardView3.f126295b;
                    if (campaignEx != null) {
                        campaignEx.setECTemplateRenderSucc(mBridgeNativeEndCardView3.f126433aa);
                    }
                }
            }
        });
    }

    public void setMoreOfferCampaignUnit(CampaignUnit campaignUnit) {
        MBShakeView mBShakeView;
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null || !campaignEx.isDynamicView()) {
            return;
        }
        this.f126429T = campaignUnit;
        if (campaignUnit == null || campaignUnit.getAds() == null || this.f126429T.getAds().size() <= 5 || (mBShakeView = this.f126430U) == null) {
            return;
        }
        mBShakeView.setPadding(0, 0, 0, C16494ak.m113019a(getContext(), 5.0f));
    }

    public void setNotchPadding(int i3, int i4, int i5, int i6) {
        C16489af.m112967b(MBridgeBaseView.TAG, "NOTCH NativeEndCard " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        this.f126421L = i3;
        this.f126422M = i4;
        this.f126423N = i5;
        this.f126424O = i6;
        m115364f();
    }

    public void setOnPause() {
        this.f126417H = false;
    }

    public void setOnResume() {
        this.f126417H = true;
    }

    public void setUnitId(String str) {
        this.f126428S = str;
    }
}
