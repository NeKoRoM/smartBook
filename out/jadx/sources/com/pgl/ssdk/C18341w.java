package com.pgl.ssdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.Display;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: com.pgl.ssdk.w */
/* JADX INFO: loaded from: classes7.dex */
public class C18341w {

    /* JADX INFO: renamed from: a */
    private static volatile DisplayManager.DisplayListener f130554a;

    /* JADX INFO: renamed from: b */
    private static volatile boolean f130555b;

    /* JADX INFO: renamed from: c */
    private static String f130556c;

    /* JADX INFO: renamed from: d */
    private static String f130557d;

    /* JADX INFO: renamed from: e */
    private static String f130558e;

    /* JADX INFO: renamed from: f */
    private static DisplayManager f130559f;

    /* JADX INFO: renamed from: com.pgl.ssdk.w$a */
    /* JADX INFO: loaded from: classes9.dex */
    static class a implements DisplayManager.DisplayListener {
        a() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i3) {
            C18341w.m119339a(i3, 1);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i3) {
            C18341w.m119339a(i3, 3);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i3) {
            C18341w.m119339a(i3, 2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m119338a(Display display) {
        String name = display.getName();
        Object objM119224a = C18299J.m119224a(display, display.getClass(), "getType", new Class[0], new Object[0]);
        Object objM119224a2 = C18299J.m119224a(display, display.getClass(), "getOwnerPackageName", new Class[0], new Object[0]);
        Object objM119223a = C18299J.m119223a(null, display.getClass(), "TYPE_VIRTUAL", null);
        return String.format("%s#%s#%b", objM119224a2, name, Boolean.valueOf((objM119224a == null || objM119223a == null || ((Integer) objM119224a).intValue() != ((Integer) objM119223a).intValue()) ? false : true));
    }

    /* JADX INFO: renamed from: a */
    static void m119339a(int i3, int i4) {
        if (i3 != 0) {
            try {
                Display display = f130559f.getDisplay(i3);
                String strM119338a = display != null ? m119338a(display) : "pd";
                if (i4 == 1) {
                    if (strM119338a.equals(f130556c)) {
                        return;
                    }
                    f130556c = strM119338a;
                } else if (i4 == 2) {
                    if (strM119338a.equals(f130557d)) {
                        return;
                    }
                    f130557d = strM119338a;
                } else {
                    if (i4 != 3 || strM119338a.equals(f130558e)) {
                        return;
                    }
                    f130558e = strM119338a;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m119340a(Context context) {
        String string;
        Display[] displays;
        if (f130556c != null || f130557d != null || f130558e != null) {
            return true;
        }
        if (context != null) {
            if (f130559f == null) {
                f130559f = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
            }
            DisplayManager displayManager = f130559f;
            if (displayManager == null || (displays = displayManager.getDisplays()) == null) {
                string = "";
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i3 = 0; i3 < displays.length; i3++) {
                    Display display = displays[i3];
                    if (display != null && display.getDisplayId() != 0) {
                        stringBuffer.append(m119338a(displays[i3]));
                        if (i3 != displays.length - 1) {
                            stringBuffer.append(StringUtils.COMMA);
                        }
                    }
                }
                string = stringBuffer.toString();
            }
            if (!TextUtils.isEmpty(string)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static void m119341b(Context context) {
        HandlerC18306Q handlerC18306QM119235c;
        if (f130555b) {
            return;
        }
        f130555b = true;
        if (f130554a == null) {
            f130554a = new a();
        }
        if (f130559f == null) {
            f130559f = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
        }
        if (f130559f == null || (handlerC18306QM119235c = C18302M.m119232a().m119235c()) == null) {
            return;
        }
        try {
            f130559f.registerDisplayListener(f130554a, handlerC18306QM119235c);
        } catch (Exception unused) {
        }
    }
}
