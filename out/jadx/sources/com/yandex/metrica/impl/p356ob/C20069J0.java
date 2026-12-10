package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20069J0 {

    /* JADX INFO: renamed from: a */
    private static final Set<Integer> f145432a;

    /* JADX INFO: renamed from: b */
    private static final EnumSet<EnumC20767k1> f145433b;

    /* JADX INFO: renamed from: c */
    private static final EnumSet<EnumC20767k1> f145434c;

    /* JADX INFO: renamed from: d */
    private static final EnumSet<EnumC20767k1> f145435d;

    /* JADX INFO: renamed from: e */
    private static final EnumSet<EnumC20767k1> f145436e;

    /* JADX INFO: renamed from: f */
    private static final EnumSet<EnumC20767k1> f145437f;

    /* JADX INFO: renamed from: g */
    private static final EnumSet<EnumC20767k1> f145438g;

    /* JADX INFO: renamed from: h */
    private static final EnumSet<EnumC20767k1> f145439h;

    /* JADX INFO: renamed from: i */
    public static final List<Integer> f145440i;

    /* JADX INFO: renamed from: j */
    public static final List<Integer> f145441j;

    static {
        Integer[] numArr = {Integer.valueOf(EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF.m132437b()), Integer.valueOf(EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF.m132437b()), Integer.valueOf(EnumC20767k1.EVENT_TYPE_EXCEPTION_USER.m132437b()), Integer.valueOf(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF.m132437b()), Integer.valueOf(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE.m132437b()), Integer.valueOf(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT.m132437b()), Integer.valueOf(EnumC20767k1.EVENT_TYPE_ANR.m132437b())};
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < 7; i3++) {
            hashSet.add(numArr[i3]);
        }
        f145432a = Collections.unmodifiableSet(hashSet);
        EnumC20767k1 enumC20767k1 = EnumC20767k1.EVENT_TYPE_UNDEFINED;
        EnumC20767k1 enumC20767k2 = EnumC20767k1.EVENT_TYPE_SEND_REFERRER;
        EnumC20767k1 enumC20767k3 = EnumC20767k1.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        EnumC20767k1 enumC20767k4 = EnumC20767k1.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        EnumC20767k1 enumC20767k5 = EnumC20767k1.EVENT_TYPE_ACTIVATION;
        EnumC20767k1 enumC20767k6 = EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH;
        EnumC20767k1 enumC20767k7 = EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        EnumC20767k1 enumC20767k8 = EnumC20767k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF;
        f145433b = EnumSet.of(enumC20767k1, EnumC20767k1.EVENT_TYPE_PURGE_BUFFER, enumC20767k2, enumC20767k3, enumC20767k4, enumC20767k5, enumC20767k6, enumC20767k7, enumC20767k8);
        EnumC20767k1 enumC20767k9 = EnumC20767k1.EVENT_TYPE_SET_USER_INFO;
        EnumC20767k1 enumC20767k10 = EnumC20767k1.EVENT_TYPE_REPORT_USER_INFO;
        EnumC20767k1 enumC20767k11 = EnumC20767k1.EVENT_TYPE_INIT;
        EnumC20767k1 enumC20767k12 = EnumC20767k1.EVENT_TYPE_APP_UPDATE;
        f145434c = EnumSet.of(enumC20767k9, enumC20767k10, EnumC20767k1.EVENT_TYPE_IDENTITY, enumC20767k1, enumC20767k11, enumC20767k12, enumC20767k2, EnumC20767k1.EVENT_TYPE_ALIVE, EnumC20767k1.EVENT_TYPE_STARTUP, enumC20767k3, enumC20767k4, enumC20767k5, enumC20767k6, enumC20767k7, enumC20767k8, EnumC20767k1.EVENT_TYPE_WEBVIEW_SYNC);
        EnumC20767k1 enumC20767k13 = EnumC20767k1.EVENT_TYPE_UPDATE_FOREGROUND_TIME;
        EnumC20767k1 enumC20767k14 = EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        f145435d = EnumSet.of(enumC20767k13, enumC20767k9, enumC20767k10, enumC20767k14);
        EnumC20767k1 enumC20767k15 = EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED;
        EnumC20767k1 enumC20767k16 = EnumC20767k1.EVENT_TYPE_REGULAR;
        f145436e = EnumSet.of(enumC20767k15, enumC20767k14, EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, EnumC20767k1.EVENT_TYPE_EXCEPTION_USER, EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, enumC20767k6, enumC20767k7, EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH, EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_CRASHPAD_CRASH_PROTOBUF, enumC20767k8, enumC20767k16);
        f145437f = EnumSet.of(EnumC20767k1.EVENT_TYPE_DIAGNOSTIC, EnumC20767k1.EVENT_TYPE_DIAGNOSTIC_STATBOX, EnumC20767k1.EVENT_TYPE_DIAGNOSTIC_DISABLE_STAT_SENDING, EnumC20767k1.EVENT_TYPE_APPMETRICA_DIAGNOSTICS);
        f145438g = EnumSet.of(enumC20767k16);
        f145439h = EnumSet.of(enumC20767k6, enumC20767k7, enumC20767k8);
        f145440i = Arrays.asList(Integer.valueOf(enumC20767k11.m132437b()), Integer.valueOf(EnumC20767k1.EVENT_TYPE_FIRST_ACTIVATION.m132437b()), Integer.valueOf(enumC20767k2.m132437b()), Integer.valueOf(enumC20767k12.m132437b()));
        f145441j = Arrays.asList(Integer.valueOf(EnumC20767k1.EVENT_TYPE_CLEANUP.m132437b()));
    }

    /* JADX INFO: renamed from: a */
    public static C20766k0 m130568a() {
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_DIAGNOSTIC_DISABLE_STAT_SENDING.m132437b();
        try {
            c20766k0.f147786b = new JSONObject().put("stat_sending", new JSONObject().put("disabled", true)).toString();
        } catch (Throwable unused) {
        }
        return c20766k0;
    }

    /* JADX INFO: renamed from: a */
    public static C20766k0 m130569a(@NonNull String str, @NonNull C20066Im c20066Im) {
        return m130570a(str, EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, c20066Im);
    }

    /* JADX INFO: renamed from: a */
    private static C20766k0 m130570a(@Nullable String str, @NonNull EnumC20767k1 enumC20767k1, @NonNull C20066Im c20066Im) {
        C20292S c20292s = new C20292S("", "", enumC20767k1.m132437b(), 0, c20066Im);
        if (str != null) {
            c20292s.m131278i(str);
        }
        return c20292s;
    }

    /* JADX INFO: renamed from: a */
    static C20766k0 m130571a(String str, String str2, boolean z2, @NonNull C20066Im c20066Im) {
        HashMap map = new HashMap();
        map.put("type", str);
        map.put("link", str2);
        map.put("auto", Boolean.valueOf(z2));
        return new C20292S(C21166ym.m133504g(map), "", EnumC20767k1.EVENT_TYPE_APP_OPEN.m132437b(), 0, c20066Im);
    }

    /* JADX INFO: renamed from: a */
    static C20766k0 m130572a(@Nullable String str, @NonNull byte[] bArr, @NonNull C20066Im c20066Im) {
        return new C20292S(bArr, str, EnumC20767k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF.m132437b(), c20066Im);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m130573a(int i3) {
        return f145437f.contains(EnumC20767k1.m132435a(i3));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m130574a(EnumC20767k1 enumC20767k1) {
        return !f145433b.contains(enumC20767k1);
    }

    /* JADX INFO: renamed from: b */
    public static C20766k0 m130575b(@NonNull String str, @NonNull C20066Im c20066Im) {
        return m130570a(str, EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, c20066Im);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m130576b(int i3) {
        return f145435d.contains(EnumC20767k1.m132435a(i3));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m130577b(EnumC20767k1 enumC20767k1) {
        return !f145434c.contains(enumC20767k1);
    }

    /* JADX INFO: renamed from: c */
    static C20766k0 m130578c(@Nullable String str, @NonNull C20066Im c20066Im) {
        return m130570a(str, EnumC20767k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF, c20066Im);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m130579c(int i3) {
        return f145436e.contains(EnumC20767k1.m132435a(i3));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m130580d(int i3) {
        return !f145439h.contains(EnumC20767k1.m132435a(i3));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m130581e(int i3) {
        return f145438g.contains(EnumC20767k1.m132435a(i3));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m130582f(int i3) {
        return f145432a.contains(Integer.valueOf(i3));
    }
}
