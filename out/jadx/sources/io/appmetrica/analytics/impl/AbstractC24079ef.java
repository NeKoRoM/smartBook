package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ef */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC24079ef {

    /* JADX INFO: renamed from: a */
    public static final Map f164711a;

    /* JADX INFO: renamed from: b */
    public static final SparseArray f164712b;

    /* JADX INFO: renamed from: c */
    public static final Map f164713c;

    /* JADX INFO: renamed from: d */
    public static final Map f164714d;

    static {
        HashMap map = new HashMap();
        EnumC23928Yj enumC23928Yj = EnumC23928Yj.FOREGROUND;
        map.put(enumC23928Yj, 0);
        EnumC23928Yj enumC23928Yj2 = EnumC23928Yj.BACKGROUND;
        map.put(enumC23928Yj2, 1);
        f164711a = Collections.unmodifiableMap(map);
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC23928Yj);
        sparseArray.put(1, enumC23928Yj2);
        f164712b = sparseArray;
        HashMap map2 = new HashMap();
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_INIT;
        map2.put(enumC23871Wa, 1);
        EnumC23871Wa enumC23871Wa2 = EnumC23871Wa.EVENT_TYPE_REGULAR;
        map2.put(enumC23871Wa2, 4);
        EnumC23871Wa enumC23871Wa3 = EnumC23871Wa.EVENT_TYPE_SEND_REFERRER;
        map2.put(enumC23871Wa3, 5);
        EnumC23871Wa enumC23871Wa4 = EnumC23871Wa.EVENT_TYPE_ALIVE;
        map2.put(enumC23871Wa4, 7);
        EnumC23871Wa enumC23871Wa5 = EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        map2.put(enumC23871Wa5, 26);
        EnumC23871Wa enumC23871Wa6 = EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT;
        map2.put(enumC23871Wa6, 26);
        EnumC23871Wa enumC23871Wa7 = EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        map2.put(enumC23871Wa7, 26);
        EnumC23871Wa enumC23871Wa8 = EnumC23871Wa.EVENT_TYPE_ANR;
        map2.put(enumC23871Wa8, 25);
        EnumC23871Wa enumC23871Wa9 = EnumC23871Wa.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC23871Wa9, 26);
        EnumC23871Wa enumC23871Wa10 = EnumC23871Wa.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC23871Wa10, 26);
        EnumC23871Wa enumC23871Wa11 = EnumC23871Wa.EVENT_TYPE_EXCEPTION_USER_PROTOBUF;
        map2.put(enumC23871Wa11, 27);
        EnumC23871Wa enumC23871Wa12 = EnumC23871Wa.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF;
        map2.put(enumC23871Wa12, 27);
        EnumC23871Wa enumC23871Wa13 = EnumC23871Wa.EVENT_TYPE_FIRST_ACTIVATION;
        map2.put(enumC23871Wa13, 13);
        EnumC23871Wa enumC23871Wa14 = EnumC23871Wa.EVENT_TYPE_START;
        map2.put(enumC23871Wa14, 2);
        EnumC23871Wa enumC23871Wa15 = EnumC23871Wa.EVENT_TYPE_APP_OPEN;
        map2.put(enumC23871Wa15, 16);
        EnumC23871Wa enumC23871Wa16 = EnumC23871Wa.EVENT_TYPE_APP_UPDATE;
        map2.put(enumC23871Wa16, 17);
        EnumC23871Wa enumC23871Wa17 = EnumC23871Wa.EVENT_TYPE_PERMISSIONS;
        map2.put(enumC23871Wa17, 18);
        EnumC23871Wa enumC23871Wa18 = EnumC23871Wa.EVENT_TYPE_APP_FEATURES;
        map2.put(enumC23871Wa18, 19);
        EnumC23871Wa enumC23871Wa19 = EnumC23871Wa.EVENT_TYPE_SEND_USER_PROFILE;
        map2.put(enumC23871Wa19, 20);
        EnumC23871Wa enumC23871Wa20 = EnumC23871Wa.EVENT_TYPE_SEND_REVENUE_EVENT;
        map2.put(enumC23871Wa20, 21);
        EnumC23871Wa enumC23871Wa21 = EnumC23871Wa.EVENT_TYPE_SEND_AD_REVENUE_EVENT;
        map2.put(enumC23871Wa21, 40);
        EnumC23871Wa enumC23871Wa22 = EnumC23871Wa.EVENT_TYPE_SEND_ECOMMERCE_EVENT;
        map2.put(enumC23871Wa22, 35);
        map2.put(EnumC23871Wa.EVENT_TYPE_CLEANUP, 29);
        EnumC23871Wa enumC23871Wa23 = EnumC23871Wa.EVENT_TYPE_WEBVIEW_SYNC;
        map2.put(enumC23871Wa23, 38);
        EnumC23871Wa enumC23871Wa24 = EnumC23871Wa.EVENT_CLIENT_EXTERNAL_ATTRIBUTION;
        map2.put(enumC23871Wa24, 42);
        f164713c = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        C24467t8 c24467t8 = new C24467t8();
        C24623z8 c24623z8 = new C24623z8(new C23413D8());
        C24493u8 c24493u8 = new C24493u8();
        C24462t3 c24462t3 = new C24462t3(new C23413D8());
        C23620Lm c23620Lm = new C23620Lm(new C23413D8());
        C23972af c23972af = new C23972af();
        C23749R8 c23749r8M144550a = C23773S8.m144550a();
        c23749r8M144550a.f163777b = c23972af;
        c23749r8M144550a.f163778c = c23972af;
        C23773S8 c23773s8 = new C23773S8(c23749r8M144550a);
        C23749R8 c23749r8M144550a2 = C23773S8.m144550a();
        c23749r8M144550a2.f163777b = c24623z8;
        C23773S8 c23773s9 = new C23773S8(c23749r8M144550a2);
        C23749R8 c23749r8M144550a3 = C23773S8.m144550a();
        c23749r8M144550a3.f163777b = c24462t3;
        C23773S8 c23773s10 = new C23773S8(c23749r8M144550a3);
        C23749R8 c23749r8M144550a4 = C23773S8.m144550a();
        c23749r8M144550a4.f163777b = c23620Lm;
        C23773S8 c23773s11 = new C23773S8(c23749r8M144550a4);
        C23749R8 c23749r8M144550a5 = C23773S8.m144550a();
        c23749r8M144550a5.f163776a = c24467t8;
        C23773S8 c23773s12 = new C23773S8(c23749r8M144550a5);
        C23749R8 c23749r8M144550a6 = C23773S8.m144550a();
        c23749r8M144550a6.f163777b = new C24404qn(new C24623z8());
        C23773S8 c23773s13 = new C23773S8(c23749r8M144550a6);
        map3.put(enumC23871Wa2, c23773s9);
        C23749R8 c23749r8M144550a7 = C23773S8.m144550a();
        c23749r8M144550a7.f163777b = new C24026cf();
        map3.put(enumC23871Wa3, new C23773S8(c23749r8M144550a7));
        C23749R8 c23749r8M144550a8 = C23773S8.m144550a();
        c23749r8M144550a8.f163776a = c24467t8;
        c23749r8M144550a8.f163777b = c24493u8;
        c23749r8M144550a8.f163780e = new C23820U7();
        c23749r8M144550a8.f163781f = new C23844V7();
        map3.put(enumC23871Wa4, new C23773S8(c23749r8M144550a8));
        map3.put(enumC23871Wa9, c23773s8);
        map3.put(enumC23871Wa10, c23773s8);
        map3.put(enumC23871Wa11, c23773s10);
        map3.put(enumC23871Wa12, c23773s10);
        map3.put(enumC23871Wa5, c23773s10);
        map3.put(enumC23871Wa6, c23773s10);
        map3.put(enumC23871Wa7, c23773s10);
        map3.put(enumC23871Wa8, c23773s10);
        C23749R8 c23749r8M144550a9 = C23773S8.m144550a();
        c23749r8M144550a9.f163776a = new C24467t8();
        c23749r8M144550a9.f163777b = c24462t3;
        map3.put(enumC23871Wa14, new C23773S8(c23749r8M144550a9));
        EnumC23871Wa enumC23871Wa25 = EnumC23871Wa.EVENT_TYPE_CUSTOM_EVENT;
        C23749R8 c23749r8M144550a10 = C23773S8.m144550a();
        c23749r8M144550a10.f163779d = new C24053df();
        map3.put(enumC23871Wa25, new C23773S8(c23749r8M144550a10));
        map3.put(enumC23871Wa15, c23773s9);
        map3.put(enumC23871Wa17, c23773s12);
        map3.put(enumC23871Wa18, c23773s12);
        map3.put(enumC23871Wa19, c23773s10);
        map3.put(enumC23871Wa20, c23773s10);
        map3.put(enumC23871Wa21, c23773s10);
        map3.put(enumC23871Wa22, c23773s11);
        map3.put(enumC23871Wa, c23773s13);
        map3.put(enumC23871Wa16, c23773s13);
        map3.put(enumC23871Wa13, c23773s9);
        map3.put(enumC23871Wa23, c23773s9);
        map3.put(enumC23871Wa24, c23773s10);
        f164714d = Collections.unmodifiableMap(map3);
    }

    /* JADX INFO: renamed from: a */
    public static C24127g9 m145100a(Long l2, Long l3, Boolean bool) {
        C24127g9 c24127g9 = new C24127g9();
        if (l2 != null) {
            c24127g9.f164869a = l2.longValue();
            c24127g9.f164870b = ((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(l2.longValue() * 1000) / 1000;
        }
        if (l3 != null) {
            c24127g9.f164871c = l3.longValue();
        }
        if (bool != null) {
            c24127g9.f164872d = bool.booleanValue();
        }
        return c24127g9;
    }

    /* JADX INFO: renamed from: a */
    public static void m145101a(C24073e9 c24073e9) {
        C24020c9[] c24020c9Arr = c24073e9.f164687c;
        if (c24020c9Arr != null) {
            for (C24020c9 c24020c9 : c24020c9Arr) {
            }
        }
    }
}
