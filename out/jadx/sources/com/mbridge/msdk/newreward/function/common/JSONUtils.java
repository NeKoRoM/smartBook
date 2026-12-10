package com.mbridge.msdk.newreward.function.common;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class JSONUtils {
    public static JSONObject parse(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
