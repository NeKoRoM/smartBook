package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.qsH.C6119vc;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: loaded from: classes10.dex */
public class Cfr implements Thread.UncaughtExceptionHandler {
    public static volatile boolean YFl;

    /* JADX INFO: renamed from: Sg */
    private final Thread.UncaughtExceptionHandler f67426Sg = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: renamed from: tN */
    private String f67427tN;

    private Cfr() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        m60044Sg();
    }

    /* JADX INFO: renamed from: Sg */
    private void m60044Sg() {
        Context contextYFl = C6707lG.YFl();
        if (contextYFl == null) {
            return;
        }
        try {
            File file = new File(contextYFl.getFilesDir(), "TTCache");
            file.mkdirs();
            this.f67427tN = file.getPath();
        } catch (Throwable unused) {
        }
    }

    public static Cfr YFl() {
        return new Cfr();
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x010f A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0116 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    private void YFl(Thread thread, Throwable th) {
        FileOutputStream fileOutputStream;
        int i3;
        boolean z2;
        FileInputStream fileInputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        FileInputStream fileInputStream2 = null;
        fileInputStream = null;
        try {
            if (TextUtils.isEmpty(this.f67427tN)) {
                m60044Sg();
            }
            if (TextUtils.isEmpty(this.f67427tN)) {
                return;
            }
            File file = new File(this.f67427tN, "tt_crash_count.properties");
            if (!file.exists() || !file.isFile() || !file.canRead()) {
                Properties properties = new Properties();
                properties.setProperty("crash_count", "1");
                properties.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                fileOutputStream = new FileOutputStream(file);
                try {
                    properties.store(fileOutputStream, "tt_crash_info");
                    com.bytedance.sdk.component.utils.YoT.YFl("TTCrashHandler", "==first");
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Throwable unused) {
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTCrashHandler", "crash count error", th);
                        if (fileOutputStream != null) {
                            try {
                                return;
                            } catch (Throwable unused3) {
                                return;
                            }
                        }
                        return;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                    }
                }
            }
            Properties properties2 = new Properties();
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                properties2.load(fileInputStream3);
                String property = properties2.getProperty("crash_count", "0");
                String property2 = properties2.getProperty("crash_last_time", "0");
                int iIntValue = Integer.valueOf(property).intValue();
                long jLongValue = Long.valueOf(property2).longValue();
                int i4 = 0;
                if (System.currentTimeMillis() - jLongValue < 300000) {
                    i3 = iIntValue + 1;
                    z2 = false;
                } else {
                    i3 = 1;
                    z2 = true;
                }
                boolean z3 = i3 >= 3;
                if (!z3) {
                    i4 = i3;
                }
                com.bytedance.sdk.component.utils.YoT.YFl("TTCrashHandler", "==" + i4 + ", " + z3 + ", " + z2);
                if (z3) {
                    try {
                        file.delete();
                    } catch (Throwable unused6) {
                    }
                } else {
                    properties2.setProperty("crash_count", String.valueOf(i4));
                    if (z2) {
                        properties2.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                    }
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        properties2.store(fileOutputStream, "tt_crash_info");
                        fileOutputStream2 = fileOutputStream;
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = fileInputStream3;
                        com.bytedance.sdk.component.utils.YoT.YFl("TTCrashHandler", "crash count error", th);
                        if (fileOutputStream != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                if (z3) {
                    m60045tN();
                }
                fileOutputStream = fileOutputStream2;
                fileInputStream2 = fileInputStream3;
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m60045tN() {
        try {
            Method methodYFl = com.bytedance.sdk.component.utils.VOe.YFl("com.bytedance.sdk.openadsdk.TTC2Proxy", "a", Context.class);
            if (methodYFl != null) {
                methodYFl.invoke(null, C6707lG.YFl());
            }
        } catch (Throwable unused) {
        }
        try {
            Method methodYFl2 = com.bytedance.sdk.component.utils.VOe.YFl("com.bytedance.sdk.openadsdk.TTC3Proxy", "a", Context.class);
            if (methodYFl2 != null) {
                methodYFl2.invoke(null, C6707lG.YFl());
            }
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl();
        } catch (Throwable unused3) {
        }
        try {
            C5991Sg.m57018Sg();
        } catch (Throwable unused4) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        YFl = true;
        boolean zContains = false;
        C6119vc.YFl(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            YFl(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f67426Sg;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
