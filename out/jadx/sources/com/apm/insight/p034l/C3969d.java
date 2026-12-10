package com.apm.insight.p034l;

import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.p033k.C3957e;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.apm.insight.l.d */
/* JADX INFO: loaded from: classes13.dex */
public class C3969d {

    /* JADX INFO: renamed from: a */
    private static boolean f52243a = false;

    /* JADX INFO: renamed from: b */
    private static int f52244b = -1;

    /* JADX INFO: renamed from: c */
    private static final Pattern f52245c = Pattern.compile("^0-([\\d]+)$");

    /* JADX INFO: renamed from: a */
    public static String m44914a() {
        return m44916b("ro.build.version.emui");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44915a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = m44914a();
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("emotionui")) {
            return m44917b();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static String m44916b(String str) {
        BufferedReader bufferedReader;
        String line = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                line = bufferedReader.readLine();
                bufferedReader.close();
                C3975j.m44967a(bufferedReader);
                return line;
            } catch (Throwable unused) {
                C3975j.m44967a(bufferedReader);
                return line;
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44917b() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2) || !str2.toLowerCase(Locale.getDefault()).startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m44918c(String str) {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        int iM44920d = m44920d(line);
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused) {
                        }
                        return iM44920d;
                    }
                    bufferedReader2.close();
                } catch (Throwable unused2) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader == null) {
                        return -1;
                    }
                    bufferedReader.close();
                }
            } catch (Throwable unused3) {
            }
            return -1;
        } catch (IOException unused4) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m44919c() {
        if (!f52243a) {
            try {
                Class.forName("miui.os.Build");
                C3957e.f52190a = true;
                f52243a = true;
                return true;
            } catch (Exception unused) {
                f52243a = true;
            }
        }
        return C3957e.f52190a;
    }

    /* JADX INFO: renamed from: d */
    private static int m44920d(String str) {
        Matcher matcher = f52245c.matcher(str);
        if (matcher.matches()) {
            try {
                return Integer.parseInt(matcher.group(1)) + 1;
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m44921d() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* JADX INFO: renamed from: e */
    public static int m44922e() {
        int i3 = f52244b;
        if (i3 > 0) {
            return i3;
        }
        int iM44918c = m44918c("/sys/devices/system/cpu/possible");
        if (iM44918c <= 0) {
            iM44918c = m44918c("/sys/devices/system/cpu/present");
        }
        if (iM44918c <= 0) {
            iM44918c = m44923e("/sys/devices/system/cpu/");
        }
        if (iM44918c <= 0) {
            iM44918c = Runtime.getRuntime().availableProcessors();
        }
        if (iM44918c <= 0) {
            iM44918c = 1;
        }
        f52244b = iM44918c;
        return iM44918c;
    }

    /* JADX INFO: renamed from: e */
    private static int m44923e(String str) {
        try {
            File[] fileArrListFiles = new File(str).listFiles(new FilenameFilter() { // from class: com.apm.insight.l.d.1

                /* JADX INFO: renamed from: a */
                private final Pattern f52246a = Pattern.compile("^cpu[\\d]+$");

                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return this.f52246a.matcher(str2).matches();
                }
            });
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return -1;
            }
            return fileArrListFiles.length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
