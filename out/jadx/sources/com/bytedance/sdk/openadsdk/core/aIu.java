package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5495Sg;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.YFl.AbstractC5919Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.C5998Sg;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.p114Sg.YFl.C5953nc;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.C6249wN;
import com.bytedance.sdk.openadsdk.AlY.YFl.C6240vc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.DSW.C6263Sg;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.core.DSW.C6591Sg;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.core.model.C6713YI;
import com.bytedance.sdk.openadsdk.core.model.C6714bZ;
import com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg;
import com.bytedance.sdk.openadsdk.core.settings.C6778Sg;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.YFl.C6896wN;
import com.bytedance.sdk.openadsdk.rkt.C6929tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.C14107tj;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.pgl.ssdk.ces.out.DungeonFlag;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class aIu implements InterfaceC6741qO<com.bytedance.sdk.openadsdk.AlY.YFl> {
    private final Context YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.aIu$Sg */
    /* JADX INFO: loaded from: classes14.dex */
    public static class C6673Sg {

        /* JADX INFO: renamed from: Sg */
        public final boolean f66442Sg;
        public final int YFl;

        /* JADX INFO: renamed from: tN */
        public final C6713YI f66443tN;

        private C6673Sg(int i3, boolean z2, C6713YI c6713yi) {
            this.YFl = i3;
            this.f66442Sg = z2;
            this.f66443tN = c6713yi;
        }

        public static C6673Sg YFl(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            C6713YI c6713yi = new C6713YI();
            if (jSONObjectOptJSONObject != null) {
                try {
                    c6713yi.YFl(jSONObjectOptJSONObject.optInt("reason"));
                    c6713yi.m59413Sg(jSONObjectOptJSONObject.optInt("corp_type"));
                    c6713yi.m59414tN(jSONObjectOptJSONObject.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT));
                    c6713yi.YFl(jSONObjectOptJSONObject.optString(CampaignEx.JSON_KEY_REWARD_NAME));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", th.getMessage());
                }
            }
            return new C6673Sg(iOptInt, zOptBoolean, c6713yi);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class YFl {
        final int AlY;
        final String DSW;
        final String NjR;

        /* JADX INFO: renamed from: Sg */
        final long f66444Sg;
        final int YFl;

        /* JADX INFO: renamed from: nc */
        final ArrayList<Integer> f66445nc;

        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.YFl qsH;

        /* JADX INFO: renamed from: tN */
        final long f66446tN;

        /* JADX INFO: renamed from: vc */
        final int f66447vc;

        /* JADX INFO: renamed from: wN */
        final String f66448wN;

        private YFl(String str, int i3, int i4, String str2, int i5, String str3, @Nullable com.bytedance.sdk.openadsdk.core.model.YFl yFl, long j3, long j4, ArrayList<Integer> arrayList) {
            this.YFl = i3;
            this.AlY = i4;
            this.f66448wN = str2;
            this.DSW = str3;
            this.qsH = yFl;
            this.NjR = str;
            this.f66447vc = i5;
            this.f66444Sg = j3;
            this.f66446tN = j4;
            this.f66445nc = arrayList;
        }

        public static YFl YFl(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.aIu aiu) {
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String strOptString3 = jSONObject.optString(CommonUrlParts.REQUEST_ID);
            int iOptInt3 = jSONObject.optInt("reason");
            if (adSlot == null || adSlot.getBiddingTokens() == null) {
                return new YFl(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adn_bid_result");
            com.bytedance.sdk.openadsdk.core.model.YFl yFl = new com.bytedance.sdk.openadsdk.core.model.YFl();
            if (jSONArrayOptJSONArray != null) {
                int i3 = 0;
                while (i3 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString4 = jSONObjectOptJSONObject.optString("name");
                        String strOptString5 = jSONObjectOptJSONObject.optString("render_data");
                        String strOptString6 = jSONObjectOptJSONObject.optString("price");
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("win_notice");
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("loss_notice");
                        String strOptString7 = jSONObjectOptJSONObject.optString(BidResponsedEx.KEY_CID);
                        String strOptString8 = jSONObjectOptJSONObject.optString("crid");
                        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("adomain");
                        String strOptString9 = jSONObjectOptJSONObject.optString("adn_response_id");
                        com.bytedance.sdk.openadsdk.core.model.qsH qsh = new com.bytedance.sdk.openadsdk.core.model.qsH();
                        qsh.YFl(strOptString4);
                        qsh.m59472Sg(strOptString5);
                        qsh.m59474tN(strOptString6);
                        qsh.AlY(strOptString7);
                        qsh.m59477wN(strOptString8);
                        qsh.m59476vc(strOptString9);
                        if (jSONArrayOptJSONArray4 != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                                arrayList.add(jSONArrayOptJSONArray4.optString(i4));
                            }
                            qsh.m59475tN(arrayList);
                        }
                        if (jSONArrayOptJSONArray2 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                                arrayList2.add(jSONArrayOptJSONArray2.optString(i5));
                            }
                            qsh.YFl(arrayList2);
                        }
                        if (jSONArrayOptJSONArray3 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                                arrayList3.add(jSONArrayOptJSONArray3.optString(i6));
                            }
                            qsh.m59473Sg(arrayList3);
                        }
                        yFl.YFl(qsh);
                    }
                    i3++;
                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                    strOptString3 = strOptString3;
                    jOptLong2 = jOptLong2;
                    jOptLong = jOptLong;
                    iOptInt3 = iOptInt3;
                }
            }
            return new YFl(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, yFl, jOptLong, jOptLong2, null);
        }

        public static YFl YFl(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.aIu aiu, C6712Sg c6712Sg) {
            Object obj;
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String strOptString3 = jSONObject.optString(CommonUrlParts.REQUEST_ID);
            int iOptInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.YFl, ArrayList<Integer>> pairYFl = C6638Sg.YFl(jSONObject, adSlot, aiu, c6712Sg);
            if (pairYFl != null && (obj = pairYFl.first) != null) {
                ((com.bytedance.sdk.openadsdk.core.model.YFl) obj).YFl(jSONObject.optLong("request_after"));
            }
            return pairYFl == null ? new YFl(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null) : new YFl(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (com.bytedance.sdk.openadsdk.core.model.YFl) pairYFl.first, jOptLong, jOptLong2, (ArrayList) pairYFl.second);
        }
    }

    aIu(Context context) {
        this.YFl = context;
    }

    @NonNull
    private Map<String, String> AlY(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (m59064tN(jSONObject)) {
            map.put("Content-Encoding", "union_sdk_encode");
        }
        return map;
    }

    private boolean AlY(String str) {
        if (C6591Sg.YFl()) {
            return true;
        }
        if (!C6591Sg.YFl(str)) {
            return false;
        }
        String strM58661Sg = C6591Sg.m58661Sg();
        if (!TextUtils.isEmpty(strM58661Sg)) {
            C6247tN.YFl(strM58661Sg, System.currentTimeMillis());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* JADX INFO: renamed from: Sg */
    public static String m59056Sg(int i3, String str) {
        Object obj;
        if (i3 == 3) {
            return com.bytedance.sdk.component.utils.YFl.m57484tN(str);
        }
        if (i3 == 4) {
            Pair<Integer, String> pairDecryptType4 = PangleEncryptManager.decryptType4(str);
            if (pairDecryptType4 != null && (obj = pairDecryptType4.second) != null) {
                String str2 = (String) obj;
                C6626Ne.YFl(true);
                return str2;
            }
            C6626Ne.YFl(false);
            C6626Ne.YFl(2, PangleEncryptConstant.CryptDataScene.GET_ADS, pairDecryptType4 != null ? ((Integer) pairDecryptType4.first).intValue() : 0);
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    private static String m59057Sg(AdSlot adSlot) {
        String strM58911GA = NjR.m58904Sg().m58911GA();
        if (adSlot == null) {
            return TextUtils.isEmpty(strM58911GA) ? "" : strM58911GA;
        }
        String userData = adSlot.getUserData();
        if (TextUtils.isEmpty(strM58911GA)) {
            return userData;
        }
        if (TextUtils.isEmpty(userData)) {
            return strM58911GA;
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(userData);
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                if (jSONObject != null) {
                    hashSet.add(jSONObject.optString("name", null));
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(strM58911GA);
                int length2 = jSONArray2.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i4);
                    if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                        jSONArray.put(jSONObject2);
                    }
                }
                return jSONArray.toString();
            } catch (Throwable unused) {
                return userData;
            }
        } catch (Throwable unused2) {
            return strM58911GA;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: Sg */
    private Map<String, String> m59058Sg() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/octet-stream;tt-data=a");
        return map;
    }

    /* JADX INFO: renamed from: Sg */
    public static JSONArray m59059Sg(String str) {
        try {
            Set<String> setM57017Sg = C5991Sg.m57017Sg(str);
            if (setM57017Sg != null && setM57017Sg.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = setM57017Sg.iterator();
                while (it.hasNext()) {
                    C5998Sg c5998SgYFl = C5991Sg.YFl(it.next());
                    if (c5998SgYFl != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", c5998SgYFl.m57064Sg());
                        jSONObject.put("md5", c5998SgYFl.m57066tN());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "getParentTplIds: ", e3);
            return null;
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: Sg */
    private JSONObject m59060Sg(@NonNull String str, List<FilterWord> list, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("extra", str);
            jSONObject2.put("filter_words", YFl(list));
            jSONObject2.put("dislike_source", str4);
            if (com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59656iY() && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                jSONObject2.put("creative_info", com.bytedance.sdk.component.utils.YFl.YFl(new JSONObject(str2)).toString());
                jSONObject2.put("feedback_type", 1);
                jSONObject2.put("user_description", str3);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59061Sg(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.aIu aiu, final int i3, final InterfaceC6741qO.YFl yFl) {
        pDU.m59524vc();
        final C6712Sg c6712Sg = new C6712Sg();
        c6712Sg.YFl(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.YoT.YFl()) {
            if (yFl != null) {
                yFl.YFl(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
                c6712Sg.YFl(1000);
                C6712Sg.YFl(c6712Sg);
                return;
            }
            return;
        }
        if (!C6707lG.AlY().BPI()) {
            if (yFl != null) {
                yFl.YFl(-16, qsH.YFl(-16));
                c6712Sg.YFl(1001);
                C6712Sg.YFl(c6712Sg);
                return;
            }
            return;
        }
        if (yFl == null) {
            return;
        }
        if (AlY(adSlot.getCodeId())) {
            yFl.YFl(-8, qsH.YFl(-8));
            return;
        }
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !aiu.f66719vc) {
            c6712Sg.m59225Sg(2);
            c6712Sg.YFl(adSlot.getBidAdm());
            if (com.bytedance.sdk.component.utils.YoT.AlY()) {
                C5495Sg.m55679a(adSlot.getBidAdm());
            }
            if (C6707lG.AlY().mo59622Bh() && dXO.YFl().DSW() == 1) {
                Sco.YFl("Pangle_Debug_Mode", adSlot.getBidAdm(), this.YFl);
            }
            try {
                JSONObject jSONObjectM59068Sg = m59068Sg(new JSONObject(adSlot.getBidAdm()));
                if (jSONObjectM59068Sg == null) {
                    YFl(yFl, c6712Sg);
                    return;
                }
                YFl YFl2 = YFl.YFl(jSONObjectM59068Sg, adSlot, aiu, c6712Sg);
                c6712Sg.YFl(YFl2.f66445nc);
                YoT.YFl(this.YFl, YFl2.NjR);
                int i4 = YFl2.AlY;
                if (i4 != 20000) {
                    yFl.YFl(i4, YFl2.f66448wN);
                    c6712Sg.YFl(YFl2.AlY);
                    C6712Sg.YFl(c6712Sg);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.YFl yFl2 = YFl2.qsH;
                if (yFl2 == null) {
                    YFl(yFl, c6712Sg);
                    return;
                }
                if (yFl2.m59407tN() != null && YFl2.qsH.m59407tN().size() > 0) {
                    C6897tN.YFl(YFl2.qsH.m59407tN().get(0));
                }
                YFl2.qsH.m59408tN(jSONObjectM59068Sg.toString());
                yFl.YFl(YFl2.qsH, c6712Sg);
                Map<String, com.bytedance.sdk.openadsdk.core.model.Wwa> mapYFl = com.bytedance.sdk.openadsdk.core.model.YFl.YFl(YFl2.qsH);
                if (mapYFl != null) {
                    C6263Sg.YFl().YFl(mapYFl);
                }
                YFl(YFl2.qsH);
                com.bytedance.sdk.openadsdk.core.AlY.YFl.YFl().YFl(YFl2.qsH);
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "get ad error: ", th);
                YFl(yFl, c6712Sg);
                return;
            }
        }
        JSONObject jSONObjectYFl = YFl(adSlot, aiu, i3);
        if (jSONObjectYFl == null) {
            yFl.YFl(-9, qsH.YFl(-9));
            c6712Sg.YFl(-9);
            C6712Sg.YFl(c6712Sg);
            return;
        }
        if (C6707lG.AlY().mo59622Bh() && dXO.YFl().DSW() == 1) {
            Sco.YFl("Pangle_Debug_Mode", jSONObjectYFl.toString(), this.YFl);
        }
        String strYFl = Sco.YFl(adSlot.getBiddingTokens() != null ? "/api/ad/union/mediation/get_ads/" : "/api/ad/union/sdk/get_ads/", true);
        com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
        final C6896wN c6896wN = new C6896wN(2);
        try {
            String strYFl2 = com.bytedance.sdk.openadsdk.qsH.AlY.YFl(alYM56733Sg, strYFl);
            alYM56733Sg.m56729Sg(strYFl2);
            c6896wN.YFl(strYFl2);
        } catch (Exception unused) {
        }
        alYM56733Sg.YFl(jSONObjectYFl.toString(), C6707lG.AlY().mo59662lG());
        c6896wN.YFl(alYM56733Sg.AlY()).YFl();
        Map<String, String> mapYFl2 = C6637tN.YFl(strYFl, jSONObjectYFl.toString());
        if (mapYFl2 != null && mapYFl2.size() > 0) {
            for (String str : mapYFl2.keySet()) {
                try {
                    alYM56733Sg.m56730Sg(str, mapYFl2.get(str));
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e3.getMessage());
                }
            }
        }
        try {
            alYM56733Sg.m56730Sg("User-Agent", Sco.m60122tN());
            YFl(alYM56733Sg, jSONObjectYFl);
        } catch (Exception unused2) {
        }
        final C6987zB c6987zBYFl = C6987zB.YFl();
        final Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
        boolean z2 = NjR.m58904Sg().m58916lG() && requestExtraMap != null;
        if (z2) {
            requestExtraMap.put("pgad_start", c6987zBYFl);
        }
        if (adSlot.getBiddingTokens() != null) {
            YFl(adSlot, aiu, alYM56733Sg, requestExtraMap, z2, c6987zBYFl, yFl);
            return;
        }
        alYM56733Sg.YFl(10);
        alYM56733Sg.YFl("get_ad");
        C6929tN.YFl(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.aIu.3
            @Override // com.bytedance.sdk.openadsdk.rkt.AlY
            public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                yFl3.m59991Sg("get_ad");
                yFl3.m59996tN(adSlot.getCodeId());
                yFl3.AlY(Sco.m60123tN(adSlot.getDurationSlotType()));
                return yFl3;
            }
        });
        final boolean z3 = z2;
        alYM56733Sg.YFl(new AbstractC5919Sg() { // from class: com.bytedance.sdk.openadsdk.core.aIu.4
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                C6714bZ c6714bZ;
                System.currentTimeMillis();
                c6896wN.m59893Sg();
                if (z3) {
                    requestExtraMap.put("pgad_end", c6987zBYFl);
                }
                if (c5913Sg != null) {
                    if (!c5913Sg.m56721vc()) {
                        C6929tN.m60013tN(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.aIu.4.2
                            @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                            public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                                com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                                yFl3.m59991Sg("get_ad");
                                yFl3.m59996tN(adSlot.getCodeId());
                                yFl3.AlY(Sco.m60123tN(adSlot.getDurationSlotType()));
                                yFl3.YFl(BuildConfig.VERSION_NAME);
                                return yFl3;
                            }
                        });
                        int iYFl = c5913Sg.YFl();
                        String strM56719Sg = c5913Sg.m56719Sg();
                        yFl.YFl(iYFl, strM56719Sg);
                        c6712Sg.YFl(iYFl);
                        C6712Sg.YFl(c6712Sg);
                        c5913Sg.DSW();
                        adSlot.getCodeId();
                        C6240vc.qsH.incrementAndGet();
                        C6240vc.f64995tN.incrementAndGet();
                        C6240vc.YFl.incrementAndGet();
                        C6240vc.m57877wN();
                        C6240vc.YFl(iYFl, strM56719Sg);
                        C6240vc.m57876tN();
                        c6896wN.YFl(false).YFl(iYFl).AlY(strM56719Sg).m59894tN(c5913Sg.AlY()).m59895tN();
                        return;
                    }
                    C6929tN.m60011Sg(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.aIu.4.1
                        @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                        public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                            com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                            yFl3.m59991Sg("get_ad");
                            yFl3.m59996tN(adSlot.getCodeId());
                            yFl3.AlY(Sco.m60123tN(adSlot.getDurationSlotType()));
                            yFl3.YFl(BuildConfig.VERSION_NAME);
                            return yFl3;
                        }
                    });
                    C6240vc.f64994Sg.incrementAndGet();
                    C6240vc.YFl.incrementAndGet();
                    try {
                        C6987zB c6987zBYFl2 = C6987zB.YFl();
                        String strAlY = c5913Sg.AlY();
                        JSONObject jSONObject = new JSONObject(strAlY);
                        if (C6707lG.AlY().mo59622Bh() && dXO.YFl().DSW() == 1) {
                            Sco.YFl("Pangle_Debug_Mode", jSONObject.toString(), aIu.this.YFl);
                        }
                        c6712Sg.YFl(strAlY);
                        JSONObject jSONObjectM59068Sg2 = aIu.this.m59068Sg(jSONObject);
                        if (jSONObjectM59068Sg2 == null) {
                            aIu.this.YFl(yFl, c6712Sg);
                            c5913Sg.DSW();
                            adSlot.getCodeId();
                            C6240vc.f64996vc.incrementAndGet();
                            C6240vc.m57876tN();
                            c6896wN.YFl(true).YFl(c5913Sg.YFl()).m59894tN(strAlY).m59895tN();
                            return;
                        }
                        YFl YFl3 = YFl.YFl(jSONObjectM59068Sg2, adSlot, aiu, c6712Sg);
                        c6712Sg.YFl(YFl3.f66445nc);
                        YoT.YFl(aIu.this.YFl, YFl3.NjR);
                        int i5 = YFl3.AlY;
                        if (i5 != 20000) {
                            c6712Sg.YFl(i5);
                            if (C6707lG.AlY().mo59655hQ() || YFl3.AlY != 40029) {
                                yFl.YFl(YFl3.AlY, YFl3.f66448wN);
                            } else {
                                yFl.YFl(-100, qsH.YFl(-100));
                            }
                            C6712Sg.YFl(c6712Sg);
                            c5913Sg.DSW();
                            adSlot.getCodeId();
                            String.valueOf(YFl3.f66447vc);
                            C6240vc.f64996vc.incrementAndGet();
                            C6240vc.m57876tN();
                            c6896wN.YFl(true).YFl(c5913Sg.YFl()).m59894tN(strAlY).m59895tN();
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.model.YFl yFl3 = YFl3.qsH;
                        if (yFl3 == null) {
                            aIu.this.YFl(yFl, c6712Sg);
                            c5913Sg.DSW();
                            adSlot.getCodeId();
                            C6240vc.f64997wN.incrementAndGet();
                            C6240vc.m57876tN();
                            c6896wN.YFl(true).YFl(c5913Sg.YFl()).m59894tN(strAlY).m59895tN();
                            return;
                        }
                        yFl3.m59408tN(jSONObjectM59068Sg2.toString());
                        C6987zB c6987zBYFl3 = C6987zB.YFl();
                        com.bytedance.sdk.openadsdk.core.model.aIu aiu2 = aiu;
                        if (aiu2 != null && (c6714bZ = aiu2.f66717nc) != null) {
                            c6714bZ.YFl(c6987zBYFl, c6987zBYFl2, YFl3.YFl, c6987zBYFl3);
                        }
                        yFl.YFl(YFl3.qsH, c6712Sg);
                        aIu.this.YFl(YFl3.qsH);
                        com.bytedance.sdk.openadsdk.core.AlY.YFl.YFl().YFl(YFl3.qsH);
                        Map<String, com.bytedance.sdk.openadsdk.core.model.Wwa> mapYFl3 = com.bytedance.sdk.openadsdk.core.model.YFl.YFl(YFl3.qsH);
                        if (mapYFl3 != null) {
                            C6263Sg.YFl().YFl(mapYFl3);
                        }
                        if (YFl3.qsH.m59407tN() != null && !YFl3.qsH.m59407tN().isEmpty()) {
                            aIu.this.YFl(c5913Sg.qsH(), aiu, c6987zBYFl, c6987zBYFl2, YFl3.YFl, c6987zBYFl3, YFl3.qsH.m59407tN().get(0), Sco.m60123tN(i3), YFl3.qsH.DSW());
                            C6240vc.AlY.incrementAndGet();
                        }
                        C6240vc.m57876tN();
                        c6896wN.YFl(true).YFl(c5913Sg.YFl()).m59894tN(strAlY).m59895tN();
                    } catch (Throwable th2) {
                        com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "get ad error: ", th2);
                        aIu.this.YFl(yFl, c6712Sg);
                        c5913Sg.DSW();
                        adSlot.getCodeId();
                        C6240vc.f64997wN.incrementAndGet();
                        C6240vc.m57876tN();
                        c6896wN.YFl(c5913Sg.m56721vc()).YFl(c5913Sg.YFl()).m59894tN(c5913Sg.AlY()).AlY(th2.getMessage()).m59895tN();
                    }
                }
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.AbstractC5919Sg
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException, C5913Sg c5913Sg) {
                String message;
                int iYFl;
                C6929tN.m60013tN(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.aIu.4.3
                    @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                    public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                        com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                        yFl3.m59991Sg("get_ad");
                        yFl3.m59996tN(adSlot.getCodeId());
                        yFl3.AlY(Sco.m60123tN(adSlot.getDurationSlotType()));
                        yFl3.YFl(BuildConfig.VERSION_NAME);
                        return yFl3;
                    }
                });
                c6896wN.m59893Sg();
                if (c5913Sg != null) {
                    message = c5913Sg.m56719Sg();
                } else {
                    message = iOException != null ? iOException.getMessage() : "";
                }
                C6987zB c6987zBYFl2 = C6987zB.YFl();
                if (z3) {
                    requestExtraMap.put("pgad_end", Long.valueOf(c6987zBYFl2.YFl));
                }
                if (C6707lG.AlY().mo59622Bh() && dXO.YFl().DSW() == 1) {
                    Sco.YFl("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, aIu.this.YFl);
                }
                if (c5913Sg != null) {
                    iYFl = c5913Sg.YFl();
                } else {
                    iYFl = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION : IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD;
                }
                InterfaceC6741qO.YFl yFl3 = yFl;
                if (yFl3 != null) {
                    yFl3.YFl(iYFl, message);
                }
                c6712Sg.YFl(iYFl);
                C6712Sg.YFl(c6712Sg);
                c6987zBYFl2.YFl(c6987zBYFl);
                adSlot.getCodeId();
                C6240vc.f64995tN.incrementAndGet();
                C6240vc.YFl.incrementAndGet();
                C6240vc.DSW.incrementAndGet();
                C6240vc.m57877wN();
                C6240vc.YFl(iYFl, message);
                C6240vc.m57876tN();
                c6896wN.AlY(message).YFl(false).m59895tN();
            }
        });
    }

    private JSONArray YFl(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private static JSONObject YFl(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        if (!com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(cryptDataScene)) {
            return com.bytedance.sdk.component.utils.YFl.YFl(jSONObject);
        }
        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new wXo(cryptDataScene));
        C6626Ne.YFl(jSONObjectEncryptType4);
        return jSONObjectEncryptType4;
    }

    public static JSONObject YFl(AdSlot adSlot) {
        VOe vOe;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", C6707lG.AlY().mo59687zG());
            jSONObject.put("lmt", DeviceUtils.m60065tN());
            jSONObject.put("coppa", NjR.m58904Sg().m58917nc());
            jSONObject.put("gdpr", NjR.m58904Sg().NjR());
            jSONObject.put("is_gdpr_user", C6707lG.AlY().mo59641UI());
            jSONObject.put("ccpa", NjR.m58904Sg().aIu());
            if (adSlot != null && VOe.YFl.containsKey(Integer.valueOf(adSlot.getCodeId())) && (vOe = VOe.YFl.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", vOe.m58971Sg());
                jSONObject.put("lastbundle", vOe.m58973tN());
                jSONObject.put("lastclick", vOe.AlY());
                jSONObject.put("lastskip", vOe.m58974wN());
            }
            YFl(jSONObject, "keywords", NjR.m58904Sg().YoT());
            YFl(jSONObject, "data", m59057Sg(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject YFl(AdSlot adSlot, int i3, com.bytedance.sdk.openadsdk.core.model.aIu aiu) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i3);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put("ext", adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (aiu != null) {
                jSONObject.put("render_method", aiu.qsH);
                int i4 = aiu.qsH;
                if (i4 == 1) {
                    YFl(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (i4 == 2) {
                    YFl(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                YFl(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", m59059Sg(adSlot.getCodeId()));
            jSONObject.put("ugen_ptpl_ids", m59062tN(adSlot.getCodeId()));
            jSONObject.put("ptpl_ids_v3", m59062tN(adSlot.getCodeId() + "_v3"));
            jSONObject.put("pos", AdSlot.getPosition(i3));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i3 == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            if (aiu != null && (obj = aiu.DSW) != null) {
                jSONObject.put("session_params", obj);
            }
            int adCount = adSlot.getAdCount();
            if (adCount <= 0) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i3 == 7 || i3 == 8) {
                adCount = 1;
            }
            if (aiu != null && aiu.f66720wN != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
            if (i3 == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject3.put("rotate_time", adSlot.getRotateTime());
                jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                jSONObject.put("banner", jSONObject3);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @DungeonFlag
    private JSONObject YFl(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.aIu aiu, int i3) {
        int i4;
        int i5;
        int i6;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strAlY = (aiu == null || TextUtils.isEmpty(aiu.YFl)) ? Sco.AlY() : aiu.YFl;
            if (i3 == 7) {
                if (aiu != null && (i6 = aiu.f66716Sg) > 0) {
                    jSONObject2.put("req_type", i6);
                }
            } else if (i3 == 8) {
                if (aiu != null && (i5 = aiu.f66718tN) > 0) {
                    jSONObject2.put("req_type", i5);
                }
            } else if (i3 == 3 && aiu != null && (i4 = aiu.AlY) > 0) {
                jSONObject2.put("req_type", i4);
            }
            try {
                String strMo59669nc = C6707lG.AlY().mo59669nc();
                String strAIu = C6707lG.AlY().aIu();
                if (strMo59669nc != null && strAIu != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("version", strMo59669nc);
                    jSONObject3.put("param", strAIu);
                    jSONObject2.put("abtest", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            if (adSlot != null && adSlot.getBiddingTokens() != null) {
                jSONObject2.put("bidding_param", adSlot.getBiddingTokens());
                C6778Sg c6778SgMo59630Ga = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59630Ga(adSlot.getCodeId());
                jSONObject2.put("waterfall_id", c6778SgMo59630Ga.f66976ZU);
                jSONObject2.put("waterfall_version", c6778SgMo59630Ga.BPI);
                jSONObject2.put("link_id", adSlot.getLinkId());
            }
            jSONObject2.put(CommonUrlParts.REQUEST_ID, strAlY);
            Sco.YFl(jSONObject2);
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("rewardedfull_link", com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().IXB() ? 1 : 0);
            jSONObject2.put("js_render_ver", com.bytedance.sdk.openadsdk.core.qsH.YoT.m59566Sg());
            jSONObject2.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.qsH.YoT.m59567tN());
            jSONObject2.put("source_type", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
            jSONObject2.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, m59063tN());
            jSONObject2.put(C14170v8.h.f104137G, DeviceUtils.YFl(this.YFl, true));
            jSONObject2.put("user", YFl(adSlot));
            jSONObject2.put(C12918ad.f95425U, Sco.m60122tN());
            jSONObject2.put("channel", C14170v8.h.f104162Z);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(YFl(adSlot, i3, aiu));
            jSONObject2.put("adslots", jSONArray);
            YFl(jSONObject2, aiu);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject2.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (adSlot.getCodeId() != null && strAlY != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strAlY);
            }
            jSONObject2.put("req_sign", C6136wN.YFl(strConcat));
            if (C6637tN.m58946vc() != 0) {
                jSONObject2.put("pglx", String.valueOf(C6637tN.m58946vc()));
            }
            C6988Sg.YFl().YFl(jSONObject2);
            jSONObject = YFl(PangleEncryptConstant.CryptDataScene.GET_ADS, jSONObject2);
            if (jSONObject != null) {
                jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
                jSONObject.put("oversea_version_type", 1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.utils.aIu.m60150Sg("body data exception", th);
        }
        return jSONObject;
    }

    private void YFl(com.bytedance.sdk.component.DSW.p111Sg.AlY alY, JSONObject jSONObject) {
        try {
            if (m59064tN(jSONObject) && jSONObject.optInt("cypher") == 4) {
                alY.m56730Sg("x-pgli18n", "4");
                alY.m56730Sg("Content-Type", "application/json; charset=utf-8");
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    public void YFl(C5953nc c5953nc, com.bytedance.sdk.openadsdk.core.model.aIu aiu, C6987zB c6987zB, C6987zB c6987zB2, int i3, C6987zB c6987zB3, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str, boolean z2) {
        long jYFl;
        if (C6707lG.AlY().mo59632Ld()) {
            JSONObject jSONObject = new JSONObject();
            if (aiu != null) {
                try {
                    C6987zB c6987zB4 = aiu.NjR;
                    if (c6987zB4.YFl > 0) {
                        jSONObject.put("client_start_time", c6987zB.YFl(c6987zB4));
                        jYFl = c6987zB3.YFl(aiu.NjR);
                    } else {
                        jYFl = 0;
                    }
                } catch (Exception unused) {
                    return;
                }
            } else {
                jYFl = 0;
            }
            jSONObject.put("network_time", c6987zB2.YFl(c6987zB));
            jSONObject.put("sever_time", i3);
            jSONObject.put("client_end_time", c6987zB3.YFl(c6987zB2));
            if (z2) {
                jSONObject.put("is_choose_ad", true);
            }
            if (str.equals("open_ad")) {
                jSONObject.put("is_icon_only", wwa.mo59293Zu() ? 1 : 0);
            }
            long j3 = c5953nc.f64013Sg;
            if (j3 > 0) {
                jSONObject.put("enqueue_2_run_ts", c5953nc.f64014tN - j3);
                jSONObject.put("run_2_connect_end_ts", c5953nc.f64016wN - c5953nc.f64013Sg);
                jSONObject.put("connect_end_2_response_end_ts", c5953nc.f64015vc - c5953nc.f64016wN);
                jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - c5953nc.f64015vc);
            }
            C6247tN.YFl(wwa, str, "load_ad_time", jYFl, jSONObject);
        }
    }

    private void YFl(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.aIu aiu, com.bytedance.sdk.component.DSW.p111Sg.AlY alY, final Map<String, Object> map, final boolean z2, final C6987zB c6987zB, final InterfaceC6741qO.YFl yFl) {
        alY.YFl(new AbstractC5919Sg() { // from class: com.bytedance.sdk.openadsdk.core.aIu.5
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                if (z2) {
                    map.put("pgad_end", c6987zB);
                }
                if (c5913Sg == null || !c5913Sg.m56721vc()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(c5913Sg.AlY());
                    if (C6707lG.AlY().mo59622Bh() && dXO.YFl().DSW() == 1) {
                        Sco.YFl("Pangle_Debug_Mode", jSONObject.toString(), aIu.this.YFl);
                    }
                    JSONObject jSONObjectM59068Sg = aIu.this.m59068Sg(jSONObject);
                    if (jSONObjectM59068Sg == null) {
                        yFl.YFl(-1, qsH.YFl(-1));
                        return;
                    }
                    YFl YFl2 = YFl.YFl(jSONObjectM59068Sg, adSlot, aiu);
                    if (YFl2.AlY != 20000) {
                        if (C6707lG.AlY().mo59655hQ() || YFl2.AlY != 40029) {
                            yFl.YFl(YFl2.AlY, YFl2.f66448wN);
                            return;
                        } else {
                            yFl.YFl(-100, qsH.YFl(-100));
                            return;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.model.YFl yFl2 = YFl2.qsH;
                    if (yFl2 == null) {
                        yFl.YFl(-1, qsH.YFl(-1));
                        return;
                    }
                    yFl2.m59408tN(jSONObjectM59068Sg.toString());
                    yFl.YFl(YFl2.qsH, new C6712Sg());
                    aIu.this.YFl(YFl2.qsH);
                    com.bytedance.sdk.openadsdk.core.AlY.YFl.YFl().YFl(YFl2.qsH);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "get ad error: ", th);
                    yFl.YFl(-1, qsH.YFl(-1));
                }
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.AbstractC5919Sg
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException, C5913Sg c5913Sg) {
                C6987zB c6987zBYFl = C6987zB.YFl();
                if (z2) {
                    map.put("pgad_end", Long.valueOf(c6987zBYFl.YFl));
                }
                if (C6707lG.AlY().mo59622Bh() && dXO.YFl().DSW() == 1) {
                    Sco.YFl("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, aIu.this.YFl);
                }
                if (c5913Sg != null) {
                    yFl.YFl(c5913Sg.YFl(), c5913Sg.m56719Sg());
                } else {
                    yFl.YFl(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException != null ? iOException.getMessage() : "");
                }
            }
        });
    }

    private void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, C6709EH c6709eh) {
        if (c6709eh == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.NjR.AlY.YFl(c6709eh).mo57738tN(2).YFl(new C6277Sg(wwa, c6709eh.YFl(), new com.bytedance.sdk.component.p138wN.rkt() { // from class: com.bytedance.sdk.openadsdk.core.aIu.6
            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(int i3, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(InterfaceC6197eT interfaceC6197eT) {
            }
        }), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
        List<com.bytedance.sdk.openadsdk.core.model.Wwa> listM59407tN = yFl.m59407tN();
        if (listM59407tN == null || listM59407tN.size() == 0) {
            return;
        }
        for (int i3 = 0; i3 < listM59407tN.size(); i3++) {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = listM59407tN.get(i3);
            if (wwa != null && wwa.mo59304eT() == null) {
                YFl("", 0, 0, wwa.dGX(), wwa);
                YFl("", 0, 0, wwa.mo59261Ld(), wwa);
                List<C6709EH> listMo59284VB = wwa.mo59284VB();
                if (listMo59284VB != null && listMo59284VB.size() > 0) {
                    for (int i4 = 0; i4 < listMo59284VB.size(); i4++) {
                        YFl(wwa, listMo59284VB.get(i4));
                    }
                }
                if (wwa.BPI() != null) {
                    YFl(wwa.BPI().m55743x(), wwa.BPI().m55710E(), wwa.BPI().m55730k(), (C6709EH) null, wwa);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(InterfaceC6741qO.Sg sg) {
        sg.YFl(-1, qsH.YFl(-1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(InterfaceC6741qO.YFl yFl, C6712Sg c6712Sg) {
        yFl.YFl(-1, qsH.YFl(-1));
        c6712Sg.YFl(-1);
        C6712Sg.YFl(c6712Sg);
    }

    private void YFl(String str, int i3, int i4, C6709EH c6709eh, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.NjR.AlY.YFl(str).YFl(i3).mo57736Sg(i4).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).mo57738tN(2).YFl(new C6277Sg(wwa, str, null), 4);
        } else {
            if (c6709eh == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.NjR.AlY.YFl(c6709eh).mo57738tN(2).YFl(new C6277Sg(wwa, c6709eh.YFl(), null), 4);
        }
    }

    private void YFl(Map<String, String> map, com.bytedance.sdk.component.DSW.p111Sg.AlY alY) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    alY.m56730Sg(entry.getKey(), entry.getValue());
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "ADD header exceptopn", e3.getMessage());
                }
            }
        }
        try {
            alY.m56730Sg("User-Agent", Sco.m60122tN());
        } catch (Exception e4) {
            com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "ADD header exceptopn", e4.getMessage());
        }
    }

    private void YFl(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.aIu aiu) {
        JSONArray jSONArray;
        if (aiu == null || (jSONArray = aiu.f66720wN) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    private void YFl(JSONObject jSONObject, String str, float f3, float f4) {
        if (f3 < 0.0f || f4 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f3);
            jSONObject2.put("height", (int) f4);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void YFl(JSONObject jSONObject, String str, int i3, int i4) {
        if (i3 <= 0 || i4 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i3);
            jSONObject2.put("height", i4);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private static void YFl(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private void YFl(JSONObject jSONObject, boolean z2) throws Throwable {
        Object obj;
        if (NjR.m58904Sg().m58916lG()) {
            try {
                jSONObject.getJSONObject("header").put(C14107tj.SESSION_HISTORY_KEY_AD_ID, "4562");
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "reportETEvent error", e3.getMessage());
            }
            com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
            alYM56733Sg.m56729Sg(Sco.m60100GA());
            byte[] bArrEncryptV3 = null;
            if (z2) {
                InterfaceC6798vc interfaceC6798vcJwO = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zYFl = interfaceC6798vcJwO.YFl(cryptDataScene);
                byte[] bArrM59067wN = m59067wN(jSONObject.toString());
                if (zYFl) {
                    Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrM59067wN);
                    if (pairEncryptType4WithoutBase64 == null || (obj = pairEncryptType4WithoutBase64.second) == null || ((byte[]) obj).length <= 0) {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        C6626Ne.m58902Sg(false);
                        C6626Ne.YFl(1, cryptDataScene, iIntValue);
                    } else {
                        bArrEncryptV3 = (byte[]) obj;
                        C6626Ne.m58902Sg(true);
                    }
                }
                if (bArrEncryptV3 != null) {
                    alYM56733Sg.m56730Sg("Content-Encoding", "union_sdk_encode");
                    alYM56733Sg.m56730Sg("x-pgli18n", "4");
                    alYM56733Sg.YFl("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrM59067wN);
                    if (bArrEncryptV3 != null) {
                        YFl(m59058Sg(), alYM56733Sg);
                        alYM56733Sg.YFl("application/octet-stream;tt-data=a", bArrEncryptV3);
                    } else {
                        com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "V3 encrypt failed");
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                JSONObject jSONObjectYFl = com.bytedance.sdk.component.utils.YFl.YFl(jSONObject);
                if (m59064tN(jSONObjectYFl)) {
                    jSONObject = jSONObjectYFl;
                }
                YFl(AlY(jSONObject), alYM56733Sg);
                alYM56733Sg.YFl(jSONObject.toString(), C6707lG.AlY().mo59662lG());
            }
            alYM56733Sg.YFl(7);
            alYM56733Sg.YFl("et_applog");
            alYM56733Sg.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.aIu.7
                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                    if (c5913Sg == null || !c5913Sg.m56721vc()) {
                        return;
                    }
                    c5913Sg.AlY();
                }

                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    /* JADX INFO: renamed from: tN */
    public static JSONArray m59062tN(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl> setYFl = C6697Sg.YFl().YFl(str);
            if (setYFl != null && setYFl.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.p168eT.YFl.YFl yFl : setYFl) {
                    if (yFl != null && !TextUtils.isEmpty(yFl.m59130wN())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = yFl.YFl().split("_");
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put("md5", yFl.m59125Sg());
                            jSONArray.put(jSONObject);
                        } else {
                            continue;
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "getUgenParentTplIds: ", e3);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x008b A[Catch: JSONException -> 0x00bb, TryCatch #0 {JSONException -> 0x00bb, blocks: (B:3:0x0005, B:9:0x0047, B:11:0x008b, B:23:0x00ad, B:8:0x0030, B:5:0x002a), top: B:26:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x009d  */
    /* JADX WARN: Code duplicated, block: B:15:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
    @DungeonFlag
    /* JADX INFO: renamed from: tN */
    private JSONObject m59063tN() {
        int i3;
        int rotation;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", NjR.m58904Sg().AlY());
            jSONObject.put("name", NjR.m58904Sg().m58923vc());
            m59065vc(jSONObject);
            Context contextYFl = C6707lG.YFl();
            String packageResourcePath = "";
            if (contextYFl != null) {
                try {
                    packageResourcePath = contextYFl.getPackageResourcePath();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
                jSONObject.put("package_install_path", packageResourcePath);
                jSONObject.put("is_paid_app", NjR.m58904Sg().m58915eT());
                jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.YFl.DSW());
                jSONObject.put("app_running_time", (System.currentTimeMillis() - pDU.YFl()) / 1000);
                jSONObject.put("fmwname", DeviceUtils.NjR(this.YFl));
                i3 = 0;
                jSONObject.put("is_init", pDU.m59525wN() ? 1 : 0);
                if (contextYFl != null) {
                    rotation = ((WindowManager) contextYFl.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation != 0) {
                        i3 = 1;
                    } else if (rotation != 1) {
                        i3 = 3;
                    } else if (rotation != 2) {
                        i3 = 2;
                    } else if (rotation != 3) {
                        i3 = 4;
                    }
                    jSONObject.put("orientation_support", new JSONArray().put(i3));
                }
            } else {
                jSONObject.put("package_install_path", packageResourcePath);
                jSONObject.put("is_paid_app", NjR.m58904Sg().m58915eT());
                jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.YFl.DSW());
                jSONObject.put("app_running_time", (System.currentTimeMillis() - pDU.YFl()) / 1000);
                jSONObject.put("fmwname", DeviceUtils.NjR(this.YFl));
                i3 = 0;
                jSONObject.put("is_init", pDU.m59525wN() ? 1 : 0);
                if (contextYFl != null) {
                    rotation = ((WindowManager) contextYFl.getSystemService("window")).getDefaultDisplay().getRotation();
                    if (rotation != 0) {
                        i3 = 1;
                    } else if (rotation != 1) {
                        i3 = 3;
                    } else if (rotation != 2) {
                        i3 = 2;
                    } else if (rotation != 3) {
                        i3 = 4;
                    }
                    jSONObject.put("orientation_support", new JSONArray().put(i3));
                }
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: tN */
    private boolean m59064tN(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vc */
    private void m59065vc(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", Sco.m60132wN());
            jSONObject.put("version_code", Sco.m60128vc());
            jSONObject.put("version", Sco.DSW());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: wN */
    private boolean m59066wN(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString(PglCryptUtils.KEY_MESSAGE).equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: wN */
    private byte[] m59067wN(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream2.write(str.getBytes(C13832nb.f102272N));
                            try {
                                gZIPOutputStream2.close();
                            } catch (IOException e3) {
                                com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e3.toString());
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (IOException e4) {
                            e = e4;
                            gZIPOutputStream = gZIPOutputStream2;
                            com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e.toString());
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e5) {
                                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e5.toString());
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        } catch (Throwable th) {
                            th = th;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e6) {
                                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e6.toString());
                                }
                            }
                            if (byteArrayOutputStream == null) {
                                throw th;
                            }
                            byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e7.toString());
                                throw th;
                            }
                        }
                    } catch (IOException e8) {
                        e = e8;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e9) {
                com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e9.toString());
            }
        } catch (IOException e10) {
            e = e10;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        return byteArray;
    }

    /* JADX INFO: renamed from: Sg */
    public JSONObject m59068Sg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
            String strOptString2 = jSONObject.optString("auction_price", "");
            String strM59056Sg = m59056Sg(iOptInt, strOptString);
            if (TextUtils.isEmpty(strM59056Sg)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(strM59056Sg);
            try {
                jSONObject2.put("auction_price", strOptString2);
            } catch (Throwable unused) {
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO
    public com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl YFl() {
        com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl yFlAlY = null;
        if (!com.bytedance.sdk.openadsdk.core.settings.YoT.YFl()) {
            return null;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tpl_fetch_model", "date", 0L);
        String strMo59665lu = C6707lG.AlY().mo59665lu();
        String strM59799Sg = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("tpl_fetch_model", "last_url", "");
        if (jCurrentTimeMillis <= C6707lG.AlY().dXO() && jCurrentTimeMillis >= 0 && TextUtils.equals(strMo59665lu, strM59799Sg)) {
            String strM59799Sg2 = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("tpl_fetch_model", "model", "");
            try {
                if (!TextUtils.isEmpty(strM59799Sg2)) {
                    return com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl.AlY(strM59799Sg2);
                }
            } catch (Exception unused) {
            }
        }
        C5915Sg c5915SgM56734tN = C6859tN.YFl().m59796Sg().m56734tN();
        try {
            c5915SgM56734tN.m56729Sg(com.bytedance.sdk.openadsdk.qsH.AlY.YFl(c5915SgM56734tN, strMo59665lu));
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e3.getMessage());
        }
        C5913Sg c5913SgYFl = c5915SgM56734tN.YFl();
        if (c5913SgYFl == null) {
            return null;
        }
        try {
            if (!c5913SgYFl.m56721vc()) {
                return null;
            }
            String strAlY = c5913SgYFl.AlY();
            yFlAlY = com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl.AlY(strAlY);
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tpl_fetch_model", "model", strAlY);
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tpl_fetch_model", "last_url", strMo59665lu);
            return yFlAlY;
        } catch (Exception unused2) {
            return yFlAlY;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c8 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #2 {all -> 0x00cd, blocks: (B:33:0x00c2, B:35:0x00c8), top: B:68:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0100  */
    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO
    public C6249wN YFl(JSONObject jSONObject) {
        boolean z2;
        boolean z3;
        int iYFl;
        boolean z4;
        String strAlY;
        int i3;
        String strM56719Sg = "error unknown";
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!com.bytedance.sdk.openadsdk.core.settings.YoT.YFl() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        C6896wN c6896wN = new C6896wN(4);
        JSONObject jSONObjectYFl = YFl(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
        com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
        boolean z5 = false;
        try {
            alYM56733Sg.YFl(jSONObjectYFl.toString(), C6707lG.AlY().mo59662lG());
            String strAlY2 = Sco.AlY("/api/ad/union/sdk/stats/batch/");
            c6896wN.YFl(strAlY2).YFl(alYM56733Sg.AlY()).YFl();
            alYM56733Sg.m56729Sg(strAlY2);
            YFl(alYM56733Sg, jSONObjectYFl);
            alYM56733Sg.m56730Sg("User-Agent", Sco.m60122tN());
            if (com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().DjU()) {
                alYM56733Sg.m56730Sg("_disable_retry", "1");
            }
            C5913Sg c5913SgYFl = alYM56733Sg.YFl();
            try {
                if (c5913SgYFl == null) {
                    return new C6249wN(false, 0, "error unknown", false);
                }
                try {
                    try {
                        if (c5913SgYFl.m56721vc() && !TextUtils.isEmpty(c5913SgYFl.AlY())) {
                            JSONObject jSONObject2 = new JSONObject(c5913SgYFl.AlY());
                            int iOptInt = jSONObject2.optInt("code", -1);
                            strM56719Sg = jSONObject2.optString("data", "");
                            z2 = iOptInt == 20000;
                            z3 = iOptInt == 60005;
                            iYFl = c5913SgYFl.YFl();
                            if (!c5913SgYFl.m56721vc()) {
                                strM56719Sg = c5913SgYFl.m56719Sg();
                            }
                            if (c5913SgYFl == null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (!z4 && c5913SgYFl.m56721vc()) {
                                z5 = true;
                            }
                            C6896wN c6896wNYFl = c6896wN.YFl(z5);
                            if (z4) {
                                strAlY = null;
                            } else {
                                strAlY = c5913SgYFl.AlY();
                            }
                            C6896wN c6896wNM59894tN = c6896wNYFl.m59894tN(strAlY);
                            if (z4) {
                                i3 = C6896wN.YFl;
                            } else {
                                i3 = iYFl;
                            }
                            c6896wNM59894tN.YFl(i3).AlY(z4 ? null : c5913SgYFl.m56719Sg()).m59895tN();
                            com.bytedance.sdk.openadsdk.AlY.YFl.YFl.YFl(com.bytedance.sdk.openadsdk.AlY.YFl.YFl.f64975Sg, z2, iYFl, System.currentTimeMillis() - jCurrentTimeMillis);
                            return new C6249wN(z2, iYFl, strM56719Sg, z3);
                        }
                        z2 = false;
                        if (!c5913SgYFl.m56721vc()) {
                            strM56719Sg = c5913SgYFl.m56719Sg();
                        }
                    } catch (Throwable unused) {
                    }
                    iYFl = c5913SgYFl.YFl();
                } catch (Throwable unused2) {
                    iYFl = 0;
                }
                if (c5913SgYFl == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z4) {
                    z5 = true;
                }
                C6896wN c6896wNYFl2 = c6896wN.YFl(z5);
                if (z4) {
                    strAlY = null;
                } else {
                    strAlY = c5913SgYFl.AlY();
                }
                C6896wN c6896wNM59894tN2 = c6896wNYFl2.m59894tN(strAlY);
                if (z4) {
                    i3 = C6896wN.YFl;
                } else {
                    i3 = iYFl;
                }
                c6896wNM59894tN2.YFl(i3).AlY(z4 ? null : c5913SgYFl.m56719Sg()).m59895tN();
                com.bytedance.sdk.openadsdk.AlY.YFl.YFl.YFl(com.bytedance.sdk.openadsdk.AlY.YFl.YFl.f64975Sg, z2, iYFl, System.currentTimeMillis() - jCurrentTimeMillis);
                return new C6249wN(z2, iYFl, strM56719Sg, z3);
            } catch (Throwable unused3) {
                z2 = false;
                z3 = false;
            }
        } catch (Throwable unused4) {
            com.bytedance.sdk.openadsdk.AlY.YFl.YFl.YFl(com.bytedance.sdk.openadsdk.AlY.YFl.YFl.f64975Sg, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
            return new C6249wN(false, 0, "error unknown", false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO
    @WorkerThread
    @DungeonFlag
    public C6249wN YFl(JSONObject jSONObject, String str, boolean z2) {
        byte[] bArrEncryptV3;
        boolean z3;
        Object obj;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM56719Sg = null;
            if (!com.bytedance.sdk.openadsdk.core.settings.YoT.YFl()) {
                return null;
            }
            com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
            alYM56733Sg.m56729Sg(str);
            if (com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59642UT()) {
                alYM56733Sg.m56730Sg("_disable_retry", "1");
            }
            boolean z4 = true;
            if (z2) {
                InterfaceC6798vc interfaceC6798vcJwO = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zYFl = interfaceC6798vcJwO.YFl(cryptDataScene);
                byte[] bArrM59067wN = m59067wN(jSONObject.toString());
                if (zYFl) {
                    Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrM59067wN);
                    if (pairEncryptType4WithoutBase64 == null || (obj = pairEncryptType4WithoutBase64.second) == null || ((byte[]) obj).length <= 0) {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        C6626Ne.m58902Sg(false);
                        C6626Ne.YFl(1, cryptDataScene, iIntValue);
                        bArrEncryptV3 = null;
                    } else {
                        bArrEncryptV3 = (byte[]) obj;
                        C6626Ne.m58902Sg(true);
                    }
                } else {
                    bArrEncryptV3 = null;
                }
                if (bArrEncryptV3 != null) {
                    alYM56733Sg.m56730Sg("Content-Encoding", "union_sdk_encode");
                    alYM56733Sg.m56730Sg("x-pgli18n", "4");
                    alYM56733Sg.YFl("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrM59067wN);
                    if (bArrEncryptV3 != null) {
                        YFl(m59058Sg(), alYM56733Sg);
                        alYM56733Sg.YFl("application/octet-stream;tt-data=a", bArrEncryptV3);
                    } else {
                        com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "V3 encrypt failed");
                    }
                }
            } else {
                bArrEncryptV3 = null;
            }
            if (bArrEncryptV3 == null) {
                try {
                    JSONObject jSONObjectYFl = com.bytedance.sdk.component.utils.YFl.YFl(jSONObject);
                    if (!m59064tN(jSONObjectYFl)) {
                        jSONObjectYFl = jSONObject;
                    }
                    YFl(AlY(jSONObjectYFl), alYM56733Sg);
                    alYM56733Sg.YFl(jSONObjectYFl.toString(), C6707lG.AlY().mo59662lG());
                } catch (OutOfMemoryError e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e3.toString());
                    return new C6249wN(false, -2, "encrypt_error", false);
                }
            }
            C6896wN c6896wN = new C6896wN(3);
            c6896wN.YFl(str).YFl(alYM56733Sg.AlY()).YFl();
            C5913Sg c5913SgYFl = alYM56733Sg.YFl();
            boolean zM59066wN = (c5913SgYFl == null || !c5913SgYFl.m56721vc() || TextUtils.isEmpty(c5913SgYFl.AlY())) ? false : m59066wN(new JSONObject(c5913SgYFl.AlY()));
            String strM56719Sg2 = "error unknown";
            int iYFl = c5913SgYFl != null ? c5913SgYFl.YFl() : 0;
            if (zM59066wN || iYFl != 200) {
                if (c5913SgYFl != null && c5913SgYFl.m56719Sg() != null) {
                    strM56719Sg2 = c5913SgYFl.m56719Sg();
                }
                z3 = false;
            } else {
                strM56719Sg2 = "server say not success";
                z3 = true;
            }
            boolean z5 = c5913SgYFl == null;
            if (z5 || !c5913SgYFl.m56721vc()) {
                z4 = false;
            }
            C6896wN c6896wNYFl = c6896wN.YFl(z4).m59894tN(z5 ? null : c5913SgYFl.AlY()).YFl(z5 ? C6896wN.YFl : iYFl);
            if (!z5) {
                strM56719Sg = c5913SgYFl.m56719Sg();
            }
            c6896wNYFl.AlY(strM56719Sg).m59895tN();
            YFl(jSONObject, z2);
            com.bytedance.sdk.openadsdk.AlY.YFl.YFl.YFl(com.bytedance.sdk.openadsdk.AlY.YFl.YFl.YFl, zM59066wN, iYFl, System.currentTimeMillis() - jCurrentTimeMillis);
            return new C6249wN(zM59066wN, iYFl, strM56719Sg2, z3);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", "uploadEvent error", th);
            return new C6249wN(false, IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "service_busy", false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO
    public void YFl(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.aIu aiu, final int i3, InterfaceC6741qO.YFl yFl) {
        final com.bytedance.sdk.openadsdk.core.YFl.YFl yFl2 = new com.bytedance.sdk.openadsdk.core.YFl.YFl(yFl);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            pDU.m59522Sg().post(new com.bytedance.sdk.component.qsH.qsH("getAd") { // from class: com.bytedance.sdk.openadsdk.core.aIu.1
                @Override // java.lang.Runnable
                public void run() {
                    aIu.this.m59061Sg(adSlot, aiu, i3, yFl2);
                }
            });
        } else {
            m59061Sg(adSlot, aiu, i3, yFl2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO
    public void YFl(String str) {
        C5915Sg c5915SgM56734tN = C6859tN.YFl().m59796Sg().m56734tN();
        c5915SgM56734tN.m56729Sg(str);
        c5915SgM56734tN.YFl("upload_bidding");
        c5915SgM56734tN.YFl(7);
        c5915SgM56734tN.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.aIu.10
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                c5913Sg.AlY();
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO
    public void YFl(@NonNull String str, List<FilterWord> list, String str2, String str3, String str4) {
        JSONObject jSONObjectM59060Sg;
        if (com.bytedance.sdk.openadsdk.core.settings.YoT.YFl() && (jSONObjectM59060Sg = m59060Sg(str, list, str2, str3, str4)) != null) {
            com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
            String strAlY = Sco.AlY("/api/ad/union/dislike_event/");
            JSONObject jSONObjectYFl = YFl(PangleEncryptConstant.CryptDataScene.DISLIKE, jSONObjectM59060Sg);
            String string = jSONObjectYFl != null ? jSONObjectYFl.toString() : null;
            YFl(alYM56733Sg, jSONObjectYFl);
            alYM56733Sg.m56729Sg(strAlY);
            alYM56733Sg.AlY(string);
            final C6896wN c6896wN = new C6896wN(6);
            c6896wN.YFl(strAlY).m59892Sg(string).YFl();
            alYM56733Sg.YFl(7);
            alYM56733Sg.YFl("dislike");
            alYM56733Sg.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.aIu.8
                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                    if (c5913Sg == null) {
                        c6896wN.YFl(false).YFl(C6896wN.YFl).m59895tN();
                    } else {
                        c6896wN.YFl(c5913Sg.m56721vc()).YFl(c5913Sg.YFl()).AlY(c5913Sg.m56719Sg()).m59894tN(c5913Sg.AlY()).m59895tN();
                    }
                }

                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                    c6896wN.YFl(false).AlY(iOException != null ? iOException.getMessage() : null).m59895tN();
                }
            });
            try {
                String strOptString = new JSONObject(str).optString(BidResponsedEx.KEY_CID, "");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                C6988Sg.YFl().YFl("dislike", strOptString, (String) null, (String) null);
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.m57490Sg(e3.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO
    public void YFl(JSONObject jSONObject, final InterfaceC6741qO.Sg sg) {
        if (!com.bytedance.sdk.openadsdk.core.settings.YoT.YFl()) {
            if (sg != null) {
                sg.YFl(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
                return;
            }
            return;
        }
        if (jSONObject == null || sg == null) {
            return;
        }
        JSONObject jSONObjectYFl = YFl(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
        final C6896wN c6896wN = new C6896wN(5);
        com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
        try {
            String strYFl = com.bytedance.sdk.openadsdk.qsH.AlY.YFl(alYM56733Sg, Sco.AlY("/api/ad/union/sdk/reward_video/reward/"));
            alYM56733Sg.m56729Sg(strYFl);
            c6896wN.YFl(strYFl);
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e3.getMessage());
        }
        YFl(alYM56733Sg, jSONObjectYFl);
        alYM56733Sg.AlY(jSONObjectYFl != null ? jSONObjectYFl.toString() : "");
        c6896wN.YFl(alYM56733Sg.AlY()).YFl();
        alYM56733Sg.YFl(10);
        alYM56733Sg.YFl("reward");
        alYM56733Sg.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.aIu.9
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                if (c5913Sg == null) {
                    c6896wN.YFl(false).YFl(C6896wN.YFl).m59895tN();
                    aIu.this.YFl(sg);
                    return;
                }
                if (!c5913Sg.m56721vc() || TextUtils.isEmpty(c5913Sg.AlY())) {
                    c6896wN.YFl(c5913Sg.m56721vc()).m59894tN(c5913Sg.AlY()).YFl(c5913Sg.YFl()).AlY(c5913Sg.m56719Sg()).m59895tN();
                    String strYFl2 = qsH.YFl(-2);
                    int iYFl = c5913Sg.YFl();
                    if (!c5913Sg.m56721vc() && !TextUtils.isEmpty(c5913Sg.m56719Sg())) {
                        strYFl2 = c5913Sg.m56719Sg();
                    }
                    sg.YFl(iYFl, strYFl2);
                    return;
                }
                c6896wN.YFl(true).YFl(c5913Sg.YFl()).m59894tN(c5913Sg.AlY()).m59895tN();
                try {
                    JSONObject jSONObject2 = new JSONObject(c5913Sg.AlY());
                    String strM59056Sg = aIu.m59056Sg(jSONObject2.optInt("cypher", -1), jSONObject2.optString(PglCryptUtils.KEY_MESSAGE));
                    if (!TextUtils.isEmpty(strM59056Sg)) {
                        try {
                            jSONObject2 = new JSONObject(strM59056Sg);
                        } catch (Throwable unused) {
                        }
                    }
                    C6673Sg c6673SgYFl = C6673Sg.YFl(jSONObject2);
                    int i3 = c6673SgYFl.YFl;
                    if (i3 != 20000) {
                        sg.YFl(i3, qsH.YFl(i3));
                    } else if (c6673SgYFl.f66443tN == null) {
                        aIu.this.YFl(sg);
                    } else {
                        sg.YFl(c6673SgYFl);
                    }
                } catch (JSONException e4) {
                    com.bytedance.sdk.component.utils.YoT.YFl("NetApiImpl", e4.getMessage());
                    aIu.this.YFl(sg);
                }
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                String message = iOException != null ? iOException.getMessage() : "";
                c6896wN.YFl(false).AlY(message).m59895tN();
                sg.YFl(-2, message);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO
    public void YFl(JSONObject jSONObject, String str) {
        com.bytedance.sdk.component.DSW.p111Sg.AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
        alYM56733Sg.m56729Sg(str);
        alYM56733Sg.YFl(jSONObject);
        alYM56733Sg.YFl(5);
        alYM56733Sg.YFl("apm_pv");
        alYM56733Sg.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.aIu.2
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                c5913Sg.AlY();
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
            }
        });
    }
}
