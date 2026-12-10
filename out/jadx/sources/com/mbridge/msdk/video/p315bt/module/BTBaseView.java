package com.mbridge.msdk.video.p315bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BTBaseView extends FrameLayout {
    public static final String TAG = "BTBaseView";

    /* JADX INFO: renamed from: n */
    protected static int f125801n = 0;

    /* JADX INFO: renamed from: o */
    protected static int f125802o = 1;

    /* JADX INFO: renamed from: a */
    protected Context f125803a;

    /* JADX INFO: renamed from: b */
    protected CampaignEx f125804b;

    /* JADX INFO: renamed from: c */
    protected String f125805c;

    /* JADX INFO: renamed from: d */
    protected String f125806d;

    /* JADX INFO: renamed from: e */
    protected C17519c f125807e;

    /* JADX INFO: renamed from: f */
    protected LayoutInflater f125808f;

    /* JADX INFO: renamed from: g */
    protected int f125809g;

    /* JADX INFO: renamed from: h */
    protected boolean f125810h;

    /* JADX INFO: renamed from: i */
    protected float f125811i;

    /* JADX INFO: renamed from: j */
    protected float f125812j;

    /* JADX INFO: renamed from: k */
    protected Rect f125813k;

    /* JADX INFO: renamed from: l */
    protected int f125814l;

    /* JADX INFO: renamed from: m */
    protected int f125815m;

    public BTBaseView(Context context) {
        this(context, null);
    }

    public BTBaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f125806d = "";
        this.f125809g = 1;
        this.f125810h = false;
        this.f125803a = context;
        this.f125808f = LayoutInflater.from(context);
        init(context);
    }

    /* JADX INFO: renamed from: a */
    protected static void m114949a(WebView webView, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f125801n);
            jSONObject.put("id", str2);
            jSONObject.put("data", new JSONObject());
            C16633g.m113557a().m113559a(webView, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            C17200d.m114947c().m114900a(webView, e3.getMessage());
            C16489af.m112964a(TAG, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    protected final JSONObject m114950a(int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(C16393a.f123084h, C16494ak.m113043b(C16315c.m112030m().m111984c(), this.f125811i));
                jSONObject2.put(C16393a.f123085i, C16494ak.m113043b(C16315c.m112030m().m111984c(), this.f125812j));
                jSONObject2.put(C16393a.f123089m, i3);
                try {
                    this.f125809g = getContext().getResources().getConfiguration().orientation;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                jSONObject2.put(C16393a.f123087k, this.f125809g);
                jSONObject2.put(C16393a.f123088l, C16494ak.m113059d(getContext()));
                return jSONObject2;
            } catch (JSONException e4) {
                e = e4;
                jSONObject = jSONObject2;
                e.printStackTrace();
                return jSONObject;
            }
        } catch (JSONException e5) {
            e = e5;
        }
    }

    /* JADX INFO: renamed from: a */
    protected void mo114951a() {
    }

    public void defaultShow() {
        C16489af.m112964a(TAG, "defaultShow");
    }

    public int findColor(String str) {
        return C16526x.m113181a(this.f125803a.getApplicationContext(), str, "color");
    }

    public int findDrawable(String str) {
        return C16526x.m113181a(this.f125803a.getApplicationContext(), str, "drawable");
    }

    public int findID(String str) {
        return C16526x.m113181a(this.f125803a.getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return C16526x.m113181a(this.f125803a.getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public CampaignEx getCampaign() {
        return this.f125804b;
    }

    public String getInstanceId() {
        return this.f125806d;
    }

    public FrameLayout.LayoutParams getParentFrameLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            return (FrameLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public LinearLayout.LayoutParams getParentLinearLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return (LinearLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public RelativeLayout.LayoutParams getParentRelativeLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            return (RelativeLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public Rect getRect() {
        return this.f125813k;
    }

    public String getUnitId() {
        return this.f125805c;
    }

    public int getViewHeight() {
        return this.f125815m;
    }

    public int getViewWidth() {
        return this.f125814l;
    }

    public abstract void init(Context context);

    public boolean isLandscape() {
        return this.f125803a.getResources().getConfiguration().orientation == 2;
    }

    public boolean isNotNULL(View... viewArr) {
        if (viewArr == null) {
            return false;
        }
        int length = viewArr.length;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < length) {
            if (viewArr[i3] == null) {
                return false;
            }
            i3++;
            z2 = true;
        }
        return z2;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        this.f125809g = configuration.orientation;
        super.onConfigurationChanged(configuration);
    }

    public abstract void onDestory();

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f125811i = motionEvent.getRawX();
        this.f125812j = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        this.f125809g = configuration.orientation;
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.f125804b = campaignEx;
    }

    public void setInstanceId(String str) {
        this.f125806d = str;
    }

    public void setLayout(int i3, int i4) {
        this.f125814l = i3;
        this.f125815m = i4;
    }

    public void setLayoutCenter(int i3, int i4) {
        FrameLayout.LayoutParams parentFrameLayoutParams = getParentFrameLayoutParams();
        RelativeLayout.LayoutParams parentRelativeLayoutParams = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams parentLinearLayoutParams = getParentLinearLayoutParams();
        if (parentRelativeLayoutParams != null) {
            parentRelativeLayoutParams.addRule(13);
            if (i3 != -999) {
                parentRelativeLayoutParams.width = i3;
            }
            if (i4 != -999) {
                parentRelativeLayoutParams.height = i4;
            }
            setLayoutParams(parentRelativeLayoutParams);
            return;
        }
        if (parentLinearLayoutParams != null) {
            parentLinearLayoutParams.gravity = 17;
            if (i3 != -999) {
                parentLinearLayoutParams.width = i3;
            }
            if (i4 != -999) {
                parentLinearLayoutParams.height = i4;
            }
            setLayoutParams(parentLinearLayoutParams);
            return;
        }
        if (parentFrameLayoutParams != null) {
            parentFrameLayoutParams.gravity = 17;
            if (i3 != -999) {
                parentFrameLayoutParams.width = i3;
            }
            if (i4 != -999) {
                parentFrameLayoutParams.height = i4;
            }
            setLayoutParams(parentFrameLayoutParams);
        }
    }

    public void setLayoutParam(int i3, int i4, int i5, int i6) {
        FrameLayout.LayoutParams parentFrameLayoutParams = getParentFrameLayoutParams();
        RelativeLayout.LayoutParams parentRelativeLayoutParams = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams parentLinearLayoutParams = getParentLinearLayoutParams();
        if (parentRelativeLayoutParams != null) {
            parentRelativeLayoutParams.topMargin = i4;
            parentRelativeLayoutParams.leftMargin = i3;
            if (i5 != -999) {
                parentRelativeLayoutParams.width = i5;
            }
            if (i6 != -999) {
                parentRelativeLayoutParams.height = i6;
            }
            setLayoutParams(parentRelativeLayoutParams);
            return;
        }
        if (parentLinearLayoutParams != null) {
            parentLinearLayoutParams.topMargin = i4;
            parentLinearLayoutParams.leftMargin = i3;
            if (i5 != -999) {
                parentLinearLayoutParams.width = i5;
            }
            if (i6 != -999) {
                parentLinearLayoutParams.height = i6;
            }
            setLayoutParams(parentLinearLayoutParams);
            return;
        }
        if (parentFrameLayoutParams != null) {
            parentFrameLayoutParams.topMargin = i4;
            parentFrameLayoutParams.leftMargin = i3;
            if (i5 != -999) {
                parentFrameLayoutParams.width = i5;
            }
            if (i6 != -999) {
                parentFrameLayoutParams.height = i6;
            }
            setLayoutParams(parentFrameLayoutParams);
        }
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void setRect(Rect rect) {
        this.f125813k = rect;
    }

    public void setRewardUnitSetting(C17519c c17519c) {
        this.f125807e = c17519c;
    }

    public void setUnitId(String str) {
        this.f125805c = str;
    }

    public void setWrapContent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        } else {
            layoutParams.height = -2;
            layoutParams.width = -2;
        }
    }
}
