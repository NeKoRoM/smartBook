package com.bytedance.sdk.openadsdk.core.YoT.p166Sg;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.YoT.p167tN.C6660tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.Sco;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.Sg.tN */
/* JADX INFO: loaded from: classes8.dex */
public class C6649tN {
    private boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private tN f66359Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f66360tN;

    /* JADX INFO: renamed from: wN */
    private static final Map<String, Sg> f66358wN = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vc */
    private static final AtomicBoolean f66357vc = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.Sg.tN$Sg */
    /* JADX INFO: loaded from: classes13.dex */
    public static class Sg {

        /* JADX INFO: renamed from: Sg */
        Wwa f66367Sg;
        String YFl;

        /* JADX INFO: renamed from: tN */
        float f66368tN;

        public Sg(String str, Wwa wwa) {
            this(str, wwa, -1.0f);
        }

        public Sg(String str, Wwa wwa, float f3) {
            this.YFl = str;
            this.f66367Sg = wwa;
            this.f66368tN = f3;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.Sg.tN$YFl */
    /* JADX INFO: loaded from: classes13.dex */
    public static class YFl {
        private final String YFl;

        /* JADX INFO: renamed from: Sg */
        private tN f66369Sg = tN.TRACKING_URL;

        /* JADX INFO: renamed from: tN */
        private boolean f66370tN = false;

        public YFl(String str) {
            this.YFl = str;
        }

        public YFl YFl(boolean z2) {
            this.f66370tN = z2;
            return this;
        }

        public C6649tN YFl() {
            return new C6649tN(this.YFl, this.f66369Sg, Boolean.valueOf(this.f66370tN));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.Sg.tN$tN */
    /* JADX INFO: loaded from: classes10.dex */
    enum tN {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    static {
        C6124Ne.YFl(new C6124Ne.YFl() { // from class: com.bytedance.sdk.openadsdk.core.YoT.Sg.tN.1
            @Override // com.bytedance.sdk.component.utils.C6124Ne.YFl
            public void YFl(Context context, Intent intent, boolean z2, int i3) {
                if (i3 == 0 || C6649tN.f66358wN.size() <= 0) {
                    return;
                }
                C6649tN.m59001Sg();
            }
        }, C6707lG.YFl());
    }

    protected C6649tN(String str, tN tNVar, Boolean bool) {
        this.YFl = str;
        this.f66359Sg = tNVar;
        this.f66360tN = bool.booleanValue();
    }

    /* JADX INFO: renamed from: Sg */
    public static List<C6648Sg> m59000Sg(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new C6648Sg.YFl(jSONObjectOptJSONObject.optString("content"), (float) jSONObjectOptJSONObject.optDouble("trackingFraction", 0.0d)).YFl());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m59001Sg() {
        if (f66357vc.compareAndSet(false, true)) {
            Map<String, Sg> map = f66358wN;
            HashSet<Map.Entry> hashSet = new HashSet(map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry != null) {
                    YFl((String) entry.getKey(), (Sg) entry.getValue(), true);
                }
            }
            f66357vc.set(false);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59002Sg(@NonNull List<C6649tN> list, @Nullable com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl yFl, @Nullable long j3, @Nullable String str) {
        YFl(list, yFl, j3, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m59003Sg(final boolean z2, final String str, final String str2, final Sg sg, final String str3, final boolean z3) {
        C6247tN.YFl(new qsH("dsp_track_link_result") { // from class: com.bytedance.sdk.openadsdk.core.YoT.Sg.tN.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", sg.YFl);
                    jSONObject.put("success", z2);
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("description", str);
                    }
                    jSONObject.put("url", str3);
                    float f3 = sg.f66368tN;
                    if (f3 >= 0.0f) {
                        jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, ((double) Math.round(f3 * 100.0f)) / 100.0d);
                    }
                    if (z3) {
                        jSONObject.put("retry", true);
                    }
                } catch (Throwable unused) {
                }
                C6247tN.m57909Sg(sg.f66367Sg, str2, "dsp_track_link_result", jSONObject);
            }
        });
    }

    public static List<String> YFl(@NonNull List<C6649tN> list, @Nullable com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl yFl, @Nullable long j3, @Nullable String str) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (C6649tN c6649tN : list) {
            if (c6649tN != null && (!c6649tN.m59007wN() || c6649tN.AlY())) {
                arrayList.add(c6649tN.m59006tN());
                c6649tN.mo58999j_();
            }
        }
        return new C6660tN(arrayList).YFl(yFl).YFl(j3).YFl(str).YFl();
    }

    public static List<C6649tN> YFl(JSONArray jSONArray) {
        return YFl(jSONArray, false);
    }

    public static List<C6649tN> YFl(JSONArray jSONArray, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                String strOptString = jSONArray.optString(i3);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(new YFl(strOptString).YFl(z2).YFl());
                }
            }
        }
        return arrayList;
    }

