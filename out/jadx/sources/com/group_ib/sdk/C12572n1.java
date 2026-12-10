package com.group_ib.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.provider.Settings;
import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C14170v8;
import java.util.UUID;

/* JADX INFO: renamed from: com.group_ib.sdk.n1 */
/* JADX INFO: loaded from: classes11.dex */
public final class C12572n1 {

    /* JADX INFO: renamed from: a */
    public static int f94340a = 2;

    /* JADX INFO: renamed from: b */
    public static HandlerThread f94341b;

    /* JADX INFO: renamed from: c */
    public static HandlerC12596t1 f94342c;

    /* JADX INFO: renamed from: d */
    public static final String f94343d = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: e */
    public static String f94344e = null;

    /* JADX INFO: renamed from: f */
    public static SharedPreferences f94345f = null;

    /* JADX INFO: renamed from: g */
    public static boolean f94346g = false;

    /* JADX INFO: renamed from: h */
    public static boolean f94347h = false;

    /* JADX INFO: renamed from: a */
    public static synchronized void m89087a() {
        try {
            f94341b = null;
            HandlerC12596t1 handlerC12596t1 = f94342c;
            if (handlerC12596t1 != null) {
                handlerC12596t1.sendEmptyMessage(2);
            }
            f94347h = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m89088b(int i3) {
        try {
            if (f94340a != i3) {
                f94340a = i3;
                SharedPreferences sharedPreferences = f94345f;
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(AppLovinEventTypes.USER_COMPLETED_LEVEL, C12564l1.m89066b(f94340a));
                    editorEdit.apply();
                }
                HandlerC12596t1 handlerC12596t1 = f94342c;
                if (handlerC12596t1 != null) {
                    handlerC12596t1.sendEmptyMessage(5);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m89089c(int i3, int i4, String str, String str2) {
        String str3;
        if (C12512b.m88985a(f94340a) >= i4) {
            synchronized (C12572n1.class) {
                try {
                    C12557k c12557k = new C12557k(i3, str == null ? " " : str, str2);
                    HandlerC12596t1 handlerC12596t1 = f94342c;
                    if (handlerC12596t1 != null) {
                        handlerC12596t1.sendMessage(handlerC12596t1.obtainMessage(0, c12557k));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (C12610x.m89178f(f94346g)) {
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                str3 = C14170v8.i.f104246d + str + "]: ";
            } else {
                str3 = " ";
            }
            sb.append(str3);
            sb.append(str2);
            Log.v("GIBSDK", sb.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004a A[Catch: all -> 0x003e, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x000f, B:11:0x002d, B:14:0x0037, B:19:0x0043, B:18:0x0040, B:20:0x0046, B:22:0x004a, B:23:0x0056, B:24:0x0065, B:27:0x0076, B:26:0x0072), top: B:38:0x0003, inners: #0, #1 }] */
    /* JADX INFO: renamed from: d */
    public static synchronized void m89090d(Context context) {
        if (!f94347h && C12610x.m89184l() != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(C12610x.m89184l() + ".GIBSDK", 0);
            f94345f = sharedPreferences;
            if (sharedPreferences == null) {
                if (f94341b == null) {
                    HandlerThread handlerThread = new HandlerThread("GIBSDK Log Thread");
                    f94341b = handlerThread;
                    handlerThread.start();
                }
                f94342c = new HandlerC12596t1(f94341b.getLooper(), context, f94340a);
                f94344e = Settings.Secure.getString(context.getContentResolver(), "android_id");
                f94342c.sendEmptyMessage(4);
                f94346g = C12548i0.m89047d(context);
                f94347h = true;
                return;
            }
            String string = sharedPreferences.getString(AppLovinEventTypes.USER_COMPLETED_LEVEL, null);
            if (string != null) {
                try {
                    f94340a = C12564l1.m89065a(string);
                } catch (Exception unused) {
                    f94340a = 2;
                }
            } else {
                m89088b(2);
            }
            if (f94341b == null) {
                HandlerThread handlerThread2 = new HandlerThread("GIBSDK Log Thread");
                f94341b = handlerThread2;
                handlerThread2.start();
            }
            f94342c = new HandlerC12596t1(f94341b.getLooper(), context, f94340a);
            try {
                f94344e = Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Exception unused2) {
                f94344e = "unknown";
            }
            f94342c.sendEmptyMessage(4);
            f94346g = C12548i0.m89047d(context);
            f94347h = true;
            return;
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m89091e(String str, String str2) {
        String str3;
        if (C12610x.m89178f(f94346g)) {
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                str3 = C14170v8.i.f104246d + str + "] ";
            } else {
                str3 = " ";
            }
            sb.append(str3);
            sb.append(str2);
            Log.d("GIBSDK", sb.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m89092f(String str, String str2, Exception exc) {
        String str3;
        if (C12610x.m89178f(f94346g)) {
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                str3 = C14170v8.i.f104246d + str + "] ";
            } else {
                str3 = " ";
            }
            sb.append(str3);
            sb.append(str2);
            Log.e("GIBSDK", sb.toString(), exc);
        }
    }

    /* JADX INFO: renamed from: g */
    public static synchronized void m89093g() {
        HandlerC12596t1 handlerC12596t1 = f94342c;
        if (handlerC12596t1 != null) {
            handlerC12596t1.sendEmptyMessage(3);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m89094h(String str, String str2) {
        m89089c(1, 1, str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m89095i(String str, String str2, Exception exc) {
        String str3;
        if (C12512b.m88985a(f94340a) >= 1) {
            synchronized (C12572n1.class) {
                try {
                    C12557k c12557k = new C12557k(str == null ? " " : str, str2, exc);
                    HandlerC12596t1 handlerC12596t1 = f94342c;
                    if (handlerC12596t1 != null) {
                        handlerC12596t1.sendMessage(handlerC12596t1.obtainMessage(0, c12557k));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (C12610x.m89178f(f94346g)) {
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                str3 = C14170v8.i.f104246d + str + "] ";
            } else {
                str3 = " ";
            }
            sb.append(str3);
            sb.append(str2);
            Log.e("GIBSDK", sb.toString(), exc);
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m89096j(int i3) {
        int iM88985a = C12512b.m88985a(f94340a);
        if (i3 != 0) {
            return iM88985a >= i3 - 1 || C12610x.m89178f(f94346g);
        }
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static synchronized void m89097k() {
        f94342c.sendEmptyMessage(8);
    }

    /* JADX INFO: renamed from: l */
    public static void m89098l(String str, String str2) {
        m89089c(3, 3, str, str2);
    }

    /* JADX INFO: renamed from: m */
    public static synchronized void m89099m() {
        f94342c.sendEmptyMessage(7);
    }

    /* JADX INFO: renamed from: n */
    public static void m89100n(String str, String str2) {
        m89089c(4, 4, str, str2);
    }
}
