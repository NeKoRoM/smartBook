package com.bytedance.adsdk.ugeno.YFl;

import android.text.TextUtils;
import android.util.Pair;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.DSW.C5842Sg;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C5866tN {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX INFO: renamed from: Sg */
    public static Interpolator m56565Sg(String str) {
        byte b3;
        switch (str) {
            case "ease_in":
                b3 = 0;
                break;
            case "linear":
                b3 = 3;
                break;
            case "ease_out":
                b3 = 2;
                break;
            case "ease_in_out":
                b3 = 1;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            return new AccelerateInterpolator();
        }
        if (b3 != 1) {
            return b3 != 2 ? new LinearInterpolator() : new DecelerateInterpolator();
        }
        return new AccelerateDecelerateInterpolator();
    }

    public static int YFl(int i3) {
        if (i3 < 0) {
            return -1;
        }
        if (i3 == 0) {
            return 1;
        }
        return i3 - 1;
    }

    public static int YFl(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1408024454) {
            return str.equals("alternate") ? 2 : 1;
        }
        if (iHashCode != -1039745817) {
            return 1;
        }
        str.equals("normal");
        return 1;
    }

    public static C5860Sg YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C5860Sg c5860Sg = new C5860Sg();
        c5860Sg.m56551Sg(jSONObject.optLong("delay"));
        c5860Sg.YFl(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
        c5860Sg.YFl(jSONObject.optInt("playCount"));
        c5860Sg.YFl(jSONObject.optString("playDirection"));
        c5860Sg.m56552Sg(jSONObject.optString("transformOrigin"));
        c5860Sg.m56554tN(jSONObject.optString("timingFunction", "linear"));
        c5860Sg.YFl(jSONObject.optJSONObject("effect"));
        c5860Sg.YFl(YFl(jSONObject.optJSONArray("keyframes")));
        return c5860Sg;
    }

    public static Map<String, TreeMap<Float, String>> YFl(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("offset");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    TreeMap treeMap = (TreeMap) map.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (!map.containsKey(next) || treeMap == null) {
                            TreeMap treeMap2 = new TreeMap();
                            new Pair(Float.valueOf(fOptDouble), jSONObjectOptJSONObject.optString(next));
                            treeMap2.put(Float.valueOf(fOptDouble), jSONObjectOptJSONObject.optString(next));
                            map.put(next, treeMap2);
                        } else {
                            treeMap.put(Float.valueOf(fOptDouble), jSONObjectOptJSONObject.optString(next));
                        }
                    }
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: tN */
    public static float[] m56566tN(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray jSONArrayYFl = C5842Sg.YFl(str, (JSONArray) null);
        if (jSONArrayYFl != null && jSONArrayYFl.length() == 2) {
            fArr[0] = (float) jSONArrayYFl.optDouble(0);
            fArr[1] = (float) jSONArrayYFl.optDouble(1);
        }
        return fArr;
    }
}
