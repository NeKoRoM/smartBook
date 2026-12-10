package com.google.firebase.appcheck.internal.util;

import android.text.TextUtils;
import android.util.Base64;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class TokenParser {
    /* JADX INFO: renamed from: a */
    private static Map m82432a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject != JSONObject.NULL) {
                return m82435d(jSONObject);
            }
            return null;
        } catch (Exception e3) {
            Logger.m82427f().m82428b("Failed to parse JSONObject into Map:\n" + e3);
            return Collections.emptyMap();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Map m82433b(String str) {
        Preconditions.checkNotEmpty(str);
        String[] strArrSplit = str.split("\\.", -1);
        if (strArrSplit.length < 2) {
            Logger.m82427f().m82430d("Invalid token (too few subsections):\n" + str);
            return Collections.emptyMap();
        }
        try {
            Map mapM82432a = m82432a(new String(Base64.decode(strArrSplit[1], 11), C16907C.UTF8_NAME));
            return mapM82432a == null ? Collections.emptyMap() : mapM82432a;
        } catch (UnsupportedEncodingException e3) {
            Logger.m82427f().m82430d("Unable to decode token (charset unknown):\n" + e3);
            return Collections.emptyMap();
        }
    }

    /* JADX INFO: renamed from: c */
    private static List m82434c(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            Object objM82435d = jSONArray.get(i3);
            if (objM82435d instanceof JSONArray) {
                objM82435d = m82434c((JSONArray) objM82435d);
            } else if (objM82435d instanceof JSONObject) {
                objM82435d = m82435d((JSONObject) objM82435d);
            }
            arrayList.add(objM82435d);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private static Map m82435d(JSONObject jSONObject) throws JSONException {
        ArrayMap arrayMap = new ArrayMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objM82435d = jSONObject.get(next);
            if (objM82435d instanceof JSONArray) {
                objM82435d = m82434c((JSONArray) objM82435d);
            } else if (objM82435d instanceof JSONObject) {
                objM82435d = m82435d((JSONObject) objM82435d);
            } else if (objM82435d.equals(JSONObject.NULL)) {
                objM82435d = null;
            }
            arrayMap.put(next, objM82435d);
        }
        return arrayMap;
    }
}
