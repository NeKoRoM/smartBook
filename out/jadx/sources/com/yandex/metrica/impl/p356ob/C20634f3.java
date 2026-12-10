package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.C21199l;
import com.yandex.metrica.C21201p;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f3 */
/* JADX INFO: loaded from: classes9.dex */
public final class C20634f3 {

    /* JADX INFO: renamed from: a */
    static C20998sg f147354a = new C20998sg(C20442Y.m131616g().m131619c(), new C21025tg());

    @NonNull
    /* JADX INFO: renamed from: a */
    public static YandexMetricaConfig m132057a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull String str) {
        f147354a.getClass();
        return C21199l.m133586a(yandexMetricaConfig).m133614h(Collections.singletonList(str)).m133617k();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static YandexMetricaConfig m132058a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull List<String> list) {
        f147354a.getClass();
        return C21199l.m133586a(yandexMetricaConfig).m133614h(list).m133617k();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m132059a(int i3) {
        f147354a.getClass();
        return C20740j1.m132294a(i3);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m132060a(Context context) {
        return f147354a.m132928a(context);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m132061a(@Nullable String str) {
        f147354a.getClass();
        return C19871B2.m130091c(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m132062a(int i3, String str, String str2, Map<String, String> map) {
        f147354a.m132929a(i3, str, str2, map);
    }

    /* JADX INFO: renamed from: a */
    public static void m132063a(@NonNull Context context, @NonNull IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        f147354a.m132930a(context, iIdentifierCallback, list);
    }

    /* JADX INFO: renamed from: a */
    public static void m132064a(@NonNull Context context, @Nullable Map<String, Object> map) {
        f147354a.m132931a(context, map);
    }

    /* JADX INFO: renamed from: a */
    public static void m132065a(Context context, boolean z2) {
        f147354a.m132932a(context, z2);
    }

    /* JADX INFO: renamed from: a */
    public static void m132066a(@NonNull C21201p.Ucc ucc, boolean z2) {
        f147354a.m132933a(ucc, z2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m132067a() {
        return f147354a.m132934a();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static String m132068b(@NonNull Context context) {
        return f147354a.m132935b(context);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static Future<String> m132069b() {
        return f147354a.m132936b();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static String m132070c(@NonNull Context context) {
        return f147354a.m132937c(context);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static Future<Boolean> m132071c() {
        return f147354a.m132938c();
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static String m132072d(@NonNull Context context) {
        return f147354a.m132939d(context);
    }

    /* JADX INFO: renamed from: d */
    public static void m132073d() {
        f147354a.m132940d();
    }
}
