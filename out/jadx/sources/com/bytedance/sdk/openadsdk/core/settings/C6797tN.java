package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.utils.C6976hQ;
import com.bytedance.sdk.openadsdk.utils.C6980nc;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C6797tN {
    private static final ConcurrentHashMap<String, C6778Sg> YFl = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: Sg */
    private static C6778Sg m59701Sg(String str) {
        return new C6778Sg(str, 1);
    }

    @NonNull
    /* JADX INFO: renamed from: Sg */
    private static File m59702Sg() {
        return new File(C6707lG.YFl().getFilesDir(), "tt_ads_conf");
    }

    @NonNull
    /* JADX INFO: renamed from: Sg */
    private static HashMap<String, C6778Sg> m59703Sg(JSONArray jSONArray) {
        HashMap<String, C6778Sg> map = new HashMap<>();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                C6778Sg c6778SgYFl = YFl(jSONArray.getJSONObject(i3));
                if (c6778SgYFl != null) {
                    map.put(c6778SgYFl.YFl, c6778SgYFl);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    @NonNull
    public static C6778Sg YFl(String str) {
        C6778Sg c6778Sg = YFl.get(str);
        return c6778Sg == null ? m59701Sg(str) : c6778Sg;
    }

    private static C6778Sg YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new C6778Sg(jSONObject);
    }

    public static void YFl() {
        File fileM59702Sg = m59702Sg();
        if (fileM59702Sg.exists()) {
            fileM59702Sg.delete();
        }
    }

    @WorkerThread
    public static void YFl(JSONArray jSONArray) throws Throwable {
        if (jSONArray == null) {
            return;
        }
        File fileM59702Sg = m59702Sg();
        File file = new File(fileM59702Sg.getParent(), fileM59702Sg.getName() + ".tmp");
        FileWriter fileWriter = null;
        try {
            try {
                if (file.exists()) {
                    file.delete();
                }
                FileWriter fileWriter2 = new FileWriter(file);
                try {
                    fileWriter2.write(jSONArray.toString());
                    file.renameTo(fileM59702Sg);
                    C6976hQ.YFl("tt_sdk_settings", C6707lG.YFl()).YFl("ad_slot_conf");
                    if (file.exists()) {
                        file.delete();
                    }
                    C6980nc.YFl(fileWriter2);
                } catch (Exception e3) {
                    e = e3;
                    fileWriter = fileWriter2;
                    Log.e("SdkSettings.AdSlot", "saveAdSlotToLocal: ", e);
                    if (file.exists()) {
                        file.delete();
                    }
                    C6980nc.YFl(fileWriter);
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    if (file.exists()) {
                        file.delete();
                    }
                    C6980nc.YFl(fileWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
        }
        HashMap<String, C6778Sg> mapM59703Sg = m59703Sg(jSONArray);
        if (mapM59703Sg.isEmpty()) {
            return;
        }
        for (Map.Entry<String, C6778Sg> entry : mapM59703Sg.entrySet()) {
            String key = entry.getKey();
            C6778Sg value = entry.getValue();
            if (value.Sco) {
                C6778Sg c6778Sg = YFl.get(key);
                if (c6778Sg != null) {
                    c6778Sg.f66993zG = value.BPI;
                }
            } else {
                YFl.put(key, value);
            }
        }
    }

    @WorkerThread
    public static void YFl(boolean z2) {
        File fileM59702Sg = m59702Sg();
        if (!fileM59702Sg.exists()) {
            String strM59807Sg = C6863Sg.m59812tN() ? com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_settings", "ad_slot_conf", null) : C6976hQ.YFl("tt_sdk_settings", C6707lG.YFl()).YFl("ad_slot_conf", (String) null);
            if (TextUtils.isEmpty(strM59807Sg)) {
                return;
            }
            try {
                HashMap<String, C6778Sg> mapM59703Sg = m59703Sg(new JSONArray(strM59807Sg));
                if (mapM59703Sg.isEmpty()) {
                    return;
                }
                ConcurrentHashMap<String, C6778Sg> concurrentHashMap = YFl;
                concurrentHashMap.clear();
                concurrentHashMap.putAll(mapM59703Sg);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        try {
            HashMap<String, C6778Sg> mapM59703Sg2 = m59703Sg(new JSONArray(new String(C6135vc.AlY(fileM59702Sg))));
            if (mapM59703Sg2.isEmpty()) {
                return;
            }
            for (Map.Entry<String, C6778Sg> entry : mapM59703Sg2.entrySet()) {
                String key = entry.getKey();
                C6778Sg value = entry.getValue();
                if (!value.Sco || z2) {
                    YFl.put(key, value);
                } else {
                    C6778Sg c6778Sg = YFl.get(key);
                    if (c6778Sg != null) {
                        c6778Sg.f66993zG = value.BPI;
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }
}
