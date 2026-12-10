package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ks0 {

    /* JADX INFO: renamed from: b */
    private static final Pattern f154770b = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: c */
    private static final Pattern f154771c = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f154772d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f154773a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ks0$a */
    @SourceDebugExtension
    public static final class C21953a {
        @JvmStatic
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: a */
        public static ks0 m138312a(@NotNull String str) {
            Intrinsics.m151744j(str, "<this>");
            Matcher matcher = ks0.f154770b.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + "\"").toString());
            }
            String strGroup = matcher.group(1);
            Intrinsics.m151743i(strGroup, "group(...)");
            Locale US = Locale.US;
            Intrinsics.m151743i(US, "US");
            Intrinsics.m151743i(strGroup.toLowerCase(US), "toLowerCase(...)");
            String strGroup2 = matcher.group(2);
            Intrinsics.m151743i(strGroup2, "group(...)");
            Intrinsics.m151743i(US, "US");
            Intrinsics.m151743i(strGroup2.toLowerCase(US), "toLowerCase(...)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = ks0.f154771c.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    String strSubstring = str.substring(iEnd);
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                    throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + strSubstring + "\" for: \"" + str + "\"").toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (StringsKt.m157971R(strGroup4, "'", false, 2, null) && StringsKt.m157980z(strGroup4, "'", false, 2, null) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        Intrinsics.m151743i(strGroup4, "substring(...)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            return new ks0(str, (String[]) arrayList.toArray(new String[0]));
        }
    }

    private ks0(String str) {
        this.f154773a = str;
    }

    public /* synthetic */ ks0(String str, String[] strArr) {
        this(str);
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof ks0) && Intrinsics.m151739e(((ks0) obj).f154773a, this.f154773a);
    }

    public final int hashCode() {
        return this.f154773a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.f154773a;
    }
}
