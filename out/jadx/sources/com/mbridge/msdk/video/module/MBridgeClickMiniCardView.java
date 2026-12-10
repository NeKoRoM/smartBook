package com.mbridge.msdk.video.module;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.signal.factory.C17503b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeClickMiniCardView extends MBridgeH5EndCardView {

    /* JADX INFO: renamed from: w */
    private boolean f126321w;

    public MBridgeClickMiniCardView(Context context) {
        super(context);
        this.f126321w = false;
    }

    public MBridgeClickMiniCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126321w = false;
    }

    @RequiresApi
    /* JADX INFO: renamed from: a */
    private void m115316a(View view) {
        int iM113066f = C16494ak.m113066f(this.f126294a);
        int iM113064e = (int) ((C16494ak.m113064e(this.f126294a) * 0.7f) + 0.5f);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) ((iM113066f * 0.7f) + 0.5f);
        layoutParams.height = iM113064e;
        view.setLayoutParams(layoutParams);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* JADX INFO: renamed from: a */
    protected final String mo115305a() {
        CampaignEx campaignEx = this.f126295b;
        if (campaignEx == null) {
            return null;
        }
        CampaignEx.C16376c rewardTemplateMode = campaignEx.getRewardTemplateMode();
        String strM112253c = rewardTemplateMode != null ? rewardTemplateMode.m112253c() : null;
        if (TextUtils.isEmpty(strM112253c) || !strM112253c.contains(".zip")) {
            return strM112253c;
        }
        String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(strM112253c);
        return !TextUtils.isEmpty(h5ResAddress) ? h5ResAddress : strM112253c;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    /* JADX INFO: renamed from: b */
    protected final RelativeLayout.LayoutParams mo115306b() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    @RequiresApi
    /* JADX INFO: renamed from: e */
    protected final void mo115317e() {
        super.mo115317e();
        if (this.f126298e) {
            setBackgroundResource(findColor("mbridge_reward_minicard_bg"));
            m115316a(this.f126378m);
            setClickable(true);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeBaseView
    @RequiresApi
    public void onSelfConfigurationChanged(Configuration configuration) {
        if (this.f126298e) {
            m115316a(this.f126378m);
        }
        super.onSelfConfigurationChanged(configuration);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void preLoadData(C17503b c17503b) {
        super.preLoadData(c17503b);
        setCloseVisible(0);
    }

    public void resizeMiniCard(int i3, int i4) {
        View viewFindViewById = ((Activity) this.f126294a).getWindow().findViewById(R.id.content);
        int width = viewFindViewById.getWidth();
        int height = viewFindViewById.getHeight();
        if (i3 <= 0 || i4 <= 0 || i3 > width || i4 > height) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f126378m.getLayoutParams();
        layoutParams.width = i3;
        layoutParams.height = i4;
        this.f126378m.setLayoutParams(layoutParams);
    }

    public void setMBridgeClickMiniCardViewClickable(boolean z2) {
        setClickable(z2);
    }

    public void setMBridgeClickMiniCardViewTransparent() {
        setBackgroundColor(0);
    }

    public void setMiniCardLocation(int i3, int i4, int i5, int i6) {
        this.f126321w = true;
        resizeMiniCard(i5, i6);
    }

    public void setRadius(int i3) {
        if (i3 > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(C16494ak.m113019a(getContext(), i3));
            gradientDrawable.setColor(-1);
            this.f126381p.setBackground(gradientDrawable);
            this.f126381p.setClipToOutline(true);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public void webviewshow() {
        WindVaneWebView windVaneWebView = this.f126381p;
        if (windVaneWebView != null) {
            windVaneWebView.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeClickMiniCardView.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C16489af.m112964a(MBridgeBaseView.TAG, "webviewshow");
                        String string = "";
                        try {
                            int[] iArr = new int[2];
                            MBridgeClickMiniCardView.this.f126381p.getLocationOnScreen(iArr);
                            C16489af.m112967b(MBridgeBaseView.TAG, "coordinate:" + iArr[0] + "--" + iArr[1]);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("startX", C16494ak.m113043b(C16315c.m112030m().m111984c(), (float) iArr[0]));
                            jSONObject.put("startY", C16494ak.m113043b(C16315c.m112030m().m111984c(), (float) iArr[1]));
                            string = jSONObject.toString();
                        } catch (Throwable th) {
                            C16489af.m112968b(MBridgeBaseView.TAG, th.getMessage(), th);
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeClickMiniCardView.this.f126381p, "webviewshow", Base64.encodeToString(string.toString().getBytes(), 2));
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            });
            C16458e c16458e = new C16458e();
            c16458e.m112758a("type", 3);
            C16457d.m112733a().m112742a("2000133", this.f126295b, c16458e);
        }
    }
}
