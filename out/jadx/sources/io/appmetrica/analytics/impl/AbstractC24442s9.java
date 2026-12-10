package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC24442s9 {

    /* JADX INFO: renamed from: a */
    public static final Set f165690a;

    /* JADX INFO: renamed from: b */
    public static final EnumSet f165691b;

    /* JADX INFO: renamed from: c */
    public static final EnumSet f165692c;

    /* JADX INFO: renamed from: d */
    public static final EnumSet f165693d;

    /* JADX INFO: renamed from: e */
    public static final EnumSet f165694e;

    /* JADX INFO: renamed from: f */
    public static final EnumSet f165695f;

    /* JADX INFO: renamed from: g */
    public static final EnumSet f165696g;

    /* JADX INFO: renamed from: h */
    public static final EnumSet f165697h;

    /* JADX INFO: renamed from: i */
    public static final List f165698i;

    /* JADX INFO: renamed from: j */
    public static final List f165699j;

    static {
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        f165690a = CollectionUtils.unmodifiableSetOf(5892, 5896, 5891, 5889, 5890, 5968);
        EnumC23871Wa enumC23871Wa2 = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        EnumC23871Wa enumC23871Wa3 = EnumC23871Wa.EVENT_TYPE_PURGE_BUFFER;
        EnumC23871Wa enumC23871Wa4 = EnumC23871Wa.EVENT_TYPE_SEND_REFERRER;
        EnumC23871Wa enumC23871Wa5 = EnumC23871Wa.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        EnumC23871Wa enumC23871Wa6 = EnumC23871Wa.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        EnumC23871Wa enumC23871Wa7 = EnumC23871Wa.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        EnumC23871Wa enumC23871Wa8 = EnumC23871Wa.EVENT_TYPE_SET_SESSION_EXTRA;
        f165691b = EnumSet.of(enumC23871Wa2, enumC23871Wa3, enumC23871Wa4, enumC23871Wa5, enumC23871Wa6, EnumC23871Wa.EVENT_TYPE_ACTIVATION, enumC23871Wa7, enumC23871Wa8);
        f165692c = EnumSet.of(EnumC23871Wa.EVENT_TYPE_UPDATE_FOREGROUND_TIME, enumC23871Wa);
        EnumC23871Wa enumC23871Wa9 = EnumC23871Wa.EVENT_TYPE_REGULAR;
        f165693d = EnumSet.of(enumC23871Wa, EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, EnumC23871Wa.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, EnumC23871Wa.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, EnumC23871Wa.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, enumC23871Wa7, enumC23871Wa9, EnumC23871Wa.EVENT_CLIENT_EXTERNAL_ATTRIBUTION, EnumC23871Wa.EVENT_TYPE_SEND_ECOMMERCE_EVENT, EnumC23871Wa.EVENT_TYPE_SEND_REVENUE_EVENT, EnumC23871Wa.EVENT_TYPE_SEND_AD_REVENUE_EVENT, enumC23871Wa3, EnumC23871Wa.EVENT_TYPE_INIT, EnumC23871Wa.EVENT_TYPE_SEND_USER_PROFILE, EnumC23871Wa.EVENT_TYPE_SET_USER_PROFILE_ID, enumC23871Wa4, enumC23871Wa5, enumC23871Wa6, EnumC23871Wa.EVENT_TYPE_FIRST_ACTIVATION, EnumC23871Wa.EVENT_TYPE_START, EnumC23871Wa.EVENT_TYPE_APP_OPEN, EnumC23871Wa.EVENT_TYPE_APP_UPDATE, EnumC23871Wa.EVENT_TYPE_ANR);
        f165694e = EnumSet.of(enumC23871Wa9);
        f165695f = EnumSet.of(enumC23871Wa9);
        f165696g = EnumSet.of(enumC23871Wa7);
        f165697h = EnumSet.of(EnumC23871Wa.EVENT_TYPE_ALIVE, enumC23871Wa3, enumC23871Wa8);
        f165698i = Arrays.asList(0, 6145, 4097, 8224);
        f165699j = Arrays.asList(12290);
    }
}
