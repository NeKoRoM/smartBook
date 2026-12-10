package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.p252db.p253a.C16323b;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16524v;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.out.Frame;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.entity.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC16378b {
    public static final String JSON_KEY_ADS = "ads";
    public static final String JSON_KEY_AD_HTML = "cam_html";
    public static final String JSON_KEY_AD_TYPE = "ad_type";
    public static final String JSON_KEY_AD_ZIP = "cam_tpl_url";
    public static final String JSON_KEY_BANNER_HTML = "cam_html";
    public static final String JSON_KEY_BANNER_URL = "cam_tpl_url";
    public static final String JSON_KEY_CSP = "csp";
    public static final String JSON_KEY_C_I = "c_i";
    public static final String JSON_KEY_DO = "do";
    public static final String JSON_KEY_ENCRYPT_PRICE = "encrypt_p";
    public static final String JSON_KEY_END_SCREEN_URL = "end_screen_url";
    public static final String JSON_KEY_FRAME_ADS = "frames";
    public static final String JSON_KEY_HTML_URL = "html_url";
    public static final String JSON_KEY_IA_EXT1 = "ia_all_ext1";
    public static final String JSON_KEY_IA_EXT2 = "ia_all_ext2";
    public static final String JSON_KEY_IA_ICON = "ia_icon";
    public static final String JSON_KEY_IA_ORI = "ia_ori";
    public static final String JSON_KEY_IA_RST = "ia_rst";
    public static final String JSON_KEY_IA_URL = "ia_url";
    public static final String JSON_KEY_JM_DO = "jm_do";
    public static final String JSON_KEY_MOF_TEMPLATE_URL = "mof_template_url";
    public static final String JSON_KEY_MOF_TPLID = "mof_tplid";
    public static final String JSON_KEY_NSCPT = "nscpt";
    public static final String JSON_KEY_ONLY_IMPRESSION_URL = "only_impression_url";
    public static final String JSON_KEY_PARENT_SESSION_ID = "parent_session_id";
    public static final String JSON_KEY_PV_URLS = "pv_urls";
    public static final String JSON_KEY_REPLACE_TMP = "replace_tmp";
    public static final String JSON_KEY_REQ_EXT_DATA = "req_ext_data";
    public static final String JSON_KEY_RKS = "rks";
    public static final String JSON_KEY_SECOND_REQUEST_INDEX = "r_index";
    public static final String JSON_KEY_SECOND_SHOW_INDEX = "s_show_index";
    public static final String JSON_KEY_SESSION_ID = "a";
    public static final String JSON_KEY_SH = "sh";
    public static final String JSON_KEY_TEMPLATE = "template";
    public static final String JSON_KEY_TK_TCP_PORT = "tk_tcp_port";
    public static final String JSON_KEY_TOKEN_RULE = "token_r";
    public static final String JSON_KEY_UNIT_SIZE = "unit_size";
    public static final String JSON_KEY_VCN = "vcn";
    public static final String KEY_IRLFA = "irlfa";
    private static final String TAG = "b";
    private String adHtml;
    private int adType;
    private String adZip;
    public ArrayList<CampaignEx> ads;
    private String bannerHtml;
    private String bannerUrl;
    private String csp;
    private String domain;
    private double ecppv;
    private HashMap<String, String> epMap;
    private String htmlUrl;
    private String ia_all_ext1;
    private String ia_all_ext2;
    private String ia_icon;
    private int ia_ori;
    private int ia_rst;
    private String ia_url;
    private int jmDo;
    private List<Frame> listFrames;
    private String localRequestId;
    private C16456c metricsData;
    private String onlyImpressionUrl;
    private String parentSessionId;
    private String requestId;
    private HashMap<String, String> rks;
    private String sessionId;

    /* JADX INFO: renamed from: sh */
    private String f122917sh;
    private int template;
    private int tokenRule;
    private String unitSize;
    private int vcn;
    protected StringBuffer cParams = new StringBuffer();
    private String encryptPrice = "";
    private String msg = "";
    private int activitySwitch = 1;
    private int secondRequestIndex = 0;
    private int secondShowIndex = 0;

    private static void getSysIDAndBKUPID(JSONObject jSONObject) {
        FastKV fastKVBuild;
        C16316d.m112031a();
        try {
            fastKVBuild = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), C16528z.m113184a("H+tU+FeXHM==")).build();
        } catch (Exception unused) {
            fastKVBuild = null;
        }
        if (fastKVBuild != null) {
            try {
                Context contextM111984c = C16315c.m112030m().m111984c();
                if (jSONObject == null || contextM111984c == null) {
                    return;
                }
                String strOptString = jSONObject.optString("b");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals(C16393a.f123074V, strOptString)) {
                    C16393a.f123074V = strOptString;
                    C16303a.m111877a().m111882a("b", C16393a.f123074V);
                    try {
                        fastKVBuild.putString(C16528z.m113184a("H+tU+bfPhM=="), C16393a.f123074V);
                    } catch (Exception unused2) {
                    }
                }
                String strOptString2 = jSONObject.optString("c");
                if (TextUtils.isEmpty(strOptString2) || TextUtils.equals(C16393a.f123083g, strOptString2)) {
                    return;
                }
                C16393a.f123083g = strOptString2;
                C16303a.m111877a().m111882a("c", C16393a.f123083g);
                try {
                    fastKVBuild.putString(C16528z.m113184a("H+tU+Fz8"), C16393a.f123083g);
                    return;
                } catch (Exception unused3) {
                    return;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                return;
            }
        }
        try {
            Context contextM111984c2 = C16315c.m112030m().m111984c();
            if (jSONObject == null || contextM111984c2 == null) {
                return;
            }
            String strOptString3 = jSONObject.optString("b");
            if (!TextUtils.isEmpty(strOptString3) && !TextUtils.equals(C16393a.f123074V, strOptString3)) {
                C16393a.f123074V = strOptString3;
                C16303a.m111877a().m111882a("b", C16393a.f123074V);
                SharedPreferences sharedPreferences = contextM111984c2.getSharedPreferences(C16528z.m113184a("H+tU+FeXHM=="), 0);
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(C16528z.m113184a("H+tU+bfPhM=="), C16393a.f123074V);
                    editorEdit.apply();
                }
            }
            String strOptString4 = jSONObject.optString("c");
            if (TextUtils.isEmpty(strOptString4) || TextUtils.equals(C16393a.f123083g, strOptString4)) {
                return;
            }
            C16393a.f123083g = strOptString4;
            C16303a.m111877a().m111882a("c", C16393a.f123083g);
            SharedPreferences sharedPreferences2 = contextM111984c2.getSharedPreferences(C16528z.m113184a("H+tU+FeXHM=="), 0);
            if (sharedPreferences2 != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                editorEdit2.putString(C16528z.m113184a("H+tU+Fz8"), C16393a.f123083g);
                editorEdit2.apply();
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject) {
        return parseCampaignUnit(jSONObject, "");
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0332  */
    /* JADX WARN: Code duplicated, block: B:67:0x0357 A[Catch: Exception -> 0x02bf, TRY_LEAVE, TryCatch #0 {Exception -> 0x02bf, blocks: (B:54:0x02a6, B:53:0x02a3, B:58:0x02c8, B:59:0x032a, B:62:0x0345, B:64:0x034b, B:65:0x0351, B:67:0x0357, B:75:0x03d7, B:74:0x03d4, B:76:0x03e6), top: B:83:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0398 A[Catch: Exception -> 0x0295, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0295, blocks: (B:49:0x021f, B:71:0x0398), top: B:83:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x03cf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x0295: MOVE (r10 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:51:0x0295 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x02c2: MOVE (r11 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:56:0x02c2 */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.mbridge.msdk.foundation.entity.CampaignUnit] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r11v16, types: [com.mbridge.msdk.foundation.entity.b] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26, types: [com.mbridge.msdk.foundation.entity.b] */
    /* JADX WARN: Type inference failed for: r11v29, types: [com.mbridge.msdk.foundation.entity.b] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r29v4, types: [com.mbridge.msdk.foundation.entity.CampaignUnit, com.mbridge.msdk.foundation.entity.b] */
    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject, String str) {
        ?? OptJSONArray;
        ArrayList arrayList;
        Object obj;
        CampaignUnit campaignUnit;
        String str2;
        CampaignUnit campaignUnit2;
        int i3;
        String str3;
        String str4;
        String str5;
        int i4;
        String str6;
        String str7;
        String str8;
        String str9;
        int i5;
        ArrayList arrayList2;
        int i6;
        String str10;
        ?? r29;
        int i7;
        String str11;
        int i8;
        CampaignEx campaign;
        ?? r11;
        int i9;
        String str12 = JSON_KEY_ADS;
        String str13 = "ad_type";
        String str14 = JSON_KEY_PARENT_SESSION_ID;
        String str15 = "a";
        String str16 = CampaignEx.JSON_KEY_ECPPV;
        String str17 = JSON_KEY_ONLY_IMPRESSION_URL;
        if (jSONObject != null) {
            try {
                CampaignUnit campaignUnit3 = new CampaignUnit();
                try {
                    String strOptString = jSONObject.optString(JSON_KEY_RKS);
                    if (!TextUtils.isEmpty(strOptString)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(strOptString);
                            Iterator<String> itKeys = jSONObject2.keys();
                            HashMap<String, String> map = new HashMap<>();
                            while (itKeys != null && itKeys.hasNext()) {
                                String next = itKeys.next();
                                map.put(next, jSONObject2.optString(next));
                            }
                            campaignUnit3.setRks(map);
                        } catch (Exception unused) {
                            return campaignUnit3;
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.put("encrypt_p", "");
                        map2.put(KEY_IRLFA, "");
                        campaignUnit3.setEpMap(map2);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(JSON_KEY_REQ_EXT_DATA);
                    int iOptInt = jSONObject.optInt(JSON_KEY_NSCPT, 1);
                    String strOptString2 = jSONObject.optString(JSON_KEY_MOF_TEMPLATE_URL, "");
                    int iOptInt2 = jSONObject.optInt(JSON_KEY_MOF_TPLID, 0);
                    String string = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "";
                    new JSONArray();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pv_urls");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        arrayList = null;
                    } else {
                        ArrayList arrayList3 = new ArrayList(jSONArrayOptJSONArray.length());
                        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                            arrayList3.add(jSONArrayOptJSONArray.getString(i10));
                        }
                        arrayList = arrayList3;
                    }
                    C16323b.m112112a().m112116a(jSONObject.optJSONObject(JSON_KEY_REPLACE_TMP), true);
                    getSysIDAndBKUPID(jSONObject);
                    campaignUnit3.setSessionId(jSONObject.optString("a"));
                    campaignUnit3.setParentSessionId(jSONObject.optString(JSON_KEY_PARENT_SESSION_ID));
                    campaignUnit3.setAdType(jSONObject.optInt("ad_type"));
                    campaignUnit3.setUnitSize(jSONObject.optString(JSON_KEY_UNIT_SIZE));
                    campaignUnit3.setHtmlUrl(jSONObject.optString(JSON_KEY_HTML_URL));
                    campaignUnit3.setOnlyImpressionUrl(jSONObject.optString(JSON_KEY_ONLY_IMPRESSION_URL));
                    campaignUnit3.setActivitySwitch(jSONObject.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH));
                    campaignUnit3.setEcppv(jSONObject.optDouble(CampaignEx.JSON_KEY_ECPPV));
                    campaignUnit3.setTemplate(jSONObject.optInt("template"));
                    campaignUnit3.setJmDo(jSONObject.optInt(JSON_KEY_JM_DO));
                    campaignUnit3.setIa_icon(jSONObject.optString("ia_icon"));
                    campaignUnit3.setIa_rst(jSONObject.optInt("ia_rst"));
                    campaignUnit3.setIa_url(jSONObject.optString("ia_url"));
                    campaignUnit3.setIa_ori(jSONObject.optInt("ia_ori"));
                    campaignUnit3.setIa_all_ext1(jSONObject.optString(JSON_KEY_IA_EXT1));
                    campaignUnit3.setIa_all_ext2(jSONObject.optString(JSON_KEY_IA_EXT2));
                    campaignUnit3.setVcn(jSONObject.optInt("vcn"));
                    campaignUnit3.setTokenRule(jSONObject.optInt("token_r"));
                    campaignUnit3.setEncryptPrice(jSONObject.optString("encrypt_p"));
                    campaignUnit3.setSecondRequestIndex(jSONObject.optInt(JSON_KEY_SECOND_REQUEST_INDEX, 0));
                    campaignUnit3.setSecondShowIndex(jSONObject.optInt(JSON_KEY_SECOND_SHOW_INDEX, 0));
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(JSON_KEY_ADS);
                    OptJSONArray = jSONObject.optJSONArray(JSON_KEY_FRAME_ADS);
                    String strOptString3 = jSONObject.optString(JSON_KEY_C_I, "");
                    C16524v.m113174a().m113175a(strOptString3);
                    String str18 = "web env is not support";
                    CampaignUnit campaignUnit4 = campaignUnit3;
                    String str19 = JSON_KEY_END_SCREEN_URL;
                    try {
                        try {
                            try {
                                if (OptJSONArray != 0) {
                                    try {
                                        if (OptJSONArray.length() > 0) {
                                            String str20 = "template";
                                            ArrayList arrayList4 = new ArrayList();
                                            int i11 = 0;
                                            ?? r12 = OptJSONArray;
                                            while (i11 < r12.length()) {
                                                JSONObject jSONObjectOptJSONObject2 = r12.optJSONObject(i11);
                                                int i12 = i11;
                                                JSONArray jSONArray = jSONObjectOptJSONObject2.getJSONArray(str12);
                                                String str21 = str12;
                                                ArrayList arrayList5 = new ArrayList();
                                                String str22 = str15;
                                                ?? r28 = r12;
                                                int i13 = 0;
                                                while (i13 < jSONArray.length()) {
                                                    JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i13);
                                                    String strOptString4 = jSONObject.optString(JSON_KEY_ONLY_IMPRESSION_URL);
                                                    String strOptString5 = jSONObject.optString(JSON_KEY_HTML_URL);
                                                    String strOptString6 = jSONObject.optString(str19);
                                                    String strOptString7 = jSONObject.optString(str16);
                                                    JSONObject jSONObject3 = jSONObjectOptJSONObject2;
                                                    ArrayList arrayList6 = arrayList4;
                                                    String str23 = str18;
                                                    int i14 = iOptInt;
                                                    int i15 = iOptInt2;
                                                    JSONArray jSONArray2 = jSONArray;
                                                    String str24 = strOptString3;
                                                    String str25 = strOptString2;
                                                    CampaignUnit campaignUnit5 = campaignUnit4;
                                                    String str26 = str16;
                                                    String str27 = str19;
                                                    CampaignEx campaign2 = CampaignEx.parseCampaign(jSONObjectOptJSONObject3, strOptString4, strOptString5, strOptString6, false, campaignUnit5, str, strOptString7);
                                                    if (campaign2 != null) {
                                                        campaign2.setNetAddress(str24);
                                                        campaign2.setKeyIaUrl(campaignUnit5.getIa_url());
                                                        campaign2.setKeyIaOri(campaignUnit5.getIa_ori());
                                                        campaign2.setKeyIaRst(campaignUnit5.getIa_rst());
                                                        campaign2.setKeyIaIcon(campaignUnit5.getIa_icon());
                                                        campaign2.setAdType(jSONObject.optInt(str13));
                                                        campaign2.setIa_ext1(jSONObject.optString(CampaignEx.KEY_IA_EXT1));
                                                        campaign2.setIa_ext2(jSONObject.optString(CampaignEx.KEY_IA_EXT2));
                                                        campaign2.setAc_s(jSONObject.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, 1));
                                                        campaign2.setVcn(campaignUnit5.getVcn());
                                                        campaign2.setTokenRule(campaignUnit5.getTokenRule());
                                                        campaign2.setEncryptPrice(campaignUnit5.getEncryptPrice());
                                                        campaign2.setMof_tplid(i15);
                                                        str4 = str25;
                                                        campaign2.setMof_template_url(str4);
                                                        i3 = i14;
                                                        campaign2.setNscpt(i3);
                                                        campaign2.setPv_urls(arrayList);
                                                        str2 = string;
                                                        campaign2.setReq_ext_data(str2);
                                                        arrayList5.add(campaign2);
                                                        i15 = i15;
                                                        campaignUnit2 = campaignUnit5;
                                                        str3 = str23;
                                                    } else {
                                                        str2 = string;
                                                        campaignUnit2 = campaignUnit5;
                                                        i3 = i14;
                                                        str3 = str23;
                                                        str4 = str25;
                                                        campaignUnit2.setMsg(str3);
                                                    }
                                                    i13++;
                                                    string = str2;
                                                    iOptInt = i3;
                                                    strOptString2 = str4;
                                                    str18 = str3;
                                                    arrayList4 = arrayList6;
                                                    jSONObjectOptJSONObject2 = jSONObject3;
                                                    iOptInt2 = i15;
                                                    strOptString3 = str24;
                                                    str19 = str27;
                                                    jSONArray = jSONArray2;
                                                    str16 = str26;
                                                    campaignUnit4 = campaignUnit2;
                                                }
                                                ArrayList arrayList7 = arrayList4;
                                                CampaignUnit campaignUnit6 = campaignUnit4;
                                                String str28 = str16;
                                                String str29 = str19;
                                                String str30 = str18;
                                                Frame frame = new Frame();
                                                frame.setParentSessionId(jSONObject.optString(str14));
                                                frame.setSessionId(jSONObject.optString(str22));
                                                frame.setCampaigns(arrayList5);
                                                String str31 = str20;
                                                frame.setTemplate(jSONObjectOptJSONObject2.optInt(str31));
                                                arrayList7.add(frame);
                                                str20 = str31;
                                                arrayList4 = arrayList7;
                                                string = string;
                                                strOptString2 = strOptString2;
                                                str14 = str14;
                                                str12 = str21;
                                                iOptInt2 = iOptInt2;
                                                strOptString3 = strOptString3;
                                                i11 = i12 + 1;
                                                iOptInt = iOptInt;
                                                str18 = str30;
                                                str15 = str22;
                                                str19 = str29;
                                                str13 = str13;
                                                str16 = str28;
                                                campaignUnit4 = campaignUnit6;
                                                r12 = r28;
                                            }
                                            OptJSONArray = campaignUnit4;
                                            OptJSONArray.setListFrames(arrayList4);
                                        } else {
                                            str5 = strOptString2;
                                            i4 = iOptInt2;
                                            str6 = string;
                                            OptJSONArray = campaignUnit4;
                                            str7 = CampaignEx.JSON_KEY_ECPPV;
                                            str8 = JSON_KEY_END_SCREEN_URL;
                                            str9 = "web env is not support";
                                            i5 = iOptInt;
                                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                                arrayList2 = new ArrayList();
                                                i6 = 0;
                                                OptJSONArray = OptJSONArray;
                                                while (i6 < jSONArrayOptJSONArray2.length()) {
                                                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i6);
                                                    String strOptString8 = jSONObject.optString(str17);
                                                    String strOptString9 = jSONObject.optString(JSON_KEY_HTML_URL);
                                                    String strOptString10 = jSONObject.optString(str8);
                                                    str10 = str9;
                                                    String str32 = str7;
                                                    r29 = OptJSONArray;
                                                    JSONArray jSONArray3 = jSONArrayOptJSONArray2;
                                                    i7 = i5;
                                                    str11 = str5;
                                                    String str33 = str8;
                                                    String str34 = str17;
                                                    str7 = str32;
                                                    i8 = i4;
                                                    campaign = CampaignEx.parseCampaign(jSONObjectOptJSONObject4, strOptString8, strOptString9, strOptString10, false, r29, str, jSONObject.optString(str32));
                                                    if (campaign != null) {
                                                        campaign.setNetAddress(strOptString3);
                                                        campaign.setMof_tplid(i8);
                                                        campaign.setMof_template_url(str11);
                                                        i9 = i7;
                                                        campaign.setNscpt(i9);
                                                        campaign.setPv_urls(arrayList);
                                                        campaign.setReq_ext_data(str6);
                                                        campaign.setVcn(r29.getVcn());
                                                        campaign.setTokenRule(r29.getTokenRule());
                                                        campaign.setEncryptPrice(r29.getEncryptPrice());
                                                        campaign.setAc_s(jSONObject.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, 1));
                                                        arrayList2.add(campaign);
                                                        r11 = r29;
                                                    } else {
                                                        r11 = r29;
                                                        i9 = i7;
                                                        r11.setMsg(str10);
                                                    }
                                                    i6++;
                                                    str5 = str11;
                                                    i4 = i8;
                                                    str9 = str10;
                                                    i5 = i9;
                                                    jSONArrayOptJSONArray2 = jSONArray3;
                                                    str8 = str33;
                                                    str17 = str34;
                                                    OptJSONArray = r11;
                                                }
                                                OptJSONArray.setAds(arrayList2);
                                            }
                                        }
                                    } catch (Exception unused2) {
                                        OptJSONArray = campaignUnit4;
                                    }
                                } else {
                                    str5 = strOptString2;
                                    i4 = iOptInt2;
                                    str6 = string;
                                    OptJSONArray = campaignUnit4;
                                    str7 = CampaignEx.JSON_KEY_ECPPV;
                                    str8 = JSON_KEY_END_SCREEN_URL;
                                    str9 = "web env is not support";
                                    i5 = iOptInt;
                                    if (jSONArrayOptJSONArray2 != null) {
                                        arrayList2 = new ArrayList();
                                        i6 = 0;
                                        OptJSONArray = OptJSONArray;
                                        while (i6 < jSONArrayOptJSONArray2.length()) {
                                            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i6);
                                            String strOptString11 = jSONObject.optString(str17);
                                            String strOptString12 = jSONObject.optString(JSON_KEY_HTML_URL);
                                            String strOptString13 = jSONObject.optString(str8);
                                            str10 = str9;
                                            String str35 = str7;
                                            r29 = OptJSONArray;
                                            JSONArray jSONArray4 = jSONArrayOptJSONArray2;
                                            i7 = i5;
                                            str11 = str5;
                                            String str36 = str8;
                                            String str37 = str17;
                                            str7 = str35;
                                            i8 = i4;
                                            campaign = CampaignEx.parseCampaign(jSONObjectOptJSONObject5, strOptString11, strOptString12, strOptString13, false, r29, str, jSONObject.optString(str35));
                                            if (campaign != null) {
                                                campaign.setNetAddress(strOptString3);
                                                campaign.setMof_tplid(i8);
                                                campaign.setMof_template_url(str11);
                                                i9 = i7;
                                                campaign.setNscpt(i9);
                                                campaign.setPv_urls(arrayList);
                                                campaign.setReq_ext_data(str6);
                                                campaign.setVcn(r29.getVcn());
                                                campaign.setTokenRule(r29.getTokenRule());
                                                campaign.setEncryptPrice(r29.getEncryptPrice());
                                                campaign.setAc_s(jSONObject.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, 1));
                                                arrayList2.add(campaign);
                                                r11 = r29;
                                            } else {
                                                r11 = r29;
                                                i9 = i7;
                                                r11.setMsg(str10);
                                            }
                                            i6++;
                                            str5 = str11;
                                            i4 = i8;
                                            str9 = str10;
                                            i5 = i9;
                                            jSONArrayOptJSONArray2 = jSONArray4;
                                            str8 = str36;
                                            str17 = str37;
                                            OptJSONArray = r11;
                                        }
                                        OptJSONArray.setAds(arrayList2);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                        } catch (Exception unused4) {
                            return campaignUnit;
                        }
                    } catch (Exception unused5) {
                        OptJSONArray = obj;
                    }
                } catch (Exception unused6) {
                    OptJSONArray = campaignUnit3;
                }
                return OptJSONArray;
            } catch (Exception unused7) {
            }
        }
        return null;
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject) {
        return parseV5CampaignUnit(jSONObject, "");
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject, String str) {
        return parseCampaignUnit(jSONObject, str);
    }

    public abstract String assembCParams();

    public int getActivitySwitch() {
        return this.activitySwitch;
    }

    public String getAdHtml() {
        return this.adHtml;
    }

    public int getAdType() {
        return this.adType;
    }

    public String getAdZip() {
        return this.adZip;
    }

    public ArrayList<CampaignEx> getAds() {
        return this.ads;
    }

    public String getBannerHtml() {
        return this.bannerHtml;
    }

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public String getCsp() {
        return this.csp;
    }

    public String getDomain() {
        return this.domain;
    }

    public double getEcppv() {
        return this.ecppv;
    }

    public String getEncryptPrice() {
        return this.encryptPrice;
    }

    public HashMap<String, String> getEpMap() {
        return this.epMap;
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public String getIa_all_ext1() {
        return this.ia_all_ext1;
    }

    public String getIa_all_ext2() {
        return this.ia_all_ext2;
    }

    public String getIa_icon() {
        return this.ia_icon;
    }

    public int getIa_ori() {
        return this.ia_ori;
    }

    public int getIa_rst() {
        return this.ia_rst;
    }

    public String getIa_url() {
        return this.ia_url;
    }

    public int getJmDo() {
        return this.jmDo;
    }

    public List<Frame> getListFrames() {
        return this.listFrames;
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public C16456c getMetricsData() {
        return this.metricsData;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getOnlyImpressionUrl() {
        return this.onlyImpressionUrl;
    }

    public String getParentSessionId() {
        return this.parentSessionId;
    }

    public String getRequestId() {
        try {
            if (!TextUtils.isEmpty(this.requestId)) {
                return this.requestId;
            }
            if (TextUtils.isEmpty(this.onlyImpressionUrl)) {
                return "";
            }
            Uri uri = Uri.parse(this.onlyImpressionUrl);
            if (uri != null) {
                this.requestId = uri.getQueryParameter(CampaignEx.JSON_KEY_AD_K);
            }
            return this.requestId;
        } catch (Exception unused) {
            return "";
        }
    }

    public HashMap<String, String> getRks() {
        return this.rks;
    }

    public int getSecondRequestIndex() {
        return this.secondRequestIndex;
    }

    public int getSecondShowIndex() {
        return this.secondShowIndex;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSh() {
        return this.f122917sh;
    }

    public int getTemplate() {
        return this.template;
    }

    public int getTokenRule() {
        int i3 = this.tokenRule;
        if (i3 == 1) {
            return i3;
        }
        return 0;
    }

    public String getUnitSize() {
        return this.unitSize;
    }

    public int getVcn() {
        int i3 = this.vcn;
        if (i3 > 1) {
            return i3;
        }
        return 1;
    }

    protected Object nullToEmpty(Object obj) {
        return obj == null ? "" : obj;
    }

    public void setActivitySwitch(int i3) {
        this.activitySwitch = i3;
    }

    public void setAdHtml(String str) {
        this.adHtml = str;
    }

    public void setAdType(int i3) {
        this.adType = i3;
    }

    public void setAdZip(String str) {
        this.adZip = str;
    }

    public void setAds(ArrayList<CampaignEx> arrayList) {
        this.ads = arrayList;
    }

    public void setBannerHtml(String str) {
        this.bannerHtml = str;
    }

    public void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public void setCsp(String str) {
        this.csp = str;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setEcppv(double d3) {
        this.ecppv = d3;
    }

    public void setEncryptPrice(String str) {
        this.encryptPrice = str;
    }

    public void setEpMap(HashMap<String, String> map) {
        this.epMap = map;
    }

    public void setHtmlUrl(String str) {
        this.htmlUrl = str;
    }

    public void setIa_all_ext1(String str) {
        this.ia_all_ext1 = str;
    }

    public void setIa_all_ext2(String str) {
        this.ia_all_ext2 = str;
    }

    public void setIa_icon(String str) {
        this.ia_icon = str;
    }

    public void setIa_ori(int i3) {
        this.ia_ori = i3;
    }

    public void setIa_rst(int i3) {
        this.ia_rst = i3;
    }

    public void setIa_url(String str) {
        this.ia_url = str;
    }

    public void setJmDo(int i3) {
        this.jmDo = i3;
    }

    public void setListFrames(List<Frame> list) {
        this.listFrames = list;
    }

    public void setLocalRequestId(String str) {
        this.localRequestId = str;
        Iterator<CampaignEx> it = getAds().iterator();
        while (it.hasNext()) {
            it.next().setLocalRequestId(str);
        }
    }

    public void setMetricsData(C16456c c16456c) {
        this.metricsData = c16456c;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setOnlyImpressionUrl(String str) {
        this.onlyImpressionUrl = str;
    }

    public void setParentSessionId(String str) {
        this.parentSessionId = str;
    }

    public void setRks(HashMap<String, String> map) {
        this.rks = map;
    }

    public void setSecondRequestIndex(int i3) {
        this.secondRequestIndex = i3;
    }

    public void setSecondShowIndex(int i3) {
        this.secondShowIndex = i3;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setSh(String str) {
        this.f122917sh = str;
    }

    public void setTemplate(int i3) {
        this.template = i3;
    }

    public void setTokenRule(int i3) {
        this.tokenRule = i3;
    }

    public void setUnitSize(String str) {
        this.unitSize = str;
    }

    public void setVcn(int i3) {
        this.vcn = i3;
    }
}
