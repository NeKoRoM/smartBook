package com.mbridge.msdk.video.p315bt.module;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.video.module.p334a.p335a.C17371e;
import com.mbridge.msdk.video.module.p334a.p335a.C17376j;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.videocommon.view.StarLevelView;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MBridgeBTNativeEC extends MBridgeBTNativeECDiff {

    /* JADX INFO: renamed from: A */
    private TextView f125924A;

    /* JADX INFO: renamed from: B */
    private StarLevelView f125925B;

    /* JADX INFO: renamed from: C */
    private boolean f125926C;

    /* JADX INFO: renamed from: D */
    private boolean f125927D;

    /* JADX INFO: renamed from: E */
    private int f125928E;

    /* JADX INFO: renamed from: F */
    private Runnable f125929F;

    /* JADX INFO: renamed from: G */
    private boolean f125930G;

    /* JADX INFO: renamed from: H */
    private View f125931H;

    /* JADX INFO: renamed from: I */
    private String f125932I;

    /* JADX INFO: renamed from: J */
    private C17397k f125933J;

    /* JADX INFO: renamed from: K */
    private WebView f125934K;

    /* JADX INFO: renamed from: p */
    private ViewGroup f125935p;

    /* JADX INFO: renamed from: q */
    private ViewGroup f125936q;

    /* JADX INFO: renamed from: r */
    private RelativeLayout f125937r;

    /* JADX INFO: renamed from: s */
    private ImageView f125938s;

    /* JADX INFO: renamed from: t */
    private RoundImageView f125939t;

    /* JADX INFO: renamed from: u */
    private ImageView f125940u;

    /* JADX INFO: renamed from: v */
    private ImageView f125941v;

    /* JADX INFO: renamed from: w */
    private ImageView f125942w;

    /* JADX INFO: renamed from: x */
    private ImageView f125943x;

    /* JADX INFO: renamed from: y */
    private TextView f125944y;

    /* JADX INFO: renamed from: z */
    private TextView f125945z;

    public MBridgeBTNativeEC(Context context) {
        super(context);
        this.f125926C = false;
        this.f125927D = false;
        this.f125928E = 0;
        this.f125930G = false;
    }

    public MBridgeBTNativeEC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f125926C = false;
        this.f125927D = false;
        this.f125928E = 0;
        this.f125930G = false;
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m115066a(Drawable drawable) {
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            C16489af.m112964a(BTBaseView.TAG, th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m115068a(View view) {
        if (view == null) {
            init(this.f125803a);
            preLoadData();
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        addView(view);
        m115072b(view);
        mo114951a();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115069a(MBridgeBTNativeEC mBridgeBTNativeEC, float f3, float f4) {
        if (mBridgeBTNativeEC.f125934K != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", BTBaseView.f125801n);
                jSONObject.put("id", mBridgeBTNativeEC.f125806d);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", String.valueOf(f3));
                jSONObject2.put("y", String.valueOf(f4));
                jSONObject.put("data", jSONObject2);
                C16633g.m113557a().m113559a(mBridgeBTNativeEC.f125934K, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception unused) {
                C17200d.m114947c().m114901a(mBridgeBTNativeEC.f125934K, "onClicked", mBridgeBTNativeEC.f125806d);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115070a(MBridgeBTNativeEC mBridgeBTNativeEC, int i3, Context context) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put(C16393a.f123086j, mBridgeBTNativeEC.m114950a(i3));
                } catch (JSONException e3) {
                    e = e3;
                    jSONObject2 = jSONObject;
                    e.printStackTrace();
                    jSONObject = jSONObject2;
                }
            } catch (Throwable th) {
                C16489af.m112964a(BTBaseView.TAG, th.getMessage());
                return;
            }
        } catch (JSONException e4) {
            e = e4;
        }
        if (mBridgeBTNativeEC.f125933J != null) {
            if (C16299b.m111872a()) {
                mBridgeBTNativeEC.doChinaJumpClick(context, mBridgeBTNativeEC.f125933J);
            }
            mBridgeBTNativeEC.f125933J.click(1, jSONObject != null ? jSONObject.toString() : "");
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m115072b(View view) {
        try {
            this.f125937r = (RelativeLayout) view.findViewById(findID("mbridge_native_ec_layout"));
            this.f125938s = (ImageView) view.findViewById(findID("mbridge_iv_adbanner_bg"));
            this.f125939t = (RoundImageView) view.findViewById(findID("mbridge_iv_adbanner"));
            this.f125940u = (ImageView) view.findViewById(findID("mbridge_iv_icon"));
            this.f125941v = (ImageView) view.findViewById(findID("mbridge_iv_flag"));
            this.f125942w = (ImageView) view.findViewById(findID("mbridge_iv_link"));
            this.f125944y = (TextView) view.findViewById(findID("mbridge_tv_apptitle"));
            this.f125945z = (TextView) view.findViewById(findID("mbridge_tv_appdesc"));
            this.f125924A = (TextView) view.findViewById(findID("mbridge_tv_number"));
            this.f125925B = (StarLevelView) view.findViewById(findID("mbridge_sv_starlevel"));
            this.f125931H = view.findViewById(findID("mbridge_iv_close"));
            this.ctaView = view.findViewById(findID("mbridge_tv_cta"));
            this.f125943x = (ImageView) view.findViewById(findID("mbridge_iv_logo"));
            return isNotNULL(this.f125938s, this.f125939t, this.f125940u, this.f125944y, this.f125945z, this.f125924A, this.f125925B, this.f125931H, this.ctaView);
        } catch (Throwable th) {
            C16489af.m112968b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    /* JADX INFO: renamed from: a */
    protected final void mo114951a() {
        if (this.f125810h) {
            this.f125937r.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTNativeEC.this.f125926C) {
                        MBridgeBTNativeEC.m115070a(MBridgeBTNativeEC.this, 1, view.getContext());
                        MBridgeBTNativeEC.m115069a(MBridgeBTNativeEC.this, view.getX(), view.getY());
                    }
                }
            });
            this.f125931H.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTNativeEC.this.f125934K != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", MBridgeBTNativeEC.this.f125806d);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, MBridgeBTNativeEC.this.f125932I);
                            jSONObject.put("data", jSONObject2);
                            C16489af.m112964a(BTBaseView.TAG, "NativeEC Call H5 onCloseBtnClicked " + jSONObject.toString());
                        } catch (JSONException e3) {
                            C16489af.m112964a(BTBaseView.TAG, e3.getMessage());
                        }
                        C16633g.m113557a().m113559a(MBridgeBTNativeEC.this.f125934K, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }
            });
            this.ctaView.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.4
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view) {
                    MBridgeBTNativeEC.m115070a(MBridgeBTNativeEC.this, 0, view.getContext());
                    MBridgeBTNativeEC.m115069a(MBridgeBTNativeEC.this, view.getX(), view.getY());
                }
            });
            this.f125940u.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.5
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view) {
                    if (!C16299b.m111872a() || MBridgeBTNativeEC.this.checkChinaProgressBarStatus()) {
                        MBridgeBTNativeEC.m115070a(MBridgeBTNativeEC.this, 0, view.getContext());
                    }
                    MBridgeBTNativeEC.m115069a(MBridgeBTNativeEC.this, view.getX(), view.getY());
                }
            });
            this.f125939t.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.6
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view) {
                    if (!C16299b.m111872a() || MBridgeBTNativeEC.this.checkChinaProgressBarStatus()) {
                        MBridgeBTNativeEC.m115070a(MBridgeBTNativeEC.this, 0, view.getContext());
                    }
                    MBridgeBTNativeEC.m115069a(MBridgeBTNativeEC.this, view.getX(), view.getY());
                }
            });
        }
    }

    @TargetApi(17)
    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            RenderScript renderScriptCreate = RenderScript.create(this.f125803a.getApplicationContext());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(10.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            bitmap.recycle();
            renderScriptCreate.destroy();
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.MBridgeBTNativeECDiff, com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void init(Context context) {
        boolean zM115072b;
        int iFindLayout = findLayout(isLandscape() ? "mbridge_reward_endcard_native_land" : "mbridge_reward_endcard_native_hor");
        if (iFindLayout > 0) {
            if (isLandscape()) {
                ViewGroup viewGroup = (ViewGroup) this.f125808f.inflate(iFindLayout, (ViewGroup) null);
                this.f125936q = viewGroup;
                addView(viewGroup);
                zM115072b = m115072b(this.f125936q);
            } else {
                ViewGroup viewGroup2 = (ViewGroup) this.f125808f.inflate(iFindLayout, (ViewGroup) null);
                this.f125935p = viewGroup2;
                addView(viewGroup2);
                zM115072b = m115072b(this.f125935p);
            }
            this.f125810h = zM115072b;
            mo114951a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f125929F == null) {
            this.f125929F = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC.1
                @Override // java.lang.Runnable
                public final void run() {
                    MBridgeBTNativeEC.this.f125927D = true;
                    if (MBridgeBTNativeEC.this.f125931H != null) {
                        MBridgeBTNativeEC.this.f125931H.setVisibility(0);
                    }
                }
            };
        }
        Runnable runnable = this.f125929F;
        if (runnable != null) {
            postDelayed(runnable, this.f125928E * 1000);
        }
        if (!this.f125810h && this.f125934K != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.f125806d);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, this.f125932I);
                jSONObject.put("data", jSONObject2);
                C16489af.m112964a(BTBaseView.TAG, "NativeEC Call H5 onCloseBtnClicked " + jSONObject.toString());
            } catch (JSONException e3) {
                C16489af.m112964a(BTBaseView.TAG, e3.getMessage());
            }
            C16633g.m113557a().m113559a(this.f125934K, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        }
        if (this.f125934K != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", this.f125806d);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, this.f125932I);
                jSONObject3.put("data", jSONObject4);
                C16489af.m112964a(BTBaseView.TAG, "NativeEC Call H5 onEndCardShow " + jSONObject3.toString());
            } catch (JSONException e4) {
                C16489af.m112964a(BTBaseView.TAG, e4.getMessage());
            }
            C16633g.m113557a().m113559a(this.f125934K, "onNativeECShow", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.MBridgeBTNativeECDiff, com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void onDestory() {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f125929F;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        int i3 = configuration.orientation;
        this.f125809g = i3;
        if (i3 == 2) {
            removeView(this.f125935p);
            m115068a(this.f125936q);
        } else {
            removeView(this.f125936q);
            m115068a(this.f125935p);
        }
    }

    public void preLoadData() {
        Bitmap bitmapBlurBitmap;
        try {
            CampaignEx campaignEx = this.f125804b;
            if (campaignEx == null || !this.f125810h) {
                return;
            }
            if (campaignEx.getCbd() > -2) {
                this.f125928E = this.f125804b.getCbd();
            } else {
                C17519c c17519c = this.f125807e;
                if (c17519c != null) {
                    this.f125928E = c17519c.m115852p();
                }
            }
            C16404b.m112516a(this.f125803a.getApplicationContext()).m112518a(this.f125804b.getImageUrl(), new C17371e(this.f125939t, this.f125804b, this.f125932I));
            C16404b.m112516a(this.f125803a.getApplicationContext()).m112518a(this.f125804b.getIconUrl(), new C17376j(this.f125940u, C16494ak.m113019a(C16315c.m112030m().m111984c(), 8.0f)));
            this.f125944y.setText(this.f125804b.getAppName());
            this.f125945z.setText(this.f125804b.getAppDesc());
            this.f125924A.setText(this.f125804b.getNumberRating() + ")");
            this.f125925B.removeAllViews();
            if (C16299b.m111872a()) {
                setChinaCTAData(this.f125804b);
            }
            double rating = this.f125804b.getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            this.f125925B.initScore(rating);
            try {
                Bitmap bitmapM115066a = m115066a(this.f125939t.getDrawable());
                if (bitmapM115066a != null && (bitmapBlurBitmap = blurBitmap(bitmapM115066a)) != null) {
                    this.f125938s.setImageBitmap(bitmapBlurBitmap);
                }
            } catch (Throwable unused) {
                this.f125938s.setVisibility(8);
            }
            if (!TextUtils.isEmpty(this.f125804b.getendcard_url()) && this.f125804b.getendcard_url().contains("alecfc=1")) {
                this.f125926C = true;
            }
            if (!TextUtils.isEmpty(this.f125804b.getendcard_url()) && this.f125804b.getendcard_url().contains("wlgo=1")) {
                this.f125930G = true;
            }
            String language = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.f125941v.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_en", "drawable", C16315c.m112030m().m111993g())));
            } else {
                this.f125941v.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", C16315c.m112030m().m111993g())));
            }
            if (!this.f125930G) {
                this.f125941v.setVisibility(4);
                this.f125943x.setVisibility(4);
            }
            C16494ak.m113033a(2, this.f125942w, this.f125804b, this.f125803a, true, null);
            if (this.f125927D) {
                return;
            }
            this.f125931H.setVisibility(8);
        } catch (Throwable th) {
            C16489af.m112964a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void setCreateWebView(WebView webView) {
        this.f125934K = webView;
    }

    public void setJSCommon(C17397k c17397k) {
        this.f125933J = c17397k;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void setUnitId(String str) {
        this.f125932I = str;
    }
}
