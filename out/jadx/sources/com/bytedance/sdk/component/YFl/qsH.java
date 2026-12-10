package com.bytedance.sdk.component.YFl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class qsH {
    private YoT YFl;

    private qsH(YoT yoT) {
        this.YFl = yoT;
    }

    static qsH YFl(YoT yoT) {
        return new qsH(yoT);
    }

    private static void YFl(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        NjR.YFl(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }

    <T> T YFl(String str, Type type) throws JSONException {
        YFl(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) new JSONObject(str) : (T) this.YFl.YFl(str, type);
    }

    <T> String YFl(T t2) {
        if (t2 == null) {
            return JsonUtils.EMPTY_JSON;
        }
        String string = ((t2 instanceof JSONObject) || (t2 instanceof JSONArray)) ? t2.toString() : this.YFl.YFl(t2);
        YFl(string);
        return string;
    }
}