    public static JSONArray YFl(List<C6649tN> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < list.size(); i3++) {
            jSONArray.put(list.get(i3).m59006tN());
        }
        return jSONArray;
    }

    private static void YFl(final String str, final Sg sg, final boolean z2) {
        C5915Sg c5915SgM56734tN = C6859tN.YFl().m59796Sg().m56734tN();
        if (c5915SgM56734tN == null) {
            return;
        }
        c5915SgM56734tN.YFl(true);
        c5915SgM56734tN.m56729Sg(str);
        c5915SgM56734tN.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.YoT.Sg.tN.2
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                String str2;
                boolean z3;
                Sg sg2 = sg;
                if (sg2 == null || sg2.f66367Sg == null) {
                    return;
                }
                String str3 = null;
                if (c5913Sg == null || !c5913Sg.m56721vc()) {
                    if (c5913Sg != null) {
                        str3 = c5913Sg.YFl() + StringUtils.PROCESS_POSTFIX_DELIMITER + c5913Sg.m56719Sg();
                        if (!z2 && (c5913Sg.YFl() <= 300 || c5913Sg.YFl() >= 400)) {
                            C6649tN.f66358wN.put(str, sg);
                        }
                    }
                    str2 = str3;
                    z3 = false;
                } else {
                    str2 = null;
                    z3 = true;
                }
                C6649tN.m59003Sg(z3, str2, Sco.m60123tN(sg.f66367Sg.mo59283Uv()), sg, str, z2);
                if (c5913Sg == null || c5913Sg.YFl() != 200 || C6649tN.f66358wN.size() <= 0) {
                    return;
                }
                C6649tN.m59001Sg();
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                Wwa wwa;
                Sg sg2 = sg;
                if (sg2 != null && (wwa = sg2.f66367Sg) != null) {
                    C6649tN.m59003Sg(false, iOException != null ? iOException.getMessage() : null, Sco.m60123tN(wwa.mo59283Uv()), sg, str, z2);
                }
                if (z2 || sg == null) {
                    return;
                }
                C6649tN.f66358wN.put(str, sg);
            }
        });
    }

    public static void YFl(List<String> list, Sg sg) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = list.get(i3);
            if (!TextUtils.isEmpty(str)) {
                YFl(str, sg, false);
            }
        }
    }

    public static void YFl(@NonNull List<C6649tN> list, @Nullable com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl yFl, @Nullable long j3, @Nullable String str, Sg sg) {
        YFl(YFl(list, yFl, j3, str), sg);
    }

    /* JADX INFO: renamed from: tN */
    public static List<com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl> m59004tN(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl.C28301YFl(jSONObjectOptJSONObject.optString("content"), jSONObjectOptJSONObject.optLong("trackingMilliseconds", 0L)).YFl());
                }
            }
        }
        return arrayList;
    }

    public boolean AlY() {
        return this.f66360tN;
    }

    /* JADX INFO: renamed from: j_ */
    public void mo58999j_() {
        this.AlY = true;
    }

    /* JADX INFO: renamed from: tN */
    public String m59006tN() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m59007wN() {
        return this.AlY;
    }
}
