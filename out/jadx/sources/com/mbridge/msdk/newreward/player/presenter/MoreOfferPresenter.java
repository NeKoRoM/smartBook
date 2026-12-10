package com.mbridge.msdk.newreward.player.presenter;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.imodel.IMoreOfferModel;
import com.mbridge.msdk.newreward.player.iview.IMoreOfferTemplateView;
import com.mbridge.msdk.newreward.player.model.MoreOfferModel;
import com.mbridge.msdk.newreward.player.redirect.MoreOfferRedirectModel;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.widget.MBridgeRelativeLayout;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MoreOfferPresenter extends AbsPresenter {
    List<Integer> ImageLoadReadyCountList;
    private final String TAG;
    private int admf;
    private int admftm;
    private InterfaceC16657b callOutReqCallBack;
    IMoreOfferModel iMoreOfferModel;
    IMoreOfferTemplateView iMoreOfferTemplateView;
    int iconBufferCount;
    private final ImageLoadCountCallBack imageLoadCountCallBack;
    int initCanShowMaxCount;
    boolean isShown;
    LinearLayout linearLayout;
    C16686b moreOfferMBridgeCampaigns;
    MoreOfferModel moreOfferModel;
    MoreOfferRedirectModel moreOfferRedirectModel;
    private int moreOfferType;

    /* JADX INFO: loaded from: classes9.dex */
    interface ImageLoadCountCallBack {
        void loadCountCallback();
    }

    /* JADX INFO: loaded from: classes6.dex */
    private class MoreOfferBuildCallback implements InterfaceC16657b {
        private MoreOfferBuildCallback() {
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public void reqFailed(C16309b c16309b) {
            if (MoreOfferPresenter.this.callOutReqCallBack == null) {
                return;
            }
            MoreOfferPresenter.this.callOutReqCallBack.reqFailed(c16309b);
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public void reqSuccessful(Object obj) {
            IMoreOfferTemplateView iMoreOfferTemplateView = MoreOfferPresenter.this.iMoreOfferTemplateView;
            if (iMoreOfferTemplateView == null) {
                return;
            }
            try {
                iMoreOfferTemplateView.addViewToObservableScrollView((View) obj);
                MoreOfferPresenter moreOfferPresenter = MoreOfferPresenter.this;
                moreOfferPresenter.linearLayout = (LinearLayout) obj;
                moreOfferPresenter.addMoreOfferLikeText();
                MoreOfferPresenter moreOfferPresenter2 = MoreOfferPresenter.this;
                if (moreOfferPresenter2.rootParentView != null) {
                    moreOfferPresenter2.calculateCanShowCount();
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    private class MoreOfferCampaignRequestCallback implements InterfaceC16657b {
        private MoreOfferCampaignRequestCallback() {
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public void reqFailed(C16309b c16309b) {
            IMoreOfferModel iMoreOfferModel = MoreOfferPresenter.this.iMoreOfferModel;
            if (iMoreOfferModel != null) {
                iMoreOfferModel.onMoreOfferRes(c16309b.m111943a() + "", "2", "1");
            }
            C16489af.m112967b("", c16309b.m111952b());
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public void reqSuccessful(Object obj) {
            try {
                if (obj instanceof C16686b) {
                    C16686b c16686b = (C16686b) obj;
                    MoreOfferPresenter.this.moreOfferMBridgeCampaigns = c16686b;
                    if (c16686b.m113856E() == null || MoreOfferPresenter.this.moreOfferMBridgeCampaigns.m113856E().size() < 5) {
                        IMoreOfferModel iMoreOfferModel = MoreOfferPresenter.this.iMoreOfferModel;
                        if (iMoreOfferModel != null) {
                            iMoreOfferModel.onMoreOfferRes("12930014", "2", "1");
                            return;
                        }
                        return;
                    }
                    IMoreOfferModel iMoreOfferModel2 = MoreOfferPresenter.this.iMoreOfferModel;
                    if (iMoreOfferModel2 != null) {
                        iMoreOfferModel2.onMoreOfferRes("1", "1");
                    }
                    MoreOfferPresenter moreOfferPresenter = MoreOfferPresenter.this;
                    C16727c c16727c = moreOfferPresenter.commandManager;
                    c16727c.m114014e(c16727c.m113995a("campaign", moreOfferPresenter.campaignEx, "more_offer_campaign", obj, "command_type", EnumC16730f.BUILD_MORE_OFFER), new MoreOfferBuildCallback());
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public MoreOfferPresenter(IMoreOfferTemplateView iMoreOfferTemplateView) {
        super(iMoreOfferTemplateView);
        this.TAG = "MoreOfferTemplatePresenter";
        this.iconBufferCount = 2;
        this.ImageLoadReadyCountList = new ArrayList();
        this.isShown = false;
        this.imageLoadCountCallBack = new ImageLoadCountCallBack() { // from class: com.mbridge.msdk.newreward.player.presenter.MoreOfferPresenter.1
            @Override // com.mbridge.msdk.newreward.player.presenter.MoreOfferPresenter.ImageLoadCountCallBack
            public void loadCountCallback() {
                MoreOfferPresenter moreOfferPresenter = MoreOfferPresenter.this;
                if (moreOfferPresenter.isShown) {
                    return;
                }
                int size = moreOfferPresenter.ImageLoadReadyCountList.size();
                MoreOfferPresenter moreOfferPresenter2 = MoreOfferPresenter.this;
                if (size < moreOfferPresenter2.initCanShowMaxCount || moreOfferPresenter2.callOutReqCallBack == null) {
                    return;
                }
                MoreOfferPresenter moreOfferPresenter3 = MoreOfferPresenter.this;
                moreOfferPresenter3.isShown = true;
                if (!moreOfferPresenter3.moreOfferModel.mImpressionId.contains(0)) {
                    MoreOfferPresenter.this.setItemRedirectModel(0);
                    MoreOfferPresenter.this.doMoreOfferOnlyImpression();
                }
                MoreOfferPresenter.this.callOutReqCallBack.reqSuccessful(MoreOfferPresenter.this.rootParentView);
                MoreOfferPresenter.this.linearLayout.postDelayed(new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.MoreOfferPresenter.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MoreOfferPresenter.this.checkItemVisibleState();
                        MoreOfferPresenter.this.reportAdmfImpression();
                    }
                }, 500L);
                MoreOfferPresenter.this.iMoreOfferModel.onMoreOfferShow(MoreOfferPresenter.this.moreOfferType + "");
            }
        };
        this.iMoreOfferTemplateView = (IMoreOfferTemplateView) Proxy.newProxyInstance(iMoreOfferTemplateView.getClass().getClassLoader(), new Class[]{IMoreOfferTemplateView.class}, new C16784e(iMoreOfferTemplateView, this.adapterModel, this.commandManager));
        this.moreOfferModel = new MoreOfferModel(this.commandManager);
        if (this.adapterModel.m113660E() != null && this.adapterModel.m113660E().f124903a != null) {
            this.moreOfferModel.mImpressionId.addAll(this.adapterModel.m113660E().f124903a);
        }
        this.iMoreOfferModel = (IMoreOfferModel) Proxy.newProxyInstance(this.moreOfferModel.getClass().getClassLoader(), new Class[]{IMoreOfferModel.class}, new C16784e(this.moreOfferModel, this.adapterModel, this.commandManager));
        MoreOfferRedirectModel moreOfferRedirectModel = new MoreOfferRedirectModel();
        this.moreOfferRedirectModel = moreOfferRedirectModel;
        moreOfferRedirectModel.setContext(this.context);
        this.moreOfferRedirectModel.setSettingModel(this.adapterModel.m113764x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMoreOfferLikeText() {
        if (this.iMoreOfferTemplateView == null) {
            return;
        }
        try {
            if (C16485ab.m112929t(C16315c.m112030m().m111984c()).contains("zh")) {
                this.iMoreOfferTemplateView.addMoreOfferLikeText("猜你喜欢", C16494ak.m113019a(C16315c.m112030m().m111984c(), 30.0f));
            } else {
                this.iMoreOfferTemplateView.addMoreOfferLikeText("Just\nfor\nYou", 0);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateCanShowCount() {
        LinearLayout linearLayout = this.linearLayout;
        if (linearLayout == null || linearLayout.getChildCount() <= 5) {
            return;
        }
        try {
            this.initCanShowMaxCount = ((C16494ak.m113066f(C16315c.m112030m().m111984c()) - C16494ak.m113019a(C16315c.m112030m().m111984c(), 40.0f)) / C16494ak.m113019a(C16315c.m112030m().m111984c(), 70.0f)) + this.admf;
            if (this.linearLayout.getChildCount() < this.initCanShowMaxCount) {
                this.initCanShowMaxCount = this.linearLayout.getChildCount();
            }
            if (this.linearLayout.getChildCount() >= this.initCanShowMaxCount) {
                for (int i3 = 0; i3 < this.initCanShowMaxCount; i3++) {
                    View childAt = this.linearLayout.getChildAt(i3);
                    if (childAt != null) {
                        loadIconImageUrl(childAt, i3);
                    }
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkItemVisibleState() {
        View childAt;
        if (this.linearLayout == null) {
            return;
        }
        for (int i3 = 0; i3 < this.linearLayout.getChildCount(); i3++) {
            try {
                this.moreOfferRedirectModel.setItemPositionId(i3);
                if (!this.moreOfferModel.mImpressionId.contains(Integer.valueOf(i3)) && (childAt = this.linearLayout.getChildAt(i3)) != null) {
                    setItemRedirectModel(i3);
                    setMoreOfferItemClickListener(childAt);
                    doMoreOfferImpression(childAt, i3);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        }
    }

    private void doMoreOfferImpression(View view, int i3) {
        List<Integer> list;
        if (this.moreOfferModel == null) {
            return;
        }
        try {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            boolean z2 = rect.width() > view.getMeasuredWidth() / 5;
            if (!globalVisibleRect || !z2) {
                if (this.iconBufferCount <= 2 && (list = this.ImageLoadReadyCountList) != null && !list.contains(Integer.valueOf(i3))) {
                    loadIconImageUrl(view, i3);
                }
                this.iconBufferCount++;
                return;
            }
            this.iconBufferCount = 1;
            List<Integer> list2 = this.ImageLoadReadyCountList;
            if (list2 != null && !list2.contains(Integer.valueOf(i3))) {
                loadIconImageUrl(view, i3);
            }
            this.moreOfferModel.eventImpression(this.moreOfferRedirectModel);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doMoreOfferOnlyImpression() {
        MoreOfferModel moreOfferModel = this.moreOfferModel;
        if (moreOfferModel == null) {
            return;
        }
        moreOfferModel.eventOnlyImpression(this.moreOfferRedirectModel);
    }

    private CampaignEx getCampaignEx(int i3) {
        CampaignEx campaignEx;
        try {
            if (this.adapterModel.m113660E() == null) {
                return null;
            }
            int i4 = this.moreOfferType;
            if (i4 != 1) {
                if (i4 != 2 || this.adapterModel.m113660E().m114156b() == null || this.adapterModel.m113660E().m114156b().m113856E() == null || this.adapterModel.m113660E().m114156b().m113856E().isEmpty()) {
                    return null;
                }
                campaignEx = this.adapterModel.m113660E().m114156b().m113856E().get(i3);
            } else {
                if (this.adapterModel.m113660E().m114153a() == null || this.adapterModel.m113660E().m114153a().m113856E() == null || this.adapterModel.m113660E().m114153a().m113856E().isEmpty()) {
                    return null;
                }
                campaignEx = this.adapterModel.m113660E().m114153a().m113856E().get(i3);
            }
            return campaignEx;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e3.printStackTrace();
            return null;
        }
    }

    private void loadIconImageUrl(View view, final int i3) {
        C16686b c16686b = this.moreOfferMBridgeCampaigns;
        if (c16686b == null) {
            return;
        }
        try {
            List<CampaignEx> listM113856E = c16686b.m113856E();
            if (listM113856E == null || listM113856E.size() <= i3) {
                return;
            }
            final RoundImageView roundImageView = (RoundImageView) view.findViewById(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_end_card_item_iv", "id"));
            C16404b.m112516a(C16315c.m112030m().m111984c()).m112518a(listM113856E.get(i3).getIconUrl(), new InterfaceC16405c() { // from class: com.mbridge.msdk.newreward.player.presenter.MoreOfferPresenter.2
                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public void onSuccessLoad(Bitmap bitmap, String str) {
                    if (bitmap != null) {
                        try {
                            List<Integer> list = MoreOfferPresenter.this.ImageLoadReadyCountList;
                            if (list != null) {
                                list.add(Integer.valueOf(i3));
                            }
                            roundImageView.setBorderRadius(13);
                            roundImageView.setImageBitmap(bitmap);
                            MoreOfferPresenter.this.imageLoadCountCallBack.loadCountCallback();
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                e3.printStackTrace();
                            }
                        }
                    }
                }
            });
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportAdmfImpression() {
        for (int i3 = 0; i3 < this.initCanShowMaxCount; i3++) {
            try {
                if (!this.moreOfferModel.mImpressionId.contains(Integer.valueOf(i3))) {
                    this.moreOfferRedirectModel.setItemPositionId(i3);
                    setItemRedirectModel(i3);
                    this.moreOfferModel.eventImpression(this.moreOfferRedirectModel);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItemRedirectModel(int i3) {
        if (this.adapterModel == null || this.moreOfferRedirectModel == null) {
            return;
        }
        try {
            String str = "117361";
            CampaignEx campaignEx = getCampaignEx(i3);
            String strM113098a = "";
            if (campaignEx != null) {
                this.moreOfferRedirectModel.setCampaignEx(campaignEx);
                strM113098a = C16500aq.m113098a(campaignEx.getendcard_url(), "mof_testuid");
                if (TextUtils.isEmpty(strM113098a)) {
                    strM113098a = C16500aq.m113098a(campaignEx.getendcard_url(), "mof_uid");
                }
            }
            if (!TextUtils.isEmpty(strM113098a)) {
                str = strM113098a;
            }
            this.moreOfferRedirectModel.setUnitId(str);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    private void setMoreOfferItemClickListener(View view) {
        if (view == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.newreward.player.presenter.MoreOfferPresenter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                MoreOfferPresenter moreOfferPresenter = MoreOfferPresenter.this;
                MoreOfferModel moreOfferModel = moreOfferPresenter.moreOfferModel;
                if (moreOfferModel == null) {
                    return;
                }
                try {
                    moreOfferModel.eventClickUrl(moreOfferPresenter.moreOfferRedirectModel);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
        });
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        if (this.iMoreOfferTemplateView == null || view == null || view.getId() != filterFindViewId(false, "mbridge_reward_end_card_like_tv")) {
            return;
        }
        this.iMoreOfferTemplateView.setObservableScrollViewVisible();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void finish(boolean z2) {
    }

    public void getAdMFTmValue(int i3) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject(this.campaignEx.getMoreOfferJsonData());
            if (i3 != 1) {
                jSONObject = i3 != 2 ? null : jSONObject2.getJSONObject(CampaignEx.ENDCARD_URL);
            } else {
                jSONObject = jSONObject2.getJSONObject("template_url");
            }
            if (jSONObject != null) {
                if (jSONObject.has(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM)) {
                    this.admftm = jSONObject.getInt(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM);
                }
                if (jSONObject.has(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF)) {
                    this.admf = jSONObject.getInt(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF);
                }
            }
        } catch (Exception e3) {
            C16489af.m112967b("MoreOfferTemplatePresenter", e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() {
        if (this.iMoreOfferTemplateView == null) {
            return;
        }
        try {
            MBridgeRelativeLayout mBridgeRelativeLayout = (MBridgeRelativeLayout) LayoutInflater.from(this.context).inflate(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_more_offer_view", TtmlNode.TAG_LAYOUT), (ViewGroup) null, false);
            if (mBridgeRelativeLayout != null) {
                this.iMoreOfferTemplateView.addViewToCurrentViewGroup(mBridgeRelativeLayout);
                mBridgeRelativeLayout.setBackgroundColor(-1);
            }
            this.iMoreOfferTemplateView.initViews(false);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void initDataForView(C17247a c17247a) {
    }

    public void onTouch(View view) {
        if (view == null || view.getId() != filterFindViewId(false, "mbridge_moreoffer_hls")) {
            return;
        }
        checkItemVisibleState();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void releaseSource() {
    }

    public void setIReqCallBack(InterfaceC16657b interfaceC16657b) {
        this.callOutReqCallBack = interfaceC16657b;
    }

    public void syncLoad(int i3) {
        this.moreOfferType = i3;
        if (this.campaignEx == null) {
            return;
        }
        getAdMFTmValue(i3);
        try {
            if (i3 == 1) {
                this.iMoreOfferModel.onMoreOfferReq("1");
                C16727c c16727c = this.commandManager;
                c16727c.m114014e(c16727c.m113995a("campaign", this.campaignEx, "command_type", EnumC16730f.REQ_MORE_OFFER_CAMPAIGN, "more_offer_type", 1, "adapter_model", this.adapterModel), new MoreOfferCampaignRequestCallback());
            } else {
                if (i3 != 2) {
                    return;
                }
                if (this.adapterModel.m113660E().m114156b() != null) {
                    this.moreOfferMBridgeCampaigns = this.adapterModel.m113660E().m114156b();
                    if (this.adapterModel.m113660E().m114156b().m113856E().size() >= 5) {
                        C16727c c16727c2 = this.commandManager;
                        c16727c2.m114014e(c16727c2.m113995a("campaign", this.campaignEx, "more_offer_campaign", this.adapterModel.m113660E().m114156b(), "command_type", EnumC16730f.BUILD_MORE_OFFER), new MoreOfferBuildCallback());
                    }
                } else {
                    this.iMoreOfferModel.onMoreOfferReq("1");
                    C16727c c16727c3 = this.commandManager;
                    c16727c3.m114014e(c16727c3.m113995a("campaign", this.campaignEx, "command_type", EnumC16730f.REQ_MORE_OFFER_CAMPAIGN, "more_offer_type", 2, "adapter_model", this.adapterModel), new MoreOfferCampaignRequestCallback());
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
