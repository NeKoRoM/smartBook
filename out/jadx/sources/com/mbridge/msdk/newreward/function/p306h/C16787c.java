package com.mbridge.msdk.newreward.function.p306h;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import com.mbridge.msdk.p229c.C16181h;
import java.io.File;
import java.io.FileInputStream;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.h.c */
/* JADX INFO: loaded from: classes9.dex */
public final class C16787c {
    /* JADX INFO: renamed from: a */
    public static String m114218a(File file) throws Throwable {
        StringBuilder sb = new StringBuilder();
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        for (int i3 = fileInputStream2.read(bArr); i3 > 0; i3 = fileInputStream2.read(bArr)) {
                            sb.append(new String(bArr, 0, i3));
                        }
                        fileInputStream2.close();
                    } catch (Exception unused) {
                        fileInputStream = fileInputStream2;
                        sb.setLength(0);
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused3) {
                }
                return sb.toString();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused4) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m114219a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String path = new URL(str).getPath();
            return path.substring(path.lastIndexOf(47) + 1);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m114220a(final String str, final int i3, final int i4, final int i5) {
        MBridgeTaskManager.commonExecute(new Runnable() { // from class: com.mbridge.msdk.newreward.function.h.c.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ivRewardEnable", 1);
                    jSONObject.put("ivRewardMode", i3 == C16393a.f123060H ? 0 : 1);
                    jSONObject.put("ivRewardPlayValueMode", i4 == C16393a.f123062J ? 0 : 1);
                    jSONObject.put("ivRewardPlayValue", i5);
                    C16181h.m111482a().m111499f(str, jSONObject.toString());
                } catch (Exception unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static boolean m114221b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return C16494ak.m113077i(str);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m114222c(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String[] strArrSplit2 = str.split("_");
            if (strArrSplit2.length < 4) {
                return false;
            }
            String str2 = strArrSplit2[3];
            return (TextUtils.isEmpty(str2) || (strArrSplit = C16528z.m113184a(str2).split("\\|")) == null || strArrSplit.length == 0) ? false : true;
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public static double m114223d(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        try {
            String[] strArrSplit = str.split("_");
            if (strArrSplit.length < 4) {
                return 0.0d;
            }
            String str2 = strArrSplit[3];
            if (TextUtils.isEmpty(str2)) {
                return 0.0d;
            }
            String[] strArrSplit2 = C16528z.m113184a(str2).split("\\|");
            if (strArrSplit2.length > 0) {
                return Double.parseDouble(strArrSplit2[0]);
            }
        } catch (Exception unused) {
        }
        return 0.0d;
    }
}
