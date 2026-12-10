package com.mbridge.msdk.newreward.player.presenter;

import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.iview.IBaseWebView;
import com.mbridge.msdk.newreward.player.model.BaseWebContentModel;
import com.mbridge.msdk.newreward.player.redirect.RedirectType;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MBCommunicatorUtil;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.widget.MBAdChoice;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FloatWebViewPresenter extends AbsPresenter implements InterfaceC16657b {
    final int EXPAND_VIEW_BUILD_TYPE;
    final int MINI_CARD_BUILD_TYPE;
    private final String TAG;
    boolean isLoadResourceError;
    boolean isShown;
    Handler mHandler;
    IBaseWebView mWebContentView;
    int muteState;
    public Runnable nativeCloseBtnVisibleRunnable;
    int webCloseViewStatus;
    BaseWebContentModel webContentModel;

    public FloatWebViewPresenter(IBaseWebView iBaseWebView, int i3) {
        super(iBaseWebView);
        this.TAG = "MiniCardPresenter";
        this.webCloseViewStatus = -1;
        this.muteState = -1;
        this.isLoadResourceError = false;
        this.isShown = false;
        this.MINI_CARD_BUILD_TYPE = 3;
        this.EXPAND_VIEW_BUILD_TYPE = 4;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.nativeCloseBtnVisibleRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.FloatWebViewPresenter.1
            @Override // java.lang.Runnable
            public void run() {
                FloatWebViewPresenter floatWebViewPresenter = FloatWebViewPresenter.this;
                if (floatWebViewPresenter.webCloseViewStatus != -1) {
                    return;
                }
                floatWebViewPresenter.mWebContentView.setNativeCloseButtonVisibility(0);
            }
        };
        this.mWebContentView = iBaseWebView;
        BaseWebContentModel baseWebContentModel = new BaseWebContentModel();
        this.webContentModel = baseWebContentModel;
        baseWebContentModel.setCommandManager(this.commandManager);
        this.webContentModel.setAdapterModel(this.adapterModel);
        this.webContentModel.setCallbackListener(this);
        this.TEMPLATE_MARK_TYPE = i3 != 273 ? 5 : 4;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void addAdChoice() {
        try {
            CampaignEx campaignEx = this.campaignEx;
            if (campaignEx == null || campaignEx.getPrivacyButtonTemplateVisibility() == 0) {
                return;
            }
            MBAdChoice mBAdChoice = new MBAdChoice(C16315c.m112030m().m111984c());
            mBAdChoice.setCampaign(this.campaignEx);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f), C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f));
            layoutParams.gravity = 8388693;
            layoutParams.bottomMargin = 30;
            layoutParams.rightMargin = 30;
            mBAdChoice.setLayoutParams(layoutParams);
            mBAdChoice.setFeedbackDialogEventListener(new InterfaceC16318a() { // from class: com.mbridge.msdk.newreward.player.presenter.FloatWebViewPresenter.2
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public void close() {
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public void showed() {
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public void summit(String str) {
                }
            });
            this.mWebContentView.addViewToCurrentViewGroup(mBAdChoice);
        } catch (Throwable th) {
            C16489af.m112967b("MiniCardPresenter", th.getMessage());
        }
    }

    private void addWaterMark(String str) {
        try {
            BitmapDrawable bitmapDrawableM111970a = C16315c.m112030m().m111970a(str, 296);
            if (bitmapDrawableM111970a != null) {
                ImageView imageView = new ImageView(C16315c.m112030m().m111984c());
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                C16494ak.m113023a(imageView, bitmapDrawableM111970a, this.mWebContentView.getWebView().getResources().getDisplayMetrics());
                this.mWebContentView.addViewToCurrentViewGroup(imageView);
            }
        } catch (Throwable th) {
            C16489af.m112967b("MiniCardPresenter", th.getMessage());
        }
    }

    private void render(String str) {
        if (TextUtils.isEmpty(str) || this.mWebContentView.getWebView() == null) {
            return;
        }
        this.mWebContentView.getWebView().setHybridCommunicator(this.webContentModel);
        this.mWebContentView.getWebView().setWebViewEventListener(this.webContentModel);
        this.mWebContentView.getWebView().loadUrl(str);
    }

    public void changeNativeCloseButton() {
        int cbd = this.adapterModel.m113676U().getCbd();
        if (cbd < 0) {
            cbd = this.adapterModel.m113764x().m114171b().m115852p();
        }
        this.mHandler.postDelayed(this.nativeCloseBtnVisibleRunnable, ((long) cbd) * 1000);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        IBaseWebView iBaseWebView = this.mWebContentView;
        if (iBaseWebView != null) {
            iBaseWebView.removeTempleFromSuperView(null);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void finish(boolean z2) {
        this.mWebContentView.onDestroyWebContent(this.TEMPLATE_MARK_TYPE);
    }

    public int getCampaignOrientation() {
        try {
            if (this.adapterModel.m113676U() != null) {
                return this.adapterModel.m113676U().getRewardTemplateMode().m112251b();
            }
            return 0;
        } catch (Throwable th) {
            C16489af.m112967b("MiniCardPresenter", th.getMessage());
            return 0;
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() {
        initDataForView(null);
    }

    public String getWebViewShowExtraData() {
        if (this.reward == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", this.reward.m115751a());
            jSONObject2.put("amount", this.reward.m115754b());
            jSONObject2.put("id", "");
            jSONObject.put("userId", "");
            jSONObject.put("reward", jSONObject2);
            jSONObject.put("playVideoMute", this.muteState);
            jSONObject.put("extra", this.adapterModel.m113678W());
            return jSONObject.toString();
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void initDataForView(C17247a c17247a) {
        this.mWebContentView.initViews(false);
        addWaterMark(this.adapterModel.m113663H());
        addAdChoice();
    }

    public void onActivityLifeCycleCallback(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "onDestroy":
                str2 = "onSystemDestory";
                break;
            case "onPause":
                str2 = "onSystemPause";
                break;
            case "onBackPressed":
                str2 = "onSystemBackPressed";
                break;
            case "onResume":
                str2 = "onSystemResume";
                break;
            default:
                str2 = "";
                break;
        }
        if (!TextUtils.isEmpty(str2)) {
            MBCommunicatorUtil.fireEvent(this.mWebContentView.getWebView(), str2, "");
        }
        if (str.equals("onBackPressed") && this.isShown) {
            click(null);
        }
    }

    public void onDetachedFromWindow() {
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void onShown() {
        this.isShown = true;
    }

    public void onWebContentError() {
        if (this.isLoadResourceError) {
            return;
        }
        this.isLoadResourceError = true;
        this.mWebContentView.onDestroyWebContent(this.TEMPLATE_MARK_TYPE);
        this.mWebContentView.removeTempleFromSuperView(this.data.getRootViewGroup());
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void releaseSource() {
    }

    public void renderMRAID(String str) {
        CampaignEx campaignEx;
        try {
            if (TextUtils.isEmpty(str) && (campaignEx = this.campaignEx) != null && !TextUtils.isEmpty(campaignEx.getMraid())) {
                str = "file:////" + this.campaignEx.getMraid();
            }
            render(str);
        } catch (Throwable th) {
            C16489af.m112967b("MiniCardPresenter", th.getMessage());
        }
    }

    public void renderPauseUrl() {
        try {
            if (this.adapterModel.m113676U() != null) {
                String strM113677V = this.adapterModel.m113677V();
                String strM113969i = "";
                if (!TextUtils.isEmpty(strM113677V)) {
                    for (C16685a c16685a : this.adapterModel.m113659D().m114137b().m113914u()) {
                        if (c16685a.m113846g().equals(strM113677V)) {
                            strM113969i = c16685a.m113834a().m113969i();
                            break;
                        }
                    }
                }
                render(strM113969i);
            }
        } catch (Throwable th) {
            C16489af.m112967b("MiniCardPresenter", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
    public void reqFailed(C16309b c16309b) {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
    public void reqSuccessful(Object obj) {
        byte b3;
        int i3 = 0;
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    String string = jSONObject.getString("action");
                    switch (string.hashCode()) {
                        case -1765453640:
                            if (!string.equals("toggleCloseBtn")) {
                                b3 = -1;
                            } else {
                                b3 = 2;
                            }
                            break;
                        case -1488920312:
                            if (!string.equals("onReceivedError")) {
                                b3 = -1;
                            } else {
                                b3 = 4;
                            }
                            break;
                        case -505277536:
                            if (!string.equals("onPageFinished")) {
                                b3 = -1;
                            } else {
                                b3 = 0;
                            }
                            break;
                        case 94750088:
                            if (!string.equals("click")) {
                                b3 = -1;
                            } else {
                                b3 = 5;
                            }
                            break;
                        case 94756344:
                            if (!string.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) {
                                b3 = -1;
                            } else {
                                b3 = 3;
                            }
                            break;
                        case 96046965:
                            if (!string.equals("readyStatus")) {
                                b3 = -1;
                            } else {
                                b3 = 1;
                            }
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    if (b3 == 0) {
                        this.mWebContentView.onWebViewShow(this.TEMPLATE_MARK_TYPE);
                        return;
                    }
                    if (b3 == 1) {
                        if (jSONObject.optInt("status", 1) == 1) {
                            this.mWebContentView.onWebViewShow(this.TEMPLATE_MARK_TYPE);
                            return;
                        } else {
                            onWebContentError();
                            return;
                        }
                    }
                    if (b3 == 2) {
                        int iOptInt = jSONObject.optInt("status", 1);
                        this.webCloseViewStatus = iOptInt;
                        IBaseWebView iBaseWebView = this.mWebContentView;
                        if (iOptInt != 1) {
                            i3 = 4;
                        }
                        iBaseWebView.setNativeCloseButtonVisibility(i3);
                        return;
                    }
                    if (b3 == 3) {
                        this.mWebContentView.onCloseViewClick(3);
                        return;
                    }
                    if (b3 == 4) {
                        onWebContentError();
                        return;
                    }
                    if (b3 != 5) {
                        return;
                    }
                    C16727c c16727c = this.commandManager;
                    c16727c.m114015f(c16727c.m113995a("campaign_redirect", this.redirectModel.setRedirectType(RedirectType.AD_TRACKING_CLICK_URL)), EnumC16730f.CAMPAIGN_REDIRECT);
                    RewardVideoListener rewardVideoListener = this.rewardVideoListener;
                    if (rewardVideoListener != null) {
                        rewardVideoListener.onVideoAdClicked(this.mBridgeIds);
                    }
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("MiniCardPresenter", th.getMessage());
        }
    }

    public void setNotchData(String str) {
        this.webContentModel.sendNotchData(this.mWebContentView.getWebView(), str);
    }
}
