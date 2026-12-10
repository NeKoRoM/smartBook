package com.yandex.mobile.ads.impl;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zb */
/* JADX INFO: loaded from: classes7.dex */
public final class C22883zb {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final CopyOnWriteArraySet<Logger> f161862a = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Map<String, String> f161863b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f161864c = 0;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = k81.class.getPackage();
        String name = r2 != null ? r2.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = k81.class.getName();
        Intrinsics.m151743i(name2, "getName(...)");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = cd0.class.getName();
        Intrinsics.m151743i(name3, "getName(...)");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = ix1.class.getName();
        Intrinsics.m151743i(name4, "getName(...)");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttplib.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f161863b = MapsKt.m151201B(linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public static void m143535a() {
        for (Map.Entry<String, String> entry : f161863b.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Logger logger = Logger.getLogger(key);
            if (f161862a.add(logger)) {
                logger.setUseParentHandlers(false);
                logger.setLevel(Log.isLoggable(value, 3) ? Level.FINE : Log.isLoggable(value, 4) ? Level.INFO : Level.WARNING);
                logger.addHandler(C21258ac.f149882a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m143536a(@NotNull String loggerName, int i3, @NotNull String message, @Nullable Throwable th) {
        int iMin;
        Intrinsics.m151744j(loggerName, "loggerName");
        Intrinsics.m151744j(message, "message");
        String strE1 = f161863b.get(loggerName);
        if (strE1 == null) {
            strE1 = StringsKt.m158069E1(loggerName, 23);
        }
        if (Log.isLoggable(strE1, i3)) {
            if (th != null) {
                message = message + "\n" + Log.getStackTraceString(th);
            }
            int length = message.length();
            int i4 = 0;
            while (i4 < length) {
                int iJ0 = StringsKt.m158033j0(message, '\n', i4, false, 4, null);
                if (iJ0 == -1) {
                    iJ0 = length;
                }
                while (true) {
                    iMin = Math.min(iJ0, i4 + 4000);
                    String strSubstring = message.substring(i4, iMin);
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                    Log.println(i3, strE1, strSubstring);
                    if (iMin >= iJ0) {
                        break;
                    } else {
                        i4 = iMin;
                    }
                }
                i4 = iMin + 1;
            }
        }
    }
}
