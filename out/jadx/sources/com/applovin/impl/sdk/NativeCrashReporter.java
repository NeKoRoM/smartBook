package com.applovin.impl.sdk;

import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class NativeCrashReporter implements C5009g.d {

    /* JADX INFO: renamed from: a */
    private static boolean f58116a;

    /* JADX INFO: renamed from: b */
    private static boolean f58117b;

    /* JADX INFO: renamed from: c */
    private static final NativeCrashReporter f58118c = new NativeCrashReporter();

    private NativeCrashReporter() {
    }

    /* JADX INFO: renamed from: a */
    public static void m51593a(C5018j c5018j) {
        if (c5018j == null) {
            return;
        }
        if (!((Boolean) c5018j.m52027a(C5097sj.f59051s4)).booleanValue() && !AbstractC5325yp.m54282i(C5018j.m51984m())) {
            if (f58117b) {
                try {
                    C5009g c5009gM52069k = c5018j.m52069k();
                    NativeCrashReporter nativeCrashReporter = f58118c;
                    c5009gM52069k.m51893a(nativeCrashReporter);
                    nativeCrashReporter.disable();
                    return;
                } catch (Throwable th) {
                    c5018j.m52003I();
                    if (C5030n.m52216a()) {
                        c5018j.m52003I().m52228a("NativeCrashReporter", "Failed to disable native crash reporter", th);
                    }
                    c5018j.m51997D().m49517a("NativeCrashReporter", "disableInstance", th);
                    return;
                }
            }
            return;
        }
        if (m51595a()) {
            List listM52049c = c5018j.m52049c(C5097sj.f59059t4);
            int[] iArr = new int[listM52049c.size()];
            for (int i3 = 0; i3 < listM52049c.size(); i3++) {
                try {
                    iArr[i3] = Integer.parseInt((String) listM52049c.get(i3));
                } catch (NumberFormatException unused) {
                }
            }
            File file = new File(C5018j.m51984m().getCacheDir(), "al-reports");
            if (file.exists()) {
                m51594a(file, c5018j);
            } else if (!file.mkdir()) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52230b("NativeCrashReporter", "Failed to create reports directory");
                    return;
                }
                return;
            }
            try {
                NativeCrashReporter nativeCrashReporter2 = f58118c;
                nativeCrashReporter2.enable(file.getAbsolutePath(), iArr, ((Boolean) c5018j.m52027a(C5097sj.f59067u4)).booleanValue());
                HashSet hashSet = new HashSet();
                hashSet.add(C5009g.c.SHOW);
                hashSet.add(C5009g.c.CLICK);
                hashSet.add(C5009g.c.SHOW_ERROR);
                hashSet.add(C5009g.c.DESTROY);
                c5018j.m52069k().m51894a(nativeCrashReporter2, hashSet);
            } catch (Throwable th2) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("NativeCrashReporter", "Failed to enable native crash reporter", th2);
                }
                c5018j.m51997D().m49517a("NativeCrashReporter", "enableInstance", th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00a1, please report this as an issue */
    /* JADX INFO: renamed from: a */
    private static void m51594a(File file, C5018j c5018j) throws Throwable {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String strM52193e = c5018j.m51994A().m52193e(file2);
            if (StringUtils.isValidString(strM52193e)) {
                String[] strArrSplit = strM52193e.split("@@@@@");
                if (strArrSplit.length == 3) {
                    try {
                        String str = strArrSplit[0];
                        String str2 = strArrSplit[1];
                        JSONArray jSONArray = new JSONArray(strArrSplit[2]);
                        if (jSONArray.length() == 0) {
                            c5018j.m51997D().m49510a(C4540ka.f55756X, str2, (Map) CollectionUtils.hashMap("error_message", str));
                        } else {
                            ArrayList arrayList = new ArrayList(jSONArray.length());
                            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
                                if (jSONObject != null) {
                                    HashMap<String, String> mapHashMap = CollectionUtils.hashMap("error_message", str);
                                    mapHashMap.putAll(JsonUtils.toStringMap(jSONObject));
                                    arrayList.add(mapHashMap);
                                }
                            }
                            c5018j.m51997D().m49507a(C4540ka.f55756X, str2, arrayList, 0L);
                        }
                    } catch (Throwable th) {
                        c5018j.m52003I();
                        if (C5030n.m52216a()) {
                            c5018j.m52003I().m52228a("NativeCrashReporter", "Failed to symbolicate native crash report", th);
                        }
                    }
                } else {
                    c5018j.m52003I();
                    if (C5030n.m52216a()) {
                        c5018j.m52003I().m52230b("NativeCrashReporter", "Failed to read native crash error report: " + file2.getAbsolutePath());
                    }
                }
            } else {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52230b("NativeCrashReporter", "Failed to read native crash error report: " + file2.getAbsolutePath());
                }
            }
            try {
                if (!file2.delete()) {
                    c5018j.m52003I();
                    if (C5030n.m52216a()) {
                        c5018j.m52003I().m52230b("NativeCrashReporter", "Failed to delete native crash report: " + file2.getAbsolutePath());
                    }
                }
            } catch (Throwable th2) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("NativeCrashReporter", "Failed to delete native crash report: " + file2.getAbsolutePath(), th2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m51595a() {
        if (!f58116a) {
            f58116a = true;
            try {
                System.loadLibrary("applovin-native-crash-reporter");
                f58117b = true;
            } catch (Throwable th) {
                C5030n.m52218b("NativeCrashReporter", "Failed to load native crash reporter library", th);
            }
        }
        return f58117b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m51596b(C5009g.b bVar) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "ad_unit_id", bVar.m51897a());
        JsonUtils.putString(jSONObject, "ad_format", bVar.m51903g());
        JsonUtils.putString(jSONObject, "network_name", bVar.m51899c());
        JsonUtils.putString(jSONObject, "adapter_class", bVar.m51898b());
        JsonUtils.putString(jSONObject, "adapter_version", bVar.m51900d());
        JsonUtils.putString(jSONObject, "bcode", bVar.m51901e());
        JsonUtils.putString(jSONObject, CampaignEx.JSON_KEY_CREATIVE_ID, bVar.m51902f());
        JsonUtils.putString(jSONObject, "operation", bVar.m51905i().toString());
        updateAdInfo(bVar.m51904h(), jSONObject.toString());
    }

    private native void disable();

    private native void enable(String str, int[] iArr, boolean z2);

    private native void removeAdInfo(int i3);

    private native void updateAdInfo(int i3, String str);

    @Override // com.applovin.impl.sdk.C5009g.d
    /* JADX INFO: renamed from: a */
    public void mo51597a(final C5009g.b bVar) {
        if (bVar.m51905i() == C5009g.c.DESTROY) {
            removeAdInfo(bVar.m51904h());
        } else {
            AbstractC5325yp.m54224a(new Runnable() { // from class: com.applovin.impl.sdk.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58640b.m51596b(bVar);
                }
            });
        }
    }
}
