package com.group_ib.sdk;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Base64;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Iterator;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.h0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C12543h0 {

    /* JADX INFO: renamed from: a */
    public final String f94271a;

    /* JADX INFO: renamed from: b */
    public final String f94272b;

    /* JADX INFO: renamed from: c */
    public final String f94273c;

    /* JADX INFO: renamed from: d */
    public final String f94274d;

    /* JADX INFO: renamed from: e */
    public boolean f94275e;

    /* JADX INFO: renamed from: f */
    public boolean f94276f;

    /* JADX INFO: renamed from: g */
    public boolean f94277g;

    /* JADX INFO: renamed from: h */
    public boolean f94278h;

    /* JADX INFO: renamed from: i */
    public long f94279i;

    /* JADX INFO: renamed from: j */
    public final HashSet f94280j;

    /* JADX INFO: renamed from: k */
    public final long f94281k;

    /* JADX INFO: renamed from: l */
    public final long f94282l;

    /* JADX INFO: renamed from: m */
    public String f94283m;

    /* JADX INFO: renamed from: n */
    public String f94284n;

    /* JADX INFO: renamed from: o */
    public String f94285o;

    /* JADX INFO: renamed from: p */
    public final String f94286p;

    /* JADX INFO: renamed from: q */
    public long f94287q;

    public C12543h0(PackageInfo packageInfo, PackageManager packageManager) {
        this.f94274d = null;
        this.f94275e = true;
        this.f94276f = false;
        this.f94277g = false;
        this.f94278h = false;
        this.f94279i = 0L;
        this.f94280j = null;
        this.f94281k = 0L;
        this.f94282l = 0L;
        this.f94283m = null;
        this.f94284n = null;
        this.f94285o = null;
        this.f94286p = null;
        this.f94287q = 0L;
        this.f94271a = packageInfo.packageName;
        this.f94272b = packageInfo.versionName;
        this.f94281k = packageInfo.firstInstallTime;
        this.f94282l = packageInfo.lastUpdateTime;
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        this.f94273c = applicationInfo.sourceDir;
        try {
            String string = applicationInfo.loadLabel(packageManager).toString();
            if (string != null) {
                this.f94274d = Base64.encodeToString(string.getBytes(), 2);
            }
        } catch (Exception e3) {
            C12572n1.m89095i("Package", "failed to get package label", e3);
        }
        try {
            this.f94286p = packageManager.getInstallerPackageName(this.f94271a);
        } catch (Exception e4) {
            C12572n1.m89095i("Package", "failed to get installer package name", e4);
        }
        if (packageInfo.requestedPermissions != null) {
            this.f94280j = new HashSet();
            for (String str : packageInfo.requestedPermissions) {
                this.f94280j.add(str.replaceFirst("android.permission.", ""));
            }
        }
        if (packageInfo.receivers != null) {
            if (this.f94280j == null) {
                this.f94280j = new HashSet();
            }
            for (ActivityInfo activityInfo : packageInfo.receivers) {
                String str2 = activityInfo.permission;
                if (str2 != null) {
                    this.f94280j.add(str2.replaceFirst("android.permission.", ""));
                }
            }
        }
    }

    public C12543h0(C12543h0 c12543h0) {
        this.f94274d = null;
        this.f94275e = true;
        this.f94276f = false;
        this.f94277g = false;
        this.f94278h = false;
        this.f94279i = 0L;
        this.f94280j = null;
        this.f94281k = 0L;
        this.f94282l = 0L;
        this.f94283m = null;
        this.f94284n = null;
        this.f94285o = null;
        this.f94286p = null;
        this.f94287q = 0L;
        this.f94271a = c12543h0.f94271a;
        this.f94274d = c12543h0.f94274d;
        this.f94275e = c12543h0.f94275e;
        this.f94272b = c12543h0.f94272b;
        this.f94280j = c12543h0.f94280j != null ? new HashSet(c12543h0.f94280j) : null;
        this.f94281k = c12543h0.f94281k;
        this.f94282l = c12543h0.f94282l;
        this.f94273c = c12543h0.f94273c;
        this.f94285o = c12543h0.f94285o;
        this.f94283m = c12543h0.f94283m;
        this.f94284n = c12543h0.f94284n;
        this.f94286p = c12543h0.f94286p;
        this.f94276f = c12543h0.f94276f;
        this.f94277g = c12543h0.f94277g;
        this.f94278h = c12543h0.f94278h;
        this.f94287q = c12543h0.f94287q;
        this.f94279i = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final void m89037a() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        StringBuilder sb;
        if (this.f94285o != null || this.f94283m != null || this.f94284n != null) {
            return;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File file = new File(this.f94273c);
                this.f94287q = file.length();
                fileInputStream = new FileInputStream(file);
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                    MessageDigest messageDigest2 = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
                    MessageDigest messageDigest3 = MessageDigest.getInstance("SHA-256");
                    byte[] bArr = new byte[Segment.SIZE];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 > 0) {
                            messageDigest.update(bArr, 0, i3);
                            messageDigest2.update(bArr, 0, i3);
                            messageDigest3.update(bArr, 0, i3);
                        } else {
                            this.f94285o = C12548i0.m89045b(messageDigest.digest());
                            this.f94283m = C12548i0.m89045b(messageDigest2.digest());
                            this.f94284n = C12548i0.m89045b(messageDigest3.digest());
                            try {
                                fileInputStream.close();
                                return;
                            } catch (Exception e3) {
                                e = e3;
                                sb = new StringBuilder("Exception in closing of apk file ");
                            }
                        }
                        sb.append(this.f94273c);
                        C12572n1.m89095i("Package", sb.toString(), e);
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileInputStream2 = fileInputStream;
                    C12572n1.m89095i("Package", "Exception in hashing of apk file " + this.f94273c, e);
                    if (fileInputStream2 == null) {
                        return;
                    }
                    try {
                        fileInputStream2.close();
                    } catch (Exception e5) {
                        e = e5;
                        sb = new StringBuilder("Exception in closing of apk file ");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e6) {
                            C12572n1.m89095i("Package", "Exception in closing of apk file " + this.f94273c, e6);
                        }
                    }
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
            }
        } catch (Throwable th3) {
            FileInputStream fileInputStream3 = fileInputStream2;
            th = th3;
            fileInputStream = fileInputStream3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m89038b() throws Throwable {
        JSONArray jSONArray;
        try {
            JSONObject jSONObjectPut = new JSONObject().put("name", this.f94271a).put("version", this.f94272b).put("label", this.f94274d);
            if (this.f94285o == null) {
                m89037a();
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("md5", this.f94285o);
            if (this.f94283m == null) {
                m89037a();
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("sha1", this.f94283m);
            if (this.f94284n == null) {
                m89037a();
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("sha256", this.f94284n).put("size", this.f94287q).put("installed", this.f94281k).put("lastUpdated", this.f94282l).put("installer", this.f94286p);
            if (this.f94276f || this.f94278h || this.f94277g) {
                jSONArray = new JSONArray();
                if (this.f94276f) {
                    jSONArray.put("harmful");
                }
                if (this.f94278h) {
                    jSONArray.put("admin_enabled");
                }
                if (this.f94277g) {
                    jSONArray.put("admin_active");
                }
            } else {
                jSONArray = null;
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("flags", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            HashSet hashSet = this.f94280j;
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    jSONArray2.put((String) it.next());
                }
            }
            jSONObjectPut5.put("permissions", jSONArray2);
            return jSONObjectPut5;
        } catch (Exception e3) {
            C12572n1.m89095i("Package", "Failed to encode package " + this.f94271a + " into json", e3);
            return null;
        }
    }
}
