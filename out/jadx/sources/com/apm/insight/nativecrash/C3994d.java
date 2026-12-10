package com.apm.insight.nativecrash;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.apm.insight.C3915c;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3975j;
import com.apm.insight.p034l.C3979n;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.apm.insight.nativecrash.d */
/* JADX INFO: loaded from: classes14.dex */
public class C3994d {

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.d$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static class a extends c {
        a(File file) {
            super(file);
            this.f52298b = "Total FD Count:";
            this.f52299c = StringUtils.PROCESS_POSTFIX_DELIMITER;
            this.f52300d = -2;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.d$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static class b extends c {
        b(File file) {
            super(file);
            this.f52298b = "VmSize:";
            this.f52299c = "\\s+";
            this.f52300d = -1;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.d$c */
    /* JADX INFO: loaded from: classes10.dex */
    public static class c {

        /* JADX INFO: renamed from: a */
        protected File f52297a;

        /* JADX INFO: renamed from: b */
        protected String f52298b;

        /* JADX INFO: renamed from: c */
        protected String f52299c;

        /* JADX INFO: renamed from: d */
        protected int f52300d;

        public c(File file) {
            this.f52297a = file;
        }

        /* JADX INFO: renamed from: a */
        public int m45192a() {
            Throwable th;
            int i3;
            if (!this.f52297a.exists() || !this.f52297a.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f52297a));
                int iM45193a = -1;
                do {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        iM45193a = m45193a(line);
                    } catch (Throwable th2) {
                        th = th2;
                        i3 = iM45193a;
                        bufferedReader = bufferedReader2;
                        try {
                            C3915c.m44529a().m44537a("NPTH_CATCH", th);
                            return i3;
                        } finally {
                            if (bufferedReader != null) {
                                C3975j.m44967a(bufferedReader);
                            }
                        }
                    }
                } while (iM45193a == -1);
                C3975j.m44967a(bufferedReader2);
                return iM45193a;
            } catch (Throwable th3) {
                th = th3;
                i3 = -1;
            }
        }

        /* JADX INFO: renamed from: a */
        public int m45193a(String str) {
            int i3 = this.f52300d;
            if (!str.startsWith(this.f52298b)) {
                return i3;
            }
            try {
                i3 = Integer.parseInt(str.split(this.f52299c)[1].trim());
            } catch (NumberFormatException e3) {
                C3915c.m44529a().m44537a("NPTH_CATCH", e3);
            }
            if (i3 < 0) {
                return -2;
            }
            return i3;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.d$d */
    /* JADX INFO: loaded from: classes13.dex */
    public static class d extends c {
        d(File file) {
            super(file);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public HashMap<String, List<String>> m45194b() {
            HashMap<String, List<String>> map = new HashMap<>();
            try {
                JSONArray jSONArrayM44952b = C3973h.m44952b(this.f52297a.getAbsolutePath());
                if (jSONArrayM44952b == null) {
                    return map;
                }
                for (int i3 = 0; i3 < jSONArrayM44952b.length(); i3++) {
                    String strOptString = jSONArrayM44952b.optString(i3);
                    if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("[tid:0") && strOptString.endsWith("sigstack:0x0]")) {
                        int iIndexOf = strOptString.indexOf("[routine:0x");
                        int i4 = iIndexOf + 11;
                        String strSubstring = iIndexOf > 0 ? strOptString.substring(i4, strOptString.indexOf(93, i4)) : "unknown addr";
                        List<String> arrayList = map.get(strSubstring);
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            map.put(strSubstring, arrayList);
                        }
                        arrayList.add(strOptString);
                    }
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.d$e */
    /* JADX INFO: loaded from: classes6.dex */
    public static class e extends c {
        e(File file) {
            super(file);
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public JSONArray m45195a(HashMap<String, List<String>> map) {
            int iIndexOf;
            List<String> list;
            JSONArray jSONArray = new JSONArray();
            if (map.isEmpty()) {
                return jSONArray;
            }
            try {
                JSONArray jSONArrayM44952b = C3973h.m44952b(this.f52297a.getAbsolutePath());
                if (jSONArrayM44952b == null) {
                    return jSONArray;
                }
                for (int i3 = 0; i3 < jSONArrayM44952b.length(); i3++) {
                    String strOptString = jSONArrayM44952b.optString(i3);
                    if (!TextUtils.isEmpty(strOptString) && (iIndexOf = strOptString.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER)) > 2) {
                        String strSubstring = strOptString.substring(2, iIndexOf);
                        if (map.containsKey(strSubstring) && (list = map.get(strSubstring)) != null) {
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                jSONArray.put(it.next() + " " + strOptString);
                            }
                            map.remove(strSubstring);
                        }
                    }
                }
                Iterator<List<String>> it2 = map.values().iterator();
                while (it2.hasNext()) {
                    Iterator<String> it3 = it2.next().iterator();
                    while (it3.hasNext()) {
                        jSONArray.put(it3.next() + "  0x000000:unknown");
                    }
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
            return jSONArray;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.d$f */
    public static class f extends c {
        f(File file) {
            super(file);
            this.f52298b = "Total Threads Count:";
            this.f52299c = StringUtils.PROCESS_POSTFIX_DELIMITER;
            this.f52300d = -2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m45188a(String str) {
        return new a(C3979n.m45008b(str)).m45192a();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static JSONArray m45189a(File file, File file2) {
        return new e(file2).m45195a(new d(file).m45194b());
    }

    /* JADX INFO: renamed from: b */
    public static int m45190b(String str) {
        return new f(C3979n.m45012c(str)).m45192a();
    }

    /* JADX INFO: renamed from: c */
    public static int m45191c(String str) {
        return new b(C3979n.m45016d(str)).m45192a();
    }
}
