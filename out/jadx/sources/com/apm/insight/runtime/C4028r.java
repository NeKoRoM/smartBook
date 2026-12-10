package com.apm.insight.runtime;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3979n;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.apm.insight.runtime.r */
/* JADX INFO: loaded from: classes7.dex */
public class C4028r {

    /* JADX INFO: renamed from: a */
    private static File f52422a;

    /* JADX INFO: renamed from: com.apm.insight.runtime.r$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f52423a;

        /* JADX INFO: renamed from: b */
        public String f52424b;

        /* JADX INFO: renamed from: c */
        public long f52425c;

        a(String str) {
            String[] strArrSplit = str.split("\\s+");
            if (strArrSplit.length != 3) {
                C3915c.m44529a().m44537a("NPTH_CATCH", new RuntimeException("err ProcessTrack line:" + str));
                return;
            }
            this.f52423a = strArrSplit[0];
            this.f52424b = strArrSplit[1];
            try {
                this.f52425c = Long.parseLong(strArrSplit[2]);
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", new RuntimeException("err ProcessTrack line:" + str, th));
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static File m45422a() {
        if (f52422a == null) {
            String strM44902c = C3966a.m44902c(C3944i.m44756g());
            if (strM44902c == null) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f52422a = new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/ProcessTrack/" + ((jCurrentTimeMillis - (jCurrentTimeMillis % 86400000)) / 86400000) + '/' + strM44902c.replace(':', '_') + ".txt");
        }
        return f52422a;
    }

    /* JADX INFO: renamed from: a */
    public static File m45423a(long j3) {
        return new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/ProcessTrack/" + ((j3 - (j3 % 86400000)) / 86400000));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static HashMap<String, a> m45424a(long j3, String str) throws Throwable {
        File file = new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/ProcessTrack/" + ((j3 - (j3 % 86400000)) / 86400000));
        String[] list = file.list();
        HashMap<String, a> map = new HashMap<>();
        if (list != null) {
            for (String str2 : list) {
                File file2 = new File(file, str2);
                long length = file2.length();
                try {
                    JSONArray jSONArrayM44939a = C3973h.m44939a(file2, length > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED ? length - PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED : 0L);
                    for (int length2 = jSONArrayM44939a.length() - 1; length2 >= 0; length2--) {
                        String strOptString = jSONArrayM44939a.optString(length2);
                        if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith(str)) {
                            map.put(str2.replace('_', ':').replace(".txt", ""), new a(strOptString));
                            break;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static void m45425a(String str, String str2) {
        try {
            File fileM45422a = m45422a();
            if (fileM45422a != null) {
                C3973h.m44941a(fileM45422a, str + ' ' + str2 + ' ' + System.currentTimeMillis() + '\n', true);
            }
        } catch (Throwable unused) {
        }
    }
}
