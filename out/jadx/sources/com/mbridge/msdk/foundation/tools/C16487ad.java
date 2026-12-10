package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p256c.C16407e;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ad */
/* JADX INFO: loaded from: classes9.dex */
public final class C16487ad extends C16514l {
    /* JADX INFO: renamed from: a */
    public static String m112944a(File file) {
        try {
            if (file.isFile()) {
                file.delete();
                return "";
            }
            if (!file.isDirectory()) {
                return "";
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    m112944a(file2);
                }
                file.delete();
                return "";
            }
            file.delete();
            return "";
        } catch (Exception e3) {
            return e3.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m112945a(String str, String str2) throws Throwable {
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                File file = new File(str + File.separator + "template_config.json");
                if (file.isFile() && file.exists()) {
                    String strM112951b = m112951b(file);
                    if (TextUtils.isEmpty(strM112951b)) {
                        return arrayList;
                    }
                    try {
                        JSONArray jSONArray = new JSONArray(strM112951b);
                        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i3);
                            if (jSONObject != null && str2.equals(jSONObject.optString("xml_type"))) {
                                arrayList.add(str + File.separator + jSONObject.optString("name"));
                                if (jSONObject.has("ext_template")) {
                                    jSONObject.put("folder_dir", str);
                                    arrayList.add(jSONObject.toString());
                                } else {
                                    continue;
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        C16489af.m112967b("SameFileTool", e3.getMessage());
                        return arrayList;
                    }
                    return arrayList;
                }
                arrayList.add(str);
            }
            return arrayList;
        } catch (Exception e4) {
            C16489af.m112967b("SameFileTool", e4.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112946a() {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.ad.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                    if (c16180gM111490b == null) {
                        C16181h.m111482a();
                        c16180gM111490b = C16182i.m111503a();
                    }
                    C16487ad.m112949a(C16401e.m112503a(EnumC16399c.MBRIDGE_RES_MANAGER_DIR), c16180gM111490b.m111280T());
                    C16487ad.m112947a(System.currentTimeMillis() - ((long) (c16180gM111490b.m111363l() * 1000)));
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
        };
        C16316d.m112031a();
        C16416a.m112553b().execute(runnable);
    }

    /* JADX INFO: renamed from: a */
    public static void m112947a(long j3) {
        try {
            for (File file : m112956c(new File(C16401e.m112503a(EnumC16399c.MBRIDGE_RES_MANAGER_DIR)))) {
                if (file.lastModified() < j3 && file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        } catch (Throwable th) {
            C16489af.m112968b("SameFileTool", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112948a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (c16180gM111490b.m111363l() * 1000));
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.lastModified() + jCurrentTimeMillis < jCurrentTimeMillis2) {
                            m112944a(file2);
                            try {
                                File file3 = new File(str + ".zip");
                                if (file3.exists() && file3.isFile()) {
                                    m112944a(file3);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m112949a(String str, int i3) {
        try {
            if (m112959e(new File(str)) > i3 * ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) {
                m112960e(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        } catch (Throwable unused) {
            C16489af.m112967b("SameFileTool", "clean memory failed");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m112950a(byte[] bArr, File file) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (file.getParentFile() != null && !file.exists()) {
                    file.getParentFile().mkdirs();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    try {
                        fileOutputStream2.close();
                        return true;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        return true;
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream == null) {
                        return false;
                    }
                    try {
                        fileOutputStream.close();
                        return false;
                    } catch (IOException e5) {
                        e5.printStackTrace();
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e7) {
            e = e7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static String m112951b(File file) throws Throwable {
        StringBuffer stringBuffer;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (file == null) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    stringBuffer = new StringBuffer();
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            stringBuffer.append(line + "\n");
                        } catch (IOException e3) {
                            e = e3;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                }
                            }
                            if (stringBuffer != null) {
                                return stringBuffer.toString();
                            }
                            return null;
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    stringBuffer = null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            stringBuffer = null;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            throw th;
        }
        bufferedReader.close();
        if (stringBuffer != null) {
            return stringBuffer.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m112952b(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (str == null || str2 == null) {
            return "unzip srcFile or destDir is null ";
        }
        if (!str2.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
            str2 = str2 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        }
        File file = new File(str);
        if (!file.exists()) {
            return "unzip file not exists";
        }
        InputStream inputStream = null;
        try {
            try {
                ZipFile zipFile = new ZipFile(file);
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                fileOutputStream2 = null;
                while (true) {
                    try {
                        String canonicalPath = "";
                        if (!enumerationEntries.hasMoreElements()) {
                            zipFile.close();
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e3) {
                                    C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e3);
                                }
                            }
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e4) {
                                    C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e4);
                                }
                            }
                            return "";
                        }
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement == null) {
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e5) {
                                    C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e5);
                                }
                            }
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e6) {
                                    C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e6);
                                }
                            }
                            return "unzip zipEntry is null";
                        }
                        String name = zipEntryNextElement.getName();
                        if (!TextUtils.isEmpty(name) && !name.startsWith("..") && !name.startsWith("../")) {
                            File file2 = new File(str2 + name);
                            try {
                                canonicalPath = file2.getCanonicalPath();
                            } catch (IOException unused) {
                            }
                            if (!TextUtils.isEmpty(canonicalPath) && canonicalPath.startsWith(str2) && !canonicalPath.startsWith("..") && !canonicalPath.startsWith("../")) {
                                if (zipEntryNextElement.isDirectory()) {
                                    file2.mkdirs();
                                } else {
                                    if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                                        file2.getParentFile().mkdirs();
                                    }
                                    FileOutputStream fileOutputStream3 = new FileOutputStream(file2);
                                    try {
                                        inputStream = zipFile.getInputStream(zipEntryNextElement);
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i3 = inputStream.read(bArr, 0, 1024);
                                            if (i3 == -1) {
                                                break;
                                            }
                                            fileOutputStream3.write(bArr, 0, i3);
                                            fileOutputStream3.flush();
                                        }
                                        fileOutputStream2 = fileOutputStream3;
                                    } catch (IOException e7) {
                                        e = e7;
                                        fileOutputStream2 = fileOutputStream3;
                                    } catch (Throwable th) {
                                        th = th;
                                        fileOutputStream = fileOutputStream3;
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e8) {
                                                C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e8);
                                            }
                                        }
                                        if (fileOutputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            fileOutputStream.close();
                                            throw th;
                                        } catch (IOException e9) {
                                            C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e9);
                                            throw th;
                                        }
                                    }
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e10) {
                                    C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e10);
                                }
                            }
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e11) {
                                    C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e11);
                                }
                            }
                            return "unzip zipEntry canonicalPath is not available";
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e12) {
                                C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e12);
                            }
                        }
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e13) {
                                C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e13);
                            }
                        }
                        return "unzip zipEntry name is not available";
                    } catch (IOException e14) {
                        e = e14;
                    }
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e);
                    }
                    String message = e.getMessage();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e15) {
                            C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e15);
                        }
                    }
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e16) {
                            C16489af.m112968b("SameFileTool", MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR, e16);
                        }
                    }
                    return message;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e17) {
            e = e17;
            fileOutputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112953b() {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.ad.2
            /* JADX WARN: Code duplicated, block: B:25:0x0049  */
            /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C16315c.m112030m().m111984c() != null) {
                        String strM112503a = C16401e.m112503a(EnumC16399c.MBRIDGE_VC);
                        try {
                            File file = new File(strM112503a);
                            if (file.exists() && file.isDirectory()) {
                                for (File file2 : C16487ad.m112954b(strM112503a)) {
                                    if (file2.exists() && file2.isFile()) {
                                        file2.delete();
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            return;
                        }
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        e4.printStackTrace();
                    }
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: b */
    public static File[] m112954b(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.listFiles();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m112955c(String str) {
        return !TextUtils.isEmpty(str) ? SameMD5.getMD5(C16500aq.m113099b(str.trim())) : "";
    }

    /* JADX INFO: renamed from: c */
    private static ArrayList<File> m112956c(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        for (File file2 : file.listFiles(new FileFilter() { // from class: com.mbridge.msdk.foundation.tools.ad.3
            @Override // java.io.FileFilter
            public final boolean accept(File file3) {
                return !file3.isHidden() || file3.isDirectory();
            }
        })) {
            if (file2.isDirectory()) {
                arrayList.addAll(m112956c(file2));
            } else {
                arrayList.add(file2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private static long m112957d(File file) throws Exception {
        long jAvailable = 0;
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    if (file.exists()) {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            jAvailable = fileInputStream2.available();
                            fileInputStream = fileInputStream2;
                        } catch (Exception e3) {
                            e = e3;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return jAvailable;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } else {
                        file.createNewFile();
                        C16489af.m112967b("获取文件大小", "文件不存在!");
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            } catch (Exception e6) {
                e = e6;
            }
            return jAvailable;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m112958d(String str) {
        if (C16407e.m112534a(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    /* JADX INFO: renamed from: e */
    private static long m112959e(File file) throws Exception {
        File[] fileArrListFiles = file.listFiles();
        long jM112959e = 0;
        if (fileArrListFiles != null) {
            for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                jM112959e += fileArrListFiles[i3].isDirectory() ? m112959e(fileArrListFiles[i3]) : m112957d(fileArrListFiles[i3]);
            }
        }
        return jM112959e;
    }

    /* JADX INFO: renamed from: e */
    private static void m112960e(String str) {
        try {
            ArrayList<File> arrayListM112956c = m112956c(new File(str));
            Collections.sort(arrayListM112956c, new Comparator<File>() { // from class: com.mbridge.msdk.foundation.tools.ad.4
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file, File file2) {
                    long jLastModified = file.lastModified() - file2.lastModified();
                    if (jLastModified > 0) {
                        return 1;
                    }
                    return jLastModified == 0 ? 0 : -1;
                }

                @Override // java.util.Comparator
                public final boolean equals(Object obj) {
                    return true;
                }
            });
            int size = (arrayListM112956c.size() - 1) / 2;
            for (int i3 = 0; i3 < size; i3++) {
                File file = arrayListM112956c.get(i3);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
            C16489af.m112967b("SameFileTool", "del memory failed");
        }
    }
}
