package com.mbridge.msdk.video.module;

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
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.video.module.p334a.p335a.C17376j;
import com.mbridge.msdk.video.signal.factory.C17503b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MBridgeVideoEndCoverView extends MBridgeBaseView {

    /* JADX INFO: renamed from: m */
    private final String f126474m;

    /* JADX INFO: renamed from: n */
    private View f126475n;

    /* JADX INFO: renamed from: o */
    private ImageView f126476o;

    /* JADX INFO: renamed from: p */
    private ImageView f126477p;

    /* JADX INFO: renamed from: q */
    private TextView f126478q;

    /* JADX INFO: renamed from: r */
    private TextView f126479r;

    /* JADX INFO: renamed from: s */
    private TextView f126480s;

    /* JADX INFO: renamed from: t */
    private C17503b f126481t;

    public MBridgeVideoEndCoverView(Context context) {
        super(context);
        this.f126474m = "MBridgeVideoEndCoverView";
    }

    public MBridgeVideoEndCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126474m = "MBridgeVideoEndCoverView";
    }

    /* JADX INFO: renamed from: a */
    private boolean m115377a(View view) {
        if (view == null) {
            return true;
        }
        try {
            this.f126476o = (ImageView) view.findViewById(findID("mbridge_vec_iv_icon"));
            this.f126477p = (ImageView) view.findViewById(findID("mbridge_vec_iv_close"));
            this.f126478q = (TextView) view.findViewById(findID("mbridge_vec_tv_title"));
            this.f126479r = (TextView) view.findViewById(findID("mbridge_vec_tv_desc"));
            this.f126480s = (TextView) view.findViewById(findID("mbridge_vec_btn"));
            return true;
        } catch (Throwable th) {
            C16489af.m112967b("MBridgeVideoEndCoverView", th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    protected final void m115378a() {
        JSONObject jSONObject;
        JSONException e3;
        JSONObject jSONObject2;
        JSONException e4;
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(C16393a.f123084h, C16494ak.m113043b(C16315c.m112030m().m111984c(), this.f126299f));
                    jSONObject2.put(C16393a.f123085i, C16494ak.m113043b(C16315c.m112030m().m111984c(), this.f126300g));
                    jSONObject2.put(C16393a.f123089m, 0);
                    try {
                        this.f126297d = getContext().getResources().getConfiguration().orientation;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                    jSONObject2.put(C16393a.f123087k, this.f126297d);
                    jSONObject2.put(C16393a.f123088l, C16494ak.m113059d(getContext()));
                } catch (JSONException e6) {
                    e4 = e6;
                    C16489af.m112967b("MBridgeVideoEndCoverView", e4.getMessage());
                }
            } catch (JSONException e7) {
                jSONObject2 = jSONObject3;
                e4 = e7;
            }
            jSONObject = new JSONObject();
            try {
                jSONObject.put(C16393a.f123086j, jSONObject2);
            } catch (JSONException e8) {
                e3 = e8;
                e3.printStackTrace();
            }
        } catch (JSONException e9) {
            jSONObject = null;
            e3 = e9;
        }
        this.notifyListener.mo115024a(105, jSONObject);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* JADX INFO: renamed from: c */
    protected final void mo115308c() {
        super.mo115308c();
        this.f126477p.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.notifyListener.mo115024a(104, "");
            }
        });
        this.f126476o.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.m115378a();
            }
        });
        this.f126480s.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.m115378a();
            }
        });
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_videoend_cover");
        if (iFindLayout >= 0) {
            View viewInflate = this.f126296c.inflate(iFindLayout, (ViewGroup) null);
            this.f126475n = viewInflate;
            if (viewInflate != null) {
                this.f126298e = m115377a(viewInflate);
                addView(this.f126475n, -1, -1);
                mo115308c();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f126299f = motionEvent.getRawX();
        this.f126300g = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.f126297d = configuration.orientation;
        removeView(this.f126475n);
        View view = this.f126475n;
        if (view == null) {
            init(this.f126294a);
            preLoadData(this.f126481t);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.f126475n.getParent()).removeView(this.f126475n);
        }
        addView(this.f126475n);
        m115377a(this.f126475n);
        mo115308c();
    }

    public void preLoadData(C17503b c17503b) {
        ImageView imageView;
        this.f126481t = c17503b;
        try {
            CampaignEx campaignEx = this.f126295b;
            if (campaignEx == null || !this.f126298e || campaignEx == null) {
                return;
            }
            if (!TextUtils.isEmpty(campaignEx.getIconUrl()) && (imageView = this.f126476o) != null) {
                C16404b.m112516a(this.f126294a.getApplicationContext()).m112518a(this.f126295b.getIconUrl(), new C17376j(imageView, C16494ak.m113019a(C16315c.m112030m().m111984c(), 8.0f)));
            }
            TextView textView = this.f126478q;
            if (textView != null) {
                textView.setText(this.f126295b.getAppName());
            }
            TextView textView2 = this.f126480s;
            if (textView2 != null) {
                textView2.setText(this.f126295b.getAdCall());
            }
            TextView textView3 = this.f126479r;
            if (textView3 != null) {
                textView3.setText(this.f126295b.getAppDesc());
            }
        } catch (Throwable th) {
            C16489af.m112964a("MBridgeVideoEndCoverView", th.getMessage());
        }
    }
}
