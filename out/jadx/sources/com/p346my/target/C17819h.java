package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.p346my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C17819h {
    /* JADX INFO: renamed from: a */
    public static C17819h m116881a() {
        return new C17819h();
    }

    /* JADX INFO: renamed from: a */
    public final C17732c.a m116882a(JSONObject jSONObject, String str, String str2, String str3, int i3, boolean z2, Context context) {
        if (jSONObject == null) {
            m116886a("Bad value", "null adChoices option", str2, str3, i3, z2, context);
            return null;
        }
        if (!jSONObject.has("type")) {
            m116886a("Bad value", "AdChoices option hasn't type", str2, str3, i3, z2, context);
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (strOptString.equals("default")) {
            return m116890c(jSONObject, str, str2, str3, i3, z2, context);
        }
        if (strOptString.equals("copy")) {
            return m116887b(jSONObject, str, str2, str3, i3, z2, context);
        }
        m116886a("Required field", "Invalid adChoices option type", str2, str3, i3, z2, context);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C17732c m116883a(JSONObject jSONObject, String str, String str2, int i3, boolean z2, Context context) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("iconLink");
        if (TextUtils.isEmpty(strOptString) || !C17898la.m117277e(strOptString)) {
            m116886a("Required field", "Invalid iconLink in adChoices", str, str2, i3, z2, context);
            return null;
        }
        String strOptString2 = jSONObject.optString("clickLink");
        List listM116889b = m116889b(jSONObject, str, str2, i3, z2, context);
        if (listM116889b == null && (TextUtils.isEmpty(strOptString2) || !C17898la.m117277e(strOptString2))) {
            m116886a("Required field", "Invalid clickLink in adChoices", str, str2, i3, z2, context);
            return null;
        }
        C17732c c17732cM116540a = C17732c.m116540a(ImageData.newImageData(strOptString), strOptString2);
        c17732cM116540a.m116542a(listM116889b);
        return c17732cM116540a;
    }

    /* JADX INFO: renamed from: a */
    public final String m116884a(JSONObject jSONObject) {
        return jSONObject.optString("clickLink");
    }

    /* JADX INFO: renamed from: a */
    public final String m116885a(JSONObject jSONObject, String str, boolean z2, String str2, String str3, int i3, boolean z3, Context context) {
        String strOptString = jSONObject.optString("url");
        if (C17898la.m117277e(strOptString)) {
            return strOptString;
        }
        if (!strOptString.isEmpty()) {
            m116886a("Bad value", "Invalid url in adChoices option", str2, str3, i3, z3, context);
        }
        if (str == null || !z2) {
            return null;
        }
        String str4 = str + "&reason=";
        boolean zIsNull = jSONObject.isNull("id");
        int iOptInt = jSONObject.optInt("id");
        if (zIsNull) {
            return str4;
        }
        if (iOptInt < 1) {
            m116886a("Bad value", "Invalid id in adChoices option", str2, str3, i3, z3, context);
            return str4;
        }
        return str4 + iOptInt;
    }

    /* JADX INFO: renamed from: a */
    public final void m116886a(String str, String str2, String str3, String str4, int i3, boolean z2, Context context) {
        if (z2) {
            C17721b5.m116490a(str).m116498e(str2).m116491a(i3).m116494b(str4).m116496c(str3).m116495b(context);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17732c.a m116887b(JSONObject jSONObject, String str, String str2, String str3, int i3, boolean z2, Context context) {
        String strM116891c = m116891c(jSONObject);
        if (TextUtils.isEmpty(strM116891c)) {
            m116886a("Required field", "Invalid name in adChoices option", str2, str3, i3, z2, context);
            return null;
        }
        boolean zM116892d = m116892d(jSONObject);
        String strM116885a = m116885a(jSONObject, str, zM116892d, str2, str3, i3, z2, context);
        String strM116888b = m116888b(jSONObject);
        if (!TextUtils.isEmpty(strM116888b)) {
            return C17732c.a.m116545a(strM116891c, "copy", strM116885a, null, strM116888b, zM116892d);
        }
        m116886a("Bad value", "AdChoices option hasn't copy text ", str2, str3, i3, z2, context);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m116888b(JSONObject jSONObject) {
        if (jSONObject.has("copyText")) {
            return jSONObject.optString("copyText");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final List m116889b(JSONObject jSONObject, String str, String str2, int i3, boolean z2, Context context) {
        int length;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) == 0) {
            return null;
        }
        String strOptString = jSONObject.optString("closeUrl");
        if (strOptString.isEmpty()) {
            strOptString = null;
        } else if (!C17898la.m117277e(strOptString)) {
            m116886a("Bad value", "Invalid closeUrl in adChoices", str, str2, i3, z2, context);
            strOptString = null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < length; i4++) {
            C17732c.a aVarM116882a = m116882a(jSONArrayOptJSONArray.optJSONObject(i4), strOptString, str, str2, i3, z2, context);
            if (aVarM116882a != null) {
                arrayList.add(aVarM116882a);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final C17732c.a m116890c(JSONObject jSONObject, String str, String str2, String str3, int i3, boolean z2, Context context) {
        String strM116891c = m116891c(jSONObject);
        if (TextUtils.isEmpty(strM116891c)) {
            m116886a("Required field", "Invalid name in adChoices option", str2, str3, i3, z2, context);
            return null;
        }
        boolean zM116892d = m116892d(jSONObject);
        String strM116884a = m116884a(jSONObject);
        String strM116885a = m116885a(jSONObject, str, zM116892d, str2, str3, i3, z2, context);
        if (!strM116884a.isEmpty() && !C17898la.m117277e(strM116884a)) {
            m116886a("Bad value", "Invalid clickLink in adChoices option", str2, str3, i3, z2, context);
            if (strM116885a == null) {
                return null;
            }
        }
        return C17732c.a.m116545a(strM116891c, "default", strM116885a, strM116884a, null, zM116892d);
    }

    /* JADX INFO: renamed from: c */
    public final String m116891c(JSONObject jSONObject) {
        return jSONObject.optString("name");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m116892d(JSONObject jSONObject) {
        return jSONObject.optBoolean("shouldCloseAd", true);
    }
}
