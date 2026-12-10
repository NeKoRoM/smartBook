package com.apm.insight.p033k;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.C3927b;
import com.apm.insight.entity.C3929d;
import com.apm.insight.entity.C3930e;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.C3993c;
import com.apm.insight.nativecrash.C3994d;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p021a.C3899a;
import com.apm.insight.p023c.C3916a;
import com.apm.insight.p025e.C3921a;
import com.apm.insight.p025e.p026a.C3922a;
import com.apm.insight.p029g.C3935a;
import com.apm.insight.p031i.C3945a;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3980o;
import com.apm.insight.p034l.C3982q;
import com.apm.insight.p034l.C3987v;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4012b;
import com.apm.insight.runtime.C4018h;
import com.apm.insight.runtime.C4021k;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.C4027q;
import com.apm.insight.runtime.C4029s;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14107tj;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: renamed from: com.apm.insight.k.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3954b {

    /* JADX INFO: renamed from: d */
    private static volatile C3954b f52150d;

    /* JADX INFO: renamed from: c */
    private Context f52153c;

    /* JADX INFO: renamed from: f */
    private b f52155f;

    /* JADX INFO: renamed from: g */
    private HashMap<String, b> f52156g;

    /* JADX INFO: renamed from: a */
    List<File> f52151a = new ArrayList();

    /* JADX INFO: renamed from: b */
    List<File> f52152b = new ArrayList();

    /* JADX INFO: renamed from: e */
    private int f52154e = -1;

    /* JADX INFO: renamed from: h */
    private volatile boolean f52157h = false;

    /* JADX INFO: renamed from: i */
    private Runnable f52158i = new Runnable() { // from class: com.apm.insight.k.b.1
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C3954b.this.m44813g();
        }
    };

    /* JADX INFO: renamed from: j */
    private Runnable f52159j = new Runnable() { // from class: com.apm.insight.k.b.2
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C3954b.this.m44811e();
        }
    };

    /* JADX INFO: renamed from: com.apm.insight.k.b$a */
    /* JADX INFO: loaded from: classes.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        File f52169a;

        /* JADX INFO: renamed from: b */
        long f52170b;

        /* JADX INFO: renamed from: c */
        long f52171c;

        /* JADX INFO: renamed from: d */
        @Nullable
        CrashType f52172d;

        /* JADX INFO: renamed from: e */
        String f52173e;

        a(File file, long j3, @Nullable CrashType crashType) {
            this.f52171c = -1L;
            this.f52169a = file;
            this.f52170b = j3;
            this.f52172d = crashType;
            this.f52173e = file.getName();
        }

        a(File file, @Nullable CrashType crashType) {
            this.f52170b = -1L;
            this.f52171c = -1L;
            this.f52169a = file;
            this.f52172d = crashType;
            this.f52173e = file.getName();
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.k.b$b */
    /* JADX INFO: loaded from: classes12.dex */
    static class b {

        /* JADX INFO: renamed from: a */
        String f52174a;

        /* JADX INFO: renamed from: d */
        a f52177d;

        /* JADX INFO: renamed from: e */
        a f52178e;

        /* JADX INFO: renamed from: b */
        List<a> f52175b = new ArrayList();

        /* JADX INFO: renamed from: c */
        List<a> f52176c = new ArrayList();

        /* JADX INFO: renamed from: f */
        boolean f52179f = false;

        /* JADX INFO: renamed from: g */
        int f52180g = 0;

        b(String str) {
            this.f52174a = str;
        }
    }

    private C3954b(Context context) {
        this.f52153c = context;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private C3930e m44794a(File file, CrashType crashType, String str, long j3, long j4) {
        C3930e c3930e;
        C3930e c3930e2;
        try {
            try {
                if (file.isFile()) {
                    C3973h.m44949a(file);
                    return null;
                }
                boolean z2 = crashType == CrashType.LAUNCH;
                if (crashType == null) {
                    try {
                        return C3973h.m44960d(new File(file, file.getName()).getAbsolutePath());
                    } catch (Throwable th) {
                        th = th;
                        c3930e = null;
                        C3973h.m44949a(file);
                        C3915c.m44529a().m44537a("NPTH_CATCH", th);
                        return c3930e;
                    }
                }
                C3930e c3930eM44933a = C3973h.m44933a(file, crashType);
                try {
                    JSONObject jSONObjectM44640b = c3930eM44933a.m44640b();
                    try {
                        if (c3930eM44933a.m44640b() != null) {
                            if (crashType == CrashType.ANR) {
                                return c3930eM44933a;
                            }
                            jSONObjectM44640b.put("crash_time", j3);
                            try {
                                jSONObjectM44640b.put("app_start_time", j4);
                                JSONObject jSONObjectOptJSONObject = jSONObjectM44640b.optJSONObject("header");
                                try {
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONObjectOptJSONObject = Header.m44556a(this.f52153c, j3).m44578f();
                                    } else if (z2) {
                                        jSONObjectM44640b.remove("header");
                                    }
                                    String strOptString = jSONObjectOptJSONObject.optString("sdk_version_name", null);
                                    if (strOptString == null) {
                                        strOptString = "1.3.8.nourl-alpha.22";
                                    }
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "sdk_version", strOptString);
                                    if (C3973h.m44951a(jSONObjectM44640b.optJSONArray("logcat"))) {
                                        jSONObjectM44640b.put("logcat", C4021k.m45349b(str));
                                    }
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "has_dump", C13781a.f101796g);
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "has_logcat", String.valueOf(!C3976k.m44977a(jSONObjectM44640b, "logcat")));
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "memory_leak", String.valueOf(C3926a.m44587b(str)));
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "fd_leak", String.valueOf(C3926a.m44588c(str)));
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "threads_leak", String.valueOf(C3926a.m44589d(str)));
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "is_64_devices", String.valueOf(Header.m44558a()));
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "is_64_runtime", String.valueOf(NativeImpl.m45130e()));
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "is_x86_devices", String.valueOf(Header.m44561b()));
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "has_meminfo_file", String.valueOf(C3926a.m44585a(str)));
                                    C3926a.m44581a(jSONObjectM44640b, "filters", "is_root", String.valueOf(C3993c.m45161m()));
                                    jSONObjectM44640b.put("launch_did", C3945a.m44771a(this.f52153c));
                                    jSONObjectM44640b.put("crash_uuid", file.getName());
                                    jSONObjectM44640b.put("jiffy", C4027q.a.m45418a());
                                    try {
                                        long j5 = Long.parseLong(C4012b.m45302a(j3, str));
                                        C3926a.m44581a(jSONObjectM44640b, "filters", "lastAliveTime", Math.abs(j5 - j3) < ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS ? "< 60s" : "> 60s");
                                        jSONObjectM44640b.put("lastAliveTime", String.valueOf(j5));
                                    } catch (Throwable unused) {
                                        jSONObjectM44640b.put("lastAliveTime", "unknown");
                                        C3926a.m44581a(jSONObjectM44640b, "filters", "lastAliveTime", "unknown");
                                    }
                                    jSONObjectM44640b.put("has_dump", C13781a.f101796g);
                                    if (jSONObjectM44640b.opt(C14170v8.a.f103995j) == null) {
                                        C3926a.m44584a(jSONObjectM44640b, C3987v.m45099a(C3944i.m44756g()));
                                    }
                                    if (Header.m44562b(jSONObjectOptJSONObject)) {
                                        C3926a.m44581a(jSONObjectM44640b, "filters", "unauthentic_version", "unauthentic_version");
                                    }
                                    C3929d.m44632b(jSONObjectM44640b);
                                    c3930eM44933a.m44640b().put("upload_scene", "launch_scan");
                                    if (z2) {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObjectM44640b.put(YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME, "start_crash");
                                        jSONObjectM44640b.put("stack", jSONObjectM44640b.remove("data"));
                                        jSONObject.put("data", new JSONArray().put(jSONObjectM44640b));
                                        jSONObject.put("header", jSONObjectOptJSONObject);
                                        c3930e2 = c3930eM44933a;
                                        c3930e2.m44638a(jSONObject);
                                    } else {
                                        c3930e2 = c3930eM44933a;
                                        jSONObjectM44640b.put("isJava", 1);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    c3930e = c3930eM44933a;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                c3930e2 = c3930eM44933a;
                            }
                            c3930e = c3930e2;
                        } else {
                            c3930e2 = c3930eM44933a;
                            C3973h.m44949a(file);
                        }
                        return c3930e2;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    c3930e2 = c3930eM44933a;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            c3930e = null;
        }
        C3973h.m44949a(file);
        C3915c.m44529a().m44537a("NPTH_CATCH", th);
        return c3930e;
    }

    /* JADX INFO: renamed from: a */
    public static C3954b m44795a() {
        if (f52150d == null) {
            synchronized (C3954b.class) {
                try {
                    if (f52150d == null) {
                        f52150d = new C3954b(C3944i.m44756g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52150d;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m44796a(C3993c c3993c) {
        JSONObject jSONObjectM45170d = c3993c.m45170d();
        if (jSONObjectM45170d != null && jSONObjectM45170d.length() != 0) {
            return jSONObjectM45170d;
        }
        if (C3944i.m44752d()) {
            c3993c.m45177l();
        }
        if (!c3993c.m45169c()) {
            c3993c.m45176k();
            return null;
        }
        if (!c3993c.m45172f()) {
            c3993c.m45176k();
            return null;
        }
        if (c3993c.m45173g()) {
            c3993c.m45176k();
            return null;
        }
        c3993c.m45171e();
        return c3993c.m45175j();
    }

    /* JADX INFO: renamed from: a */
    private void m44797a(b bVar) {
        C3973h.m44949a(C3979n.m45002a(this.f52153c, bVar.f52174a));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[Catch: all -> 0x0051, PHI: r12
      0x0099: PHI (r12v2 java.io.File) = (r12v3 java.io.File), (r12v4 java.io.File) binds: [B:36:0x00a7, B:32:0x0097] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0051, blocks: (B:14:0x0045, B:16:0x004b, B:20:0x0056, B:23:0x005d, B:27:0x0068, B:29:0x0079, B:35:0x009f, B:39:0x00b3, B:41:0x00b7, B:46:0x00cc, B:64:0x0120, B:58:0x00ff, B:48:0x00d0, B:61:0x010b, B:63:0x0119, B:33:0x0099, B:31:0x0087), top: B:82:0x0045 }] */
    /* JADX INFO: renamed from: a */
    private void m44798a(final b bVar, boolean z2, @Nullable C4018h c4018h) {
        Iterator<a> it;
        JSONObject jSONObjectM44640b;
        JSONObject jSONObjectOptJSONObject;
        final File file;
        CrashType crashType;
        if (bVar.f52175b.isEmpty()) {
            return;
        }
        if (bVar.f52178e == null) {
            bVar.f52178e = bVar.f52177d;
        }
        for (Iterator<a> it2 = bVar.f52175b.iterator(); it2.hasNext(); it2 = it) {
            a next = it2.next();
            try {
                File file2 = next.f52169a;
                CrashType crashType2 = next.f52172d;
                it = it2;
                try {
                    final C3930e c3930eM44794a = m44794a(file2, crashType2, bVar.f52174a, next.f52170b, next.f52171c);
                    if (c3930eM44794a == null || (jSONObjectM44640b = c3930eM44794a.m44640b()) == null || (jSONObjectOptJSONObject = jSONObjectM44640b.optJSONObject("header")) == null) {
                        C3973h.m44949a(file2);
                    } else {
                        if (crashType2 == null) {
                            file = file2;
                            if (new File(file, file2.getName()).exists() || file.getName().split("_").length < 5) {
                                if (C3957e.m44842b(c3930eM44794a.m44635a(), jSONObjectM44640b.toString()).m44888a()) {
                                    C3973h.m44949a(file);
                                }
                            }
                        } else {
                            file = file2;
                        }
                        File fileM44615a = C3927b.m44615a(file);
                        if (fileM44615a.exists()) {
                            try {
                                JSONArray jSONArray = new JSONArray(C3973h.m44956c(fileM44615a));
                                JSONObject jSONObjectOptJSONObject2 = crashType2 == CrashType.LAUNCH ? ((JSONArray) jSONObjectM44640b.opt("data")).optJSONObject(0) : jSONObjectM44640b;
                                if ((z2 || bVar.f52178e == next) && !next.f52173e.contains("ignore")) {
                                    crashType = crashType2;
                                    if (c4018h != null && !c4018h.m45344a(jSONObjectOptJSONObject2.optString("crash_md5", "default"))) {
                                        C3973h.m44949a(next.f52169a);
                                    }
                                } else {
                                    try {
                                        C3926a.m44581a(jSONObjectOptJSONObject2, "filters", C14107tj.SESSION_HISTORY_KEY_AD_ID, String.valueOf(jSONObjectOptJSONObject.opt(C14107tj.SESSION_HISTORY_KEY_AD_ID)));
                                        crashType = crashType2;
                                        try {
                                            C3926a.m44581a(jSONObjectOptJSONObject2, "filters", "has_ignore", String.valueOf(next.f52173e.contains("ignore")));
                                            jSONObjectOptJSONObject.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL);
                                        } catch (Throwable th) {
                                            th = th;
                                            C3915c.m44529a().m44537a("NPTH_CATCH", th);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        crashType = crashType2;
                                    }
                                }
                                C3926a.m44581a(jSONObjectOptJSONObject2, "filters", "start_uuid", bVar.f52174a);
                                C3926a.m44581a(jSONObjectOptJSONObject2, "filters", "leak_threads_count", String.valueOf(bVar.f52180g));
                                C3926a.m44581a(jSONObjectOptJSONObject2, "filters", "crash_thread_name", jSONObjectOptJSONObject2.optString("crash_thread_name", "unknown"));
                                C3982q.m45052a(jSONObjectM44640b);
                                try {
                                    C3927b.m44623a(jSONObjectM44640b, jSONArray, new C3927b.a() { // from class: com.apm.insight.k.b.3
                                        @Override // com.apm.insight.entity.C3927b.a
                                        /* JADX INFO: renamed from: a */
                                        public void mo44456a(JSONObject jSONObject) {
                                            C3957e.m44833a(c3930eM44794a.m44635a(), jSONObject.toString(), new File(file, "logZip"), C3979n.m45002a(C3954b.this.f52153c, bVar.f52174a));
                                        }
                                    });
                                    if (!C3973h.m44949a(file)) {
                                        C3921a.m44544a().m44547a(C3922a.m44549a(file.getAbsolutePath()));
                                    }
                                    AbstractC3955c.m44819a(crashType, jSONObjectM44640b);
                                } catch (Throwable th3) {
                                    th = th3;
                                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                                    C3973h.m44949a(next.f52169a);
                                }
                            } catch (Throwable unused) {
                            }
                        } else {
                            C3973h.m44949a(file);
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                    C3973h.m44949a(next.f52169a);
                }
            } catch (Throwable th5) {
                th = th5;
                it = it2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44800a(File file, b bVar) {
    }

    /* JADX INFO: renamed from: a */
    private void m44801a(HashMap<String, b> map) {
        File[] fileArrListFiles = C3979n.m45020f(this.f52153c).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i3 = 0; i3 < fileArrListFiles.length && i3 < 5; i3++) {
            File file = fileArrListFiles[i3];
            try {
                if (file.isDirectory() && file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    b bVar = map.get(name);
                    if (bVar == null) {
                        bVar = new b(name);
                        map.put(name, bVar);
                    }
                    JSONArray jSONArrayM45189a = C3994d.m45189a(C3979n.m45033l(file), C3979n.m45034m(file));
                    int length = jSONArrayM45189a.length();
                    bVar.f52180g = length;
                    if (length > 0) {
                        try {
                            C3973h.m44943a(C3979n.m45035n(file), jSONArrayM45189a, false);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    C3973h.m44949a(file);
                }
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
                C3973h.m44949a(file);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44802a(HashMap<String, b> map, b bVar) {
        File[] fileArrListFiles = C3979n.m45014d(this.f52153c).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i3 = 0; i3 < fileArrListFiles.length && i3 < 5; i3++) {
            File file = fileArrListFiles[i3];
            try {
                if (file.isDirectory() && file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    b bVar2 = map.get(name);
                    if (bVar2 == null) {
                        bVar2 = new b(name);
                        map.put(name, bVar2);
                    }
                    bVar2.f52176c.add(new a(file, CrashType.NATIVE));
                } else {
                    C3973h.m44949a(file);
                }
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
                C3973h.m44949a(file);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX INFO: renamed from: a */
    private void m44803a(HashMap<String, b> map, b bVar, File file, String str) {
        if (!str.endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
            C3973h.m44949a(file);
            return;
        }
        String[] strArrSplit = str.split("_");
        CrashType crashType = null;
        if (strArrSplit.length < 5) {
            bVar.f52175b.add(new a(file, null));
            return;
        }
        try {
            long j3 = Long.parseLong(strArrSplit[0]);
            long j4 = Long.parseLong(strArrSplit[4]);
            String str2 = strArrSplit[2];
            String str3 = strArrSplit[1];
            str3.hashCode();
            switch (str3) {
                case "launch":
                    crashType = CrashType.LAUNCH;
                    break;
                case "anr":
                    crashType = CrashType.ANR;
                    break;
                case "java":
                    crashType = CrashType.JAVA;
                    break;
            }
            b bVar2 = map.get(str2);
            if (bVar2 == null) {
                bVar2 = new b(str2);
                map.put(str2, bVar2);
            }
            a aVar = new a(file, j3, crashType);
            aVar.f52171c = j4;
            a aVar2 = bVar2.f52177d;
            if ((aVar2 == null || aVar2.f52170b > aVar.f52170b) && crashType != null && crashType != CrashType.ANR && !str.contains("ignore")) {
                bVar2.f52177d = aVar;
            }
            bVar2.f52175b.add(aVar);
        } catch (Throwable unused) {
            bVar.f52175b.add(new a(file, null));
            C3915c.m44529a().m44537a("NPTH_CATCH", new RuntimeException("err format crashTime:" + str));
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m44804a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m44805b(final b bVar, boolean z2, @Nullable C4018h c4018h) {
        boolean z3;
        if (bVar.f52176c.size() <= 1 && bVar.f52176c.isEmpty()) {
            bVar.f52178e = bVar.f52177d;
            return;
        }
        boolean zM45039b = C3980o.m45039b(this.f52153c);
        bVar.f52178e = bVar.f52177d;
        C3993c c3993c = new C3993c(this.f52153c);
        Iterator<a> it = bVar.f52176c.iterator();
        while (it.hasNext()) {
            a next = it.next();
            final File file = next.f52169a;
            try {
                c3993c.m45167a(file);
                JSONObject jSONObjectM44796a = m44796a(c3993c);
                if (jSONObjectM44796a == null || jSONObjectM44796a.length() == 0) {
                    it = it;
                    z3 = zM45039b;
                    c3993c.m45176k();
                    zM45039b = z3;
                    it = it;
                } else {
                    if (jSONObjectM44796a.length() != 0) {
                        if (z2) {
                            it = it;
                            z3 = zM45039b;
                            if (c4018h != null && !c4018h.m45344a("default")) {
                                c3993c.m45176k();
                            }
                        } else {
                            long jOptLong = jSONObjectM44796a.optLong("crash_time");
                            try {
                                a aVar = bVar.f52178e;
                                if (aVar == null) {
                                    bVar.f52178e = next;
                                    bVar.f52179f = true;
                                    if (c4018h == null || c4018h.m45344a("default")) {
                                        it = it;
                                        z3 = zM45039b;
                                    } else {
                                        c3993c.m45176k();
                                    }
                                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                                    C3973h.m44949a(file);
                                } else {
                                    it = it;
                                    try {
                                        if (bVar.f52179f) {
                                            z3 = zM45039b;
                                        } else {
                                            z3 = zM45039b;
                                            try {
                                                if (jOptLong < aVar.f52170b) {
                                                    bVar.f52178e = next;
                                                    if (c4018h == null || c4018h.m45344a("default")) {
                                                        if (!m44804a(file)) {
                                                            m44800a(file, bVar);
                                                        }
                                                        bVar.f52179f = true;
                                                    } else {
                                                        c3993c.m45176k();
                                                        zM45039b = z3;
                                                        it = it;
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        }
                                        C3926a.m44581a(jSONObjectM44796a, "filters", C14107tj.SESSION_HISTORY_KEY_AD_ID, String.valueOf(jSONObjectM44796a.optJSONObject("header").opt(C14107tj.SESSION_HISTORY_KEY_AD_ID)));
                                        jSONObjectM44796a.optJSONObject("header").put(C14107tj.SESSION_HISTORY_KEY_AD_ID, IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z3 = zM45039b;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                z3 = zM45039b;
                            }
                        }
                        try {
                            C3926a.m44581a(jSONObjectM44796a, "filters", "start_uuid", bVar.f52174a);
                            C3926a.m44581a(jSONObjectM44796a, "filters", "crash_thread_name", jSONObjectM44796a.optString("crash_thread_name", "unknown"));
                            if (z3) {
                                AbstractC3955c.a aVar2 = new AbstractC3955c.a(jSONObjectM44796a, CrashType.NATIVE);
                                C3927b.m44623a(jSONObjectM44796a, C3927b.m44620a(aVar2.m44823c(), aVar2.m44821a(), C4029s.m45427a().m45440b(aVar2.m44822b() == -1 ? System.currentTimeMillis() : aVar2.m44822b())), new C3927b.a() { // from class: com.apm.insight.k.b.4
                                    @Override // com.apm.insight.entity.C3927b.a
                                    /* JADX INFO: renamed from: a */
                                    public void mo44456a(JSONObject jSONObject) {
                                        C3956d.m44824a().m44828a(jSONObject, file, C3979n.m45002a(C3954b.this.f52153c, bVar.f52174a));
                                    }
                                });
                                if (!c3993c.m45176k()) {
                                    c3993c.m45174h();
                                }
                            }
                            AbstractC3955c.m44819a(CrashType.NATIVE, jSONObjectM44796a);
                        } catch (Throwable th4) {
                            th = th4;
                            C3915c.m44529a().m44537a("NPTH_CATCH", th);
                            C3973h.m44949a(file);
                        }
                    } else {
                        it = it;
                        z3 = zM45039b;
                    }
                    zM45039b = z3;
                    it = it;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m44807b(HashMap<String, b> map, b bVar) {
        File[] fileArrListFiles = C3979n.m45001a(this.f52153c).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        Arrays.sort(fileArrListFiles, Collections.reverseOrder());
        for (File file : fileArrListFiles) {
            try {
                if (C3921a.m44544a().m44548a(file.getAbsolutePath())) {
                    C3973h.m44949a(file);
                } else if (!C3973h.m44964g(file) && !C3935a.m44667a().m44687b(file.getName())) {
                    if (file.isFile()) {
                        C3973h.m44949a(file);
                    } else {
                        m44803a(map, bVar, file, file.getName());
                    }
                }
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m44809c(HashMap<String, b> map, b bVar) {
        C3973h.m44949a(C3979n.m45006b(this.f52153c));
    }

    /* JADX INFO: renamed from: d */
    private void m44810d() throws Throwable {
        if (this.f52155f != null) {
            return;
        }
        this.f52155f = new b("old_uuid");
        HashMap<String, b> map = new HashMap<>();
        this.f52156g = map;
        m44801a(map);
        m44807b(this.f52156g, this.f52155f);
        m44809c(this.f52156g, this.f52155f);
        m44802a(this.f52156g, this.f52155f);
        m44805b(this.f52155f, true, null);
        m44798a(this.f52155f, true, null);
        this.f52155f = null;
        if (this.f52156g.isEmpty()) {
            m44812f();
        } else {
            m44813g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m44811e() throws Throwable {
        if (this.f52157h || this.f52156g == null) {
            return;
        }
        if (!C3980o.m45039b(this.f52153c)) {
            m44812f();
        }
        boolean zM44814h = m44814h();
        C4018h c4018h = new C4018h(this.f52153c);
        Iterator<b> it = this.f52156g.values().iterator();
        while (it.hasNext()) {
            m44805b(it.next(), zM44814h, c4018h);
        }
        Iterator<b> it2 = this.f52156g.values().iterator();
        while (it2.hasNext()) {
            m44798a(it2.next(), zM44814h, c4018h);
        }
        Iterator<b> it3 = this.f52156g.values().iterator();
        while (it3.hasNext()) {
            m44797a(it3.next());
        }
        c4018h.m45343a();
        C4012b.m45303a();
        m44812f();
    }

    /* JADX INFO: renamed from: f */
    private void m44812f() {
        this.f52157h = true;
        this.f52156g = null;
        NativeImpl.m45137i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m44813g() throws Throwable {
        if (this.f52157h) {
            return;
        }
        if (!C3980o.m45039b(this.f52153c) || (System.currentTimeMillis() - C3944i.m44759j() <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS && C3944i.m44758i().isApmExists() && !Npth.hasCrash())) {
            C4026p.m45415b().m45467a(this.f52158i, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } else {
            m44811e();
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m44814h() {
        if (this.f52154e == -1) {
            if (C3999a.m45212b() && C3999a.m45219g()) {
                this.f52154e = 1;
            } else {
                this.f52154e = 0;
            }
        }
        return this.f52154e == 1;
    }

    /* JADX INFO: renamed from: i */
    private void m44815i() {
        File[] fileArrListFiles = C3979n.m45028i(this.f52153c).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (int i3 = 0; i3 < fileArrListFiles.length && i3 < 5; i3++) {
            File file = fileArrListFiles[i3];
            if (file.getName().endsWith(".atmp")) {
                C3899a.m44421a().m44423a(file.getAbsolutePath());
            } else {
                try {
                    C3930e c3930eM44961e = C3973h.m44961e(file.getAbsolutePath());
                    if (c3930eM44961e != null) {
                        if (c3930eM44961e.m44640b() != null) {
                            c3930eM44961e.m44640b().put("upload_scene", "launch_scan");
                        }
                        if (C3957e.m44838a(C3957e.m44850d(), c3930eM44961e.m44646e(), c3930eM44961e.m44644d(), c3930eM44961e.m44648f(), c3930eM44961e.m44649g())) {
                            C3973h.m44949a(file);
                            C3973h.m44950a(c3930eM44961e.m44642c());
                        }
                    } else {
                        C3973h.m44949a(file);
                    }
                } catch (Throwable th) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44816a(boolean z2) throws Throwable {
        if (!Npth.isStopUpload() && z2) {
            m44810d();
            m44815i();
            C3916a.m44531a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m44817b() {
        try {
            if (!this.f52157h && C3966a.m44901b(C3944i.m44756g())) {
                C4026p.m45415b().m45466a(this.f52159j);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m44818c() {
        return this.f52157h;
    }
}
