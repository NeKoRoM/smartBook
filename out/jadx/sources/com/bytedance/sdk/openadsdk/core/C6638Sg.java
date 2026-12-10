package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.YoT.C6647Sg;
import com.bytedance.sdk.openadsdk.core.YoT.YFl.AbstractC6650Sg;
import com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.C6653wN;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.C6710GA;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.core.model.C6715eT;
import com.bytedance.sdk.openadsdk.core.model.C6716lG;
import com.bytedance.sdk.openadsdk.core.model.C6734tN;
import com.bytedance.sdk.openadsdk.core.model.C6736wN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg */
/* JADX INFO: loaded from: classes6.dex */
public class C6638Sg {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Sg$YFl */
    /* JADX INFO: loaded from: classes12.dex */
    private static class YFl {

        /* JADX INFO: renamed from: Sg */
        public int f66281Sg;
        public String YFl;

        public YFl(String str, int i3) {
            this.YFl = str;
            this.f66281Sg = i3;
        }
    }

    private static AdSlot AlY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int iOptInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String strOptString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setNativeAdType(iOptInt5).setIsAutoPlay(zOptBoolean2).isExpressAd(zOptBoolean3).withBid(strOptString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    private static boolean AlY(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        return (wwa.mo59368yn() || wwa.mo59290ZS()) ? false : true;
    }

    @Nullable
    private static C6716lG DSW(JSONObject jSONObject) {
        C6716lG c6716lG = new C6716lG();
        if (jSONObject == null) {
            c6716lG.YFl(10L);
            c6716lG.m59424Sg(20L);
            c6716lG.m59426tN(10L);
            c6716lG.AlY(20L);
            c6716lG.YFl("");
            return c6716lG;
        }
        c6716lG.YFl(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        c6716lG.m59424Sg(jSONObject.optLong("straight_lp_showtime", 20L));
        c6716lG.m59426tN(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        c6716lG.AlY(jSONObject.optLong("straight_agg_showtime", 20L));
        c6716lG.YFl(jSONObject.optString("loading_text", ""));
        return c6716lG;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.YoT NjR(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.YoT yoT = new com.bytedance.sdk.openadsdk.core.model.YoT();
        yoT.YFl(jSONObject.optInt("if_send_click", 0));
        return yoT;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX INFO: renamed from: Sg */
    private static int m58948Sg(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        int iYFl;
        String strM60123tN = Sco.m60123tN(wwa.JGG());
        if (wwa.mo59257Ja() == 0) {
            iYFl = YFl(wwa.mo59237Bn());
            C6247tN.m57914tN(wwa, strM60123tN, iYFl);
        } else {
            iYFl = 200;
        }
        int iMo59320ko = wwa.mo59320ko();
        if (iMo59320ko == 2 || iMo59320ko == 3) {
            if (AlY(wwa) && TextUtils.isEmpty(wwa.Cqy())) {
                C6247tN.m57914tN(wwa, strM60123tN, 406);
                iYFl = 406;
            }
        } else if (iMo59320ko == 4) {
            C6734tN c6734tNMo59314in = wwa.mo59314in();
            if (c6734tNMo59314in == null) {
                C6247tN.m57914tN(wwa, strM60123tN, 407);
                iYFl = 407;
            } else if (TextUtils.isEmpty(c6734tNMo59314in.m59505tN()) && TextUtils.isEmpty(c6734tNMo59314in.YFl())) {
                C6247tN.m57914tN(wwa, strM60123tN, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME);
                iYFl = TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME;
            } else if (TextUtils.isEmpty(c6734tNMo59314in.m59505tN())) {
                iYFl = TTAdConstant.PACKAGE_NAME_CODE;
                C6247tN.m57914tN(wwa, strM60123tN, TTAdConstant.PACKAGE_NAME_CODE);
            } else if (TextUtils.isEmpty(c6734tNMo59314in.YFl())) {
                iYFl = 408;
                C6247tN.m57914tN(wwa, strM60123tN, 408);
            }
        } else if (iMo59320ko == 8) {
            if (AlY(wwa)) {
                C6247tN.m57914tN(wwa, strM60123tN, 406);
                iYFl = 406;
            }
        }
        if (iYFl == 417 || iYFl == 407 || iYFl == 406) {
            return iYFl;
        }
        if (iYFl != 200) {
            C6247tN.m57906Sg(wwa, strM60123tN, iYFl);
        }
        return 200;
    }

    /* JADX INFO: renamed from: Sg */
    private static com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl m58949Sg(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFl = new com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl();
        yFl.YFl(jSONObject.optString("id"));
        yFl.m59140Sg(jSONObject.optString("md5"));
        yFl.m59142tN(jSONObject.optString("url"));
        return yFl;
    }

    private static int YFl(C5500Sg c5500Sg, boolean z2) {
        if (c5500Sg == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(c5500Sg.m55741v())) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (z2 || !TextUtils.isEmpty(c5500Sg.m55743x())) {
            return 200;
        }
        return TTAdConstant.VIDEO_COVER_URL_CODE;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    private static int YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        int iYFl;
        int iYFl2;
        if (wwa == null) {
            C6247tN.m57914tN((com.bytedance.sdk.openadsdk.core.model.Wwa) null, "", 401);
            return 401;
        }
        String strM60123tN = Sco.m60123tN(wwa.JGG());
        if (TextUtils.isEmpty(wwa.mo59374zz()) || wwa.mo59374zz().length() <= 1) {
            C6247tN.m57914tN(wwa, strM60123tN, 402);
            return 402;
        }
        if (wwa.mo59290ZS()) {
            if (wwa.JGG() < 0) {
                if (wwa.mo59342pq() != null) {
                    wwa.mo59342pq().getDurationSlotType();
                } else {
                    wwa.mo59283Uv();
                }
            }
            if (wwa.mo59270Pj()) {
                strM60123tN = "fullscreen_interstitial_ad";
            }
            if (TextUtils.isEmpty(wwa.mo59269PT())) {
                C6247tN.m57909Sg(wwa, strM60123tN, "load_html_fail", (JSONObject) null);
                return 401;
            }
            C6247tN.m57909Sg(wwa, strM60123tN, "load_html_success", (JSONObject) null);
        }
        if (wwa.mo59257Ja() == 0) {
            int iZLB = wwa.ZLB();
            if (iZLB == 2 || iZLB == 3 || iZLB == 4) {
                iYFl = YFl(wwa.mo59284VB());
                if (iYFl != 200) {
                    C6247tN.m57914tN(wwa, strM60123tN, iYFl);
                    return iYFl;
                }
            } else if (iZLB == 5 || iZLB == 15) {
                iYFl2 = YFl(wwa.BPI(), wwa.mo59368yn());
                if (iYFl2 != 200) {
                    C6247tN.m57914tN(wwa, strM60123tN, iYFl2);
                    return iYFl2;
                }
            } else if (iZLB == 16) {
                iYFl = YFl(wwa.mo59284VB());
                if (iYFl != 200) {
                    C6247tN.m57914tN(wwa, strM60123tN, iYFl);
                    return iYFl;
                }
            } else if (iZLB == 50) {
                iYFl2 = YFl(wwa.BPI(), wwa.mo59368yn());
                if (iYFl2 != 200) {
                    C6247tN.m57914tN(wwa, strM60123tN, iYFl2);
                    return iYFl2;
                }
            }
        }
        return com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59685yn() ? m58952tN(wwa) : m58948Sg(wwa);
    }

    private static int YFl(C6715eT c6715eT) {
        if (c6715eT == null) {
            return 200;
        }
        if (TextUtils.isEmpty(c6715eT.YFl())) {
            return 403;
        }
        if (TextUtils.isEmpty(c6715eT.m59420Sg())) {
            return 404;
        }
        return (c6715eT.m59422tN() == 1 || c6715eT.m59422tN() == 2) ? 200 : 405;
    }

    private static int YFl(C6734tN c6734tN) {
        if (c6734tN == null) {
            return 407;
        }
        if (TextUtils.isEmpty(c6734tN.YFl())) {
            return 408;
        }
        if (TextUtils.isEmpty(c6734tN.m59505tN())) {
            return TTAdConstant.PACKAGE_NAME_CODE;
        }
        return 200;
    }

    private static int YFl(List<C6709EH> list) {
        if (list == null) {
            return 409;
        }
        if (list.size() <= 0) {
            return 410;
        }
        for (C6709EH c6709eh : list) {
            if (c6709eh == null) {
                return 411;
            }
            if (TextUtils.isEmpty(c6709eh.YFl())) {
                return TTAdConstant.IMAGE_URL_CODE;
            }
        }
        return 200;
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.YoT.YFl, AbstractC6650Sg.YFl> YFl(String str, int i3, int i4) {
        int iM60089tN;
        int iAlY;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i4 == 1 || i4 == 5) {
            iM60089tN = 0;
            iAlY = 0;
        } else {
            iM60089tN = C6957GS.m60089tN(C6707lG.YFl());
            iAlY = C6957GS.AlY(C6707lG.YFl());
            if (i3 == 2) {
                iAlY = iM60089tN;
                iM60089tN = iAlY;
            }
        }
        C6653wN c6653wN = new C6653wN(C6707lG.YFl(), iM60089tN, iAlY);
        return new Pair<>(c6653wN.YFl(str, new ArrayList()), c6653wN.f66383vc);
    }

    @Nullable
    public static Pair<com.bytedance.sdk.openadsdk.core.model.YFl, ArrayList<Integer>> YFl(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.aIu aiu, C6712Sg c6712Sg) {
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.YFl yFl = new com.bytedance.sdk.openadsdk.core.model.YFl();
            yFl.YFl(jSONObject.optString(CommonUrlParts.REQUEST_ID));
            yFl.YFl(jSONObject.optInt("ret"));
            int i3 = 0;
            yFl.m59403Sg(jSONObject.optInt("multi_ad_style", 0));
            yFl.m59404Sg(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
            String strOptString = jSONObject.optString("gdid_encrypted");
            if (jSONObject.has("choose_ui_data")) {
                yFl.YFl(jSONObject.optJSONObject("choose_ui_data"));
                yFl.YFl(true);
            }
            String strOptString2 = jSONObject.optString("auction_price");
            if (yFl.m59402Sg() != 0) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList2 = yFl.m59405eT() ? new ArrayList() : null;
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    com.bytedance.sdk.openadsdk.core.model.Wwa wwaYFl = YFl(jSONArrayOptJSONArray.optJSONObject(i4), adSlot, aiu);
                    if (wwaYFl != null && yFl.m59405eT()) {
                        if (wwaYFl.rkt() == 30) {
                            wwaYFl.NjR(true);
                        } else {
                            yFl.m59403Sg(0);
                            arrayList2 = null;
                        }
                    }
                    int iYFl = YFl(wwaYFl);
                    if (iYFl != 200) {
                        if (wwaYFl != null) {
                            C6247tN.m57906Sg(wwaYFl, Sco.m60123tN(wwaYFl.JGG()), iYFl);
                        } else {
                            C6247tN.m57906Sg((com.bytedance.sdk.openadsdk.core.model.Wwa) null, "", iYFl);
                        }
                        arrayList.add(Integer.valueOf(iYFl));
                        if (arrayList2 != null && wwaYFl != null) {
                            arrayList2.add(new YFl(wwaYFl.kYz(), iYFl));
                        }
                    } else {
                        wwaYFl.NjR(strOptString2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            wwaYFl.mo59288YI(strOptString);
                        }
                        yFl.YFl(wwaYFl);
                    }
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    YFl((ArrayList<YFl>) arrayList2);
                }
                i3 = length;
            }
            YFl(i3, yFl, (ArrayList<Integer>) arrayList, c6712Sg);
            return new Pair<>(yFl, arrayList);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdInfoFactory", th.getMessage());
            return null;
        }
    }

    @Nullable
    private static C5500Sg YFl(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, boolean z2) {
        if (jSONObject == null) {
            return null;
        }
        C5500Sg c5500Sg = new C5500Sg();
        c5500Sg.m55731l(jSONObject.optInt("cover_height"));
        c5500Sg.m55711F(jSONObject.optInt("cover_width"));
        c5500Sg.m55738s(jSONObject.optString("resolution"));
        c5500Sg.m55737r(jSONObject.optLong("size"));
        double dOptDouble = jSONObject.optDouble("video_duration", 0.0d);
        c5500Sg.m55735p(dOptDouble);
        int i3 = 1;
        int iOptInt = jSONObject.optInt("replay_time", 1);
        if (dOptDouble <= 15.0d && wwa.mo59266Ne() != 1 && com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(wwa)) {
            i3 = iOptInt;
        }
        c5500Sg.m55744y(i3);
        c5500Sg.m55732m(jSONObject.optString("cover_url"));
        c5500Sg.m55712G(jSONObject.optString(CampaignEx.JSON_KEY_VIDEO_URL));
        c5500Sg.m55722c(jSONObject.optString(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD));
        c5500Sg.m55718M(jSONObject.optString("playable_download_url"));
        c5500Sg.m55715J(jSONObject.optString("file_hash"));
        c5500Sg.m55708C(jSONObject.optInt("if_playable_loading_show", 0));
        c5500Sg.m55729j(jSONObject.optInt("remove_loading_page_type", 0));
        c5500Sg.m55736q(jSONObject.optInt("fallback_endcard_judge", 0));
        c5500Sg.m55717L(jSONObject.optInt("video_preload_size", 307200));
        c5500Sg.m55714I(jSONObject.optInt("reward_video_cached_type", 0));
        c5500Sg.m55724e(jSONObject.optInt("execute_cached_type", 0));
        c5500Sg.m55721b(z2 ? jSONObject.optInt("endcard_render", 0) : jSONObject.optInt("endcard_render", -1));
        return c5500Sg;
    }

    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.Wwa YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return YFl(jSONObject, (AdSlot) null, (com.bytedance.sdk.openadsdk.core.model.aIu) null);
    }

    /* JADX WARN: Code duplicated, block: B:141:0x05be A[PHI: r14
      0x05be: PHI (r14v83 int) = (r14v82 int), (r14v124 int) binds: [B:134:0x05aa, B:139:0x05bb] A[DONT_GENERATE, DONT_INLINE]] */
    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.Wwa YFl(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.aIu aiu) {
        C5500Sg c5500SgYFl;
        C5500Sg c5500SgYFl2;
        int i3;
        com.bytedance.sdk.openadsdk.core.YoT.YFl YFl2;
        AbstractC6650Sg.YFl yFl;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.Wwa wwaM59378tN = com.bytedance.sdk.openadsdk.core.model.Wwa.m59378tN();
        wwaM59378tN.mo59345qO(jSONObject.optInt("interaction_type"));
        wwaM59378tN.Wwa(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.Wwa.f66699tN, 0));
        wwaM59378tN.aIu(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.Wwa.f66698Sg, 0));
        wwaM59378tN.wXo(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.Wwa.AlY, 0));
        wwaM59378tN.mo59247GA(jSONObject.optString("target_url"));
        wwaM59378tN.Wwa(jSONObject.optString("ad_id"));
        wwaM59378tN.mo59346qO(jSONObject.optString("app_log_url"));
        wwaM59378tN.mo59306eT(jSONObject.optString("source"));
        wwaM59378tN.YoT(jSONObject.optString("app_name"));
        wwaM59378tN.UZM(jSONObject.optInt("dislike_control", 0));
        wwaM59378tN.mo59246GA(jSONObject.optInt("play_bar_show_time", AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES));
        wwaM59378tN.wXo(jSONObject.optString("gecko_id"));
        if (jSONObject.has("set_click_type")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("set_click_type");
            wwaM59378tN.mo59272Sg(jSONObjectOptJSONObject2.optDouble(C14170v8.h.f104138G0, 2.0d));
            wwaM59378tN.YFl(jSONObjectOptJSONObject2.optDouble("other", 1.0d));
        }
        wwaM59378tN.mo59363wN(jSONObject.optJSONObject("extension"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("icon");
        wwaM59378tN.AlY(jSONObject.optBoolean("screenshot", false));
        wwaM59378tN.mo59305eT(jSONObject.optInt("play_bar_style", 0));
        wwaM59378tN.mo59268Ne(jSONObject.optString("market_url", ""));
        wwaM59378tN.NjR(jSONObject.optInt("video_adaptation", 0));
        wwaM59378tN.mo59358vc(jSONObject.optInt("feed_video_opentype", 0));
        wwaM59378tN.mo59354tN(jSONObject.optJSONObject("session_params"));
        wwaM59378tN.NjR(jSONObject.optString("auction_price", ""));
        wwaM59378tN.mo59309hQ(jSONObject.optInt("mrc_report", 0));
        if (jSONObject.optBoolean("isMrcReportFinish", false)) {
            wwaM59378tN.mo59347qf();
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("render");
        if (jSONObjectOptJSONObject4 != null) {
            wwaM59378tN.DSW(jSONObjectOptJSONObject4.optInt("render_sequence", 0));
            wwaM59378tN.qsH(jSONObjectOptJSONObject4.optInt("backup_render_control", 1));
            wwaM59378tN.mo59343pq(jSONObjectOptJSONObject4.optInt("reserve_time", 100));
            wwaM59378tN.mo59332mn(jSONObjectOptJSONObject4.optInt("render_thread", 0));
        }
        wwaM59378tN.AlY(jSONObject.optInt("render_control", aiu != null ? aiu.qsH : 1));
        if (jSONObjectOptJSONObject3 != null) {
            C6709EH c6709eh = new C6709EH();
            c6709eh.YFl(jSONObjectOptJSONObject3.optString("url"));
            c6709eh.m59201Sg(jSONObjectOptJSONObject3.optInt("height"));
            c6709eh.YFl(jSONObjectOptJSONObject3.optInt("width"));
            wwaM59378tN.YFl(c6709eh);
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("reward_data");
        if (jSONObjectOptJSONObject5 != null) {
            wwaM59378tN.mo59350tN(jSONObjectOptJSONObject5.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT, 0));
            wwaM59378tN.DSW(jSONObjectOptJSONObject5.optString(CampaignEx.JSON_KEY_REWARD_NAME, ""));
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("cover_image");
        if (jSONObjectOptJSONObject6 != null) {
            C6709EH c6709eh2 = new C6709EH();
            c6709eh2.YFl(jSONObjectOptJSONObject6.optString("url"));
            c6709eh2.m59201Sg(jSONObjectOptJSONObject6.optInt("height"));
            c6709eh2.YFl(jSONObjectOptJSONObject6.optInt("width"));
            wwaM59378tN.mo59277Sg(c6709eh2);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        if (jSONArrayOptJSONArray != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                C6709EH c6709eh3 = new C6709EH();
                JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray.optJSONObject(i4);
                c6709eh3.YFl(jSONObjectOptJSONObject7.optString("url"));
                c6709eh3.m59201Sg(jSONObjectOptJSONObject7.optInt("height"));
                c6709eh3.YFl(jSONObjectOptJSONObject7.optInt("width"));
                c6709eh3.YFl(jSONObjectOptJSONObject7.optBoolean("image_preview"));
                c6709eh3.m59202Sg(jSONObjectOptJSONObject7.optString("image_key"));
                wwaM59378tN.mo59353tN(c6709eh3);
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("show_url");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                wwaM59378tN.mo59271RX().add(jSONArrayOptJSONArray2.optString(i5));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(CampaignEx.JSON_KEY_CLICK_URL);
        if (jSONArrayOptJSONArray3 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                wwaM59378tN.mo59356tQ().add(jSONArrayOptJSONArray3.optString(i6));
            }
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("play_start");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray4.length(); i7++) {
                wwaM59378tN.mo59312ib().add(jSONArrayOptJSONArray4.optString(i7));
            }
        }
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("click_area");
        if (jSONObjectOptJSONObject8 != null) {
            com.bytedance.sdk.openadsdk.core.model.NjR njR = new com.bytedance.sdk.openadsdk.core.model.NjR();
            njR.YFl = jSONObjectOptJSONObject8.optBoolean("click_upper_content_area", true);
            njR.f66616Sg = jSONObjectOptJSONObject8.optBoolean("click_upper_non_content_area", true);
            njR.f66617tN = jSONObjectOptJSONObject8.optBoolean("click_lower_content_area", true);
            njR.AlY = jSONObjectOptJSONObject8.optBoolean("click_lower_non_content_area", true);
            njR.f66619wN = jSONObjectOptJSONObject8.optBoolean("click_button_area", true);
            njR.f66618vc = jSONObjectOptJSONObject8.optBoolean("click_video_area", true);
            wwaM59378tN.YFl(njR);
        }
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("adslot");
        if (jSONObjectOptJSONObject9 != null) {
            wwaM59378tN.YFl(AlY(jSONObjectOptJSONObject9));
        } else {
            wwaM59378tN.YFl(adSlot);
        }
        if (adSlot != null) {
            Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
            if (requestExtraMap != null && requestExtraMap.containsKey("admob_watermark")) {
                wwaM59378tN.mo59253Ga(String.valueOf(requestExtraMap.get("admob_watermark")));
            }
        } else {
            wwaM59378tN.mo59253Ga(jSONObject.optString("identificationOverlayContent"));
        }
        wwaM59378tN.YoT(jSONObject.optInt("intercept_flag", 0));
        wwaM59378tN.pDU(jSONObject.optString("phone_num"));
        wwaM59378tN.mo59242EH(jSONObject.optString("title"));
        wwaM59378tN.rkt(jSONObject.optString("description"));
        wwaM59378tN.mo59324lG(jSONObject.optString("button_text"));
        wwaM59378tN.mo59334nc(jSONObject.optInt("ad_logo", 1));
        wwaM59378tN.aIu(jSONObject.optString("ext"));
        wwaM59378tN.rkt(jSONObject.optInt("cover_click_area", 0));
        wwaM59378tN.mo59267Ne(jSONObject.optInt("image_mode"));
        wwaM59378tN.mo59296bZ(jSONObject.optInt("orientation", 1));
        wwaM59378tN.YFl((float) jSONObject.optDouble("aspect_ratio", 100.0d));
        wwaM59378tN.rkt(jSONObject.optInt("cover_click_area", 0));
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject(CampaignEx.JSON_KEY_DEEP_LINK_URL);
        wwaM59378tN.YFl(com.bytedance.sdk.openadsdk.core.model.wXo.YFl(jSONObject.optJSONObject("oem")));
        wwaM59378tN.YFl(m58954vc(jSONObjectOptJSONObject10));
        JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("interaction_method_params");
        wwaM59378tN.YFl(qsH(jSONObject.optJSONObject("arbitrage_interceptor_params")));
        wwaM59378tN.YFl(DSW(jSONObjectOptJSONObject12));
        wwaM59378tN.YFl(m58951nc(jSONObjectOptJSONObject11));
        wwaM59378tN.YFl(new C6711Ne(jSONObject));
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("filter_words");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i8 = 0; i8 < jSONArrayOptJSONArray5.length(); i8++) {
                FilterWord filterWordM58955wN = m58955wN(jSONArrayOptJSONArray5.optJSONObject(i8));
                if (filterWordM58955wN != null && filterWordM58955wN.isValid()) {
                    wwaM59378tN.YFl(filterWordM58955wN);
                }
            }
        }
        wwaM59378tN.VOe(jSONObject.optInt("count_down"));
        wwaM59378tN.mo59274Sg(jSONObject.optLong("expiration_time"));
        wwaM59378tN.mo59249GS(jSONObject.optInt("video_encode_type", 0));
        wwaM59378tN.Sco(0);
        JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject13 != null) {
            c5500SgYFl = YFl(jSONObjectOptJSONObject13, wwaM59378tN, true);
            wwaM59378tN.mo59275Sg(c5500SgYFl);
            wwaM59378tN.BPI(jSONObjectOptJSONObject13.optInt("multi_played_percent", 50));
        } else {
            c5500SgYFl = null;
        }
        JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("h265_video");
        if (jSONObjectOptJSONObject14 != null) {
            c5500SgYFl2 = YFl(jSONObjectOptJSONObject14, wwaM59378tN, false);
            wwaM59378tN.mo59352tN(c5500SgYFl2);
        } else {
            c5500SgYFl2 = null;
        }
        if (Build.VERSION.SDK_INT < 26 || wwaM59378tN.agS() == 0) {
            wwaM59378tN.YFl(c5500SgYFl);
            wwaM59378tN.mo59249GS(0);
        } else {
            if (c5500SgYFl2 != null && c5500SgYFl != null) {
                if (TextUtils.isEmpty(c5500SgYFl2.m55739t())) {
                    c5500SgYFl2.m55722c(c5500SgYFl.m55739t());
                }
                if (TextUtils.isEmpty(c5500SgYFl2.m55726g())) {
                    c5500SgYFl2.m55718M(c5500SgYFl.m55726g());
                }
                if (c5500SgYFl2.m55720a() == -1) {
                    c5500SgYFl2.m55721b(c5500SgYFl.m55720a());
                }
            }
            if (c5500SgYFl2 != null) {
                wwaM59378tN.YFl(c5500SgYFl2);
            } else {
                wwaM59378tN.YFl(c5500SgYFl);
            }
        }
        JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("download_conf");
        if (jSONObjectOptJSONObject15 != null) {
            wwaM59378tN.YFl(NjR(jSONObjectOptJSONObject15));
        }
        wwaM59378tN.YFl(m58950eT(jSONObject.optJSONObject("media_ext")));
        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("tpl_info");
        if (jSONObjectOptJSONObject16 != null) {
            com.bytedance.sdk.openadsdk.core.model.Wwa.YFl yFl2 = new com.bytedance.sdk.openadsdk.core.model.Wwa.YFl();
            yFl2.m59396tN(jSONObjectOptJSONObject16.optString("id"));
            yFl2.AlY(jSONObjectOptJSONObject16.optString("md5"));
            yFl2.m59400wN(jSONObjectOptJSONObject16.optString("url"));
            yFl2.m59398vc(jSONObjectOptJSONObject16.optString("data"));
            yFl2.DSW(jSONObjectOptJSONObject16.optString("diff_data"));
            String strOptString = jSONObjectOptJSONObject16.optString("dynamic_creative");
            yFl2.qsH(strOptString);
            yFl2.m59389Sg(jSONObjectOptJSONObject16.optString("version"));
            yFl2.NjR(jSONObjectOptJSONObject16.optString("media_view"));
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObject2 = new JSONObject(strOptString);
                JSONArray jSONArrayOptJSONArray6 = jSONObject2.optJSONArray("tag_ids");
                if (jSONArrayOptJSONArray6 != null) {
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray6.length(); i9++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray6.optInt(i9)));
                    }
                }
                String strOptString2 = jSONObject2.optString("music_url");
                yFl2.YFl(arrayList);
                yFl2.YFl(strOptString2);
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdInfoFactory", e3.getMessage());
            }
            yFl2.m59394nc(jSONObjectOptJSONObject16.optString("engine_version"));
            yFl2.m59391eT(jSONObjectOptJSONObject16.optString("ugen_url"));
            yFl2.YoT(jSONObjectOptJSONObject16.optString("ugen_md5"));
            yFl2.m59388GA(jSONObjectOptJSONObject16.optString("ugen_data"));
            wwaM59378tN.YFl(yFl2);
        }
        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("tpl_info_v3");
        if (jSONObjectOptJSONObject17 != null) {
            wwaM59378tN.YFl(com.bytedance.sdk.openadsdk.core.model.UZM.YFl(jSONObjectOptJSONObject17));
        }
        JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("dynamic_creative");
        if (jSONObjectOptJSONObject18 != null) {
            wwaM59378tN.mo59278Sg(jSONObjectOptJSONObject18);
        }
        wwaM59378tN.mo59335nc(jSONObject.optString("creative_extra"));
        wwaM59378tN.mo59361wN(jSONObject.optInt("if_block_lp", 0));
        wwaM59378tN.pDU(jSONObject.optInt("cache_sort", 1));
        wwaM59378tN.mo59241EH(jSONObject.optInt("if_sp_cache", 0));
        JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("splash_control");
        if (jSONObjectOptJSONObject19 != null) {
            wwaM59378tN.YFl(m58953tN(jSONObjectOptJSONObject19));
        }
        wwaM59378tN.mo59287YI(jSONObject.optInt("is_package_open", 1));
        wwaM59378tN.qsH(jSONObject.optString("ad_info", null));
        wwaM59378tN.mo59323lG(jSONObject.optInt("ua_policy", 2));
        wwaM59378tN.mo59252Ga(jSONObject.optInt("playable_duration_time", 20));
        wwaM59378tN.dXO(jSONObject.optInt("playable_endcard_close_time", -1));
        wwaM59378tN.Cfr(jSONObject.optInt("endcard_close_time", -1));
        wwaM59378tN.YFl(jSONObject.optInt("interaction_method"));
        wwaM59378tN.VOe(jSONObject.optString("dsp_html"));
        wwaM59378tN.mo59372zG(jSONObject.optInt("image_stay", 0));
        int iOptInt = jSONObject.optInt("dsp_material_type", 0);
        if (iOptInt < 0 || iOptInt > 3) {
            iOptInt = 0;
        }
        if (iOptInt == 0) {
            if (jSONObject.optBoolean("is_vast", false)) {
                iOptInt = 1;
            }
            i3 = jSONObject.optBoolean("is_html", false) ? 2 : iOptInt;
        }
        wwaM59378tN.mo59329mB(i3);
        if (i3 == 1 || i3 == 3) {
            int iJGG = wwaM59378tN.JGG();
            if (iJGG < 0) {
                iJGG = wwaM59378tN.mo59342pq() != null ? wwaM59378tN.mo59342pq().getDurationSlotType() : wwaM59378tN.mo59283Uv();
            }
            String strM60123tN = Sco.m60123tN(iJGG);
            if (jSONObject.has("vast_json")) {
                YFl2 = com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl(jSONObject.optJSONObject("vast_json"));
            } else {
                String strOptString3 = jSONObject.optString("dsp_vast");
                if (TextUtils.isEmpty(strOptString3)) {
                    YFl(wwaM59378tN, strM60123tN);
                    return null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Pair<com.bytedance.sdk.openadsdk.core.YoT.YFl, AbstractC6650Sg.YFl> pairYFl = YFl(strOptString3, wwaM59378tN.SVa(), iJGG);
                if (pairYFl != null) {
                    com.bytedance.sdk.openadsdk.core.YoT.YFl yFl3 = (com.bytedance.sdk.openadsdk.core.YoT.YFl) pairYFl.first;
                    yFl = (AbstractC6650Sg.YFl) pairYFl.second;
                    YFl2 = yFl3;
                } else {
                    YFl2 = null;
                    yFl = null;
                }
                YFl(wwaM59378tN, strM60123tN, YFl2, jCurrentTimeMillis, yFl);
            }
            if (YFl2 != null) {
                YFl2.m59018vc(strM60123tN);
            }
            if (YFl2 == null) {
                return null;
            }
            YFl(YFl2, wwaM59378tN);
        }
        wwaM59378tN.mo59297bZ(jSONObject.optString("deep_link_appname", ""));
        wwaM59378tN.mo59328lu(jSONObject.optInt("landing_page_download_clicktype", 1));
        JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("dsp_style");
        if (jSONObjectOptJSONObject20 != null) {
            wwaM59378tN.YFl(new C6710GA(jSONObjectOptJSONObject20));
        }
        JSONObject jSONObjectOptJSONObject21 = jSONObject.optJSONObject("dsp_adchoices");
        if (jSONObjectOptJSONObject21 != null) {
            wwaM59378tN.mo59362wN(jSONObjectOptJSONObject21.optString("adchoices_icon", ""));
            wwaM59378tN.mo59359vc(jSONObjectOptJSONObject21.optString("adchoices_url", ""));
        }
        String strOptString4 = jSONObject.optString("gdid_encrypted");
        if (!TextUtils.isEmpty(strOptString4)) {
            wwaM59378tN.mo59288YI(strOptString4);
        }
        int iOptInt2 = jSONObject.optInt("jump_probability", 0);
        if (iOptInt2 < 0 || iOptInt2 > 100) {
            iOptInt2 = 0;
        }
        wwaM59378tN.mo59281UI(iOptInt2);
        wwaM59378tN.MJU();
        JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("ugen");
        if (jSONObjectOptJSONObject22 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject22.optJSONObject(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD)) != null) {
            wwaM59378tN.YFl(m58949Sg(jSONObjectOptJSONObject));
            JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject.optJSONObject("overlay");
            if (jSONObjectOptJSONObject23 != null) {
                wwaM59378tN.mo59276Sg(m58949Sg(jSONObjectOptJSONObject23));
            }
        }
        wwaM59378tN.mo59292ZU(jSONObject.optInt("preload_h5_type", 0));
        wwaM59378tN.qsH(jSONObject.optBoolean("hasReportShow", false));
        wwaM59378tN.dXO(jSONObject.optString("endcard_creative", ""));
        return wwaM59378tN;
    }

    private static void YFl(int i3, final com.bytedance.sdk.openadsdk.core.model.YFl yFl, final ArrayList<Integer> arrayList, final C6712Sg c6712Sg) {
        if (yFl == null || i3 < 2 || !yFl.DSW()) {
            return;
        }
        final int size = i3 - (yFl.m59407tN() != null ? yFl.m59407tN().size() : 0);
        final boolean z2 = yFl.qsH() == null;
        if (size > 0 || z2) {
            C6897tN.YFl();
            C6897tN.YFl("choose_ad_parsing_error", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.Sg.1
                @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                public InterfaceC6895tN getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", yFl.YFl());
                    jSONObject.put("material_error", size);
                    jSONObject.put("choose_ui_error", z2 ? 1 : 0);
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) arrayList).toString());
                    }
                    C6712Sg c6712Sg2 = c6712Sg;
                    if (c6712Sg2 != null) {
                        jSONObject.put("server_res_str", c6712Sg2.YFl());
                    }
                    return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("choose_ad_parsing_error").m59842Sg(jSONObject.toString());
                }
            });
        }
    }

    private static void YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl yFl, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        yFl.YFl(wwa);
        if (!YFl(wwa.mo59320ko())) {
            wwa.mo59345qO(2);
        }
        wwa.AlY(1);
        wwa.YFl(yFl);
        if (!TextUtils.isEmpty(yFl.AlY())) {
            wwa.mo59242EH(yFl.AlY());
        }
        if (!TextUtils.isEmpty(yFl.m59019wN())) {
            wwa.rkt(yFl.m59019wN());
        }
        wwa.mo59247GA(yFl.m59017vc());
        wwa.YFl((C6734tN) null);
        C5500Sg c5500SgBPI = wwa.BPI();
        if (c5500SgBPI == null) {
            c5500SgBPI = new C5500Sg();
        }
        c5500SgBPI.m55712G(yFl.DSW());
        c5500SgBPI.m55735p(yFl.qsH());
        c5500SgBPI.m55715J(null);
        c5500SgBPI.m55732m(null);
        c5500SgBPI.m55722c(null);
        wwa.YFl(c5500SgBPI);
        if (yFl.m59010Sg() != null && !TextUtils.isEmpty(yFl.m59010Sg().m59036wN())) {
            C6709EH c6709eh = new C6709EH();
            c6709eh.YFl(yFl.m59010Sg().m59036wN());
            c6709eh.YFl(yFl.m59010Sg().m59032Sg());
            c6709eh.m59201Sg(yFl.m59010Sg().m59034tN());
            wwa.YFl(c6709eh);
            return;
        }
        if (wwa.dGX() == null) {
            C6709EH c6709eh2 = new C6709EH();
            c6709eh2.YFl("https://sf16-fe-tos-sg.i18n-pglstatp.com/obj/ad-pattern-sg/static/images/2023620white.jpeg");
            c6709eh2.YFl(98);
            c6709eh2.m59201Sg(98);
            wwa.YFl(c6709eh2);
        }
    }

    private static void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put("error_code", -1);
            C6247tN.m57909Sg(wwa, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static void YFl(final com.bytedance.sdk.openadsdk.core.model.Wwa wwa, final String str, final com.bytedance.sdk.openadsdk.core.YoT.YFl yFl, final long j3, final AbstractC6650Sg.YFl yFl2) {
        C6247tN.YFl(new com.bytedance.sdk.component.qsH.qsH("vast_parser") { // from class: com.bytedance.sdk.openadsdk.core.Sg.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    com.bytedance.sdk.openadsdk.core.YoT.YFl yFl3 = yFl;
                    String str2 = "load_vast_fail";
                    if (yFl3 == null) {
                        jSONObject.put("reason_code", -2);
                        AbstractC6650Sg.YFl yFl4 = yFl2;
                        if (yFl4 != null) {
                            jSONObject.put("error_code", yFl4.YFl);
                        }
                    } else if (TextUtils.isEmpty(yFl3.NjR()) || TextUtils.isEmpty(yFl.m59017vc()) || yFl.qsH() <= 0.0d) {
                        jSONObject.put("reason_code", -3);
                        jSONObject.put("error_code", -3);
                    } else {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - j3);
                        AbstractC6650Sg.YFl yFl5 = yFl2;
                        if (yFl5 != null) {
                            jSONObject.put("wrapper_count", yFl5.f66385Sg);
                            jSONObject.put("impression_links_null", yFl2.f66386tN);
                        }
                        str2 = "load_vast_success";
                    }
                    C6247tN.m57909Sg(wwa, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.YoT.YFl yFl6 = yFl;
                    if (yFl6 == null || yFl6.m59010Sg() == null || !TextUtils.isEmpty(yFl.m59010Sg().m59035vc())) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_code", 1000);
                        jSONObject2.put("description", "1000:Image url is null");
                    } catch (Throwable unused) {
                    }
                    C6247tN.m57909Sg(wwa, str, "load_vast_icon_fail", jSONObject2);
                    yFl.YFl((C6647Sg) null);
                } catch (Exception unused2) {
                }
            }
        });
    }

    private static void YFl(final ArrayList<YFl> arrayList) {
        C6897tN.YFl("multiple_ads_parsing_error", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.Sg.3
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                for (YFl yFl : arrayList) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(BidResponsedEx.KEY_CID, yFl.YFl);
                    jSONObject2.put("error_msg", yFl.f66281Sg);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("multiple_ads_parsing_error").m59842Sg(jSONObject.toString());
            }
        });
    }

    private static boolean YFl(int i3) {
        return i3 == 2 || i3 == 3 || i3 == 8;
    }

    /* JADX INFO: renamed from: eT */
    private static Map<String, Object> m58950eT(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    @Nullable
    /* JADX INFO: renamed from: nc */
    private static C6715eT m58951nc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C6715eT c6715eT = new C6715eT();
        c6715eT.YFl(jSONObject.optString("deeplink_url"));
        c6715eT.m59421Sg(jSONObject.optString("fallback_url"));
        c6715eT.YFl(jSONObject.optInt("fallback_type"));
        return c6715eT;
    }

    private static C6736wN qsH(JSONObject jSONObject) {
        C6736wN c6736wN = new C6736wN();
        if (jSONObject == null) {
            c6736wN.m59513tN(0);
            c6736wN.AlY(0);
            c6736wN.m59511Sg(new ArrayList());
            c6736wN.m59516wN(0);
            c6736wN.YFl(new ArrayList());
            c6736wN.m59510Sg(0);
            c6736wN.YFl(0);
            return c6736wN;
        }
        c6736wN.m59513tN(jSONObject.optInt("interceptor_x", 0));
        c6736wN.AlY(jSONObject.optInt("interceptor_y", 0));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i3)));
            }
        }
        c6736wN.m59511Sg(arrayList);
        c6736wN.m59516wN(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i4));
            }
        }
        c6736wN.YFl(arrayList2);
        c6736wN.m59510Sg(jSONObject.optInt("boc_index", 0));
        c6736wN.YFl(jSONObject.optInt("is_act", 0));
        return c6736wN;
    }

    /* JADX INFO: renamed from: tN */
    private static int m58952tN(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        int iYFl;
        String strM60123tN = Sco.m60123tN(wwa.JGG());
        if (wwa.mo59257Ja() == 0) {
            iYFl = YFl(wwa.mo59237Bn());
            if (iYFl != 200) {
                C6247tN.m57914tN(wwa, strM60123tN, iYFl);
                return iYFl;
            }
        } else {
            iYFl = 200;
        }
        int iMo59320ko = wwa.mo59320ko();
        if (iMo59320ko != 2 && iMo59320ko != 3) {
            if (iMo59320ko == 4) {
                int iYFl2 = YFl(wwa.mo59314in());
                if (iYFl2 == 200) {
                    return iYFl2;
                }
                C6247tN.m57914tN(wwa, strM60123tN, iYFl2);
                return iYFl2;
            }
            if (iMo59320ko != 8) {
                return iYFl;
            }
        }
        if (!AlY(wwa) || !TextUtils.isEmpty(wwa.Cqy())) {
            return iYFl;
        }
        C6247tN.m57914tN(wwa, strM60123tN, 406);
        return 406;
    }

    /* JADX INFO: renamed from: tN */
    private static com.bytedance.sdk.openadsdk.core.model.AlY m58953tN(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("splash_clickarea", 2);
        int iOptInt2 = jSONObject.optInt("splash_layout_id", 1);
        long jOptLong = jSONObject.optLong("load_wait_time", 0L);
        long j3 = jOptLong >= 0 ? jOptLong : 0L;
        com.bytedance.sdk.openadsdk.core.model.AlY alY = new com.bytedance.sdk.openadsdk.core.model.AlY();
        alY.YFl(iOptInt);
        alY.m59197Sg(iOptInt2);
        alY.YFl(j3);
        return alY;
    }

    @Nullable
    /* JADX INFO: renamed from: vc */
    private static C6734tN m58954vc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C6734tN c6734tN = new C6734tN();
        c6734tN.m59504Sg(jSONObject.optString("app_name"));
        c6734tN.m59506tN(jSONObject.optString("package_name"));
        c6734tN.YFl(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        c6734tN.YFl(jSONObject.optDouble("score", -1.0d));
        c6734tN.YFl(jSONObject.optInt("comment_num", -1));
        c6734tN.m59503Sg(jSONObject.optInt(CampaignEx.JSON_KEY_APP_SIZE, 0));
        c6734tN.AlY(jSONObject.optString("app_category"));
        return c6734tN;
    }

    /* JADX INFO: renamed from: wN */
    private static FilterWord m58955wN(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    FilterWord filterWordM58955wN = m58955wN(jSONArrayOptJSONArray.optJSONObject(i3));
                    if (filterWordM58955wN != null && filterWordM58955wN.isValid()) {
                        filterWord.addOption(filterWordM58955wN);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }
}
