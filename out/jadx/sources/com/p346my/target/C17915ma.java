package com.p346my.target;

import android.text.TextUtils;
import com.json.sdk.controller.InterfaceC14040f;
import com.p346my.target.common.models.ImageData;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.ma */
/* JADX INFO: loaded from: classes2.dex */
public final class C17915ma {
    /* JADX INFO: renamed from: a */
    public static C17915ma m117348a() {
        return new C17915ma();
    }

    /* JADX INFO: renamed from: a */
    public C17732c m117349a(JSONObject jSONObject) throws JSONException {
        C17732c c17732cM117351c = m117351c(jSONObject);
        AbstractC17864ja.m117087a("VastAdChoicesParser: parsed adChoices");
        return c17732cM117351c;
    }

    /* JADX INFO: renamed from: b */
    public final C17732c.a m117350b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(InterfaceC14040f.b.AD_ID);
        if (jSONObjectOptJSONObject == null) {
            throw new JSONException("VastAdChoicesParser: adId json object is mandatory");
        }
        String strM116426a = AbstractC17699a5.m116426a(jSONObjectOptJSONObject, "text");
        if (TextUtils.isEmpty(strM116426a)) {
            throw new JSONException("VastAdChoicesParser: adId:text json field is mandatory");
        }
        String strM116426a2 = AbstractC17699a5.m116426a(jSONObjectOptJSONObject, "copyText");
        if (TextUtils.isEmpty(strM116426a2)) {
            throw new JSONException("VastAdChoicesParser: adId:copyText json field is mandatory");
        }
        AbstractC17864ja.m117087a("VastAdChoicesParser: parsed adId: name = " + strM116426a + ", copyText = " + strM116426a2);
        return C17732c.a.m116545a(strM116426a, "copy", null, null, strM116426a2, false);
    }

    /* JADX INFO: renamed from: c */
    public final C17732c m117351c(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adInfo");
        if (jSONObjectOptJSONObject == null) {
            throw new JSONException("VastAdChoicesParser: adInfo json object is mandatory");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(m117352d(jSONObjectOptJSONObject));
        arrayList.add(m117350b(jSONObjectOptJSONObject));
        ImageData imageDataM117353e = m117353e(jSONObjectOptJSONObject);
        C17732c.a aVarM117354f = m117354f(jSONObjectOptJSONObject);
        if (aVarM117354f != null) {
            arrayList.add(aVarM117354f);
        }
        C17732c c17732cM116540a = C17732c.m116540a(imageDataM117353e, "");
        c17732cM116540a.m116542a(arrayList);
        AbstractC17864ja.m117087a("VastAdChoicesParser: parsed adInfo");
        return c17732cM116540a;
    }

    /* JADX INFO: renamed from: d */
    public final C17732c.a m117352d(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("advertiserInfo");
        if (jSONObjectOptJSONObject == null) {
            throw new JSONException("VastAdChoicesParser: advertiserInfo json object is mandatory");
        }
        String strM116426a = AbstractC17699a5.m116426a(jSONObjectOptJSONObject, "text");
        if (TextUtils.isEmpty(strM116426a)) {
            throw new JSONException("VastAdChoicesParser: advertiserInfo:text json field is mandatory");
        }
        String strM116426a2 = AbstractC17699a5.m116426a(jSONObjectOptJSONObject, "url");
        if (!TextUtils.isEmpty(strM116426a2) && C17898la.m117277e(strM116426a2)) {
            AbstractC17864ja.m117087a("VastAdChoicesParser: parsed advertiserInfo: name = " + strM116426a + ", clickLink = " + strM116426a2);
            return C17732c.a.m116545a(strM116426a, "default", null, strM116426a2, null, true);
        }
        throw new JSONException("VastAdChoicesParser: Invalid url (" + strM116426a2 + ") in advertiserInfo" + StringUtils.PROCESS_POSTFIX_DELIMITER + "url");
    }

    /* JADX INFO: renamed from: e */
    public final ImageData m117353e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("icon");
        if (jSONObjectOptJSONObject == null) {
            throw new JSONException("VastAdChoicesParser: icon json object is mandatory");
        }
        String strM116426a = AbstractC17699a5.m116426a(jSONObjectOptJSONObject, "url");
        if (TextUtils.isEmpty(strM116426a) || !C17898la.m117277e(strM116426a)) {
            throw new JSONException("VastAdChoicesParser: Invalid iconLink in adChoices = " + strM116426a);
        }
        AbstractC17864ja.m117087a("VastAdChoicesParser: parsed icon: url = " + strM116426a);
        return ImageData.newImageData(strM116426a);
    }

    /* JADX INFO: renamed from: f */
    public final C17732c.a m117354f(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("recommendationInfo");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        String strM116426a = AbstractC17699a5.m116426a(jSONObjectOptJSONObject, "text");
        if (TextUtils.isEmpty(strM116426a)) {
            throw new JSONException("VastAdChoicesParser: recommendationInfo:text json field is mandatory");
        }
        String strM116426a2 = AbstractC17699a5.m116426a(jSONObjectOptJSONObject, "url");
        if (!TextUtils.isEmpty(strM116426a2) && C17898la.m117277e(strM116426a2)) {
            AbstractC17864ja.m117087a("VastAdChoicesParser: parsed recommendationInfo: name = " + strM116426a + ", clickLink = " + strM116426a2);
            return C17732c.a.m116545a(strM116426a, "default", null, strM116426a2, null, true);
        }
        throw new JSONException("VastAdChoicesParser: Invalid url (" + strM116426a2 + ") in recommendationInfo" + StringUtils.PROCESS_POSTFIX_DELIMITER + "url");
    }
}
