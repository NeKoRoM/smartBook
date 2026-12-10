package com.bytedance.sdk.component.adexpress.YFl.p117Sg;

import com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl;
import com.bytedance.sdk.component.utils.YoT;
import com.json.C13832nb;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class qsH {
    private static YFl YFl;

    public static void AlY() {
        AbstractC5992tN.m57031Sg(C5994wN.qsH(), m57028Sg(), "temp_pkg_info.json");
        YFl = null;
    }

    /* JADX INFO: renamed from: Sg */
    public static synchronized YFl m57028Sg() {
        return YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m57029Sg(YFl yFl) {
        return AbstractC5992tN.m57032tN(m57028Sg(), yFl);
    }

    public static void YFl() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            File file = new File(C5994wN.qsH(), "temp_pkg_info.json");
            long length = file.length();
            Long lValueOf = Long.valueOf(length);
            if (length > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[lValueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    YFl YFl2 = YFl.YFl(new JSONObject(new String(bArr, C13832nb.f102272N)));
                    if (YFl2 != null) {
                        YFl = YFl2;
                        YFl.m57073tN();
                    }
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        YoT.YFl("Version", "version init error", th);
                        if (fileInputStream != null) {
                            try {
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        return;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
    }

    public static synchronized void YFl(YFl yFl) {
        if (yFl != null) {
            if (yFl.DSW()) {
                YFl = yFl;
            }
        }
    }

    public static boolean YFl(String str) {
        return AbstractC5992tN.YFl(m57028Sg(), str);
    }

    /* JADX INFO: renamed from: tN */
    public static void m57030tN() {
        AbstractC5992tN.YFl(C5994wN.qsH(), m57028Sg(), "temp_pkg_info.json");
    }
}
