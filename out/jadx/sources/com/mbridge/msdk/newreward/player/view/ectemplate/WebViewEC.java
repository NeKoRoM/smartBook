package com.mbridge.msdk.newreward.player.view.ectemplate;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.json.C13467f5;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16503at;
import com.mbridge.msdk.foundation.tools.C16521s;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.function.command.retention.BridgeParameter;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.iview.IBaseWebView;
import com.mbridge.msdk.newreward.player.presenter.ECWebPresenter;
import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import com.mbridge.msdk.newreward.player.view.hybrid.MBWebView;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MBCommunicatorUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class WebViewEC extends FrameLayout implements View.OnClickListener, IBaseWebView {
    private final String TAG;
    private boolean hasWebViewShow;
    private boolean isWebViewAttached;
    private ImageView mCloseImageView;
    private FloatWebTemplateView mExpandView;
    private ImageView mLinkImageView;
    private ECWebPresenter mWebECPresenter;
    private MBWebView mWebView;
    private final Runnable webViewShowRunnable;

    public WebViewEC(@NonNull Context context) {
        super(context);
        this.TAG = "WebViewEC";
        this.isWebViewAttached = false;
        this.hasWebViewShow = false;
        this.webViewShowRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.view.ectemplate.WebViewEC.3
            @Override // java.lang.Runnable
            public void run() {
                WebViewEC.this.webViewShow();
                WebViewEC.this.setNotch();
            }
        };
        initPresenter();
    }

    public WebViewEC(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "WebViewEC";
        this.isWebViewAttached = false;
        this.hasWebViewShow = false;
        this.webViewShowRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.view.ectemplate.WebViewEC.3
            @Override // java.lang.Runnable
            public void run() {
                WebViewEC.this.webViewShow();
                WebViewEC.this.setNotch();
            }
        };
        initPresenter();
    }

    public WebViewEC(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.TAG = "WebViewEC";
        this.isWebViewAttached = false;
        this.hasWebViewShow = false;
        this.webViewShowRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.view.ectemplate.WebViewEC.3
            @Override // java.lang.Runnable
            public void run() {
                WebViewEC.this.webViewShow();
                WebViewEC.this.setNotch();
            }
        };
        initPresenter();
    }

    @RequiresApi
    public WebViewEC(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.TAG = "WebViewEC";
        this.isWebViewAttached = false;
        this.hasWebViewShow = false;
        this.webViewShowRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.view.ectemplate.WebViewEC.3
            @Override // java.lang.Runnable
            public void run() {
                WebViewEC.this.webViewShow();
                WebViewEC.this.setNotch();
            }
        };
        initPresenter();
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseView
    public void addViewToCurrentViewGroup(View view) {
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView, com.mbridge.msdk.newreward.player.iview.IPlayTempleView
    public ImageView getPrivacyButton() {
        return this.mLinkImageView;
    }

    public int getRenderStatus() {
        return this.mWebECPresenter.getRenderStatus();
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public MBWebView getWebView() {
        return this.mWebView;
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public void hideCTAView() {
    }

    public void initPresenter() {
        ECWebPresenter eCWebPresenter = new ECWebPresenter(this);
        this.mWebECPresenter = eCWebPresenter;
        eCWebPresenter.getView();
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseView
    public boolean initViews(boolean z2) {
        MBWebView mBWebView = new MBWebView(new MutableContextWrapper(C16315c.m112030m().m111984c()));
        this.mWebView = mBWebView;
        mBWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.mCloseImageView = new ImageView(getContext());
        int iM113019a = C16494ak.m113019a(getContext(), 48.0f);
        int iM113019a2 = C16494ak.m113019a(getContext(), 5.0f);
        int iM113019a3 = C16494ak.m113019a(getContext(), 15.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM113019a, iM113019a);
        layoutParams.topMargin = iM113019a3;
        layoutParams.rightMargin = iM113019a3;
        layoutParams.gravity = 8388661;
        this.mCloseImageView.setLayoutParams(layoutParams);
        this.mCloseImageView.setPadding(iM113019a2, iM113019a2, iM113019a2, iM113019a2);
        this.mCloseImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.mCloseImageView.setImageResource(C16526x.m113181a(getContext(), "mbridge_reward_close", "drawable"));
        this.mCloseImageView.setOnClickListener(this);
        this.mCloseImageView.setVisibility(4);
        this.mLinkImageView = new ImageView(getContext());
        int iM113019a4 = C16494ak.m113019a(getContext(), 35.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iM113019a4, iM113019a4);
        layoutParams2.topMargin = iM113019a3;
        layoutParams2.leftMargin = iM113019a3;
        layoutParams2.gravity = 8388659;
        this.mLinkImageView.setLayoutParams(layoutParams2);
        this.mLinkImageView.setImageResource(C16526x.m113181a(getContext(), "mbridge_reward_notice", "drawable"));
        this.mLinkImageView.setId(C16503at.m113116a());
        this.mLinkImageView.setOnClickListener(this);
        this.mLinkImageView.setVisibility(4);
        this.mWebView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.mbridge.msdk.newreward.player.view.ectemplate.WebViewEC.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                WebViewEC.this.isWebViewAttached = true;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                WebViewEC.this.isWebViewAttached = false;
            }
        });
        addView(this.mWebView);
        addView(this.mCloseImageView);
        return true;
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseView
    public void onActivityLifeCycleCallback(String str) {
        ECWebPresenter eCWebPresenter = this.mWebECPresenter;
        if (eCWebPresenter != null) {
            eCWebPresenter.onActivityLifeCycleCallback(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mWebECPresenter.onAttachedToWindow();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ECWebPresenter eCWebPresenter = this.mWebECPresenter;
        if (eCWebPresenter != null) {
            eCWebPresenter.click(view);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public void onCloseViewClick(@BridgeParameter(key = "type") int i3) {
        ECWebPresenter eCWebPresenter = this.mWebECPresenter;
        if (eCWebPresenter != null) {
            eCWebPresenter.click(null);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", C14170v8.h.f104129C);
            } else {
                jSONObject.put("orientation", C14170v8.h.f104131D);
            }
            MBCommunicatorUtil.fireEvent(this.mWebView, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            C16489af.m112967b("WebViewEC", e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public void onDestroyWebContent(@BridgeParameter(key = "type") int i3) {
        MBWebView mBWebView = this.mWebView;
        if (mBWebView != null) {
            mBWebView.destroy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.webViewShowRunnable);
        this.mWebECPresenter.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ECWebPresenter eCWebPresenter = this.mWebECPresenter;
        if (eCWebPresenter != null && motionEvent != null) {
            eCWebPresenter.handleInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public boolean onWebViewShow(@BridgeParameter(key = "type") int i3) {
        if (this.mWebView.isAttachedToWindow()) {
            Rect rect = new Rect();
            this.mWebView.getHitRect(rect);
            if (this.mWebView.getLocalVisibleRect(rect)) {
                this.mWebView.post(this.webViewShowRunnable);
            }
        }
        if (this.hasWebViewShow) {
            return true;
        }
        this.hasWebViewShow = true;
        return false;
    }

    public void preloadWebContent(String str) {
        if (this.mWebView != null) {
            this.mWebECPresenter.addECModel();
            if (TextUtils.isEmpty(str)) {
                this.mWebECPresenter.setRenderError();
            } else {
                this.mWebView.loadUrl(str);
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseView
    public void removeTempleFromSuperView(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public void setNativeCloseButtonVisibility(int i3) {
        ECWebPresenter eCWebPresenter;
        ImageView imageView = this.mCloseImageView;
        if (imageView != null) {
            imageView.setVisibility(i3);
        }
        if (i3 != 0 || (eCWebPresenter = this.mWebECPresenter) == null) {
            return;
        }
        eCWebPresenter.setCanResponseBack(true);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    public void setNotch() {
        DisplayCutout displayCutout;
        int i3;
        int iM113019a;
        int i4;
        int i5;
        try {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 23) {
                WindowInsets rootWindowInsets = getRootWindowInsets();
                if (i6 < 28 || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
                    return;
                }
                int safeInsetLeft = displayCutout.getSafeInsetLeft();
                int safeInsetTop = displayCutout.getSafeInsetTop();
                int safeInsetRight = displayCutout.getSafeInsetRight();
                int safeInsetBottom = displayCutout.getSafeInsetBottom();
                int rotation = getDisplay().getRotation();
                if (rotation != 0) {
                    if (rotation == 1) {
                        i3 = 90;
                    } else if (rotation == 2) {
                        i3 = 180;
                    } else if (rotation == 3) {
                        i3 = 270;
                    }
                    this.mWebECPresenter.setNotchData(C16521s.m113169a(i3, safeInsetLeft, safeInsetRight, safeInsetTop, safeInsetBottom));
                    iM113019a = C16494ak.m113019a(getContext(), 15.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCloseImageView.getLayoutParams();
                    if (safeInsetTop == 0) {
                        i4 = iM113019a;
                    } else {
                        i4 = safeInsetTop;
                    }
                    layoutParams.topMargin = i4;
                    layoutParams.leftMargin = safeInsetLeft;
                    if (safeInsetRight == 0) {
                        i5 = iM113019a;
                    } else {
                        i5 = safeInsetRight;
                    }
                    layoutParams.rightMargin = i5;
                    layoutParams.bottomMargin = safeInsetBottom;
                    this.mCloseImageView.setLayoutParams(layoutParams);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mLinkImageView.getLayoutParams();
                    if (safeInsetTop == 0) {
                        safeInsetTop = iM113019a;
                    }
                    layoutParams2.topMargin = safeInsetTop;
                    if (safeInsetLeft == 0) {
                        safeInsetLeft = iM113019a;
                    }
                    layoutParams2.leftMargin = safeInsetLeft;
                    layoutParams2.rightMargin = safeInsetRight;
                    layoutParams2.bottomMargin = safeInsetBottom;
                    this.mLinkImageView.setLayoutParams(layoutParams2);
                }
                i3 = 0;
                this.mWebECPresenter.setNotchData(C16521s.m113169a(i3, safeInsetLeft, safeInsetRight, safeInsetTop, safeInsetBottom));
                iM113019a = C16494ak.m113019a(getContext(), 15.0f);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.mCloseImageView.getLayoutParams();
                if (safeInsetTop == 0) {
                    i4 = iM113019a;
                } else {
                    i4 = safeInsetTop;
                }
                layoutParams3.topMargin = i4;
                layoutParams3.leftMargin = safeInsetLeft;
                if (safeInsetRight == 0) {
                    i5 = iM113019a;
                } else {
                    i5 = safeInsetRight;
                }
                layoutParams3.rightMargin = i5;
                layoutParams3.bottomMargin = safeInsetBottom;
                this.mCloseImageView.setLayoutParams(layoutParams3);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.mLinkImageView.getLayoutParams();
                if (safeInsetTop == 0) {
                    safeInsetTop = iM113019a;
                }
                layoutParams4.topMargin = safeInsetTop;
                if (safeInsetLeft == 0) {
                    safeInsetLeft = iM113019a;
                }
                layoutParams4.leftMargin = safeInsetLeft;
                layoutParams4.rightMargin = safeInsetRight;
                layoutParams4.bottomMargin = safeInsetBottom;
                this.mLinkImageView.setLayoutParams(layoutParams4);
            }
        } catch (Throwable th) {
            C16489af.m112967b("WebViewEC", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseView
    public void show(ViewGroup viewGroup) {
        if (getParent() != null) {
            viewGroup.bringToFront();
        } else if (viewGroup != null) {
            viewGroup.addView(this, new ViewGroup.LayoutParams(-1, -1));
        }
        this.mWebECPresenter.onShown();
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public void showCTAView(String str, CampaignEx campaignEx) {
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public void showMRAIDExpandView(String str, int i3) {
        if (this.mExpandView == null) {
            this.mExpandView = new FloatWebTemplateView(getContext());
        }
        this.mExpandView.setRenderUrl(str);
        this.mExpandView.setFloatViewType(FloatWebTemplateView.FLOAT_EXPAND_VIEW);
        this.mExpandView.addShowReqListener(new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.player.view.ectemplate.WebViewEC.2
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public void reqFailed(C16309b c16309b) {
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public void reqSuccessful(Object obj) {
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str2.equals(C13467f5.f100134u) && str2.equals("remove")) {
                        WebViewEC webViewEC = WebViewEC.this;
                        webViewEC.removeView(webViewEC.mExpandView);
                    }
                }
            }
        });
        this.mExpandView.show(this);
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IBaseWebView
    public void showMiniCard() {
    }

    public void webViewShow() {
        try {
            if (this.mWebECPresenter.getRenderStatus() >= 2) {
                int i3 = getResources().getConfiguration().orientation;
                String str = "undefined";
                if (i3 != 0) {
                    if (i3 == 1) {
                        str = C14170v8.h.f104131D;
                    } else if (i3 == 2) {
                        str = C14170v8.h.f104129C;
                    }
                }
                MBCommunicatorUtil.notifyShowDataInfo(this.mWebView, i3, this.mWebECPresenter.getCampaignOrientation());
                MBCommunicatorUtil.notifyWebViewShowed(this.mWebView, str, this.mWebECPresenter.getWebViewShowExtraData());
            }
        } catch (Throwable th) {
            C16489af.m112967b("WebViewEC", th.getMessage());
        }
    }
}
