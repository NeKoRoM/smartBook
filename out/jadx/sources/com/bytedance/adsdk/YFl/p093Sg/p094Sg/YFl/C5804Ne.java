package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import android.text.TextUtils;
import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5799vc;
import com.bytedance.adsdk.YFl.p093Sg.AlY.InterfaceC5800wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.json.C14170v8;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.Sg.YFl.Ne */
/* JADX INFO: loaded from: classes4.dex */
public class C5804Ne implements YFl {
    private final String YFl;

    public C5804Ne(String str) {
        this.YFl = str;
    }

    private Object YFl(String[] strArr, int i3, JSONObject jSONObject) {
        Object objOpt;
        if (strArr != null && strArr.length > 0 && i3 < strArr.length && jSONObject != null) {
            String str = strArr[i3];
            int iIndexOf = str.indexOf(C14170v8.i.f104246d);
            int iIndexOf2 = str.indexOf(C14170v8.i.f104248e);
            if (iIndexOf < 0 || iIndexOf2 < 0 || iIndexOf > iIndexOf2) {
                objOpt = jSONObject.opt(str);
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                try {
                    int i4 = Integer.parseInt(str.substring(iIndexOf + 1, iIndexOf2));
                    Object objOpt2 = jSONObject.opt(strSubstring);
                    objOpt = objOpt2 instanceof JSONArray ? ((JSONArray) objOpt2).opt(i4) : null;
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
            if (i3 == strArr.length - 1) {
                return objOpt;
            }
            if (objOpt instanceof String) {
                try {
                    return YFl(strArr, i3 + 1, new JSONObject((String) objOpt));
                } catch (JSONException unused2) {
                    return objOpt;
                }
            }
            if (objOpt instanceof JSONObject) {
                return YFl(strArr, i3 + 1, (JSONObject) objOpt);
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public String mo56451Sg() {
        return this.YFl;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public InterfaceC5800wN YFl() {
        return EnumC5799vc.VARIABLE;
    }

    public Object YFl(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return YFl(str.split("\\."), 0, jSONObject);
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        Object objYFl;
        if (map == null || map.size() <= 0 || (objYFl = YFl(this.YFl, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return objYFl;
    }

    public String toString() {
        return "VariableNode [literals=" + this.YFl + C14170v8.i.f104248e;
    }
}
