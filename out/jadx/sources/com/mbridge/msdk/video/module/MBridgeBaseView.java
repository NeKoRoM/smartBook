package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.module.p334a.p335a.C17372f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MBridgeBaseView extends RelativeLayout {
    public static final String TAG = "MBridgeBaseView";

    /* JADX INFO: renamed from: a */
    protected Context f126294a;

    /* JADX INFO: renamed from: b */
    protected CampaignEx f126295b;

    /* JADX INFO: renamed from: c */
    protected LayoutInflater f126296c;

    /* JADX INFO: renamed from: d */
    protected int f126297d;

    /* JADX INFO: renamed from: e */
    protected boolean f126298e;

    /* JADX INFO: renamed from: f */
    protected float f126299f;

    /* JADX INFO: renamed from: g */
    protected float f126300g;

    /* JADX INFO: renamed from: h */
    protected boolean f126301h;

    /* JADX INFO: renamed from: i */
    protected int f126302i;

    /* JADX INFO: renamed from: j */
    protected boolean f126303j;

    /* JADX INFO: renamed from: k */
    protected int f126304k;

    /* JADX INFO: renamed from: l */
    protected int f126305l;
    public InterfaceC17366a notifyListener;

    public MBridgeBaseView(Context context) {
        this(context, null);
    }

    public MBridgeBaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126297d = 1;
        this.notifyListener = new C17372f();
        this.f126298e = false;
        this.f126304k = 1;
        this.f126305l = 0;
        this.f126294a = context;
        this.f126296c = LayoutInflater.from(context);
        init(context);
    }

    public MBridgeBaseView(Context context, AttributeSet attributeSet, boolean z2, int i3, boolean z3, int i4, int i5) {
        super(context, attributeSet);
        this.f126297d = 1;
        this.notifyListener = new C17372f();
        this.f126298e = false;
        this.f126304k = 1;
        this.f126305l = 0;
        this.f126294a = context;
        this.f126296c = LayoutInflater.from(context);
        this.f126301h = z2;
        this.f126302i = i3;
        this.f126303j = z3;
        this.f126304k = i4;
        this.f126305l = i5;
        init(context);
    }

    /* JADX INFO: renamed from: a */
    protected final JSONObject m115307a(int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(C16393a.f123084h, C16494ak.m113043b(C16315c.m112030m().m111984c(), this.f126299f));
                jSONObject2.put(C16393a.f123085i, C16494ak.m113043b(C16315c.m112030m().m111984c(), this.f126300g));
                jSONObject2.put(C16393a.f123089m, i3);
                try {
                    this.f126297d = getContext().getResources().getConfiguration().orientation;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                jSONObject2.put(C16393a.f123087k, this.f126297d);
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

    /* JADX INFO: renamed from: c */
    protected void mo115308c() {
    }

    /* JADX INFO: renamed from: d */
    protected final String m115309d() {
        return m115307a(0).toString();
    }

    public void defaultShow() {
        C16489af.m112964a(TAG, "defaultShow");
    }

    public int filterFindViewId(boolean z2, String str) {
        return z2 ? findDyID(str) : findID(str);
    }

    public int findColor(String str) {
        return C16526x.m113181a(this.f126294a.getApplicationContext(), str, "color");
    }

    public int findDrawable(String str) {
        return C16526x.m113181a(this.f126294a.getApplicationContext(), str, "drawable");
    }

    public int findDyID(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    public int findID(String str) {
        return C16526x.m113181a(this.f126294a.getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return C16526x.m113181a(this.f126294a.getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public CampaignEx getCampaign() {
        return this.f126295b;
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

    public abstract void init(Context context);

    public boolean isLandscape() {
        return this.f126294a.getResources().getConfiguration().orientation == 2;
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
        this.f126297d = configuration.orientation;
        super.onConfigurationChanged(configuration);
        Log.d(TAG, "onConfigurationChanged:" + configuration.orientation);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f126299f = motionEvent.getRawX();
        this.f126300g = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        this.f126297d = configuration.orientation;
        Log.d(TAG, "onSelfConfigurationChanged:" + configuration.orientation);
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.f126295b = campaignEx;
    }

    public void setLayoutCenter(int i3, int i4) {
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
        }
    }

    public void setLayoutParam(int i3, int i4, int i5, int i6) {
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

    public void setNotifyListener(InterfaceC17366a interfaceC17366a) {
        this.notifyListener = interfaceC17366a;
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
