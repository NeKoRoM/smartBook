package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.KotlinVersion;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C20713i1 {

    /* JADX INFO: renamed from: a */
    private final JSONObject f147577a = new JSONObject();

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Context f147578b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19844A0 f147579c;

    @VisibleForTesting
    public C20713i1(@NonNull Context context, @NonNull C19844A0 c19844a0) {
        this.f147578b = context;
        this.f147579c = c19844a0;
    }

    /* JADX INFO: renamed from: a */
    static <T> T m132260a(JSONObject jSONObject, String str, T t2) throws JSONException {
        if (!jSONObject.has(str)) {
            jSONObject.put(str, t2);
        }
        return (T) jSONObject.get(str);
    }

    /* JADX INFO: renamed from: d */
    private void m132261d() throws JSONException {
        if (C20345U2.m131417a(24)) {
            JSONObject jSONObject = (JSONObject) m132260a(this.f147577a, "dfid", new JSONObject());
            jSONObject.putOpt("wids", (Integer) C20345U2.m131402a(new C20370V2(1), this.f147578b, "wallpaper", "getting wallpaper id", "wallpaper manager"));
            jSONObject.putOpt("widl", (Integer) C20345U2.m131402a(new C20370V2(2), this.f147578b, "wallpaper", "getting wallpaper id", "wallpaper manager"));
        }
    }

    /* JADX INFO: renamed from: a */
    public String m132262a() {
        return this.f147577a.toString();
    }

    /* JADX INFO: renamed from: b */
    C20713i1 m132263b() throws JSONException {
        JSONArray jSONArray;
        JSONObject jSONObject = (JSONObject) m132260a(this.f147577a, "dfid", new JSONObject());
        if (C20345U2.m131417a(21)) {
            jSONArray = new JSONArray(Build.SUPPORTED_ABIS);
        } else {
            ArrayList arrayList = new ArrayList();
            String str = Build.CPU_ABI;
            if (!"unknown".equals(str)) {
                arrayList.add(str);
            }
            String str2 = Build.CPU_ABI2;
            if (!"unknown".equals(str2)) {
                arrayList.add(str2);
            }
            jSONArray = new JSONArray((Collection) arrayList);
        }
        jSONObject.put("cpu_abis", jSONArray);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C20713i1 m132264c() {
        try {
            JSONObject jSONObject = (JSONObject) m132260a(this.f147577a, "dfid", new JSONObject());
            C19844A0.a aVarM130015a = this.f147579c.m130015a();
            jSONObject.put("tds", aVarM130015a.f144787a);
            jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_DOWNLOAD_SIZE, aVarM130015a.f144788b);
            ((JSONObject) m132260a(this.f147577a, "dfid", new JSONObject())).put("boot_time", (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000);
            m132261d();
            ((JSONObject) m132260a(this.f147577a, "dfid", new JSONObject())).put("lc", C21166ym.m133489b((List<?>) C20902p1.m132740a(this.f147578b).m132742a()));
        } catch (Throwable unused) {
        }
        try {
            KotlinVersion.Companion companion = KotlinVersion.INSTANCE;
            Object obj = KotlinVersion.class.getDeclaredField("CURRENT").get(null);
            int iIntValue = ((Integer) obj.getClass().getDeclaredMethod("getMajor", null).invoke(obj, null)).intValue();
            int iIntValue2 = ((Integer) obj.getClass().getDeclaredMethod("getMinor", null).invoke(obj, null)).intValue();
            ((JSONObject) m132260a(this.f147577a, "dfid", new JSONObject())).put("kotlin_runtime", new JSONObject().put("major", iIntValue).put("minor", iIntValue2).put("patch", ((Integer) obj.getClass().getDeclaredMethod("getPatch", null).invoke(obj, null)).intValue()));
        } catch (Throwable unused2) {
        }
        return this;
    }

    public String toString() {
        return this.f147577a.toString();
    }
}
