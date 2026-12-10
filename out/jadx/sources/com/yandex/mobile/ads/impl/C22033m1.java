package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.SystemClock;
import android.webkit.URLUtil;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C22033m1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21280ak f155317a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m1$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private static final AtomicLong f155318a = new AtomicLong(SystemClock.elapsedRealtime() - 2000);

        /* JADX INFO: renamed from: a */
        public static boolean m138743a() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long andSet = jElapsedRealtime - f155318a.getAndSet(jElapsedRealtime);
            return !(0 <= andSet && andSet < 1001);
        }
    }

    public /* synthetic */ C22033m1(lo1 lo1Var) {
        this(lo1Var, new C21280ak(lo1Var));
    }

    public C22033m1(@NotNull lo1 sdkEnvironmentModule, @NotNull C21280ak browserAdActivityLauncher) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(browserAdActivityLauncher, "browserAdActivityLauncher");
        this.f155317a = browserAdActivityLauncher;
    }

    /* JADX INFO: renamed from: a */
    public final void m138742a(@Nullable Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7 adResponse, @NotNull ij1 reporter, @NotNull String url, @NotNull C22296q7 receiver) {
        EnumC22256pm enumC22256pm;
        String value;
        boolean z2 = true;
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(receiver, "receiver");
        if (context == null || !a.m138743a()) {
            return;
        }
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        if (un1VarM142488a != null && (value = un1VarM142488a.m141548n()) != null) {
            EnumC22256pm.f156789c.getClass();
            Intrinsics.m151744j(value, "value");
            EnumC22256pm[] enumC22256pmArrValues = EnumC22256pm.values();
            int length = enumC22256pmArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    enumC22256pm = null;
                    break;
                }
                enumC22256pm = enumC22256pmArrValues[i4];
                if (Intrinsics.m151739e(enumC22256pm.m139837a(), value)) {
                    break;
                } else {
                    i4++;
                }
            }
        } else {
            enumC22256pm = null;
            break;
        }
        if ((!Intrinsics.m151739e(null, Boolean.TRUE) || enumC22256pm != null) && EnumC22256pm.f156790d != enumC22256pm) {
            z2 = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_type", "default");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151553c;
        reporter.mo137495a(linkedHashMap);
        if (receiver != null) {
            receiver.mo134130a(9, null);
        }
        if (z2) {
            int i5 = l12.f154853a;
            if (l12.C21965a.m138364a(url)) {
                this.f155317a.m134007a(context, adResponse, receiver, adConfiguration, url);
                return;
            }
        }
        if (new n12(new m12()).m139011a(context, url)) {
            receiver.mo134130a(7, null);
        } else if (URLUtil.isNetworkUrl(url)) {
            this.f155317a.m134007a(context, adResponse, receiver, adConfiguration, url);
        }
    }
}
