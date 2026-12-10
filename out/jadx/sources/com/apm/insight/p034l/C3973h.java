package com.apm.insight.p034l;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.C3930e;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p029g.C3938d;
import com.apm.insight.p033k.C3957e;
import com.json.C14107tj;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.l.h */
/* JADX INFO: loaded from: classes7.dex */
public class C3973h {
    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX INFO: renamed from: a */
    public static C3926a m44932a(File file, boolean z2) {
        String strM44938a;
        String string;
        String str;
        String str2;
        C3926a c3926a = new C3926a();
        String str3 = "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n";
        if (file.exists()) {
            try {
                strM44938a = m44938a(file.getAbsolutePath(), "\n");
            } catch (IOException unused) {
                strM44938a = null;
            }
            if (TextUtils.isEmpty(strM44938a)) {
                if (z2) {
                    str3 = "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n";
                }
                str2 = null;
                str = null;
            } else {
                String[] strArrSplit = strM44938a.split("\n");
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                boolean z3 = false;
                boolean z4 = false;
                for (String str4 : strArrSplit) {
                    if (!z3 && str4.startsWith("stack:")) {
                        z3 = true;
                    } else if (!z4 && str4.startsWith("err:")) {
                        z4 = true;
                    } else if (z4) {
                        sb2.append(str4);
                        sb2.append("\n");
                    } else if (z3) {
                        sb.append(str4);
                        sb.append("\n");
                    } else {
                        arrayList.add(str4);
                    }
                }
                String str5 = arrayList.size() >= 1 ? (String) arrayList.get(0) : null;
                String str6 = arrayList.size() >= 2 ? (String) arrayList.get(1) : null;
                String str7 = arrayList.size() >= 3 ? (String) arrayList.get(2) : null;
                String str8 = arrayList.size() >= 4 ? (String) arrayList.get(3) : null;
                if (z3 && sb.length() > 0) {
                    string = sb.toString();
                } else if (str7 != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str7);
                    sb3.append("\nCaused by: ");
                    sb3.append(z2 ? "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n" : "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n");
                    string = sb3.toString();
                } else if (str6 != null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str6);
                    sb4.append("\nCaused by: ");
                    sb4.append(z2 ? "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n" : "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n");
                    string = sb4.toString();
                } else {
                    string = z2 ? "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n" : "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n";
                }
                if (z4 && sb2.length() > 0) {
                    string = string + "\nCaused by: InvalidStack.CrashWhenWriteStack: Npth error when dumpping the stack:\n" + ((Object) sb2);
                }
                str3 = string;
                str = str5;
                str2 = str8;
            }
        } else {
            if (z2) {
                str3 = "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n";
            }
            str2 = null;
            str = null;
        }
        c3926a.m44599a("data", (Object) str3);
        c3926a.m44599a("process_name", (Object) str);
        c3926a.m44599a("crash_thread_name", (Object) str2);
        c3926a.m44599a("isOOM", Boolean.valueOf(z2));
        return c3926a;
    }

    /* JADX INFO: renamed from: a */
    public static C3930e m44933a(File file, CrashType crashType) {
        C3926a c3926aM44959d = m44959d(file);
        String name = file.getName();
        String strSubstring = name.substring(name.lastIndexOf(95) + 1);
        JSONObject jSONObjectOptJSONObject = c3926aM44959d.m44613h().optJSONObject("header");
        if (jSONObjectOptJSONObject.optString("unique_key", null) == null) {
            try {
                jSONObjectOptJSONObject.put("unique_key", "android_" + C3944i.m44749c().m45455a() + "_" + strSubstring + "_" + CrashType.LAUNCH);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        C3930e c3930e = new C3930e();
        c3930e.m44636a(crashType == CrashType.LAUNCH ? C3957e.m44852e() : C3957e.m44848c());
        c3930e.m44638a(c3926aM44959d.m44613h());
        c3930e.m44639a(C3957e.m44837a());
        return c3930e;
    }

    /* JADX INFO: renamed from: a */
    public static String m44934a(File file, String str) {
        return m44935a(file, str, -1L);
    }

    /* JADX INFO: renamed from: a */
    public static String m44935a(File file, String str, long j3) throws Throwable {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            if (j3 > 0) {
                try {
                    bufferedReader2.skip(j3);
                    bufferedReader2.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    C3975j.m44967a(bufferedReader);
                    throw th;
                }
            }
            while (true) {
                String line = bufferedReader2.readLine();
                if (line == null) {
                    C3975j.m44967a(bufferedReader2);
                    return sb.toString();
                }
                if (sb.length() != 0 && str != null) {
                    sb.append(str);
                }
                sb.append(line);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m44936a(File file, String str, String str2, JSONObject jSONObject, String str3, boolean z2) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", str2);
            jSONObject2.put("body", jSONObject);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject2.put("dump_file", str3);
            jSONObject2.put("encrypt", z2);
            m44944a(file2, jSONObject2, false);
        } catch (IOException e3) {
            e = e3;
            e.printStackTrace();
        } catch (JSONException e4) {
            e = e4;
            e.printStackTrace();
        }
        return file2.getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    public static String m44937a(File file, String str, String str2, JSONObject jSONObject, boolean z2) {
        return m44936a(file, str, str2, jSONObject, null, z2);
    }

    /* JADX INFO: renamed from: a */
    public static String m44938a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m44934a(new File(str), str2);
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m44939a(@NonNull File file, long j3) throws Throwable {
        JSONArray jSONArray = new JSONArray();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            if (j3 > 0) {
                try {
                    bufferedReader2.skip(j3);
                    bufferedReader2.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    C3975j.m44967a(bufferedReader);
                    throw th;
                }
            }
            while (true) {
                String line = bufferedReader2.readLine();
                if (line == null) {
                    C3975j.m44967a(bufferedReader2);
                    return jSONArray;
                }
                jSONArray.put(line);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44940a(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file == null || file2 == null) {
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            file2.getParentFile().mkdirs();
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[Segment.SIZE];
                    while (true) {
                        int i3 = fileInputStream2.read(bArr);
                        if (i3 <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i3);
                        }
                    }
                    C3975j.m44967a(fileInputStream2);
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    try {
                        e.printStackTrace();
                        C3975j.m44967a(fileInputStream);
                    } catch (Throwable th) {
                        th = th;
                        C3975j.m44967a(fileInputStream);
                        C3975j.m44967a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    C3975j.m44967a(fileInputStream);
                    C3975j.m44967a(fileOutputStream);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e5) {
            e = e5;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        C3975j.m44967a(fileOutputStream);
    }

    /* JADX INFO: renamed from: a */
    public static void m44941a(@NonNull File file, @NonNull String str, boolean z2) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file, z2);
            try {
                fileOutputStream2.write(str.getBytes());
                fileOutputStream2.flush();
                C3975j.m44967a(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                C3975j.m44967a(fileOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static void m44942a(File file, Map<String, String> map) throws Throwable {
        if (map == null || map.isEmpty()) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                Properties properties = new Properties();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        properties.setProperty(entry.getKey(), entry.getValue());
                    }
                    properties.store(fileOutputStream2, "no");
                    C3975j.m44967a(fileOutputStream2);
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    C3981p.m45048b((Throwable) e);
                    C3975j.m44967a(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    C3975j.m44967a(fileOutputStream);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44943a(@NonNull File file, @NonNull JSONArray jSONArray, boolean z2) {
        if (jSONArray == null) {
            return;
        }
        file.getParentFile().mkdirs();
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
            try {
                C3977l.m44983a(jSONArray, bufferedWriter2);
                C3975j.m44967a(bufferedWriter2);
            } catch (Throwable unused) {
                bufferedWriter = bufferedWriter2;
                C3975j.m44967a(bufferedWriter);
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44944a(@NonNull File file, @NonNull JSONObject jSONObject, boolean z2) {
        if (jSONObject == null) {
            return;
        }
        file.getParentFile().mkdirs();
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
            try {
                C3977l.m44985a(jSONObject, bufferedWriter2);
                C3975j.m44967a(bufferedWriter2);
            } catch (Throwable unused) {
                bufferedWriter = bufferedWriter2;
                C3975j.m44967a(bufferedWriter);
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44945a(OutputStream outputStream, File... fileArr) throws Throwable {
        ZipOutputStream zipOutputStream = null;
        try {
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(outputStream);
            try {
                zipOutputStream2.putNextEntry(new ZipEntry(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH));
                for (File file : fileArr) {
                    m44947a(zipOutputStream2, file);
                }
                C3975j.m44967a(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                C3975j.m44967a(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m44946a(String str, File file) throws Throwable {
        ZipOutputStream zipOutputStream = null;
        try {
            new File(str).getParentFile().mkdirs();
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(new FileOutputStream(str));
            try {
                m44948a(zipOutputStream2, file, "");
                C3975j.m44967a(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                C3975j.m44967a(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m44947a(ZipOutputStream zipOutputStream, File file) throws Throwable {
        if (file == null || !file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.isDirectory() ? file.listFiles() : new File[]{file};
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            m44948a(zipOutputStream, file2, file2.getName());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m44948a(ZipOutputStream zipOutputStream, File file, String str) throws Throwable {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            zipOutputStream.putNextEntry(new ZipEntry(str + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH));
            String str2 = str.length() == 0 ? "" : str + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
            for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                m44948a(zipOutputStream, fileArrListFiles[i3], str2 + fileArrListFiles[i3].getName());
            }
            return;
        }
        zipOutputStream.putNextEntry(new ZipEntry(str));
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i4 = fileInputStream2.read(bArr);
                    if (-1 == i4) {
                        C3975j.m44967a(fileInputStream2);
                        return;
                    }
                    zipOutputStream.write(bArr, 0, i4);
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                C3975j.m44967a(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44949a(@NonNull File file) {
        boolean zM44949a;
        boolean z2 = true;
        if (!file.exists()) {
            return true;
        }
        if (!file.canWrite()) {
            return false;
        }
        if (file.isFile()) {
            return file.delete();
        }
        if (!file.isDirectory()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        for (int i3 = 0; fileArrListFiles != null && i3 < fileArrListFiles.length; i3++) {
            if (fileArrListFiles[i3].isFile()) {
                if (fileArrListFiles[i3].canWrite()) {
                    zM44949a = fileArrListFiles[i3].delete();
                } else {
                    z2 = false;
                }
            } else {
                zM44949a = m44949a(fileArrListFiles[i3]);
            }
            z2 &= zM44949a;
        }
        return z2 & file.delete();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44950a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m44949a(new File(str));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44951a(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray m44952b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m44939a(new File(str), -1L);
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray m44953b(String str, String str2) {
        JSONArray jSONArray = new JSONArray();
        if (str != null && str2 != null) {
            for (String str3 : str.split(str2)) {
                jSONArray.put(str3);
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public static void m44954b(@NonNull File file, @NonNull JSONObject jSONObject, boolean z2) {
        if (jSONObject == null) {
            return;
        }
        file.getParentFile().mkdirs();
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
            try {
                C3977l.m44985a(jSONObject, bufferedWriter2);
                C3975j.m44967a(bufferedWriter2);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                try {
                    try {
                        jSONObject.put("err_write", th.toString());
                        C3926a.m44581a(jSONObject, "filters", "err_write", th.getLocalizedMessage());
                    } finally {
                        C3975j.m44967a(bufferedWriter);
                    }
                } catch (JSONException unused) {
                }
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44955b(File file) {
        String[] list = file.list();
        return list == null || list.length == 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m44956c(File file) {
        return m44934a(file, "\n");
    }

    /* JADX INFO: renamed from: c */
    public static String m44957c(String str) {
        return m44938a(str, "\n");
    }

    /* JADX INFO: renamed from: c */
    public static void m44958c(String str, String str2) throws Throwable {
        m44946a(str2, new File(str));
    }

    /* JADX INFO: renamed from: d */
    public static C3926a m44959d(File file) {
        C3926a c3926aM44932a = m44932a(new File(file, "logEventStack"), file.getName().contains("oom"));
        boolean z2 = false;
        for (int i3 = 0; i3 < C3938d.m44693a(); i3++) {
            File fileM45004a = C3979n.m45004a(file, "." + i3);
            if (fileM45004a.exists()) {
                try {
                    c3926aM44932a.m44607c(new JSONObject(m44957c(fileM45004a.getAbsolutePath())));
                    z2 = true;
                } catch (Throwable unused) {
                }
            }
        }
        c3926aM44932a.m44594a("crash_type", z2 ? "step" : "simple");
        JSONObject jSONObjectOptJSONObject = c3926aM44932a.m44613h().optJSONObject("header");
        JSONObject jSONObjectM44578f = Header.m44556a(C3944i.m44756g(), c3926aM44932a.m44613h().optLong("crash_time", 0L)).m44578f();
        if (jSONObjectOptJSONObject == null) {
            c3926aM44932a.m44598a(jSONObjectM44578f);
        } else {
            C3976k.m44974a(jSONObjectOptJSONObject, jSONObjectM44578f);
        }
        return c3926aM44932a;
    }

    /* JADX INFO: renamed from: d */
    public static C3930e m44960d(String str) {
        try {
            String strM44957c = m44957c(str);
            if (strM44957c == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM44957c);
            C3930e c3930e = new C3930e();
            c3930e.m44636a(jSONObject.optString("url"));
            c3930e.m44638a(jSONObject.optJSONObject("body"));
            c3930e.m44641b(jSONObject.optString("dump_file"));
            c3930e.m44639a(jSONObject.optBoolean("encrypt", false));
            return c3930e;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C3930e m44961e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(m44957c(str));
            C3930e c3930e = new C3930e();
            c3930e.m44645d(jSONObject.optString(C14107tj.SESSION_HISTORY_KEY_AD_ID));
            c3930e.m44643c(jSONObject.optString("did"));
            c3930e.m44647e(jSONObject.optString("processName"));
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("alogFiles");
            if (jSONArrayOptJSONArray != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i3));
                }
                c3930e.m44637a(arrayList);
            }
            return c3930e;
        } catch (IOException e3) {
            e = e3;
            e.printStackTrace();
            return null;
        } catch (JSONException e4) {
            e = e4;
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static Map<String, String> m44962e(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            Properties properties = new Properties();
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    properties.load(fileInputStream);
                    Set<String> setStringPropertyNames = properties.stringPropertyNames();
                    HashMap map = new HashMap();
                    for (String str : setStringPropertyNames) {
                        map.put(str, properties.getProperty(str));
                    }
                    C3975j.m44967a(fileInputStream);
                    return map;
                } catch (IOException e3) {
                    e = e3;
                    C3981p.m45048b((Throwable) e);
                    C3975j.m44967a(fileInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                C3975j.m44967a(fileInputStream2);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            C3975j.m44967a(fileInputStream2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m44963f(File file) {
        File file2 = new File(file, "lock");
        try {
            file2.createNewFile();
            NativeImpl.m45123c(file2.getAbsolutePath());
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m44964g(File file) {
        if (!file.isFile()) {
            file = new File(file, "lock");
        }
        if (!file.exists()) {
            return false;
        }
        try {
            int iM45123c = NativeImpl.m45123c(file.getAbsolutePath());
            if (iM45123c > 0) {
                NativeImpl.m45110a(iM45123c);
                return false;
            }
            if (iM45123c < 0) {
                return true;
            }
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
        return false;
    }
}
