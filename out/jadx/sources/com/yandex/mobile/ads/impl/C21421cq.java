package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cq */
/* JADX INFO: loaded from: classes2.dex */
public final class C21421cq {

    /* JADX INFO: renamed from: j */
    private static final Pattern f151106j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k */
    private static final Pattern f151107k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l */
    private static final Pattern f151108l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m */
    private static final Pattern f151109m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f151110n = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f151111a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f151112b;

    /* JADX INFO: renamed from: c */
    private final long f151113c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final String f151114d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final String f151115e;

    /* JADX INFO: renamed from: f */
    private final boolean f151116f;

    /* JADX INFO: renamed from: g */
    private final boolean f151117g;

    /* JADX INFO: renamed from: h */
    private final boolean f151118h;

    /* JADX INFO: renamed from: i */
    private final boolean f151119i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cq$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a {
        /* JADX INFO: renamed from: a */
        private static int m135004a(int i3, int i4, String str, boolean z2) {
            while (i3 < i4) {
                char cCharAt = str.charAt(i3);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z2)) {
                    return i3;
                }
                i3++;
            }
            return i4;
        }

        /* JADX INFO: renamed from: a */
        private static long m135005a(int i3, String str) {
            int iM135004a = m135004a(0, i3, str, false);
            Matcher matcher = C21421cq.f151109m.matcher(str);
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int iK0 = -1;
            int i7 = -1;
            int i8 = -1;
            while (iM135004a < i3) {
                int iM135004a2 = m135004a(iM135004a + 1, i3, str, true);
                matcher.region(iM135004a, iM135004a2);
                if (i5 == -1 && matcher.usePattern(C21421cq.f151109m).matches()) {
                    String strGroup = matcher.group(1);
                    Intrinsics.m151743i(strGroup, "group(...)");
                    i5 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    Intrinsics.m151743i(strGroup2, "group(...)");
                    i7 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    Intrinsics.m151743i(strGroup3, "group(...)");
                    i8 = Integer.parseInt(strGroup3);
                } else if (i6 == -1 && matcher.usePattern(C21421cq.f151108l).matches()) {
                    String strGroup4 = matcher.group(1);
                    Intrinsics.m151743i(strGroup4, "group(...)");
                    i6 = Integer.parseInt(strGroup4);
                } else if (iK0 == -1 && matcher.usePattern(C21421cq.f151107k).matches()) {
                    String strGroup5 = matcher.group(1);
                    Intrinsics.m151743i(strGroup5, "group(...)");
                    Locale US = Locale.US;
                    Intrinsics.m151743i(US, "US");
                    String lowerCase = strGroup5.toLowerCase(US);
                    Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                    String strPattern = C21421cq.f151107k.pattern();
                    Intrinsics.m151743i(strPattern, "pattern(...)");
                    iK0 = StringsKt.m158035k0(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i4 == -1 && matcher.usePattern(C21421cq.f151106j).matches()) {
                    String strGroup6 = matcher.group(1);
                    Intrinsics.m151743i(strGroup6, "group(...)");
                    i4 = Integer.parseInt(strGroup6);
                }
                iM135004a = m135004a(iM135004a2 + 1, i3, str, false);
            }
            if (70 <= i4 && i4 < 100) {
                i4 += 1900;
            }
            if (i4 >= 0 && i4 < 70) {
                i4 += 2000;
            }
            if (i4 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iK0 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i6 || i6 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i5 < 0 || i5 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i7 < 0 || i7 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i8 < 0 || i8 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(v12.f159685d);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i4);
            gregorianCalendar.set(2, iK0 - 1);
            gregorianCalendar.set(5, i6);
            gregorianCalendar.set(11, i5);
            gregorianCalendar.set(12, i7);
            gregorianCalendar.set(13, i8);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        /* JADX WARN: Code duplicated, block: B:136:0x02ba A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:137:0x02bc  */
        /* JADX WARN: Code duplicated, block: B:8:0x0050 A[PHI: r17 r30 r37
          0x0050: PHI (r17v3 int) = (r17v0 int), (r17v0 int), (r17v0 int), (r17v0 int), (r17v4 int) binds: [B:110:0x023e, B:112:0x0251, B:114:0x0257, B:118:0x026b, B:7:0x004c] A[DONT_GENERATE, DONT_INLINE]
          0x0050: PHI (r30v3 java.lang.String) = 
          (r30v0 java.lang.String)
          (r30v0 java.lang.String)
          (r30v0 java.lang.String)
          (r30v0 java.lang.String)
          (r30v4 java.lang.String)
         binds: [B:110:0x023e, B:112:0x0251, B:114:0x0257, B:118:0x026b, B:7:0x004c] A[DONT_GENERATE, DONT_INLINE]
          0x0050: PHI (r37v2 java.util.List) = (r37v0 java.util.List), (r37v0 java.util.List), (r37v0 java.util.List), (r37v0 java.util.List), (r37v3 java.util.List) binds: [B:110:0x023e, B:112:0x0251, B:114:0x0257, B:118:0x026b, B:7:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static List m135006a(@NotNull be0 be0Var, @NotNull nb0 headers) {
            String str;
            int i3;
            int i4;
            List list;
            int i5;
            long j3;
            String str2;
            C21421cq c21421cq;
            String strSubstring;
            String str3;
            int i6;
            be0 url = be0Var;
            String str4 = "url";
            Intrinsics.m151744j(url, "url");
            Intrinsics.m151744j(headers, "headers");
            List listM139100d = headers.m139100d();
            int size = listM139100d.size();
            int i7 = 0;
            int i8 = 0;
            ArrayList arrayList = null;
            while (i8 < size) {
                String setCookie = (String) listM139100d.get(i8);
                Intrinsics.m151744j(url, str4);
                Intrinsics.m151744j(setCookie, "setCookie");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intrinsics.m151744j(url, str4);
                Intrinsics.m151744j(setCookie, "setCookie");
                byte[] bArr = v12.f159682a;
                int iM141827a = v12.m141827a(setCookie, ';', i7, setCookie.length());
                int iM141827a2 = v12.m141827a(setCookie, C13832nb.f102278T, i7, iM141827a);
                if (iM141827a2 == iM141827a) {
                    str = str4;
                } else {
                    String str5 = "<this>";
                    Intrinsics.m151744j(setCookie, "<this>");
                    int iM141823a = v12.m141823a(i7, iM141827a2, setCookie);
                    String strSubstring2 = setCookie.substring(iM141823a, v12.m141851b(iM141823a, iM141827a2, setCookie));
                    Intrinsics.m151743i(strSubstring2, "substring(...)");
                    if (strSubstring2.length() == 0) {
                        str = str4;
                    } else {
                        Intrinsics.m151744j(strSubstring2, "<this>");
                        int length = strSubstring2.length();
                        str = str4;
                        int i9 = 0;
                        while (true) {
                            if (i9 < length) {
                                int i10 = length;
                                char cCharAt = strSubstring2.charAt(i9);
                                if (Intrinsics.m151746l(cCharAt, 31) <= 0 || Intrinsics.m151746l(cCharAt, 127) >= 0) {
                                    i3 = 1;
                                    if (i9 != -1) {
                                    }
                                    if (c21421cq != null) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(c21421cq);
                                    }
                                    i8++;
                                    url = be0Var;
                                    size = i5;
                                    str4 = str;
                                    listM139100d = list;
                                    i7 = 0;
                                } else {
                                    i9++;
                                    length = i10;
                                }
                            } else {
                                i3 = 1;
                            }
                            Intrinsics.m151744j(setCookie, "<this>");
                            int iM141823a2 = v12.m141823a(iM141827a2 + i3, iM141827a, setCookie);
                            String strSubstring3 = setCookie.substring(iM141823a2, v12.m141851b(iM141823a2, iM141827a, setCookie));
                            Intrinsics.m151743i(strSubstring3, "substring(...)");
                            Intrinsics.m151744j(strSubstring3, "<this>");
                            int length2 = strSubstring3.length();
                            int i11 = 0;
                            while (true) {
                                if (i11 < length2) {
                                    char cCharAt2 = strSubstring3.charAt(i11);
                                    int i12 = length2;
                                    if (Intrinsics.m151746l(cCharAt2, 31) <= 0) {
                                        i4 = 1;
                                        i6 = -1;
                                    } else if (Intrinsics.m151746l(cCharAt2, 127) >= 0) {
                                        i6 = -1;
                                        i4 = 1;
                                    } else {
                                        i11++;
                                        length2 = i12;
                                    }
                                    if (i11 != i6) {
                                    }
                                    c21421cq = null;
                                    if (c21421cq != null) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(c21421cq);
                                    }
                                    i8++;
                                    url = be0Var;
                                    size = i5;
                                    str4 = str;
                                    listM139100d = list;
                                    i7 = 0;
                                } else {
                                    i4 = 1;
                                }
                                int i13 = iM141827a + i4;
                                int length3 = setCookie.length();
                                long j4 = -1;
                                long jM135005a = 253402300799999L;
                                String str6 = null;
                                String str7 = null;
                                boolean z2 = false;
                                boolean z3 = false;
                                boolean z4 = false;
                                boolean z5 = true;
                                while (true) {
                                    list = listM139100d;
                                    if (i13 < length3) {
                                        int i14 = size;
                                        int iM141827a3 = v12.m141827a(setCookie, ';', i13, length3);
                                        int i15 = length3;
                                        int iM141827a4 = v12.m141827a(setCookie, C13832nb.f102278T, i13, iM141827a3);
                                        Intrinsics.m151744j(setCookie, str5);
                                        int iM141823a3 = v12.m141823a(i13, iM141827a4, setCookie);
                                        String strSubstring4 = setCookie.substring(iM141823a3, v12.m141851b(iM141823a3, iM141827a4, setCookie));
                                        Intrinsics.m151743i(strSubstring4, "substring(...)");
                                        if (iM141827a4 < iM141827a3) {
                                            Intrinsics.m151744j(setCookie, str5);
                                            int iM141823a4 = v12.m141823a(iM141827a4 + 1, iM141827a3, setCookie);
                                            strSubstring = setCookie.substring(iM141823a4, v12.m141851b(iM141823a4, iM141827a3, setCookie));
                                            Intrinsics.m151743i(strSubstring, "substring(...)");
                                        } else {
                                            strSubstring = "";
                                        }
                                        String str8 = setCookie;
                                        if (StringsKt.m157954A(strSubstring4, "expires", true)) {
                                            try {
                                                jM135005a = m135005a(strSubstring.length(), strSubstring);
                                                str3 = str5;
                                                z4 = true;
                                            } catch (NumberFormatException | IllegalArgumentException unused) {
                                                str3 = str5;
                                            }
                                        } else if (StringsKt.m157954A(strSubstring4, "max-age", true)) {
                                            try {
                                                j4 = Long.parseLong(strSubstring);
                                                if (j4 <= 0) {
                                                    str3 = str5;
                                                    j4 = Long.MIN_VALUE;
                                                } else {
                                                    str3 = str5;
                                                }
                                            } catch (NumberFormatException e3) {
                                                if (!new Regex("-?\\d+").m157911i(strSubstring)) {
                                                    str3 = str5;
                                                    throw e3;
                                                }
                                                str3 = str5;
                                                try {
                                                    if (!StringsKt.m157971R(strSubstring, "-", false, 2, null)) {
                                                        j4 = Long.MAX_VALUE;
                                                    }
                                                } catch (NumberFormatException | IllegalArgumentException unused2) {
                                                }
                                                i13 = iM141827a3 + 1;
                                                length3 = i15;
                                                size = i14;
                                                listM139100d = list;
                                                setCookie = str8;
                                                str5 = str3;
                                            }
                                            z4 = true;
                                        } else {
                                            str3 = str5;
                                            if (StringsKt.m157954A(strSubstring4, C14170v8.i.f104218D, true)) {
                                                if (StringsKt.m157980z(strSubstring, ".", false, 2, null)) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                                String strM136639a = gc0.m136639a(StringsKt.m157984D0(strSubstring, "."));
                                                if (strM136639a == null) {
                                                    throw new IllegalArgumentException();
                                                }
                                                str6 = strM136639a;
                                                z5 = false;
                                            } else if (StringsKt.m157954A(strSubstring4, "path", true)) {
                                                str7 = strSubstring;
                                            } else if (StringsKt.m157954A(strSubstring4, "secure", true)) {
                                                z2 = true;
                                            } else if (StringsKt.m157954A(strSubstring4, "httponly", true)) {
                                                z3 = true;
                                            }
                                        }
                                        i13 = iM141827a3 + 1;
                                        length3 = i15;
                                        size = i14;
                                        listM139100d = list;
                                        setCookie = str8;
                                        str5 = str3;
                                    } else {
                                        i5 = size;
                                        if (j4 == Long.MIN_VALUE) {
                                            j3 = Long.MIN_VALUE;
                                        } else if (j4 != -1) {
                                            long j5 = jCurrentTimeMillis + (j4 <= 9223372036854775L ? j4 * ((long) 1000) : Long.MAX_VALUE);
                                            j3 = (j5 < jCurrentTimeMillis || j5 > 253402300799999L) ? 253402300799999L : j5;
                                        } else {
                                            j3 = jM135005a;
                                        }
                                        String strM134366g = be0Var.m134366g();
                                        if (str6 == null) {
                                            str6 = strM134366g;
                                        } else {
                                            if (!Intrinsics.m151739e(strM134366g, str6) && (!StringsKt.m157980z(strM134366g, str6, false, 2, null) || strM134366g.charAt((strM134366g.length() - str6.length()) - 1) != '.' || v12.m141847a(strM134366g))) {
                                                c21421cq = null;
                                            }
                                            if (c21421cq != null) {
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                }
                                                arrayList.add(c21421cq);
                                            }
                                            i8++;
                                            url = be0Var;
                                            size = i5;
                                            str4 = str;
                                            listM139100d = list;
                                            i7 = 0;
                                        }
                                        if (strM134366g.length() == str6.length() || PublicSuffixDatabase.f127348g.m116086a(str6) != null) {
                                            String strSubstring5 = UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
                                            if (str7 == null || !StringsKt.m157971R(str7, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, false, 2, null)) {
                                                String strM134362c = be0Var.m134362c();
                                                int iR0 = StringsKt.m158049r0(strM134362c, '/', 0, false, 6, null);
                                                if (iR0 != 0) {
                                                    strSubstring5 = strM134362c.substring(0, iR0);
                                                    Intrinsics.m151743i(strSubstring5, "substring(...)");
                                                }
                                                str2 = strSubstring5;
                                            } else {
                                                str2 = str7;
                                            }
                                            c21421cq = new C21421cq(strSubstring2, strSubstring3, j3, str6, str2, z2, z3, z4, z5, 0);
                                        } else {
                                            c21421cq = null;
                                        }
                                        if (c21421cq != null) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(c21421cq);
                                        }
                                        i8++;
                                        url = be0Var;
                                        size = i5;
                                        str4 = str;
                                        listM139100d = list;
                                        i7 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
                list = listM139100d;
                i5 = size;
                c21421cq = null;
                if (c21421cq != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c21421cq);
                }
                i8++;
                url = be0Var;
                size = i5;
                str4 = str;
                listM139100d = list;
                i7 = 0;
            }
            if (arrayList == null) {
                return CollectionsKt.m151042n();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            Intrinsics.m151741g(listUnmodifiableList);
            return listUnmodifiableList;
        }
    }

    private C21421cq(String str, String str2, long j3, String str3, String str4, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f151111a = str;
        this.f151112b = str2;
        this.f151113c = j3;
        this.f151114d = str3;
        this.f151115e = str4;
        this.f151116f = z2;
        this.f151117g = z3;
        this.f151118h = z4;
        this.f151119i = z5;
    }

    public /* synthetic */ C21421cq(String str, String str2, long j3, String str3, String str4, boolean z2, boolean z3, boolean z4, boolean z5, int i3) {
        this(str, str2, j3, str3, str4, z2, z3, z4, z5);
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m135002e() {
        return this.f151111a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof C21421cq) {
            C21421cq c21421cq = (C21421cq) obj;
            if (Intrinsics.m151739e(c21421cq.f151111a, this.f151111a) && Intrinsics.m151739e(c21421cq.f151112b, this.f151112b) && c21421cq.f151113c == this.f151113c && Intrinsics.m151739e(c21421cq.f151114d, this.f151114d) && Intrinsics.m151739e(c21421cq.f151115e, this.f151115e) && c21421cq.f151116f == this.f151116f && c21421cq.f151117g == this.f151117g && c21421cq.f151118h == this.f151118h && c21421cq.f151119i == this.f151119i) {
                return true;
            }
        }
        return false;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m135003f() {
        return this.f151112b;
    }

    @IgnoreJRERequirement
    public final int hashCode() {
        return AbstractC0536a.m3176a(this.f151119i) + C22357r6.m140254a(this.f151118h, C22357r6.m140254a(this.f151117g, C22357r6.m140254a(this.f151116f, C22159o3.m139341a(this.f151115e, C22159o3.m139341a(this.f151114d, (AbstractC3742q.m42684a(this.f151113c) + C22159o3.m139341a(this.f151112b, C22159o3.m139341a(this.f151111a, IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31), 31)) * 31, 31), 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f151111a);
        sb.append(C13832nb.f102278T);
        sb.append(this.f151112b);
        if (this.f151118h) {
            if (this.f151113c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(C22090mt.m138970a(new Date(this.f151113c)));
            }
        }
        if (!this.f151119i) {
            sb.append("; domain=");
            sb.append(this.f151114d);
        }
        sb.append("; path=");
        sb.append(this.f151115e);
        if (this.f151116f) {
            sb.append("; secure");
        }
        if (this.f151117g) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
