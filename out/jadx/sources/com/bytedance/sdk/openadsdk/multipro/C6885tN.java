package com.bytedance.sdk.openadsdk.multipro;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.C6130lG;
import com.bytedance.sdk.component.utils.YoT;
import com.json.C14170v8;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.tN */
/* JADX INFO: loaded from: classes.dex */
public class C6885tN {

    /* JADX INFO: renamed from: Sg */
    private static final AtomicBoolean f67201Sg = new AtomicBoolean(false);
    private static boolean YFl = true;

    /* JADX INFO: renamed from: Sg */
    private static String m59828Sg() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            return (String) ((Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix")).get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: Sg */
    private static void m59829Sg(Context context) throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        Throwable th;
        String strM59828Sg = m59828Sg();
        File file = new File(context.getDir(TextUtils.isEmpty(strM59828Sg) ? C14170v8.h.f104145K : "webview_".concat(String.valueOf(strM59828Sg)), 0).getPath(), "webview_data.lock");
        file.getAbsolutePath();
        if (!file.exists()) {
            return;
        }
        FileChannel fileChannel = null;
        FileLock fileLockTryLock = null;
        fileChannel = null;
        fileChannel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                try {
                    channel = randomAccessFile.getChannel();
                    if (channel != null) {
                        try {
                            fileLockTryLock = channel.tryLock();
                        } catch (Exception unused) {
                            fileChannel = channel;
                            YFl(file);
                            if (fileChannel != null) {
                                try {
                                    fileChannel.close();
                                } catch (Throwable th2) {
                                    th2.getMessage();
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                    return;
                                } catch (Throwable th3) {
                                    th3.getMessage();
                                    return;
                                }
                            }
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th5) {
                                    th5.getMessage();
                                }
                            }
                            if (randomAccessFile == null) {
                                throw th;
                            }
                            try {
                                randomAccessFile.close();
                                throw th;
                            } catch (Throwable th6) {
                                th6.getMessage();
                                throw th;
                            }
                        }
                    }
                    if (fileLockTryLock != null) {
                        fileLockTryLock.close();
                    } else {
                        YFl(file);
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th7) {
                            th7.getMessage();
                        }
                    }
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th8) {
                        th8.getMessage();
                    }
                } catch (Exception unused2) {
                }
            } catch (Throwable th9) {
                th = th9;
                channel = fileChannel;
                th = th;
                if (channel != null) {
                    channel.close();
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                randomAccessFile.close();
                throw th;
            }
        } catch (Exception unused3) {
            randomAccessFile = null;
        } catch (Throwable th10) {
            th = th10;
            randomAccessFile = null;
            channel = null;
            th = th;
            if (channel != null) {
                channel.close();
            }
            if (randomAccessFile == null) {
                throw th;
            }
            randomAccessFile.close();
            throw th;
        }
    }

    public static void YFl() {
        YFl = false;
    }

    public static void YFl(Context context) {
        if (context != null && YFl && f67201Sg.compareAndSet(false, true)) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    if (C6130lG.YFl(context)) {
                        m59829Sg(context);
                        return;
                    }
                    String strM57495Sg = C6130lG.m57495Sg(context);
                    try {
                        if (TextUtils.isEmpty(strM57495Sg)) {
                            strM57495Sg = context.getPackageName() + Process.myPid();
                        }
                        WebView.setDataDirectorySuffix(strM57495Sg);
                    } catch (IllegalStateException unused) {
                        YFl(strM57495Sg);
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th) {
                YoT.m57490Sg(th.getMessage());
            }
        }
    }

    private static void YFl(File file) {
        YFl(file, file.exists() ? file.delete() : false);
    }

    private static void YFl(File file, boolean z2) {
        if (!z2 || file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e3) {
            YoT.YFl("TTAD.TTMultiInitHelper", e3.getMessage());
        }
    }

    private static void YFl(String str) {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            Field field = (Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix");
            field.setAccessible(true);
            if (TextUtils.isEmpty((String) field.get(cls))) {
                field.set(cls, str);
            }
        } catch (Throwable unused) {
        }
    }
}
