package com.json.sdk.utils;

import android.content.Context;
import android.os.Build;
import com.json.C13439el;
import com.json.C13564hs;
import com.json.C13582i9;
import com.json.C14170v8;
import com.json.C14325zf;
import com.json.InterfaceC13358ce;
import com.json.mediationsdk.logger.IronLog;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public class IronSourceStorageUtils {

    /* JADX INFO: renamed from: a */
    private static final String f103557a = "supersonicads";

    /* JADX INFO: renamed from: b */
    private static C13564hs f103558b;

    /* JADX INFO: renamed from: c */
    private static boolean f103559c;

    /* JADX INFO: renamed from: a */
    private static void m98215a(Context context) {
        C13564hs c13564hs = f103558b;
        if (c13564hs != null && c13564hs.m95267b()) {
            deleteCacheDirectories(context);
        }
        C13564hs c13564hs2 = f103558b;
        if (c13564hs2 == null || !c13564hs2.m95268c()) {
            return;
        }
        deleteFilesDirectories(context);
    }

    /* JADX INFO: renamed from: a */
    private static void m98216a(File file) {
        if (file != null) {
            deleteFolder(m98219b(file).getPath());
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m98217a() {
        C13564hs c13564hs;
        return Build.VERSION.SDK_INT > 29 && (c13564hs = f103558b) != null && c13564hs.m95266a();
    }

    /* JADX INFO: renamed from: b */
    private static File m98218b(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        C13564hs c13564hs = f103558b;
        return (c13564hs == null || !c13564hs.m95269d()) ? interfaceC13358ceMo94422f.mo93954t(context) : interfaceC13358ceMo94422f.mo93924e(context);
    }

    /* JADX INFO: renamed from: b */
    private static File m98219b(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append(file.getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(f103557a);
        sb.append(str);
        return new File(sb.toString());
    }

    public static String buildAbsolutePathToDirInCache(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + File.separator + str2;
    }

    public static JSONObject buildFilesMap(String str, String str2) {
        String name;
        File file = new File(str, str2);
        JSONObject jSONObject = new JSONObject();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    Object objM98221c = m98221c(file2);
                    if (objM98221c instanceof JSONArray) {
                        name = "files";
                    } else {
                        if (objM98221c instanceof JSONObject) {
                            name = file2.getName();
                        }
                    }
                    jSONObject.put(name, m98221c(file2));
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
            }
        }
        return jSONObject;
    }

    public static JSONObject buildFilesMapOfDirectory(C14325zf c14325zf, JSONObject jSONObject) throws Exception {
        String name;
        JSONObject jSONObjectBuildFilesMapOfDirectory;
        if (c14325zf == null || !c14325zf.isDirectory()) {
            return new JSONObject();
        }
        File[] fileArrListFiles = c14325zf.listFiles();
        if (fileArrListFiles == null) {
            return new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        for (File file : fileArrListFiles) {
            C14325zf c14325zf2 = new C14325zf(file.getPath());
            if (c14325zf2.isFile()) {
                name = c14325zf2.getName();
                jSONObjectBuildFilesMapOfDirectory = c14325zf2.m99142a();
                if (jSONObject.has(name)) {
                    jSONObjectBuildFilesMapOfDirectory = SDKUtils.mergeJSONObjects(jSONObjectBuildFilesMapOfDirectory, jSONObject.getJSONObject(name));
                }
            } else {
                if (c14325zf2.isDirectory()) {
                    name = c14325zf2.getName();
                    jSONObjectBuildFilesMapOfDirectory = buildFilesMapOfDirectory(c14325zf2, jSONObject);
                }
            }
            jSONObject2.put(name, jSONObjectBuildFilesMapOfDirectory);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: c */
    private static File m98220c(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        C13564hs c13564hs = f103558b;
        return (c13564hs == null || !c13564hs.m95269d()) ? interfaceC13358ceMo94422f.mo93956v(context) : interfaceC13358ceMo94422f.mo93937k(context);
    }

    /* JADX INFO: renamed from: c */
    private static Object m98221c(File file) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (file.isFile()) {
                jSONArray.put(file.getName());
                return jSONArray;
            }
            for (File file2 : file.listFiles()) {
                if (file2.isDirectory()) {
                    jSONObject.put(file2.getName(), m98221c(file2));
                } else {
                    jSONArray.put(file2.getName());
                    jSONObject.put("files", jSONArray);
                }
            }
            return jSONObject;
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    public static void deleteCacheDirectories(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        m98216a(interfaceC13358ceMo94422f.mo93924e(context));
        m98216a(interfaceC13358ceMo94422f.mo93937k(context));
    }

    public static synchronized boolean deleteFile(C14325zf c14325zf) {
        if (!c14325zf.exists()) {
            return false;
        }
        return c14325zf.delete();
    }

    public static void deleteFilesDirectories(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        m98216a(interfaceC13358ceMo94422f.mo93954t(context));
        m98216a(interfaceC13358ceMo94422f.mo93956v(context));
    }

    public static synchronized boolean deleteFolder(String str) {
        File file;
        file = new File(str);
        return deleteFolderContentRecursive(file) && file.delete();
    }

    public static boolean deleteFolderContentRecursive(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zDeleteFolderContentRecursive = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zDeleteFolderContentRecursive &= deleteFolderContentRecursive(file2);
                }
                if (!file2.delete()) {
                    zDeleteFolderContentRecursive = false;
                }
            }
        }
        return zDeleteFolderContentRecursive;
    }

    public static void ensurePathSafety(File file, String str) throws Exception {
        C13564hs c13564hs = f103558b;
        if (c13564hs == null || !c13564hs.m95270e()) {
            String canonicalPath = new File(str).getCanonicalPath();
            String canonicalPath2 = file.getCanonicalPath();
            if (canonicalPath2.startsWith(canonicalPath)) {
                return;
            }
            throw new Exception(C14170v8.c.f104037u + canonicalPath2);
        }
    }

    public static String getCachedFilesMap(String str, String str2) {
        JSONObject jSONObjectBuildFilesMap = buildFilesMap(str, str2);
        try {
            jSONObjectBuildFilesMap.put("path", str2);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObjectBuildFilesMap.toString();
    }

    public static String getDiskCacheDirPath(Context context) {
        File fileM98218b;
        if (!m98217a() || !SDKUtils.isExternalStorageAvailable() || (fileM98218b = m98218b(context)) == null || !fileM98218b.canWrite()) {
            return m98220c(context).getPath();
        }
        f103559c = true;
        return fileM98218b.getPath();
    }

    public static ArrayList<C14325zf> getFilesInFolderRecursive(C14325zf c14325zf) {
        if (c14325zf == null || !c14325zf.isDirectory()) {
            return new ArrayList<>();
        }
        ArrayList<C14325zf> arrayList = new ArrayList<>();
        File[] fileArrListFiles = c14325zf.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                C14325zf c14325zf2 = new C14325zf(file.getPath());
                if (c14325zf2.isDirectory()) {
                    arrayList.addAll(getFilesInFolderRecursive(c14325zf2));
                }
                if (c14325zf2.isFile()) {
                    arrayList.add(c14325zf2);
                }
            }
        }
        return arrayList;
    }

    public static String getNetworkStorageDir(Context context) {
        File fileM98219b = m98219b(new File(getDiskCacheDirPath(context)));
        if (!fileM98219b.exists()) {
            fileM98219b.mkdir();
        }
        return fileM98219b.getPath();
    }

    public static long getTotalSizeOfDir(C14325zf c14325zf) {
        long totalSizeOfDir;
        long j3 = 0;
        if (c14325zf != null && c14325zf.isDirectory()) {
            File[] fileArrListFiles = c14325zf.listFiles();
            if (fileArrListFiles == null) {
                return 0L;
            }
            for (File file : fileArrListFiles) {
                C14325zf c14325zf2 = new C14325zf(file.getPath());
                if (c14325zf2.isFile()) {
                    totalSizeOfDir = c14325zf2.length();
                } else {
                    if (c14325zf2.isDirectory()) {
                        totalSizeOfDir = getTotalSizeOfDir(c14325zf2);
                    }
                }
                j3 += totalSizeOfDir;
            }
        }
        return j3;
    }

    public static void initializeCacheDirectory(@NotNull Context context, @NotNull C13564hs c13564hs) {
        f103558b = c13564hs;
        m98215a(context);
    }

    public static boolean isPathExist(String str, String str2) {
        return new File(str, str2).exists();
    }

    public static boolean isUxt() {
        return f103559c;
    }

    public static String makeDir(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file.getPath();
        }
        return null;
    }

    public static String readFile(C14325zf c14325zf) throws Exception {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(c14325zf));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
            sb.append('\n');
        }
    }

    public static boolean renameFile(String str, String str2) throws Exception {
        return new File(str).renameTo(new File(str2));
    }

    public static int saveFile(byte[] bArr, String str) throws Exception {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            byte[] bArr2 = new byte[102400];
            int i3 = 0;
            while (true) {
                int i4 = byteArrayInputStream.read(bArr2);
                if (i4 == -1) {
                    fileOutputStream.close();
                    byteArrayInputStream.close();
                    return i3;
                }
                fileOutputStream.write(bArr2, 0, i4);
                i3 += i4;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            byteArrayInputStream.close();
            throw th;
        }
    }
}
