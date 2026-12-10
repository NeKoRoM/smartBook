package org.apache.commons.lang3.time;

import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class DateFormatUtils {

    /* JADX INFO: renamed from: a */
    private static final TimeZone f185788a = FastTimeZone.m163578a();

    /* JADX INFO: renamed from: b */
    public static final FastDateFormat f185789b;

    /* JADX INFO: renamed from: c */
    public static final FastDateFormat f185790c;

    /* JADX INFO: renamed from: d */
    public static final FastDateFormat f185791d;

    /* JADX INFO: renamed from: e */
    public static final FastDateFormat f185792e;

    /* JADX INFO: renamed from: f */
    public static final FastDateFormat f185793f;

    /* JADX INFO: renamed from: g */
    public static final FastDateFormat f185794g;

    /* JADX INFO: renamed from: h */
    public static final FastDateFormat f185795h;

    /* JADX INFO: renamed from: i */
    public static final FastDateFormat f185796i;

    /* JADX INFO: renamed from: j */
    public static final FastDateFormat f185797j;

    /* JADX INFO: renamed from: k */
    public static final FastDateFormat f185798k;

    /* JADX INFO: renamed from: l */
    public static final FastDateFormat f185799l;

    /* JADX INFO: renamed from: m */
    public static final FastDateFormat f185800m;

    /* JADX INFO: renamed from: n */
    public static final FastDateFormat f185801n;

    /* JADX INFO: renamed from: o */
    public static final FastDateFormat f185802o;

    static {
        FastDateFormat fastDateFormatM163520a = FastDateFormat.m163520a("yyyy-MM-dd'T'HH:mm:ss");
        f185789b = fastDateFormatM163520a;
        f185790c = fastDateFormatM163520a;
        FastDateFormat fastDateFormatM163520a2 = FastDateFormat.m163520a("yyyy-MM-dd'T'HH:mm:ssZZ");
        f185791d = fastDateFormatM163520a2;
        f185792e = fastDateFormatM163520a2;
        FastDateFormat fastDateFormatM163520a3 = FastDateFormat.m163520a("yyyy-MM-dd");
        f185793f = fastDateFormatM163520a3;
        f185794g = fastDateFormatM163520a3;
        f185795h = FastDateFormat.m163520a("yyyy-MM-ddZZ");
        f185796i = FastDateFormat.m163520a("'T'HH:mm:ss");
        f185797j = FastDateFormat.m163520a("'T'HH:mm:ssZZ");
        FastDateFormat fastDateFormatM163520a4 = FastDateFormat.m163520a("HH:mm:ss");
        f185798k = fastDateFormatM163520a4;
        f185799l = fastDateFormatM163520a4;
        FastDateFormat fastDateFormatM163520a5 = FastDateFormat.m163520a("HH:mm:ssZZ");
        f185800m = fastDateFormatM163520a5;
        f185801n = fastDateFormatM163520a5;
        f185802o = FastDateFormat.m163521b("EEE, dd MMM yyyy HH:mm:ss Z", Locale.US);
    }
}
