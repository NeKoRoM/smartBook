package com.bykv.p040vk.openvk.preload.falconx.p065a;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.falconx.a.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5584a {
    /* JADX INFO: renamed from: a */
    public static WebResourceResponse m56002a(InputStream inputStream, Map<String, String> map) {
        if (inputStream == null) {
            return null;
        }
        try {
            String strReplace = map.get("content-type");
            String[] strArrSplit = new String[0];
            if (TextUtils.isEmpty(strReplace)) {
                strReplace = map.get("Content-Type");
            }
            if (!TextUtils.isEmpty(strReplace) && strReplace != null) {
                strReplace = strReplace.replace(" ", "");
                strArrSplit = strReplace.split(Word.TAGS_SPLITTER);
            }
            String str = "";
            String strSubstring = str;
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2)) {
                    int iIndexOf = str2.indexOf(C14170v8.i.f104242b);
                    if (iIndexOf == -1) {
                        str = str2;
                    } else if (str2.contains(C13832nb.f102271M)) {
                        strSubstring = str2.substring(iIndexOf + 1);
                    }
                }
            }
            if (strReplace != null ? strReplace.contains("font/ttf") : false) {
                return new WebResourceResponse(str, strSubstring, 200, "OK", map, inputStream);
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(str, strSubstring, inputStream);
            webResourceResponse.setResponseHeaders(map);
            return webResourceResponse;
        } catch (Throwable th) {
            Log.e("WebResourceUtils", "getResponseWithHeaders error", th);
            return null;
        }
    }
}
