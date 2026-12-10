package com.mbridge.msdk.video.dynview.moffer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.p265e.C16429b;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.tracker.network.C17152h;
import com.mbridge.msdk.video.dynview.endcard.expose.OnItemExposeListener;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17261g;
import com.mbridge.msdk.video.dynview.p324f.C17263a;
import com.mbridge.msdk.video.dynview.p324f.C17265b;
import com.mbridge.msdk.video.dynview.p324f.p325a.AbstractC17264a;
import com.mbridge.msdk.video.dynview.p327h.C17268b;
import com.mbridge.msdk.video.dynview.widget.MBridgeRelativeLayout;
import com.mbridge.msdk.video.dynview.widget.ObservableScrollView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class MOfferModel implements NoProGuard {
    private static final String MOF_LOAD_RESULT_CODE_OFFER_LESS_THAN_5 = "12930014";
    private static final String MOF_LOAD_RESULT_FAILED = "2";
    private static final String MOF_LOAD_RESULT_SUCCESS = "1";
    private static final String TAG = "MOfferModel";
    private int admf;
    private int admftm;
    private List<Integer> cacheImpressionReportList;
    private List<Integer> cacheOnlyImpressionReportList;
    private boolean isShowMoreOffer;
    private CampaignUnit mCampaignUnit;
    private Context mContext;
    private LinearLayout mLinearLayout;
    private CampaignEx mMainOfferCampaignEx;
    private InterfaceC17261g mMoreOfferLayoutListener;
    private InterfaceC17366a mNotifyListener;
    private ObservableScrollView mObservableScrollView;
    private C16436e mParam;
    private String mRid;
    private String mUnitId;
    private MBridgeRelativeLayout viewMofferLayout;
    private final String VALUE_MOF_TYPE = "1";
    private final String VALUE_H5_TYPE = "1";
    private final String VALUE_MOF = "1";
    private final String VALUE_COUNTRY_CODE = "CN";
    private final String VALUE_MOF_VER = "1";
    private final String VALUE_OFF_SET = "0";
    private final String VALUE_CATEGORY = "0";
    private final String VALUE_ONLY_IMPRESSION = "1";
    private final String VALUE_PING_MODE = "1";
    private final String VALUE_HTTP_REQ = "2";
    private final String VALUE_AD_NUM = "20";
    private final String VALUE_TNUM = "20";
    private final String VALUE_API_VERSION = "2.3";
    private final String VALUE_DEFAULT_VIDEO_TEMP_ID = "404";

    /* JADX INFO: renamed from: K */
    private final String f126217K = CampaignEx.JSON_KEY_AD_K;
    private final String MOF_TEST_UID = "mof_testuid";
    private final String MCC = "mcc";
    private final String MOF_UID = "mof_uid";
    private final String MNC = "mnc";
    private final String RV_TID = "rv_tid";
    private final String EC_ID = "ecid";
    private final String TP_LGP = "tplgp";
    private final String V_FMD5 = "v_fmd5";
    private final String I_FMD5 = "i_fmd5";
    private final String APP_ID = "app_id";
    private final String SIGN = "sign";
    private final String PARENT_UNIT = "parent_unit";

    /* JADX INFO: renamed from: E */
    private final String f126216E = "e";
    private final String MOF_TYPE = "mof_type";
    private final String H5_TYPE = "h5_type";
    private final String MOF = "mof";
    private final String COUNTRY_CODE = "country_code";
    private final String MOF_VER = "mof_ver";
    private final String CRT_CID = "crt_cid";
    private final String CRT_RID = "crt_rid";
    private final String H5_T = "h5_t";
    private final String MOF_T = "mof_t";
    private final String MOF_DATA = "mof_data";
    private final String OFFER_ID = "offer_id";
    private final String OFF_SET = "offset";
    private final String CATEGORY = "category";
    private final String ONLY_IMPRESSION = "only_impression";
    private final String PING_MODE = "ping_mode";
    private final String HTTP_REQ = "http_req";
    private final String AD_NUM = "ad_num";
    private final String TNUM = "tnum";
    private final String API_VERSION = "api_version";
    private final String MOF_DOMAIN = "mof_domain";
    private final String PARENT_ID = "parent_id";
    private final String MOF_PARENT_ID = "mof_parent_id";
    private final String MOF_CALLBACK_DATE = "mcd";
    private final String UC_PARENT_UNIT = "uc_parent_unit";
    private final String DEFAULT_PATH_V3 = "/openapi/ad/v3";
    private final String PARENT_EXCHANGE = "parent_exchange";
    private final String PARENT_AD_TYPE = "parent_ad_type";
    private final String PARENT_TEMPLATE_ID = "parent_template_id";
    private final String ONE_ID = "oneId";
    private final String DY_VIEW = "dy_view";
    private final String MORE_OFFER_DEFAULT_UNIT_ID = "117361";
    private final String MORE_OFFER_DEFAULT_APP_ID = "92762";
    private final String MORE_OFFER_DEFAULT_APP_KEY = "936dcbdd57fe235fd7cf61c2e93da3c4";
    private final String MORE_OFFER_LOAD_SUCCESS = "more offer load success";
    private final String MORE_OFFER_LOAD_FAILED = "more offer load failed";
    private final String MORE_OFFER_SHOW = "more offer show";
    private final String MORE_OFFER_CLICK = "more offer click";
    private final String MORE_OFFER_SHOW_FAILED = "more offer show fail";
    private final String UNIT_ID = MBridgeConstans.PROPERTIES_UNIT_ID;
    private final String R_ID = "r_id";
    private final int DO_ACTION_IMPRESSION = 0;
    private final int DO_ACTION_ONLY_IMPRESSION = 1;
    private volatile boolean hasReportMoreOfferLoad = false;
    private volatile boolean hasReportMoreOfferShow = false;
    private int bitmapSuccessCount = 0;
    private List<Integer> mImpressionId = new ArrayList();
    private int mControlShowSize = 0;
    private boolean isOnlyImpShow = false;
    private boolean mHasReportMofScenes = false;
    private boolean mIsRetry = false;
    private int mFromType = 0;
    private OnItemExposeListener onItemExposeListener = new OnItemExposeListener() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.1
        @Override // com.mbridge.msdk.video.dynview.endcard.expose.OnItemExposeListener
        public final void onItemViewFirstVisible() {
            if (MOfferModel.this.viewMofferLayout == null || !MOfferModel.this.isOnlyImpShow) {
                return;
            }
            if (MOfferModel.this.viewMofferLayout.getVisibility() == 0) {
                try {
                    C17263a.m115182a(MOfferModel.this.mCampaignUnit, 0, 1, "117361");
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            if (MOfferModel.this.cacheOnlyImpressionReportList == null) {
                MOfferModel.this.cacheOnlyImpressionReportList = new ArrayList();
            }
            MOfferModel.this.cacheOnlyImpressionReportList.add(0);
        }

        @Override // com.mbridge.msdk.video.dynview.endcard.expose.OnItemExposeListener
        public final void onItemViewVisible(boolean z2, int i3) {
            if (MOfferModel.this.viewMofferLayout == null) {
                return;
            }
            if (MOfferModel.this.viewMofferLayout.getVisibility() != 0) {
                if (MOfferModel.this.cacheImpressionReportList == null) {
                    MOfferModel.this.cacheImpressionReportList = new ArrayList();
                }
                if (MOfferModel.this.cacheImpressionReportList.contains(Integer.valueOf(i3))) {
                    return;
                }
                MOfferModel.this.cacheImpressionReportList.add(Integer.valueOf(i3));
                return;
            }
            if (!MOfferModel.this.hasReportMoreOfferShow) {
                C17263a.m115181a(MOfferModel.this.mMainOfferCampaignEx, C16315c.m112030m().m111984c(), "more offer show", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                MOfferModel.this.hasReportMoreOfferShow = true;
            }
            try {
                C17263a.m115182a(MOfferModel.this.mCampaignUnit, i3, 0, "117361");
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    };
    private InterfaceC17288c mMoreOfferShowCallBack = new InterfaceC17288c() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.2
        @Override // com.mbridge.msdk.video.dynview.moffer.InterfaceC17288c
        /* JADX INFO: renamed from: a */
        public final void mo115277a(List<View> list) {
            TextView textView;
            if (MOfferModel.this.viewMofferLayout == null || (textView = (TextView) MOfferModel.this.viewMofferLayout.findViewById(MOfferModel.this.findID("mbridge_reward_end_card_like_tv"))) == null) {
                return;
            }
            textView.setVisibility(0);
        }
    };

    static /* synthetic */ int access$2208(MOfferModel mOfferModel) {
        int i3 = mOfferModel.bitmapSuccessCount;
        mOfferModel.bitmapSuccessCount = i3 + 1;
        return i3;
    }

    private void addLikeTextView() {
        TextView textView;
        MBridgeRelativeLayout mBridgeRelativeLayout = this.viewMofferLayout;
        if (mBridgeRelativeLayout == null || (textView = (TextView) mBridgeRelativeLayout.findViewById(findID("mbridge_reward_end_card_like_tv"))) == null) {
            return;
        }
        textView.setTextColor(Color.parseColor("#FF000000"));
        textView.setTextSize(10.0f);
        if (C16485ab.m112929t(C16315c.m112030m().m111984c()).contains("zh")) {
            textView.setEms(1);
            textView.getLayoutParams().width = C16494ak.m113019a(C16315c.m112030m().m111984c(), 30.0f);
            textView.setText("猜你喜欢");
        } else {
            textView.setText("Just\nfor\nYou");
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MOfferModel.this.mObservableScrollView != null) {
                    if (MOfferModel.this.mObservableScrollView.getVisibility() == 0) {
                        MOfferModel.this.mObservableScrollView.setVisibility(8);
                    } else {
                        MOfferModel.this.mObservableScrollView.setVisibility(0);
                    }
                }
                try {
                    new C17268b().m115211a(MOfferModel.this.mLinearLayout, 300L);
                } catch (Exception e3) {
                    C16489af.m112967b(MOfferModel.TAG, e3.getMessage());
                }
            }
        });
    }

    private View buildItemView(final int i3) {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        final View viewInflate = LayoutInflater.from(this.mContext).inflate(C16526x.m113181a(context, "mbridge_reward_end_card_more_offer_item", TtmlNode.TAG_LAYOUT), (ViewGroup) null, false);
        int iM113181a = C16526x.m113181a(this.mContext, "mbridge_reward_end_card_item_iv", "id");
        if (viewInflate == null) {
            return null;
        }
        setOfferData(this.mCampaignUnit.getAds(), i3, (RoundImageView) viewInflate.findViewById(iM113181a), (TextView) viewInflate.findViewById(C16526x.m113181a(this.mContext, "mbridge_reward_end_card_item_title_tv", "id")));
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CampaignEx campaignEx;
                try {
                    if (MOfferModel.this.mCampaignUnit == null || MOfferModel.this.mCampaignUnit.ads == null || MOfferModel.this.mCampaignUnit.ads.size() <= 0 || (campaignEx = MOfferModel.this.mCampaignUnit.ads.get(i3)) == null) {
                        return;
                    }
                    if (MOfferModel.this.mNotifyListener != null) {
                        MOfferModel mOfferModel = MOfferModel.this;
                        mOfferModel.callBackClick(mOfferModel.mNotifyListener);
                    }
                    C17263a.m115181a(MOfferModel.this.mMainOfferCampaignEx, C16315c.m112030m().m111984c(), "more offer click", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                    C17263a.m115180a(C16315c.m112030m().m111984c(), campaignEx, MOfferModel.this.mUnitId, viewInflate);
                } catch (Exception e3) {
                    C16489af.m112967b(MOfferModel.TAG, e3.getMessage());
                }
            }
        });
        return viewInflate;
    }

    private void buildRequestParams(CampaignEx campaignEx) {
        String strM111375r;
        if (campaignEx == null) {
            return;
        }
        this.mParam = new C16436e();
        String campaignUnitId = campaignEx.getCampaignUnitId();
        String id = campaignEx.getId();
        String requestIdNotice = campaignEx.getRequestIdNotice();
        campaignEx.getRequestId();
        String strM113098a = C16500aq.m113098a(campaignEx.getendcard_url(), "mof_testuid");
        if (TextUtils.isEmpty(strM113098a)) {
            strM113098a = C16500aq.m113098a(campaignEx.getendcard_url(), "mof_uid");
        }
        String strM111997k = C16315c.m112030m().m111997k();
        try {
            strM111375r = (TextUtils.isEmpty(strM111997k) || C16181h.m111482a().m111490b(strM111997k) == null) ? "CN" : C16181h.m111482a().m111490b(strM111997k).m111375r();
        } catch (Exception unused) {
        }
        String strM113098a2 = C16500aq.m113098a(campaignEx.getendcard_url(), "mcc");
        String strM113098a3 = C16500aq.m113098a(campaignEx.getendcard_url(), "mnc");
        String strM113098a4 = C16500aq.m113098a(campaignEx.getendcard_url(), "rv_tid");
        String strM113098a5 = campaignEx.getendcard_url().contains("ecid") ? C16500aq.m113098a(campaignEx.getendcard_url(), "ecid") : String.valueOf(campaignEx.getEcTemplateId());
        String strM113098a6 = C16500aq.m113098a(campaignEx.getendcard_url(), "tplgp");
        String strM113098a7 = C16500aq.m113098a(campaignEx.getendcard_url(), "v_fmd5");
        String strM113098a8 = C16500aq.m113098a(campaignEx.getendcard_url(), "i_fmd5");
        C16429b.m112578a(this.mParam, "app_id", C16315c.m112030m().m111997k());
        C16429b.m112578a(this.mParam, "sign", SameMD5.getMD5(strM111997k + C16315c.m112030m().m111980b()));
        String str = "";
        C16429b.m112578a(this.mParam, "r_id", TextUtils.isEmpty(requestIdNotice) ? "" : requestIdNotice);
        C16429b.m112578a(this.mParam, "e", Arrays.toString(new String[]{id}));
        C16429b.m112578a(this.mParam, "mof_type", "1");
        C16429b.m112578a(this.mParam, "h5_type", "1");
        C16429b.m112578a(this.mParam, "mof", "1");
        C16429b.m112578a(this.mParam, "country_code", TextUtils.isEmpty(strM111375r) ? "CN" : strM111375r);
        C16429b.m112578a(this.mParam, "mof_ver", "1");
        this.mParam.m112603a("parent_exchange", "");
        int adType = campaignEx.getAdType();
        if (adType == 94) {
            str = "rewarded_video";
        } else if (adType == 287) {
            str = "interstitial_video";
        }
        this.mParam.m112603a("parent_ad_type", str);
        this.mParam.m112603a("oneId", campaignEx.getReq_ext_data());
        if (TextUtils.isEmpty(strM113098a5)) {
            this.mParam.m112603a("parent_template_id", "404");
        } else {
            this.mParam.m112603a("parent_template_id", strM113098a5);
        }
        if (TextUtils.isEmpty(strM113098a)) {
            C16429b.m112578a(this.mParam, "uc_parent_unit", campaignUnitId);
        } else {
            C16429b.m112578a(this.mParam, "parent_unit", campaignUnitId);
        }
        C16429b.m112578a(this.mParam, "mnc", strM113098a3);
        C16429b.m112578a(this.mParam, "mcc", strM113098a2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("crt_cid", id);
            jSONObject.put("crt_rid", requestIdNotice);
            jSONObject.put("rv_tid", strM113098a4);
            jSONObject.put("ecid", strM113098a5);
            jSONObject.put("tplgp", strM113098a6);
            jSONObject.put("v_fmd5", strM113098a7);
            jSONObject.put("i_fmd5", strM113098a8);
            jSONObject.put("h5_t", 1);
            jSONObject.put("mof_t", 1);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        C16429b.m112578a(this.mParam, "mof_data", jSONObject.toString());
        C16429b.m112578a(this.mParam, "offer_id", id);
        C16429b.m112578a(this.mParam, "offset", "0");
        C16429b.m112578a(this.mParam, "category", "0");
        C16429b.m112578a(this.mParam, "only_impression", "1");
        C16429b.m112578a(this.mParam, "ping_mode", "1");
        C16429b.m112578a(this.mParam, "http_req", "2");
        C16429b.m112578a(this.mParam, "ad_num", "20");
        C16429b.m112578a(this.mParam, "tnum", "20");
        C16429b.m112578a(this.mParam, "api_version", "2.3");
        if (TextUtils.isEmpty(strM113098a)) {
            C16429b.m112578a(this.mParam, "app_id", "92762");
            C16429b.m112578a(this.mParam, "sign", SameMD5.getMD5("92762936dcbdd57fe235fd7cf61c2e93da3c4"));
            strM113098a = "117361";
        }
        C16429b.m112578a(this.mParam, MBridgeConstans.PROPERTIES_UNIT_ID, strM113098a);
        C16429b.m112578a(this.mParam, "dy_view", "1");
    }

    private void buildScrollViewGroup() {
        if (this.mContext == null || this.viewMofferLayout == null || this.mMainOfferCampaignEx == null) {
            return;
        }
        this.mLinearLayout = new LinearLayout(this.mContext);
        this.mLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        this.mLinearLayout.setOrientation(0);
        this.mLinearLayout.setGravity(17);
        for (int i3 = 0; i3 < this.mCampaignUnit.ads.size(); i3++) {
            View viewBuildItemView = buildItemView(i3);
            if (viewBuildItemView != null) {
                this.mLinearLayout.addView(viewBuildItemView);
            }
        }
        this.mObservableScrollView.addView(this.mLinearLayout);
        this.mObservableScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 1) {
                    return false;
                }
                MOfferModel.this.checkViewVisiableState();
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callBackClick(InterfaceC17366a interfaceC17366a) {
        if (interfaceC17366a == null) {
            return;
        }
        interfaceC17366a.mo115024a(128, "");
    }

    private void createMoreOfferList() {
        MBridgeRelativeLayout mBridgeRelativeLayout = this.viewMofferLayout;
        if (mBridgeRelativeLayout == null) {
            return;
        }
        this.mObservableScrollView = (ObservableScrollView) mBridgeRelativeLayout.findViewById(findID("mbridge_moreoffer_hls"));
        buildScrollViewGroup();
        addLikeTextView();
        showView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createMoreOfferView() {
        CampaignUnit campaignUnit = this.mCampaignUnit;
        if (campaignUnit == null || this.mContext == null || campaignUnit.getAds() == null || this.mCampaignUnit.getAds().size() == 0) {
            return;
        }
        setMoreOfferLayoutCallBack();
        createMoreOfferList();
    }

    private void doAdmfContorl() {
        JSONObject jSONObject;
        try {
            CampaignEx campaignEx = this.mMainOfferCampaignEx;
            if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getMoreOfferJsonData())) {
                JSONObject jSONObject2 = new JSONObject(this.mMainOfferCampaignEx.getMoreOfferJsonData());
                int i3 = this.mFromType;
                if (i3 != 1) {
                    jSONObject = i3 != 2 ? null : jSONObject2.getJSONObject(CampaignEx.ENDCARD_URL);
                } else {
                    jSONObject = jSONObject2.getJSONObject("template_url");
                }
                if (jSONObject == null) {
                    return;
                }
                if (jSONObject.has(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM)) {
                    this.admftm = jSONObject.getInt(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM);
                }
                if (jSONObject.has(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF)) {
                    this.admf = jSONObject.getInt(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF);
                }
            }
        } catch (Exception e3) {
            C16489af.m112967b(TAG, e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doControllableImpOnRequest() {
        CampaignUnit campaignUnit = this.mCampaignUnit;
        if (campaignUnit == null) {
            return;
        }
        try {
            C17263a.m115182a(campaignUnit, 0, 1, "117361");
            this.isOnlyImpShow = true;
            if (this.mCampaignUnit.getAds() == null) {
                return;
            }
            int size = this.mCampaignUnit.getAds().size();
            if (this.admf >= size) {
                this.admf = size;
            }
            if (this.mImpressionId == null) {
                this.mImpressionId = new ArrayList();
            }
            for (int i3 = 0; i3 < this.admf; i3++) {
                if (!this.mImpressionId.contains(Integer.valueOf(i3))) {
                    C17263a.m115182a(this.mCampaignUnit, i3, 0, "117361");
                    this.mImpressionId.add(Integer.valueOf(i3));
                }
            }
        } catch (Exception e3) {
            C16489af.m112967b(TAG, e3.getMessage());
        }
    }

    private void doControllableImpOnShow(int i3) {
        CampaignUnit campaignUnit = this.mCampaignUnit;
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            return;
        }
        try {
            int size = this.mCampaignUnit.getAds().size();
            if (this.mControlShowSize == 0) {
                this.mControlShowSize = this.admf + i3;
            }
            if (this.mControlShowSize >= size) {
                this.mControlShowSize = size;
            }
            while (i3 < this.mControlShowSize) {
                if (!this.mImpressionId.contains(Integer.valueOf(i3))) {
                    C17263a.m115182a(this.mCampaignUnit, i3, 0, "117361");
                    this.mImpressionId.add(Integer.valueOf(i3));
                }
                i3++;
            }
        } catch (Exception e3) {
            C16489af.m112967b(TAG, e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findID(String str) {
        return C16526x.m113181a(C16315c.m112030m().m111984c(), str, "id");
    }

    private void initData() {
        String str;
        CampaignEx campaignEx = this.mMainOfferCampaignEx;
        if (campaignEx == null || this.mContext == null) {
            return;
        }
        buildRequestParams(campaignEx);
        if (this.mParam == null) {
            return;
        }
        C17265b c17265b = new C17265b(this.mContext);
        AbstractC17264a abstractC17264a = new AbstractC17264a() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.3
            @Override // com.mbridge.msdk.video.dynview.p324f.p325a.AbstractC17264a
            /* JADX INFO: renamed from: a */
            public final void mo115183a(int i3, String str2) {
                if (MOfferModel.this.mParam == null) {
                    C17286a.m115280a().m115287b();
                    return;
                }
                try {
                    MOfferModel mOfferModel = MOfferModel.this;
                    mOfferModel.mUnitId = mOfferModel.mParam.m112601a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
                    MOfferModel mOfferModel2 = MOfferModel.this;
                    mOfferModel2.mRid = mOfferModel2.mParam.m112601a().get("r_id");
                    if (!MOfferModel.this.hasReportMoreOfferLoad) {
                        C17263a.m115181a(MOfferModel.this.mMainOfferCampaignEx, C16315c.m112030m().m111984c(), "more offer load failed errorCode:" + i3 + "errorMsg:" + str2, MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                        MOfferModel.this.hasReportMoreOfferLoad = true;
                    }
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a("result", "2");
                    c16458e.m112758a("code", i3 + "");
                    if (MOfferModel.this.mIsRetry) {
                        c16458e.m112758a("retry", "1");
                    }
                    C16457d.m112733a().m112742a("m_mof_req_result", MOfferModel.this.mMainOfferCampaignEx, c16458e);
                    C17286a.m115280a().m115287b();
                } catch (Exception e3) {
                    C16489af.m112967b(MOfferModel.TAG, e3.getMessage());
                    C17286a.m115280a().m115287b();
                }
            }

            @Override // com.mbridge.msdk.video.dynview.p324f.p325a.AbstractC17264a
            /* JADX INFO: renamed from: a */
            public final void mo115184a(List<C17152h> list, CampaignUnit campaignUnit) {
                if (MOfferModel.this.mParam == null || campaignUnit == null) {
                    C17286a.m115280a().m115287b();
                    return;
                }
                try {
                    MOfferModel mOfferModel = MOfferModel.this;
                    mOfferModel.mUnitId = mOfferModel.mParam.m112601a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
                    MOfferModel mOfferModel2 = MOfferModel.this;
                    mOfferModel2.mRid = mOfferModel2.mParam.m112601a().get("r_id");
                    if (campaignUnit.getAds() == null || campaignUnit.getAds().size() < 5) {
                        if (!MOfferModel.this.hasReportMoreOfferLoad) {
                            C17263a.m115181a(MOfferModel.this.mMainOfferCampaignEx, C16315c.m112030m().m111984c(), "more offer load failed errorCode: -999 errorMsg: The campaign quantity less than 5.", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                            MOfferModel.this.hasReportMoreOfferLoad = true;
                        }
                        C16458e c16458e = new C16458e();
                        c16458e.m112758a("result", "2");
                        c16458e.m112758a("code", MOfferModel.MOF_LOAD_RESULT_CODE_OFFER_LESS_THAN_5);
                        if (MOfferModel.this.mIsRetry) {
                            c16458e.m112758a("retry", "1");
                        }
                        C16457d.m112733a().m112742a("m_mof_req_result", MOfferModel.this.mMainOfferCampaignEx, c16458e);
                        C17286a.m115280a().m115287b();
                        return;
                    }
                    MOfferModel.this.mCampaignUnit = campaignUnit;
                    if (MOfferModel.this.admf > 0 && MOfferModel.this.admftm == 1) {
                        MOfferModel.this.doControllableImpOnRequest();
                    }
                    if (!MOfferModel.this.hasReportMoreOfferLoad) {
                        C17263a.m115181a(MOfferModel.this.mMainOfferCampaignEx, C16315c.m112030m().m111984c(), "more offer load success", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                        MOfferModel.this.hasReportMoreOfferLoad = true;
                    }
                    C16458e c16458e2 = new C16458e();
                    c16458e2.m112758a("result", "1");
                    if (MOfferModel.this.mIsRetry) {
                        c16458e2.m112758a("retry", "1");
                    }
                    C16457d.m112733a().m112742a("m_mof_req_result", MOfferModel.this.mMainOfferCampaignEx, c16458e2);
                    MOfferModel.this.createMoreOfferView();
                } catch (Exception e3) {
                    C16489af.m112967b(MOfferModel.TAG, e3.getMessage());
                    C17286a.m115280a().m115287b();
                }
            }
        };
        String str2 = C16431d.m112589f().f123248M;
        if (!TextUtils.isEmpty(this.mMainOfferCampaignEx.getReq_ext_data())) {
            try {
                JSONObject jSONObject = new JSONObject(this.mMainOfferCampaignEx.getReq_ext_data());
                String strOptString = jSONObject.optString("mof_domain");
                if (!TextUtils.isEmpty(strOptString)) {
                    str2 = strOptString + "/openapi/ad/v3";
                }
                String strOptString2 = jSONObject.optString("parent_id");
                if (!TextUtils.isEmpty(strOptString2)) {
                    C16429b.m112578a(this.mParam, "mof_parent_id", strOptString2);
                }
                String strOptString3 = jSONObject.optString("oneId");
                if (!TextUtils.isEmpty(strOptString3)) {
                    C16429b.m112578a(this.mParam, "oneId", strOptString3);
                }
                String strOptString4 = jSONObject.optString("mcd");
                if (!TextUtils.isEmpty(strOptString4)) {
                    C16429b.m112578a(this.mParam, "mcd", strOptString4);
                }
                abstractC17264a.setUnitId(this.mMainOfferCampaignEx.getCampaignUnitId());
            } catch (Exception e3) {
                C16489af.m112967b(TAG, e3.getMessage());
                str = C16431d.m112589f().f123248M;
            }
        }
        str = str2;
        C16458e c16458e = new C16458e();
        if (this.mIsRetry) {
            c16458e.m112758a("retry", "1");
        }
        C16457d.m112733a().m112742a("m_mof_initiate", this.mMainOfferCampaignEx, c16458e);
        c17265b.getLoadOrSetting(1, str, this.mParam, abstractC17264a, true, "more_offer", 30000L);
        doAdmfContorl();
    }

    private void initView() {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        this.viewMofferLayout = (MBridgeRelativeLayout) LayoutInflater.from(this.mContext).inflate(C16526x.m113181a(context, "mbridge_reward_more_offer_view", TtmlNode.TAG_LAYOUT), (ViewGroup) null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        List<Integer> list = this.cacheImpressionReportList;
        if (list != null) {
            list.clear();
            this.cacheImpressionReportList = null;
        }
        List<Integer> list2 = this.cacheOnlyImpressionReportList;
        if (list2 != null) {
            list2.clear();
            this.cacheOnlyImpressionReportList = null;
        }
    }

    private void setCallbackForLogicVisibleView(View view, int i3) {
        if (view == null) {
            return;
        }
        try {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            boolean z2 = rect.width() > view.getMeasuredWidth() / 5;
            if (globalVisibleRect && z2) {
                List<Integer> list = this.mImpressionId;
                if (list != null && this.onItemExposeListener != null) {
                    if (list.contains(Integer.valueOf(i3))) {
                        return;
                    }
                    this.mImpressionId.add(Integer.valueOf(i3));
                    this.onItemExposeListener.onItemViewVisible(true, i3);
                }
            } else if (this.admf != 0) {
                doControllableImpOnShow(i3);
            }
        } catch (Exception e3) {
            C16489af.m112967b(TAG, e3.getMessage());
        }
    }

    private void setMoreOfferLayoutCallBack() {
        MBridgeRelativeLayout mBridgeRelativeLayout = this.viewMofferLayout;
        if (mBridgeRelativeLayout == null) {
            return;
        }
        mBridgeRelativeLayout.setMoreOfferCacheReportCallBack(new InterfaceC17287b() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.4
            @Override // com.mbridge.msdk.video.dynview.moffer.InterfaceC17287b
            /* JADX INFO: renamed from: a */
            public final void mo115278a() {
                try {
                    if (MOfferModel.this.cacheImpressionReportList != null) {
                        for (int i3 = 0; i3 < MOfferModel.this.cacheImpressionReportList.size(); i3++) {
                            if (!MOfferModel.this.hasReportMoreOfferShow) {
                                C17263a.m115181a(MOfferModel.this.mMainOfferCampaignEx, MOfferModel.this.mContext, "more offer show", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                                MOfferModel.this.hasReportMoreOfferShow = true;
                            }
                            C17263a.m115182a(MOfferModel.this.mCampaignUnit, ((Integer) MOfferModel.this.cacheImpressionReportList.get(i3)).intValue(), 0, "117361");
                        }
                    }
                    if (!MOfferModel.this.isOnlyImpShow && MOfferModel.this.cacheOnlyImpressionReportList != null) {
                        for (int i4 = 0; i4 < MOfferModel.this.cacheOnlyImpressionReportList.size(); i4++) {
                            C17263a.m115182a(MOfferModel.this.mCampaignUnit, ((Integer) MOfferModel.this.cacheOnlyImpressionReportList.get(i4)).intValue(), 1, "117361");
                        }
                    }
                    MOfferModel.this.release();
                } catch (Exception e3) {
                    C16489af.m112967b(MOfferModel.TAG, e3.getMessage());
                }
            }
        });
        this.viewMofferLayout.setMoreOfferShowFailedCallBack(new InterfaceC17289d() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.5
            @Override // com.mbridge.msdk.video.dynview.moffer.InterfaceC17289d
            /* JADX INFO: renamed from: a */
            public final void mo115279a() {
                if (MOfferModel.this.viewMofferLayout != null && MOfferModel.this.viewMofferLayout.getVisibility() != 0) {
                    C17263a.m115181a(MOfferModel.this.mMainOfferCampaignEx, MOfferModel.this.mContext, "more offer show fail", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                }
                MOfferModel.this.release();
            }
        });
    }

    private void setOfferData(List<CampaignEx> list, int i3, final RoundImageView roundImageView, TextView textView) {
        CampaignEx campaignEx;
        if (roundImageView == null || textView == null || list == null || this.mContext == null || this.mMainOfferCampaignEx == null || list.size() <= 0 || (campaignEx = list.get(i3)) == null) {
            return;
        }
        roundImageView.setImageDrawable(null);
        C16404b.m112516a(this.mContext).m112518a(campaignEx.getIconUrl(), new InterfaceC16405c() { // from class: com.mbridge.msdk.video.dynview.moffer.MOfferModel.8
            @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
            public final void onFailedLoad(String str, String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
            public final void onSuccessLoad(Bitmap bitmap, String str) {
                try {
                    if (roundImageView != null && bitmap != null && !bitmap.isRecycled()) {
                        roundImageView.setBorderRadius(13);
                        roundImageView.setImageBitmap(bitmap);
                    }
                    MOfferModel.access$2208(MOfferModel.this);
                    if (MOfferModel.this.isShowMoreOffer || MOfferModel.this.bitmapSuccessCount < 5 || MOfferModel.this.mMoreOfferShowCallBack == null) {
                        return;
                    }
                    MOfferModel.this.isShowMoreOffer = true;
                    MOfferModel.this.mMoreOfferShowCallBack.mo115277a(null);
                } catch (Exception e3) {
                    C16489af.m112967b(MOfferModel.TAG, e3.getMessage());
                }
            }
        });
        if (TextUtils.isEmpty(campaignEx.getAppName())) {
            return;
        }
        String strM113098a = C16500aq.m113098a(this.mMainOfferCampaignEx.getendcard_url(), "mof_textmod");
        if (TextUtils.isEmpty(strM113098a) || !strM113098a.equals("1")) {
            textView.setVisibility(8);
        } else {
            textView.setText(campaignEx.getAppName());
        }
    }

    public void buildMofferAd(CampaignEx campaignEx) {
        Context contextM111984c = C16315c.m112030m().m111984c();
        this.mContext = contextM111984c;
        if (contextM111984c == null) {
            return;
        }
        this.mMainOfferCampaignEx = campaignEx;
        initView();
        initData();
    }

    public void checkViewVisiableState() {
        if (this.mLinearLayout == null) {
            return;
        }
        for (int i3 = 0; i3 < this.mLinearLayout.getChildCount(); i3++) {
            try {
                setCallbackForLogicVisibleView(this.mLinearLayout.getChildAt(i3), i3);
            } catch (Exception e3) {
                C16489af.m112967b(TAG, e3.getMessage());
                return;
            }
        }
    }

    public long getECParentTemplateCode() {
        try {
            C16436e c16436e = this.mParam;
            String str = c16436e != null ? c16436e.m112601a().get("parent_template_id") : "";
            if (TextUtils.isEmpty(str)) {
                return 404L;
            }
            return Long.parseLong(str);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            return 404L;
        }
    }

    public CampaignEx getmMainOfferCampaignEx() {
        return this.mMainOfferCampaignEx;
    }

    public void mofDestroy() {
        if (this.mMoreOfferLayoutListener != null) {
            this.mMoreOfferLayoutListener = null;
        }
        if (this.onItemExposeListener != null) {
            this.onItemExposeListener = null;
        }
        if (this.mMoreOfferShowCallBack != null) {
            this.mMoreOfferShowCallBack = null;
        }
        if (this.mNotifyListener != null) {
            this.mNotifyListener = null;
        }
    }

    public void setFromType(int i3) {
        this.mFromType = i3;
    }

    public void setIsRetry(boolean z2) {
        this.mIsRetry = z2;
    }

    public void setMoreOfferListener(InterfaceC17261g interfaceC17261g, InterfaceC17366a interfaceC17366a) {
        this.mMoreOfferLayoutListener = interfaceC17261g;
        this.mNotifyListener = interfaceC17366a;
    }

    public void showView() {
        CampaignUnit campaignUnit;
        InterfaceC17261g interfaceC17261g = this.mMoreOfferLayoutListener;
        if (interfaceC17261g == null) {
            return;
        }
        MBridgeRelativeLayout mBridgeRelativeLayout = this.viewMofferLayout;
        if (mBridgeRelativeLayout == null || (campaignUnit = this.mCampaignUnit) == null) {
            interfaceC17261g.mo115178a(-1, "more Offer create fail");
            return;
        }
        interfaceC17261g.mo115179a(mBridgeRelativeLayout, campaignUnit);
        if (!this.isOnlyImpShow) {
            C17263a.m115182a(this.mCampaignUnit, 0, 1, "117361");
        }
        if (this.mHasReportMofScenes) {
            return;
        }
        C16458e c16458e = new C16458e();
        c16458e.m112758a("scene", this.mFromType + "");
        C16457d.m112733a().m112742a("m_mof_scenes", this.mMainOfferCampaignEx, c16458e);
    }
}
