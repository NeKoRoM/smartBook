package com.apm.insight.runtime;

import android.text.TextUtils;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3971f;
import com.apm.insight.p034l.C3975j;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.apm.insight.runtime.k */
/* JADX INFO: loaded from: classes7.dex */
public class C4021k {

    /* JADX INFO: renamed from: a */
    private static InterfaceC4020j f52394a;

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0031: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:10:0x0031 */
    /* JADX INFO: renamed from: a */
    public static JSONArray m45347a(String str) throws Throwable {
        Closeable closeable;
        BufferedReader bufferedReader;
        Closeable closeable2 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONArray jSONArray = new JSONArray();
                bufferedReader = new BufferedReader(new FileReader(str));
                try {
                    File file = new File(str);
                    if (file.length() > 512000) {
                        bufferedReader.skip(file.length() - 512000);
                    }
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            C3975j.m44967a(bufferedReader);
                            return jSONArray;
                        }
                        jSONArray.put(line);
                    }
                } catch (IOException e3) {
                    e = e3;
                    e.printStackTrace();
                    C3975j.m44967a(bufferedReader);
                    return null;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedReader = null;
            } catch (Throwable th) {
                th = th;
                C3975j.m44967a(closeable2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45348a(InterfaceC4020j interfaceC4020j) {
        f52394a = interfaceC4020j;
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray m45349b(String str) {
        if (f52394a != null && C3944i.m44755f().equals(str)) {
            try {
                return m45347a(f52394a.m45346a());
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
        try {
            return m45347a(C3971f.m44924a(str, C3944i.m44758i().getLogcatDumpCount(), C3944i.m44758i().getLogcatLevel()).getAbsolutePath());
        } catch (Throwable th2) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th2);
            return null;
        }
    }
}
