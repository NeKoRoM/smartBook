package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.internal.http2.Http2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.K */
/* JADX INFO: loaded from: classes2.dex */
public class C18300K {

    /* JADX INFO: renamed from: a */
    private static List<String> f130462a = new ArrayList();

    /* JADX INFO: renamed from: com.pgl.ssdk.K$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f130463a;

        /* JADX INFO: renamed from: b */
        public String f130464b;

        public a(int i3, String... strArr) {
            this.f130463a = i3;
            JSONArray jSONArray = new JSONArray();
            for (String str : strArr) {
                jSONArray.put(str);
            }
            this.f130464b = jSONArray.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static synchronized a m119226a(Context context, String str) {
        File file;
        ZipFile zipFile;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        a aVar;
        if (f130462a.contains(str)) {
            return null;
        }
        try {
            System.loadLibrary(str);
            f130462a.add(str);
        } catch (UnsatisfiedLinkError e3) {
            String strMapLibraryName = System.mapLibraryName(str);
            if (context == null || context.getFilesDir() == null) {
                file = null;
            } else {
                file = new File(context.getFilesDir(), "libso");
                if (!file.exists()) {
                    new File(file.getAbsolutePath()).mkdirs();
                }
            }
            File file2 = file != null ? new File(file, strMapLibraryName) : null;
            if (file2 == null) {
                return new a(3, e3.getMessage(), "output null");
            }
            if (file2.exists()) {
                file2.delete();
            }
            try {
                zipFile = new ZipFile(new File(context.getApplicationInfo().sourceDir), 1);
                try {
                    ZipEntry zipEntryM119228a = m119228a(zipFile, Build.CPU_ABI, str);
                    if (zipEntryM119228a == null) {
                        try {
                            zipEntryM119228a = m119228a(zipFile, Build.CPU_ABI2, str);
                        } catch (Throwable th) {
                            th = th;
                            inputStream = null;
                            fileOutputStream = null;
                            try {
                                a aVar2 = new a(3, th.getMessage());
                                AbstractC18315c.m119252a(fileOutputStream);
                                AbstractC18315c.m119252a(inputStream);
                                AbstractC18315c.m119254a(zipFile);
                                aVar = aVar2;
                                if (aVar != null) {
                                    return aVar;
                                }
                                try {
                                    System.load(file2.getAbsolutePath());
                                    f130462a.add(str);
                                    return null;
                                } catch (Throwable th2) {
                                    return new a(3, e3.getMessage(), th2.getMessage());
                                }
                            } catch (Throwable th3) {
                                AbstractC18315c.m119252a(fileOutputStream);
                                AbstractC18315c.m119252a(inputStream);
                                AbstractC18315c.m119254a(zipFile);
                                throw th3;
                            }
                        }
                    }
                    if (zipEntryM119228a != null) {
                        file2.createNewFile();
                        inputStream = zipFile.getInputStream(zipEntryM119228a);
                        try {
                            fileOutputStream = new FileOutputStream(file2);
                            try {
                                byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
                                while (true) {
                                    int i3 = inputStream.read(bArr);
                                    if (i3 <= 0) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i3);
                                }
                                C18298I.m119222a("android.os.FileUtils", file2.getAbsolutePath(), 493, -1, -1);
                                AbstractC18315c.m119252a(fileOutputStream);
                                AbstractC18315c.m119252a(inputStream);
                                AbstractC18315c.m119254a(zipFile);
                                aVar = null;
                            } catch (Throwable th4) {
                                th = th4;
                                a aVar3 = new a(3, th.getMessage());
                                AbstractC18315c.m119252a(fileOutputStream);
                                AbstractC18315c.m119252a(inputStream);
                                AbstractC18315c.m119254a(zipFile);
                                aVar = aVar3;
                                if (aVar != null) {
                                    return aVar;
                                }
                                System.load(file2.getAbsolutePath());
                                f130462a.add(str);
                                return null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            fileOutputStream = null;
                            a aVar4 = new a(3, th.getMessage());
                            AbstractC18315c.m119252a(fileOutputStream);
                            AbstractC18315c.m119252a(inputStream);
                            AbstractC18315c.m119254a(zipFile);
                            aVar = aVar4;
                            if (aVar != null) {
                                return aVar;
                            }
                            System.load(file2.getAbsolutePath());
                            f130462a.add(str);
                            return null;
                        }
                    } else {
                        aVar = new a(2, m119227a(zipFile, str));
                        AbstractC18315c.m119252a((Closeable) null);
                        AbstractC18315c.m119252a((Closeable) null);
                        AbstractC18315c.m119254a(zipFile);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = null;
                    fileOutputStream = null;
                    a aVar5 = new a(3, th.getMessage());
                    AbstractC18315c.m119252a(fileOutputStream);
                    AbstractC18315c.m119252a(inputStream);
                    AbstractC18315c.m119254a(zipFile);
                    aVar = aVar5;
                    if (aVar != null) {
                        return aVar;
                    }
                    System.load(file2.getAbsolutePath());
                    f130462a.add(str);
                    return null;
                }
            } catch (Throwable th7) {
                th = th7;
                zipFile = null;
            }
            if (aVar != null) {
                return aVar;
            }
            System.load(file2.getAbsolutePath());
            f130462a.add(str);
        } catch (Throwable th8) {
            return new a(3, th8.getMessage());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m119227a(ZipFile zipFile, String str) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"armeabi-v7a", "arm64-v8a", "x86", "x86_64", "armeabi"};
        for (int i3 = 0; i3 < 5; i3++) {
            String str2 = strArr[i3];
            if (m119228a(zipFile, str2, str) != null) {
                arrayList.add(str2);
            }
        }
        List listAsList = Arrays.asList(Build.SUPPORTED_ABIS);
        ArrayList arrayList2 = new ArrayList();
        String str3 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str3)) {
            arrayList2.add(str3);
        }
        String str4 = Build.CPU_ABI2;
        if (!TextUtils.isEmpty(str4)) {
            arrayList2.add(str4);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("supportedABIS", listAsList);
            jSONObject.put("curABIs", arrayList2);
            jSONObject.put("apkABIS", arrayList);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static ZipEntry m119228a(ZipFile zipFile, String str, String str2) {
        ZipEntry entry = zipFile.getEntry("lib/" + str + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + System.mapLibraryName(str2));
        if (entry != null) {
            return entry;
        }
        int iIndexOf = str.indexOf(45);
        StringBuilder sb = new StringBuilder("lib/");
        if (iIndexOf <= 0) {
            iIndexOf = str.length();
        }
        sb.append(str.substring(0, iIndexOf));
        sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        sb.append(System.mapLibraryName(str2));
        return zipFile.getEntry(sb.toString());
    }
}
