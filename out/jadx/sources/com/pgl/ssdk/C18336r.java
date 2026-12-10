package com.pgl.ssdk;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.json.C12918ad;
import com.json.C14107tj;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.pgl.ssdk.ces.C18316a;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.r */
/* JADX INFO: loaded from: classes2.dex */
public class C18336r {

    /* JADX INFO: renamed from: a */
    private static volatile String f130528a = null;

    /* JADX INFO: renamed from: b */
    private static volatile String f130529b = null;

    /* JADX INFO: renamed from: c */
    private static volatile boolean f130530c = false;

    /* JADX INFO: renamed from: d */
    private static String f130531d = null;

    /* JADX INFO: renamed from: e */
    private static String f130532e = null;

    /* JADX INFO: renamed from: f */
    private static String f130533f = null;

    /* JADX INFO: renamed from: g */
    private static int f130534g = -1;

    /* JADX INFO: renamed from: h */
    private static long f130535h = 0;

    /* JADX INFO: renamed from: i */
    private static long f130536i = 0;

    /* JADX INFO: renamed from: j */
    private static volatile long f130537j = -1;

    @DungeonFlag
    /* JADX INFO: renamed from: a */
    private static C18323e m119301a(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        List<C18323e> listM119282a;
        CertificateFactory certificateFactory;
        FileInputStream fileInputStream;
        ZipInputStream zipInputStream;
        ZipInputStream zipInputStream2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    long length = randomAccessFile.length();
                    FileChannel channel = randomAccessFile.getChannel();
                    if (channel == null) {
                        throw null;
                    }
                    C18329k c18329k = new C18329k(channel, 0L, length);
                    listM119282a = C18328j.m119282a(c18329k, AbstractC18315c.m119250a(c18329k));
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused) {
                    }
                    if (listM119282a == null || listM119282a.isEmpty()) {
                        try {
                            certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
                        } catch (CertificateException unused2) {
                            certificateFactory = null;
                        }
                        if (certificateFactory == null) {
                            listM119282a = null;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            try {
                                fileInputStream = new FileInputStream(file);
                                try {
                                    zipInputStream = new ZipInputStream(fileInputStream);
                                    while (true) {
                                        try {
                                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                                            if (nextEntry != null) {
                                                String name = nextEntry.getName();
                                                if (name.startsWith("META-INF/")) {
                                                    if (name.endsWith(".RSA") || name.endsWith(".DSA") || name.endsWith(".EC")) {
                                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                        byte[] bArr = new byte[1024];
                                                        while (true) {
                                                            int i3 = zipInputStream.read(bArr);
                                                            if (i3 == -1) {
                                                                break;
                                                            }
                                                            byteArrayOutputStream.write(bArr, 0, i3);
                                                        }
                                                        try {
                                                            for (Certificate certificate : certificateFactory.generateCertificates(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()))) {
                                                                if (certificate instanceof X509Certificate) {
                                                                    arrayList.add(new C18323e(String.valueOf(((X509Certificate) certificate).getSubjectDN()), certificate.getEncoded()));
                                                                }
                                                            }
                                                        } catch (CertificateException unused3) {
                                                        }
                                                    } else {
                                                        zipInputStream.closeEntry();
                                                    }
                                                }
                                            } else {
                                                try {
                                                    break;
                                                } catch (IOException unused4) {
                                                }
                                            }
                                        } catch (IOException unused5) {
                                            if (zipInputStream != null) {
                                                try {
                                                    zipInputStream.close();
                                                } catch (IOException unused6) {
                                                }
                                            }
                                            if (fileInputStream != null) {
                                            }
                                            listM119282a = arrayList;
                                            if (listM119282a != null) {
                                            }
                                            return null;
                                        } catch (Throwable th) {
                                            zipInputStream2 = zipInputStream;
                                            th = th;
                                            if (zipInputStream2 != null) {
                                                try {
                                                    zipInputStream2.close();
                                                } catch (IOException unused7) {
                                                }
                                            }
                                            if (fileInputStream == null) {
                                                throw th;
                                            }
                                            try {
                                                fileInputStream.close();
                                                throw th;
                                            } catch (IOException unused8) {
                                                throw th;
                                            }
                                        }
                                    }
                                    zipInputStream.close();
                                } catch (IOException unused9) {
                                    zipInputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (IOException unused10) {
                                zipInputStream = null;
                                fileInputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                fileInputStream = null;
                            }
                            try {
                                fileInputStream.close();
                            } catch (IOException unused11) {
                            }
                            listM119282a = arrayList;
                        }
                    }
                    if (listM119282a != null || listM119282a.isEmpty()) {
                        return null;
                    }
                    return listM119282a.get(0);
                } catch (C18324f unused12) {
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    listM119282a = null;
                } catch (Throwable unused13) {
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    listM119282a = null;
                }
            } catch (IOException unused14) {
                listM119282a = null;
            }
        } catch (C18324f unused15) {
            randomAccessFile = null;
        } catch (Throwable unused16) {
            randomAccessFile = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m119302a(RandomAccessFile randomAccessFile) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bArr = new byte[ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES];
            while (true) {
                int i3 = randomAccessFile.read(bArr);
                if (i3 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i3);
            }
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            while (string.length() < 32) {
                string = "0".concat(string);
            }
            return string;
        } catch (FileNotFoundException | IOException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m119303a(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b3 : bArrDigest) {
                sb.append(Integer.toHexString((b3 & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            }
            return sb.substring(0, sb.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119304a() {
        SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(C18340v.m119335b());
        if (sharedPreferencesM119229a != null) {
            if (!TextUtils.isEmpty(f130528a)) {
                sharedPreferencesM119229a.edit().putString("sa", f130528a).apply();
            }
            if (!TextUtils.isEmpty(f130532e)) {
                sharedPreferencesM119229a.edit().putString("md5", f130532e).apply();
            }
            if (!TextUtils.isEmpty(f130531d)) {
                sharedPreferencesM119229a.edit().putString("sj", f130531d).apply();
            }
            if (f130535h != 0) {
                sharedPreferencesM119229a.edit().putLong("as", f130535h).apply();
            }
            if (f130536i != 0) {
                sharedPreferencesM119229a.edit().putLong("ds", f130536i).apply();
            }
            if (f130537j != -1) {
                sharedPreferencesM119229a.edit().putLong(C12918ad.f95402I0, f130537j).apply();
            }
            if (f130534g != -1) {
                sharedPreferencesM119229a.edit().putInt("cpc", f130534g).apply();
            }
            if (TextUtils.isEmpty(f130533f)) {
                return;
            }
            sharedPreferencesM119229a.edit().putString(C14107tj.SESSION_HISTORY_KEY_AD_PROVIDER, f130533f).apply();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119305a(File file, boolean z2) throws Throwable {
        RandomAccessFile randomAccessFile;
        C18323e c18323eM119301a;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                if (TextUtils.isEmpty(f130528a) && (c18323eM119301a = m119301a(file)) != null) {
                    f130528a = m119303a(c18323eM119301a.m119275a());
                    f130531d = c18323eM119301a.m119276b();
                    if (z2) {
                        m119304a();
                        try {
                            randomAccessFile.close();
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                }
                if (TextUtils.isEmpty(f130532e)) {
                    f130532e = m119302a(randomAccessFile);
                }
                if (f130535h == 0) {
                    f130535h = randomAccessFile.length() / 1024;
                }
                if (f130536i == 0) {
                    f130536i = m119306b(file);
                }
            } catch (FileNotFoundException unused2) {
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 == null) {
                    return;
                }
                randomAccessFile = randomAccessFile2;
            } catch (IOException unused3) {
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 == null) {
                    return;
                }
                randomAccessFile = randomAccessFile2;
            } catch (Throwable th) {
                th = th;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused5) {
        } catch (IOException unused6) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            randomAccessFile.close();
        } catch (IOException unused7) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m119306b(File file) throws Throwable {
        String str;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                int i3 = 0;
                int size = 0;
                while (true) {
                    if (i3 == 0) {
                        str = "classes.dex";
                    } else {
                        str = String.format(Locale.getDefault(), "classes%d.dex", Integer.valueOf(i3));
                    }
                    try {
                        ZipEntry entry = zipFile2.getEntry(str);
                        if (entry == null) {
                            break;
                        }
                        size = (int) (((long) size) + entry.getSize());
                        i3++;
                    } catch (ZipException unused) {
                        zipFile = zipFile2;
                        if (zipFile == null) {
                            return 0L;
                        }
                        zipFile.close();
                        return 0L;
                    } catch (IOException unused2) {
                        zipFile = zipFile2;
                        if (zipFile == null) {
                            return 0L;
                        }
                        zipFile.close();
                        return 0L;
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                long j3 = size / 1000;
                try {
                    zipFile2.close();
                } catch (IOException unused4) {
                }
                return j3;
            } catch (IOException unused5) {
                return 0L;
            }
        } catch (ZipException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m119307b() throws Throwable {
        String string;
        String string2;
        String string3;
        String string4;
        int i3;
        long j3;
        long j4;
        if (TextUtils.isEmpty(f130528a) || TextUtils.isEmpty(f130532e) || f130534g == -1) {
            SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(C18340v.m119335b());
            long j5 = -1;
            if (sharedPreferencesM119229a != null) {
                j5 = sharedPreferencesM119229a.getLong(C12918ad.f95402I0, -1L);
                string2 = sharedPreferencesM119229a.getString("sa", null);
                string3 = sharedPreferencesM119229a.getString("sj", null);
                string4 = sharedPreferencesM119229a.getString("md5", null);
                j3 = sharedPreferencesM119229a.getLong("as", 0L);
                j4 = sharedPreferencesM119229a.getLong("ds", 0L);
                i3 = sharedPreferencesM119229a.getInt("cpc", -1);
                string = sharedPreferencesM119229a.getString(C14107tj.SESSION_HISTORY_KEY_AD_PROVIDER, null);
            } else {
                string = null;
                string2 = null;
                string3 = null;
                string4 = null;
                i3 = 0;
                j3 = 0;
                j4 = 0;
            }
            String strM119308c = m119308c();
            if (strM119308c == null) {
                return null;
            }
            File file = new File(strM119308c);
            Object[] objArr = (Object[]) C18316a.meta(158, C18340v.m119335b(), strM119308c);
            Integer num = (Integer) objArr[0];
            String str = (String) objArr[1];
            long jLastModified = file.lastModified();
            if (jLastModified != j5 || string2 == null || i3 == -1) {
                f130537j = jLastModified;
                if (str != null) {
                    f130533f = str;
                }
                if (num != null) {
                    f130534g = num.intValue();
                }
                m119305a(file, false);
                m119304a();
            } else {
                f130528a = string2;
                f130531d = string3;
                f130535h = j3;
                f130536i = j4;
                f130532e = string4;
                f130534g = i3;
                f130533f = string;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(f130528a)) {
                jSONObject.put("sign", f130528a);
            }
            if (!TextUtils.isEmpty(f130531d)) {
                jSONObject.put("subject", f130531d);
            }
            if (!TextUtils.isEmpty(f130532e)) {
                jSONObject.put("md5", f130532e);
            }
            if (!TextUtils.isEmpty(f130533f)) {
                jSONObject.put("path", f130533f);
            }
            long j6 = f130535h;
            if (j6 != 0) {
                jSONObject.put("apkSize", j6);
            }
            long j7 = f130536i;
            if (j7 != 0) {
                jSONObject.put("dexSize", j7);
            }
            int i4 = f130534g;
            if (i4 != -1) {
                jSONObject.put("code", i4);
            }
            m119311f();
            jSONObject.put("signpm", f130529b);
            if (!TextUtils.isEmpty(f130529b) && !TextUtils.isEmpty(f130528a)) {
                if (!f130529b.equals(f130528a)) {
                    f130530c = true;
                }
                jSONObject.put("rebud", f130530c);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m119308c() {
        if (C18340v.m119335b() == null) {
            return null;
        }
        String packageCodePath = C18340v.m119335b().getPackageCodePath();
        if (TextUtils.isEmpty(packageCodePath)) {
            return null;
        }
        File file = new File(packageCodePath);
        if (file.exists() && file.canRead()) {
            return packageCodePath;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m119309d() throws Throwable {
        if (TextUtils.isEmpty(f130528a)) {
            SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(C18340v.m119335b());
            String string = null;
            long j3 = -1;
            if (sharedPreferencesM119229a != null) {
                j3 = sharedPreferencesM119229a.getLong(C12918ad.f95402I0, -1L);
                string = sharedPreferencesM119229a.getString("sa", null);
            }
            String strM119308c = m119308c();
            if (TextUtils.isEmpty(strM119308c)) {
                return;
            }
            File file = new File(strM119308c);
            long jLastModified = file.lastModified();
            if (jLastModified != j3 || string == null) {
                f130537j = jLastModified;
                m119305a(file, true);
                m119304a();
            } else {
                f130528a = string;
            }
        }
        m119311f();
        if (TextUtils.isEmpty(f130529b) || TextUtils.isEmpty(f130528a) || f130529b.equals(f130528a)) {
            return;
        }
        f130530c = true;
    }

    /* JADX INFO: renamed from: e */
    public static String m119310e() throws Throwable {
        m119309d();
        return f130528a;
    }

    /* JADX INFO: renamed from: f */
    public static String m119311f() {
        if (!TextUtils.isEmpty(f130529b)) {
            return f130529b;
        }
        try {
            String strM119303a = m119303a(C18340v.m119335b().getPackageManager().getPackageInfo(C18340v.m119335b().getPackageName(), 64).signatures[0].toByteArray());
            f130529b = strM119303a;
            return strM119303a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m119312g() throws Throwable {
        m119309d();
        return f130530c;
    }
}
