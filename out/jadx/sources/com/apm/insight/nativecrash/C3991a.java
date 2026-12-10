package com.apm.insight.nativecrash;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.p034l.C3979n;
import com.json.C14170v8;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.apm.insight.nativecrash.a */
/* JADX INFO: loaded from: classes.dex */
public class C3991a {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f52276a;

    public C3991a(File file) {
        String strM45111a;
        File fileM45011c = C3979n.m45011c(file);
        if (!fileM45011c.exists() || fileM45011c.length() == 0 || (strM45111a = NativeImpl.m45111a(fileM45011c.getAbsolutePath())) == null) {
            return;
        }
        String[] strArrSplit = strM45111a.split("\n");
        this.f52276a = new HashMap();
        for (String str : strArrSplit) {
            String[] strArrSplit2 = str.split(C14170v8.i.f104242b);
            if (strArrSplit2.length == 2) {
                this.f52276a.put(strArrSplit2[0], strArrSplit2[1]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m45142a() {
        Map<String, String> map = this.f52276a;
        return (map == null || map.isEmpty() || TextUtils.isEmpty(this.f52276a.get("process_name")) || TextUtils.isEmpty(this.f52276a.get("crash_thread_name")) || TextUtils.isEmpty(this.f52276a.get("pid")) || TextUtils.isEmpty(this.f52276a.get(ScarConstants.TOKEN_ID_KEY)) || TextUtils.isEmpty(this.f52276a.get("start_time")) || TextUtils.isEmpty(this.f52276a.get("crash_time")) || TextUtils.isEmpty(this.f52276a.get("signal_line"))) ? false : true;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public String m45143b() {
        return this.f52276a.get("signal_line");
    }

    /* JADX INFO: renamed from: c */
    public Map<String, String> m45144c() {
        return this.f52276a;
    }
}
