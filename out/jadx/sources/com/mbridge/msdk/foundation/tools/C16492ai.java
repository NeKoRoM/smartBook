package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p255b.C16400d;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import java.io.File;
import java.util.UUID;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ai */
/* JADX INFO: loaded from: classes10.dex */
public final class C16492ai {

    /* JADX INFO: renamed from: a */
    public static char[] f123533a = {'P', 'a', 'c', 'k', 'a', 'g', 'e', 'M', 'a', 'n', 'a', 'g', 'e', 'r'};

    /* JADX INFO: renamed from: b */
    static String f123534b = "";

    /* JADX INFO: renamed from: c */
    static boolean f123535c = false;

    /* JADX INFO: renamed from: d */
    private static int f123536d = -1;

    /* JADX INFO: renamed from: e */
    private static int f123537e = -1;

    /* JADX INFO: renamed from: f */
    private static boolean f123538f = false;

    /* JADX INFO: renamed from: g */
    private static int f123539g = -1;

    /* JADX INFO: renamed from: h */
    private static int f123540h = -1;

    /* JADX INFO: renamed from: a */
    public static int m112991a() {
        try {
            Context contextM111984c = C16315c.m112030m().m111984c();
            long jLongValue = ((Long) C16497an.m113093a(contextM111984c, "freeExternalSize", 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 1800000 || f123537e == -1) {
                f123537e = Long.valueOf((m112996c() / 1000) / 1000).intValue();
                C16497an.m113094b(contextM111984c, "freeExternalSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            C16489af.m112968b("SameSDCardTool", th.getMessage(), th);
        }
        return f123537e;
    }

    /* JADX INFO: renamed from: a */
    private static File m112992a(File file) {
        File file2 = new File(file, UUID.randomUUID() + "");
        if (file2.exists()) {
            file2.delete();
        }
        if (!file2.mkdirs()) {
            return null;
        }
        file2.delete();
        return file.getAbsoluteFile();
    }

    /* JADX INFO: renamed from: a */
    public static void m112993a(Context context) {
        if (context == null || f123538f) {
            return;
        }
        try {
            try {
                f123534b = context.getFilesDir().getAbsolutePath() + File.separator;
                f123535c = false;
                m112995b(context);
            } catch (Exception unused) {
                f123534b = context.getFilesDir().getAbsolutePath() + File.separator;
                m112995b(context);
            }
        } catch (Exception unused2) {
        }
        f123538f = true;
    }

    /* JADX INFO: renamed from: b */
    public static int m112994b() {
        if (f123540h == -1) {
            try {
                f123540h = new Long((m112999e() / 1000) / 1000).intValue();
            } catch (Throwable th) {
                C16489af.m112968b("SameSDCardTool", th.getMessage(), th);
            }
        }
        return f123540h;
    }

    /* JADX INFO: renamed from: b */
    private static void m112995b(Context context) {
        C16401e.m112504a(new C16400d(m112997c(context)));
        C16401e.m112502a().m112507b();
    }

    /* JADX INFO: renamed from: c */
    private static long m112996c() {
        if (m112998d()) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005f A[PHI: r1
      0x005f: PHI (r1v3 java.io.File) = (r1v2 java.io.File), (r1v5 java.io.File) binds: [B:11:0x0017, B:15:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    private static String m112997c(Context context) {
        File fileM112992a;
        File absoluteFile;
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            fileM112992a = externalFilesDir != null ? m112992a(externalFilesDir) : null;
        } catch (Throwable th) {
            C16489af.m112968b("common-exception", "hasSDCard is failed", th);
        }
        if (f123535c) {
            if (fileM112992a == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(Environment.getExternalStorageDirectory().getPath());
                String str = File.separator;
                sb.append(str);
                sb.append(C14170v8.f103965d);
                sb.append(str);
                sb.append("data");
                sb.append(str);
                sb.append(context.getPackageName());
                fileM112992a = m112992a(new File(sb.toString()));
            }
            absoluteFile = m112996c() > 31457280 ? fileM112992a : null;
        }
        if (absoluteFile == null || !absoluteFile.exists()) {
            absoluteFile = context.getFilesDir().getAbsoluteFile();
        }
        return absoluteFile.getAbsolutePath();
    }

    /* JADX INFO: renamed from: d */
    private static boolean m112998d() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Exception unused) {
            C16489af.m112967b("", "hasSDCard is failed");
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private static long m112999e() {
        if (m112998d()) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return 0L;
    }
}
