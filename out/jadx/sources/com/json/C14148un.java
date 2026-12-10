package com.json;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.un */
/* JADX INFO: loaded from: classes9.dex */
public class C14148un {

    /* JADX INFO: renamed from: a */
    public static final String f103909a = "com.google.market";

    /* JADX INFO: renamed from: b */
    public static final String f103910b = "com.android.vending";

    /* JADX INFO: renamed from: c */
    public static final String f103911c = "isInstalled";

    /* JADX INFO: renamed from: d */
    private static final String f103912d = "un";

    /* JADX INFO: renamed from: e */
    private static final ArrayList<String> f103913e = new a();

    /* JADX INFO: renamed from: com.ironsource.un$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a extends ArrayList<String> {
        a() {
            add(C14148un.f103909a);
            add("com.android.vending");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.un$b */
    class b extends JSONObject {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f103914a;

        b(boolean z2) throws JSONException {
            this.f103914a = z2;
            put("isInstalled", z2);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.un$c */
    /* JADX INFO: loaded from: classes4.dex */
    private enum c {
        GOOGLE_PLAY(2, new String[]{"com.android.vending"}),
        GOOGLE_MARKET(4, new String[]{C14148un.f103909a}),
        SAMSUNG(5, new String[]{"com.sec.android.app.samsungapps"}),
        AMAZON(6, new String[]{"com.amazon.venezia"}),
        HUAWEI(7, new String[]{"com.huawei.appmarket"});


        /* JADX INFO: renamed from: h */
        private static final Map<String, c> f103920h = new HashMap();

        /* JADX INFO: renamed from: a */
        private final int f103922a;

        /* JADX INFO: renamed from: b */
        private final String[] f103923b;

        static {
            for (c cVar : values()) {
                for (String str : cVar.m98548d()) {
                    f103920h.put(str, cVar);
                }
            }
        }

        c(int i3, String[] strArr) {
            this.f103922a = i3;
            this.f103923b = strArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static ArrayList<String> m98546b() {
            return new ArrayList<>(f103920h.keySet());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public int m98547c() {
            return this.f103922a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public String[] m98548d() {
            return this.f103923b;
        }
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m98537a(Context context) {
        return m98538a(context, f103913e);
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m98538a(Context context, ArrayList<String> arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            ArrayList<String> arrayListM98540b = m98540b(context);
            for (String str : arrayList) {
                jSONObject.put(str, m98539a(arrayListM98540b.contains(str.trim().toLowerCase(Locale.getDefault()))));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Log.d(f103912d, "Error while extracting packages installation data");
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m98539a(boolean z2) throws JSONException {
        return new b(z2);
    }

    /* JADX INFO: renamed from: b */
    private static ArrayList<String> m98540b(Context context) {
        List<ApplicationInfo> listMo93945o = C13439el.m94407N().mo94422f().mo93945o(context);
        ArrayList<String> arrayList = new ArrayList<>();
        for (ApplicationInfo applicationInfo : listMo93945o) {
            if (applicationInfo != null) {
                arrayList.add(applicationInfo.packageName.toLowerCase(Locale.getDefault()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static Integer m98541c(Context context) {
        JSONObject jSONObjectM98538a = m98538a(context, c.m98546b());
        int iPow = 0;
        for (c cVar : c.values()) {
            for (String str : cVar.m98548d()) {
                JSONObject jSONObjectOptJSONObject = jSONObjectM98538a.optJSONObject(str);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("isInstalled")) {
                    iPow = (int) (((double) iPow) + Math.pow(2.0d, cVar.m98547c() - 1));
                    break;
                }
            }
        }
        return Integer.valueOf(iPow);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m98542d(Context context) {
        JSONObject jSONObjectM98537a = m98537a(context);
        Iterator<String> itKeys = jSONObjectM98537a.keys();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObjectM98537a.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("isInstalled")) {
                return true;
            }
        }
        return false;
    }
}
