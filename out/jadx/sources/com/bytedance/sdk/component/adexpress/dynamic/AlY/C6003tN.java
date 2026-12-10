package com.bytedance.sdk.component.adexpress.dynamic.AlY;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.AlY.tN */
/* JADX INFO: loaded from: classes12.dex */
public class C6003tN {

    /* JADX INFO: renamed from: Sg */
    private JSONObject f64206Sg;
    private HashMap<String, Object> YFl = new HashMap<>();

    public C6003tN(JSONObject jSONObject) {
        this.f64206Sg = jSONObject;
    }

    private void YFl(String str, String str2, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if ((objOpt instanceof JSONArray) && TextUtils.equals(next, "product_infos")) {
                int i3 = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    if (i3 < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            Object objOpt2 = jSONObjectOptJSONObject.opt(next2);
                            this.YFl.put(str + "." + str2 + "." + next + "." + i3 + "." + next2, objOpt2);
                        }
                        i3++;
                    }
                }
            } else {
                this.YFl.put(str + "." + str2 + "." + next, objOpt);
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m57176Sg(String str) {
        return this.YFl.containsKey(str);
    }

    public Object YFl(String str) {
        if (this.YFl.containsKey(str)) {
            return this.YFl.get(str);
        }
        return null;
    }

    public void YFl() {
        Iterator<String> itKeys = this.f64206Sg.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = this.f64206Sg.opt(next);
            int i3 = 0;
            if (TextUtils.equals("image", next)) {
                if (objOpt instanceof JSONArray) {
                    while (true) {
                        JSONArray jSONArray = (JSONArray) objOpt;
                        if (i3 < jSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                            if (jSONObjectOptJSONObject != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    Object objOpt2 = jSONObjectOptJSONObject.opt(next2);
                                    this.YFl.put(next + "." + i3 + "." + next2, objOpt2);
                                }
                            }
                            i3++;
                        }
                    }
                }
            } else if (TextUtils.equals("dynamic_creative", next)) {
                if (objOpt instanceof String) {
                    try {
                        JSONObject jSONObject = new JSONObject((String) objOpt);
                        Iterator<String> itKeys3 = jSONObject.keys();
                        while (itKeys3.hasNext()) {
                            String next3 = itKeys3.next();
                            Object objOpt3 = jSONObject.opt(next3);
                            if ((objOpt3 instanceof JSONArray) && !TextUtils.equals(next3, "short_phrase") && !TextUtils.equals(next3, "long_phrase")) {
                                for (int i4 = 0; i4 < ((JSONArray) objOpt3).length(); i4++) {
                                    this.YFl.put(next + "." + next3 + "." + i4, ((JSONArray) objOpt3).opt(i4));
                                }
                            } else if ((objOpt3 instanceof JSONObject) && TextUtils.equals(next3, "coupon")) {
                                Iterator<String> itKeys4 = ((JSONObject) objOpt3).keys();
                                while (itKeys4.hasNext()) {
                                    String next4 = itKeys4.next();
                                    Object objOpt4 = ((JSONObject) objOpt3).opt(next4);
                                    this.YFl.put(next + "." + next3 + "." + next4, objOpt4);
                                }
                            } else if ((objOpt3 instanceof JSONObject) && TextUtils.equals(next3, "live_room_data")) {
                                YFl(next, next3, objOpt3);
                            } else {
                                this.YFl.put(next + "." + next3, objOpt3);
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            } else if (!(objOpt instanceof JSONObject)) {
                this.YFl.put(next, objOpt);
                if (objOpt instanceof String) {
                    this.YFl.put(next, objOpt);
                }
            } else if (objOpt != null) {
                JSONObject jSONObject2 = (JSONObject) objOpt;
                Iterator<String> itKeys5 = jSONObject2.keys();
                while (itKeys5.hasNext()) {
                    String next5 = itKeys5.next();
                    Object objOpt5 = jSONObject2.opt(next5);
                    this.YFl.put(next + "." + next5, objOpt5);
                }
            }
        }
    }
}
