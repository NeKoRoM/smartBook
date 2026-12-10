package com.google.i18n.phonenumbers;

import com.google.i18n.phonenumbers.internal.MatcherApi;
import com.google.i18n.phonenumbers.internal.RegexBasedMatcher;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes12.dex */
public class ShortNumberInfo {

    /* JADX INFO: renamed from: c */
    private static final Logger f93214c = Logger.getLogger(ShortNumberInfo.class.getName());

    /* JADX INFO: renamed from: d */
    private static final ShortNumberInfo f93215d = new ShortNumberInfo(RegexBasedMatcher.m87686b());

    /* JADX INFO: renamed from: e */
    private static final Set f93216e;

    /* JADX INFO: renamed from: a */
    private final MatcherApi f93217a;

    /* JADX INFO: renamed from: b */
    private final Map f93218b = CountryCodeToRegionCodeMap.m87477a();

    /* JADX INFO: renamed from: com.google.i18n.phonenumbers.ShortNumberInfo$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C123781 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93219a;

        static {
            int[] iArr = new int[ShortNumberCost.values().length];
            f93219a = iArr;
            try {
                iArr[ShortNumberCost.PREMIUM_RATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93219a[ShortNumberCost.UNKNOWN_COST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93219a[ShortNumberCost.STANDARD_RATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93219a[ShortNumberCost.TOLL_FREE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum ShortNumberCost {
        TOLL_FREE,
        STANDARD_RATE,
        PREMIUM_RATE,
        UNKNOWN_COST
    }

    static {
        HashSet hashSet = new HashSet();
        f93216e = hashSet;
        hashSet.add("BR");
        hashSet.add("CL");
        hashSet.add("NI");
    }

    ShortNumberInfo(MatcherApi matcherApi) {
        this.f93217a = matcherApi;
    }
}
