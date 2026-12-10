package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashFilter;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.C3929d;
import com.apm.insight.entity.Header;
import com.apm.insight.p025e.C3921a;
import com.apm.insight.p025e.p026a.C3922a;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3975j;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3983r;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.p034l.C3987v;
import com.apm.insight.runtime.C4027q;
import com.apm.insight.runtime.C4029s;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.nativecrash.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C3993c {

    /* JADX INFO: renamed from: d */
    private static Boolean f52280d;

    /* JADX INFO: renamed from: a */
    private final Context f52281a;

    /* JADX INFO: renamed from: b */
    private JSONObject f52282b = null;

    /* JADX INFO: renamed from: c */
    private b f52283c;

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.c$a */
    /* JADX INFO: loaded from: classes13.dex */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static String m45179b(File file) {
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        C3975j.m44967a(bufferedReader2);
                        return "";
                    }
                    if (line.startsWith("[FATAL:jni_android.cc") && line.contains("Please include Java exception stack in crash report ttwebview:")) {
                        StringBuilder sb = new StringBuilder();
                        int iIndexOf = line.indexOf(" ttwebview:");
                        sb.append("Caused by: ");
                        sb.append("Please include Java exception stack in crash report");
                        sb.append("\n");
                        sb.append(line.substring(iIndexOf + 11));
                        while (true) {
                            sb.append("\n");
                            String line2 = bufferedReader2.readLine();
                            if (line2 == null) {
                                String string = sb.toString();
                                C3975j.m44967a(bufferedReader2);
                                return string;
                            }
                            sb.append(line2);
                        }
                    } else {
                        C3975j.m44967a(bufferedReader2);
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    try {
                        C3915c.m44529a().m44537a("NPTH_CATCH", th);
                    } finally {
                        C3975j.m44967a(bufferedReader);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.c$b */
    /* JADX INFO: loaded from: classes.dex */
    private class b {

        /* JADX INFO: renamed from: b */
        private final C3995e f52285b;

        /* JADX INFO: renamed from: c */
        private final C3991a f52286c;

        /* JADX INFO: renamed from: d */
        private final File f52287d;

        /* JADX INFO: renamed from: e */
        private final File f52288e;

        public b(File file) {
            this.f52287d = file;
            this.f52288e = C3979n.m45002a(C3944i.m44756g(), file.getName());
            C3991a c3991a = new C3991a(file);
            this.f52286c = c3991a;
            C3995e c3995e = new C3995e(file);
            this.f52285b = c3995e;
            if (c3991a.m45142a() && c3995e.m45197a() == null) {
                c3995e.m45198a(file);
            }
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001c A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0008, B:6:0x000e, B:11:0x001c), top: B:16:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:9:0x0019  */
        /* JADX INFO: renamed from: a */
        public long m45183a() {
            String str;
            Map<String, String> mapM45144c = this.f52286c.m45144c();
            if (mapM45144c != null) {
                try {
                    if (mapM45144c.isEmpty()) {
                        str = null;
                    } else {
                        str = mapM45144c.get("start_time");
                    }
                    if (str != null) {
                        return Long.parseLong(str);
                    }
                } catch (Throwable th) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                }
            } else {
                str = null;
                if (str != null) {
                    return Long.parseLong(str);
                }
            }
            return System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: b */
        public File m45184b() {
            return this.f52287d;
        }

        /* JADX INFO: renamed from: c */
        public boolean m45185c() {
            return this.f52286c.m45142a();
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.c$c */
    /* JADX INFO: loaded from: classes14.dex */
    public class c extends e {
        c() {
            super();
            this.f52292c = "Total FD Count:";
            this.f52291b = C3979n.m45029i(C3993c.this.f52283c.m45184b());
            this.f52293d = StringUtils.PROCESS_POSTFIX_DELIMITER;
            this.f52294e = -2;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.c$d */
    /* JADX INFO: loaded from: classes14.dex */
    public class d extends e {
        d() {
            super();
            this.f52292c = "VmSize:";
            this.f52291b = C3979n.m45032k(C3993c.this.f52283c.m45184b());
            this.f52293d = "\\s+";
            this.f52294e = -1;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.c$e */
    /* JADX INFO: loaded from: classes13.dex */
    public class e {

        /* JADX INFO: renamed from: b */
        protected File f52291b;

        /* JADX INFO: renamed from: c */
        protected String f52292c;

        /* JADX INFO: renamed from: d */
        protected String f52293d;

        /* JADX INFO: renamed from: e */
        protected int f52294e;

        public e() {
        }

        /* JADX INFO: renamed from: a */
        public int m45186a() {
            Throwable th;
            int i3;
            if (!this.f52291b.exists() || !this.f52291b.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f52291b));
                int iM45187a = -1;
                do {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        iM45187a = m45187a(line);
                    } catch (Throwable th2) {
                        th = th2;
                        i3 = iM45187a;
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
                } while (iM45187a == -1);
                C3975j.m44967a(bufferedReader2);
                return iM45187a;
            } catch (Throwable th3) {
                th = th3;
                i3 = -1;
            }
        }

        /* JADX INFO: renamed from: a */
        public int m45187a(String str) {
            int i3 = this.f52294e;
            if (!str.startsWith(this.f52292c)) {
                return i3;
            }
            try {
                i3 = Integer.parseInt(str.split(this.f52293d)[1].trim());
            } catch (NumberFormatException e3) {
                C3915c.m44529a().m44537a("NPTH_CATCH", e3);
            }
            if (i3 < 0) {
                return -2;
            }
            return i3;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.c$f */
    /* JADX INFO: loaded from: classes14.dex */
    public class f extends e {
        f() {
            super();
            this.f52292c = "Total Threads Count:";
            this.f52291b = C3979n.m45030j(C3993c.this.f52283c.m45184b());
            this.f52293d = StringUtils.PROCESS_POSTFIX_DELIMITER;
            this.f52294e = -2;
        }
    }

    public C3993c(Context context) {
        this.f52281a = context;
    }

    /* JADX INFO: renamed from: a */
    private String m45150a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            if (str.length() < 16) {
                sb.append(str);
            } else {
                sb.append(str.charAt(6));
                sb.append(str.charAt(7));
                sb.append(str.charAt(4));
                sb.append(str.charAt(5));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(0));
                sb.append(str.charAt(1));
                sb.append(str.charAt(10));
                sb.append(str.charAt(11));
                sb.append(str.charAt(8));
                sb.append(str.charAt(9));
                sb.append(str.charAt(14));
                sb.append(str.charAt(15));
                sb.append(str.charAt(12));
                sb.append(str.charAt(13));
                if (str.length() >= 32) {
                    sb.append((CharSequence) str, 16, 32);
                    sb.append('0');
                }
            }
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
        return sb.toString().toUpperCase();
    }

    /* JADX INFO: renamed from: a */
    private void m45151a(C3926a c3926a) {
        c3926a.m44592a(m45162n());
        c3926a.m44599a("is_native_crash", (Object) 1);
        c3926a.m44599a("repack_time", Long.valueOf(System.currentTimeMillis()));
        c3926a.m44599a("crash_uuid", (Object) this.f52283c.m45184b().getName());
        c3926a.m44599a("jiffy", Long.valueOf(C4027q.a.m45418a()));
    }

    /* JADX INFO: renamed from: a */
    private void m45152a(Map<String, String> map) {
        map.put("has_fds_file", C3979n.m45029i(this.f52283c.m45184b()).exists() ? C13781a.f101796g : "false");
        File fileM45027h = C3979n.m45027h(this.f52283c.m45184b());
        map.put("has_logcat_file", (!fileM45027h.exists() || fileM45027h.length() <= 128) ? "false" : C13781a.f101796g);
        map.put("has_maps_file", C3979n.m45015d(this.f52283c.m45184b()).exists() ? C13781a.f101796g : "false");
        map.put("has_tombstone_file", C3979n.m45007b(this.f52283c.m45184b()).exists() ? C13781a.f101796g : "false");
        map.put("has_meminfo_file", C3979n.m45032k(this.f52283c.m45184b()).exists() ? C13781a.f101796g : "false");
        map.put("has_threads_file", C3979n.m45030j(this.f52283c.m45184b()).exists() ? C13781a.f101796g : "false");
    }

    /* JADX INFO: renamed from: b */
    private void m45153b(C3926a c3926a) {
        C3929d.m44632b(c3926a.m44613h());
        HashMap map = new HashMap();
        if (m45161m()) {
            map.put("is_root", C13781a.f101796g);
            c3926a.m44599a("is_root", C13781a.f101796g);
        } else {
            map.put("is_root", "false");
            c3926a.m44599a("is_root", "false");
        }
        m45152a(map);
        int iM45163o = m45163o();
        if (iM45163o > 0) {
            if (iM45163o > 960) {
                map.put("fd_leak", C13781a.f101796g);
            } else {
                map.put("fd_leak", "false");
            }
            c3926a.m44599a("fd_count", Integer.valueOf(iM45163o));
        }
        int iM45164p = m45164p();
        if (iM45164p > 0) {
            if (iM45164p > 350) {
                map.put("threads_leak", C13781a.f101796g);
            } else {
                map.put("threads_leak", "false");
            }
            c3926a.m44599a("threads_count", Integer.valueOf(iM45164p));
        }
        int iM45165q = m45165q();
        if (iM45165q > 0) {
            if (iM45165q > m45160i()) {
                map.put("memory_leak", C13781a.f101796g);
            } else {
                map.put("memory_leak", "false");
            }
            c3926a.m44599a("memory_size", Integer.valueOf(iM45165q));
        }
        map.put("sdk_version", "1.3.8.nourl-alpha.22");
        map.put("has_java_stack", String.valueOf(c3926a.m44613h().opt("java_data") != null));
        JSONArray jSONArrayM45189a = C3994d.m45189a(C3979n.m45033l(this.f52283c.f52287d), C3979n.m45034m(this.f52283c.f52287d));
        map.put("leak_threads_count", String.valueOf(jSONArrayM45189a.length()));
        if (jSONArrayM45189a.length() > 0) {
            try {
                C3973h.m44943a(C3979n.m45035n(this.f52283c.f52287d), jSONArrayM45189a, false);
            } catch (Throwable unused) {
            }
        }
        c3926a.m44604b();
        c3926a.m44606c();
        c3926a.m44605c(map);
    }

    /* JADX INFO: renamed from: c */
    private void m45154c(C3926a c3926a) {
        Map<String, String> mapM45199b = this.f52283c.f52285b.m45199b();
        if (mapM45199b.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : mapM45199b.keySet()) {
            String strM45150a = m45150a(mapM45199b.get(str));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lib_name", str);
                jSONObject.put("lib_uuid", strM45150a);
                jSONArray.put(jSONObject);
            } catch (JSONException e3) {
                C3915c.m44529a().m44537a("NPTH_CATCH", e3);
            }
        }
        c3926a.m44599a("crash_lib_uuid", (Object) jSONArray);
    }

    /* JADX INFO: renamed from: d */
    private void m45155d(C3926a c3926a) {
        File fileM45018e = C3979n.m45018e(this.f52283c.m45184b());
        if (!fileM45018e.exists() && this.f52282b == null) {
            c3926a.m44603b(C3987v.m45099a(C3944i.m44756g()));
            c3926a.m44594a("has_callback", "false");
            return;
        }
        try {
            JSONObject jSONObject = this.f52282b;
            if (jSONObject == null) {
                jSONObject = new JSONObject(C3973h.m44957c(fileM45018e.getAbsolutePath()));
            }
            c3926a.m44607c(jSONObject);
            c3926a.m44594a("has_callback", C13781a.f101796g);
            if (c3926a.m44613h().opt(C14170v8.a.f103995j) == null) {
                c3926a.m44603b(C3987v.m45099a(C3944i.m44756g()));
            }
            C3983r.m45055a(c3926a, c3926a.m44614i(), CrashType.NATIVE);
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
        long j3 = -1;
        long jOptLong = c3926a.m44613h().optLong("crash_time", -1L);
        long jOptLong2 = c3926a.m44613h().optLong("java_end", -1L);
        if (jOptLong2 != -1 && jOptLong != -1) {
            j3 = jOptLong2 - jOptLong;
        }
        try {
            c3926a.m44601b("total_cost", String.valueOf(j3));
            c3926a.m44594a("total_cost", String.valueOf(j3 / 1000));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    private void m45156e(C3926a c3926a) {
        String strM45073a;
        File fileM45024g = C3979n.m45024g(this.f52283c.m45184b());
        if (fileM45024g.exists()) {
            try {
                strM45073a = C3986u.m45073a(fileM45024g.getAbsolutePath());
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
                strM45073a = "";
            }
        } else {
            strM45073a = "";
        }
        File fileM45036o = C3979n.m45036o(this.f52283c.m45184b());
        if (fileM45036o.exists()) {
            String strM45179b = a.m45179b(fileM45036o);
            if (strM45073a.isEmpty()) {
                strM45073a = strM45179b;
            } else {
                strM45073a = strM45073a + "\n" + strM45179b;
            }
        }
        try {
            if (strM45073a.isEmpty()) {
                return;
            }
            c3926a.m44599a("java_data", (Object) strM45073a);
        } catch (Throwable th2) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th2);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m45157f(C3926a c3926a) {
        File fileM45003a = C3979n.m45003a(this.f52283c.m45184b());
        if (fileM45003a.exists()) {
            try {
                c3926a.m44599a("native_log", (Object) C3973h.m44953b(C3973h.m44938a(fileM45003a.getAbsolutePath(), "\n"), "\n"));
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m45158g(C3926a c3926a) {
        File fileM45027h = C3979n.m45027h(this.f52283c.m45184b());
        if (!fileM45027h.exists()) {
            NativeImpl.m45115a(fileM45027h.getAbsolutePath(), String.valueOf(C3944i.m44758i().getLogcatDumpCount()), String.valueOf(C3944i.m44758i().getLogcatLevel()));
        }
        JSONArray jSONArray = new JSONArray();
        String str = " " + this.f52283c.f52286c.m45144c().get("pid") + " ";
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(fileM45027h));
            try {
                if (fileM45027h.length() > 512000) {
                    bufferedReader2.skip(fileM45027h.length() - 512000);
                }
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    if ((line.length() > 32 ? line.substring(0, 31) : line).contains(str)) {
                        jSONArray.put(line);
                    }
                }
                C3975j.m44967a(bufferedReader2);
            } catch (Throwable unused) {
                bufferedReader = bufferedReader2;
                C3975j.m44967a(bufferedReader);
            }
        } catch (Throwable unused2) {
        }
        c3926a.m44599a("logcat", (Object) jSONArray);
    }

    /* JADX INFO: renamed from: h */
    private void m45159h(C3926a c3926a) {
        Map<String, String> mapM45166a = m45166a();
        if (mapM45166a == null || c3926a == null) {
            return;
        }
        String str = mapM45166a.get("process_name");
        if (str != null) {
            c3926a.m44599a("process_name", (Object) str);
        }
        String str2 = mapM45166a.get("start_time");
        if (str2 != null) {
            try {
                c3926a.m44591a(Long.decode(str2).longValue());
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
        String str3 = mapM45166a.get("pid");
        if (str3 != null) {
            try {
                c3926a.m44599a("pid", Long.decode(str3));
            } catch (Throwable th2) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th2);
            }
        }
        String str4 = mapM45166a.get("crash_thread_name");
        if (str4 != null) {
            c3926a.m44599a("crash_thread_name", (Object) str4);
        }
        String str5 = mapM45166a.get("crash_time");
        if (str5 != null) {
            try {
                c3926a.m44599a("crash_time", Long.decode(str5));
            } catch (Throwable th3) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th3);
            }
        }
        c3926a.m44599a("data", (Object) m45168b());
    }

    /* JADX INFO: renamed from: i */
    public static long m45160i() {
        if (NativeImpl.m45130e()) {
            return Long.MAX_VALUE;
        }
        return Header.m44558a() ? 3891200L : 2867200L;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m45161m() {
        Boolean bool = f52280d;
        if (bool != null) {
            return bool.booleanValue();
        }
        String[] strArr = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        for (int i3 = 0; i3 < 11; i3++) {
            try {
                if (new File(strArr[i3]).exists()) {
                    f52280d = Boolean.TRUE;
                    return true;
                }
                continue;
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
        f52280d = Boolean.FALSE;
        return false;
    }

    /* JADX INFO: renamed from: n */
    private Header m45162n() {
        Header header = new Header(this.f52281a);
        JSONObject jSONObjectM45437a = C4029s.m45427a().m45437a(this.f52283c.m45183a());
        if (jSONObjectM45437a != null) {
            header.m44574a(jSONObjectM45437a);
            header.m44576d();
            header.m44577e();
        }
        Header.m44560b(header);
        return header;
    }

    /* JADX INFO: renamed from: o */
    private int m45163o() {
        return new c().m45186a();
    }

    /* JADX INFO: renamed from: p */
    private int m45164p() {
        return new f().m45186a();
    }

    /* JADX INFO: renamed from: q */
    private int m45165q() {
        return new d().m45186a();
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m45166a() {
        b bVar = this.f52283c;
        if (bVar != null) {
            return bVar.f52286c.m45144c();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m45167a(File file) {
        this.f52283c = new b(file);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public String m45168b() {
        b bVar = this.f52283c;
        if (bVar == null) {
            return null;
        }
        String strM45201c = bVar.f52285b.m45201c();
        return (strM45201c == null || strM45201c.isEmpty()) ? this.f52283c.f52286c.m45143b() : strM45201c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m45169c() {
        b bVar = this.f52283c;
        if (bVar != null) {
            return bVar.m45185c();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m45170d() {
        File fileM45021f = C3979n.m45021f(this.f52283c.m45184b());
        if (!fileM45021f.exists()) {
            return null;
        }
        try {
            String strM44957c = C3973h.m44957c(fileM45021f.getAbsolutePath());
            if (strM44957c != null && !strM44957c.isEmpty()) {
                return new JSONObject(strM44957c);
            }
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public void m45171e() {
        try {
            File fileM45018e = C3979n.m45018e(this.f52283c.m45184b());
            File file = new File(fileM45018e.getAbsolutePath() + ".tmp'");
            if (file.exists()) {
                file.delete();
            }
            int i3 = 0;
            if (fileM45018e.exists()) {
                while (i3 < C3992b.m45145a()) {
                    File file2 = new File(fileM45018e.getAbsolutePath() + '.' + i3);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    i3++;
                }
                return;
            }
            C3926a c3926a = new C3926a();
            for (int i4 = 0; i4 < C3992b.m45145a(); i4++) {
                File file3 = new File(fileM45018e.getAbsolutePath() + '.' + i4);
                if (file3.exists()) {
                    try {
                        String strM44957c = C3973h.m44957c(file3.getAbsolutePath());
                        if (!TextUtils.isEmpty(strM44957c)) {
                            JSONObject jSONObject = new JSONObject(strM44957c);
                            if (jSONObject.length() > 0) {
                                c3926a.m44607c(jSONObject);
                            }
                        }
                    } catch (JSONException e3) {
                        C3915c.m44529a().m44537a("NPTH_CATCH", e3);
                    }
                }
            }
            JSONObject jSONObjectM44613h = c3926a.m44613h();
            try {
                if (jSONObjectM44613h.length() != 0 && jSONObjectM44613h.opt(C14170v8.a.f103995j) == null) {
                    C3926a.m44584a(jSONObjectM44613h, C3987v.m45099a(C3944i.m44756g()));
                }
            } catch (Throwable unused) {
            }
            if (jSONObjectM44613h.length() != 0) {
                this.f52282b = jSONObjectM44613h;
                C3973h.m44954b(file, jSONObjectM44613h, false);
                if (file.renameTo(fileM45018e)) {
                    while (i3 < C3992b.m45145a()) {
                        File file4 = new File(fileM45018e.getAbsolutePath() + '.' + i3);
                        if (file4.exists()) {
                            file4.delete();
                        }
                        i3++;
                    }
                }
            }
        } catch (IOException e4) {
            C3915c.m44529a().m44537a("NPTH_CATCH", e4);
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m45172f() {
        ICrashFilter iCrashFilterM44417b = C3944i.m44746b().m44417b();
        if (iCrashFilterM44417b == null) {
            return true;
        }
        try {
            return iCrashFilterM44417b.onNativeCrashFilter(m45168b(), "");
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
            return true;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m45173g() {
        return C3921a.m44544a().m44548a(C3979n.m45021f(this.f52283c.m45184b()).getAbsolutePath());
    }

    /* JADX INFO: renamed from: h */
    public void m45174h() {
        C3921a.m44544a().m44547a(C3922a.m44549a(C3979n.m45021f(this.f52283c.m45184b()).getAbsolutePath()));
    }

    /* JADX INFO: renamed from: j */
    public JSONObject m45175j() {
        try {
            C3926a c3926a = new C3926a();
            m45151a(c3926a);
            m45159h(c3926a);
            m45154c(c3926a);
            m45155d(c3926a);
            m45156e(c3926a);
            m45158g(c3926a);
            m45157f(c3926a);
            m45153b(c3926a);
            File fileM45021f = C3979n.m45021f(this.f52283c.m45184b());
            JSONObject jSONObjectM44613h = c3926a.m44613h();
            C3973h.m44944a(fileM45021f, jSONObjectM44613h, false);
            return jSONObjectM44613h;
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m45176k() {
        return C3973h.m44949a(this.f52283c.m45184b());
    }

    /* JADX INFO: renamed from: l */
    public void m45177l() {
        try {
            C3973h.m44958c(this.f52283c.m45184b().getAbsolutePath(), Environment.getExternalStorageDirectory().getAbsolutePath() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + "localDebug" + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + C3944i.m44756g().getPackageName() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + this.f52283c.m45184b().getName() + ".zip");
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
    }
}
