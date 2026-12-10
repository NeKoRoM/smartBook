package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.BuildConfig;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pk */
/* JADX INFO: loaded from: classes5.dex */
public final class C22253pk {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f156763n = 0;

    /* JADX INFO: renamed from: a */
    private final boolean f156764a;

    /* JADX INFO: renamed from: b */
    private final boolean f156765b;

    /* JADX INFO: renamed from: c */
    private final int f156766c;

    /* JADX INFO: renamed from: d */
    private final int f156767d;

    /* JADX INFO: renamed from: e */
    private final boolean f156768e;

    /* JADX INFO: renamed from: f */
    private final boolean f156769f;

    /* JADX INFO: renamed from: g */
    private final boolean f156770g;

    /* JADX INFO: renamed from: h */
    private final int f156771h;

    /* JADX INFO: renamed from: i */
    private final int f156772i;

    /* JADX INFO: renamed from: j */
    private final boolean f156773j;

    /* JADX INFO: renamed from: k */
    private final boolean f156774k;

    /* JADX INFO: renamed from: l */
    private final boolean f156775l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private String f156776m;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pk$a */
    @SourceDebugExtension
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m139832a() {
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m139833a(@NotNull TimeUnit timeUnit) {
            Intrinsics.m151744j(timeUnit, "timeUnit");
            timeUnit.toSeconds(Integer.MAX_VALUE);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m139834b() {
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pk$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class b {
        /* JADX WARN: Code duplicated, block: B:104:0x015e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:105:0x014e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:106:0x0176 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:107:0x0166 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:108:0x01a8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:109:0x01c0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:110:0x01d6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:111:0x020b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:112:0x0224 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:113:0x0243 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:114:0x017e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:115:0x019b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:116:0x01ec A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:117:0x01fc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:118:0x0189 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:119:0x0235 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:120:0x021c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:121:0x01e4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:122:0x01ce A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:123:0x01b8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:134:0x0071 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:135:0x007b A[EDGE_INSN: B:135:0x007b->B:23:0x007b BREAK  A[LOOP:2: B:16:0x004c->B:21:0x0066], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x0047  */
        /* JADX WARN: Code duplicated, block: B:18:0x004f  */
        /* JADX WARN: Code duplicated, block: B:21:0x0066 A[LOOP:2: B:16:0x004c->B:21:0x0066, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:64:0x0192  */
        /* JADX WARN: Code duplicated, block: B:67:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:79:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:82:0x0202  */
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C22253pk m139835a(@NotNull nb0 nb0Var) {
            int i3;
            boolean z2;
            boolean z3;
            int i4;
            int i5;
            int length;
            int length2;
            String string;
            boolean z4;
            boolean z5;
            boolean z6;
            String string2;
            int i6;
            int i7;
            nb0 headers = nb0Var;
            Intrinsics.m151744j(headers, "headers");
            int size = nb0Var.size();
            boolean z7 = true;
            int i8 = 0;
            boolean z8 = true;
            String str = null;
            boolean z9 = false;
            boolean z10 = false;
            int iM141825a = -1;
            int iM141825a2 = -1;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            int iM141825a3 = -1;
            int iM141825a4 = -1;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            while (i8 < size) {
                String strM139095a = headers.m139095a(i8);
                String strM139098b = headers.m139098b(i8);
                if (StringsKt.m157954A(strM139095a, "Cache-Control", z7)) {
                    if (str == null) {
                        str = strM139098b;
                    }
                    i5 = 0;
                    while (i5 < strM139098b.length()) {
                        length = strM139098b.length();
                        length2 = i5;
                        while (true) {
                            if (length2 < length) {
                                size = size;
                                z8 = z8;
                                str = str;
                                length2 = strM139098b.length();
                                break;
                            }
                            size = size;
                            i7 = length;
                            z8 = z8;
                            str = str;
                            if (StringsKt.m158005V("=,;", strM139098b.charAt(length2), false, 2, null)) {
                                break;
                            }
                            length2++;
                            length = i7;
                            size = size;
                            z8 = z8;
                            str = str;
                        }
                        String strSubstring = strM139098b.substring(i5, length2);
                        Intrinsics.m151743i(strSubstring, "substring(...)");
                        string = StringsKt.m158044o1(strSubstring).toString();
                        if (length2 != strM139098b.length() || strM139098b.charAt(length2) == ',' || strM139098b.charAt(length2) == ';') {
                            z4 = z12;
                            z5 = z13;
                            z6 = true;
                            i5 = length2 + 1;
                            string2 = null;
                        } else {
                            int length3 = length2 + 1;
                            byte[] bArr = v12.f159682a;
                            Intrinsics.m151744j(strM139098b, "<this>");
                            int length4 = strM139098b.length();
                            while (true) {
                                if (length3 < length4) {
                                    char cCharAt = strM139098b.charAt(length3);
                                    if (cCharAt != ' ' && cCharAt != '\t') {
                                        i6 = 1;
                                        break;
                                    }
                                    length3++;
                                } else {
                                    i6 = 1;
                                    length3 = strM139098b.length();
                                    break;
                                }
                            }
                            if (length3 >= strM139098b.length() || strM139098b.charAt(length3) != '\"') {
                                int length5 = strM139098b.length();
                                int length6 = length3;
                                while (true) {
                                    if (length6 >= length5) {
                                        z4 = z12;
                                        z5 = z13;
                                        z6 = true;
                                        length6 = strM139098b.length();
                                        break;
                                    }
                                    int i9 = length5;
                                    z4 = z12;
                                    z5 = z13;
                                    if (StringsKt.m158005V(",;", strM139098b.charAt(length6), false, 2, null)) {
                                        z6 = true;
                                        break;
                                    }
                                    length6++;
                                    length5 = i9;
                                    z13 = z5;
                                    z12 = z4;
                                }
                                String strSubstring2 = strM139098b.substring(length3, length6);
                                Intrinsics.m151743i(strSubstring2, "substring(...)");
                                string2 = StringsKt.m158044o1(strSubstring2).toString();
                                i5 = length6;
                            } else {
                                int i10 = length3 + i6;
                                int iJ0 = StringsKt.m158033j0(strM139098b, '\"', i10, false, 4, null);
                                string2 = strM139098b.substring(i10, iJ0);
                                Intrinsics.m151743i(string2, "substring(...)");
                                i5 = iJ0 + 1;
                                z4 = z12;
                                z5 = z13;
                                z6 = true;
                            }
                        }
                        if (StringsKt.m157954A("no-cache", string, z6)) {
                            z13 = z5;
                            z12 = z4;
                            z9 = true;
                        } else if (StringsKt.m157954A("no-store", string, z6)) {
                            z13 = z5;
                            z12 = z4;
                            z10 = true;
                        } else {
                            if (StringsKt.m157954A("max-age", string, z6)) {
                                iM141825a = v12.m141825a(-1, string2);
                            } else if (StringsKt.m157954A("s-maxage", string, z6)) {
                                iM141825a2 = v12.m141825a(-1, string2);
                            } else if (StringsKt.m157954A("private", string, z6)) {
                                z13 = z5;
                                z12 = z4;
                                z11 = true;
                            } else if (StringsKt.m157954A(BuildConfig.SDK_BUILD_FLAVOR, string, z6)) {
                                z13 = z5;
                                z12 = true;
                            } else if (StringsKt.m157954A("must-revalidate", string, z6)) {
                                z12 = z4;
                                z13 = true;
                            } else if (StringsKt.m157954A("max-stale", string, z6)) {
                                iM141825a3 = v12.m141825a(Integer.MAX_VALUE, string2);
                            } else if (StringsKt.m157954A("min-fresh", string, z6)) {
                                iM141825a4 = v12.m141825a(-1, string2);
                            } else if (StringsKt.m157954A("only-if-cached", string, z6)) {
                                z13 = z5;
                                z12 = z4;
                                z14 = true;
                            } else if (StringsKt.m157954A("no-transform", string, z6)) {
                                z13 = z5;
                                z12 = z4;
                                z15 = true;
                            } else {
                                z13 = z5;
                                z12 = z4;
                                if (StringsKt.m157954A("immutable", string, z6)) {
                                    z16 = true;
                                }
                            }
                            z13 = z5;
                            z12 = z4;
                        }
                    }
                    i3 = size;
                    i4 = 1;
                    z3 = z13;
                    z2 = z12;
                    i8 += i4;
                    headers = nb0Var;
                    z13 = z3;
                    z12 = z2;
                    size = i3;
                    z7 = true;
                } else {
                    if (!StringsKt.m157954A(strM139095a, "Pragma", z7)) {
                        i3 = size;
                        z2 = z12;
                        z3 = z13;
                        i4 = 1;
                    }
                    i8 += i4;
                    headers = nb0Var;
                    z13 = z3;
                    z12 = z2;
                    size = i3;
                    z7 = true;
                }
                z8 = false;
                i5 = 0;
                while (i5 < strM139098b.length()) {
                    length = strM139098b.length();
                    length2 = i5;
                    while (true) {
                        if (length2 < length) {
                            size = size;
                            z8 = z8;
                            str = str;
                            length2 = strM139098b.length();
                            break;
                        }
                        size = size;
                        i7 = length;
                        z8 = z8;
                        str = str;
                        if (StringsKt.m158005V("=,;", strM139098b.charAt(length2), false, 2, null)) {
                            break;
                            break;
                        }
                        length2++;
                        length = i7;
                        size = size;
                        z8 = z8;
                        str = str;
                    }
                    String strSubstring3 = strM139098b.substring(i5, length2);
                    Intrinsics.m151743i(strSubstring3, "substring(...)");
                    string = StringsKt.m158044o1(strSubstring3).toString();
                    if (length2 != strM139098b.length()) {
                        z4 = z12;
                        z5 = z13;
                        z6 = true;
                        i5 = length2 + 1;
                        string2 = null;
                    } else {
                        z4 = z12;
                        z5 = z13;
                        z6 = true;
                        i5 = length2 + 1;
                        string2 = null;
                    }
                    if (StringsKt.m157954A("no-cache", string, z6)) {
                        z13 = z5;
                        z12 = z4;
                        z9 = true;
                    } else if (StringsKt.m157954A("no-store", string, z6)) {
                        z13 = z5;
                        z12 = z4;
                        z10 = true;
                    } else {
                        if (StringsKt.m157954A("max-age", string, z6)) {
                            iM141825a = v12.m141825a(-1, string2);
                        } else if (StringsKt.m157954A("s-maxage", string, z6)) {
                            iM141825a2 = v12.m141825a(-1, string2);
                        } else if (StringsKt.m157954A("private", string, z6)) {
                            z13 = z5;
                            z12 = z4;
                            z11 = true;
                        } else if (StringsKt.m157954A(BuildConfig.SDK_BUILD_FLAVOR, string, z6)) {
                            z13 = z5;
                            z12 = true;
                        } else if (StringsKt.m157954A("must-revalidate", string, z6)) {
                            z12 = z4;
                            z13 = true;
                        } else if (StringsKt.m157954A("max-stale", string, z6)) {
                            iM141825a3 = v12.m141825a(Integer.MAX_VALUE, string2);
                        } else if (StringsKt.m157954A("min-fresh", string, z6)) {
                            iM141825a4 = v12.m141825a(-1, string2);
                        } else if (StringsKt.m157954A("only-if-cached", string, z6)) {
                            z13 = z5;
                            z12 = z4;
                            z14 = true;
                        } else if (StringsKt.m157954A("no-transform", string, z6)) {
                            z13 = z5;
                            z12 = z4;
                            z15 = true;
                        } else {
                            z13 = z5;
                            z12 = z4;
                            if (StringsKt.m157954A("immutable", string, z6)) {
                                z16 = true;
                            }
                        }
                        z13 = z5;
                        z12 = z4;
                    }
                }
                i3 = size;
                i4 = 1;
                z3 = z13;
                z2 = z12;
                i8 += i4;
                headers = nb0Var;
                z13 = z3;
                z12 = z2;
                size = i3;
                z7 = true;
            }
            return new C22253pk(z9, z10, iM141825a, iM141825a2, z11, z12, z13, iM141825a3, iM141825a4, z14, z15, z16, !z8 ? null : str, 0);
        }
    }

    static {
        new a().m139832a();
        new a().m139834b().m139833a(TimeUnit.SECONDS);
    }

    private C22253pk(boolean z2, boolean z3, int i3, int i4, boolean z4, boolean z5, boolean z6, int i5, int i6, boolean z7, boolean z8, boolean z9, String str) {
        this.f156764a = z2;
        this.f156765b = z3;
        this.f156766c = i3;
        this.f156767d = i4;
        this.f156768e = z4;
        this.f156769f = z5;
        this.f156770g = z6;
        this.f156771h = i5;
        this.f156772i = i6;
        this.f156773j = z7;
        this.f156774k = z8;
        this.f156775l = z9;
        this.f156776m = str;
    }

    public /* synthetic */ C22253pk(boolean z2, boolean z3, int i3, int i4, boolean z4, boolean z5, boolean z6, int i5, int i6, boolean z7, boolean z8, boolean z9, String str, int i7) {
        this(z2, z3, i3, i4, z4, z5, z6, i5, i6, z7, z8, z9, str);
    }

    @JvmName
    /* JADX INFO: renamed from: a */
    public final boolean m139831a() {
        return this.f156773j;
    }

    @NotNull
    public final String toString() {
        String str = this.f156776m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f156764a) {
            sb.append("no-cache, ");
        }
        if (this.f156765b) {
            sb.append("no-store, ");
        }
        if (this.f156766c != -1) {
            sb.append("max-age=");
            sb.append(this.f156766c);
            sb.append(", ");
        }
        if (this.f156767d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f156767d);
            sb.append(", ");
        }
        if (this.f156768e) {
            sb.append("private, ");
        }
        if (this.f156769f) {
            sb.append("public, ");
        }
        if (this.f156770g) {
            sb.append("must-revalidate, ");
        }
        if (this.f156771h != -1) {
            sb.append("max-stale=");
            sb.append(this.f156771h);
            sb.append(", ");
        }
        if (this.f156772i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f156772i);
            sb.append(", ");
        }
        if (this.f156773j) {
            sb.append("only-if-cached, ");
        }
        if (this.f156774k) {
            sb.append("no-transform, ");
        }
        if (this.f156775l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        this.f156776m = string;
        return string;
    }
}
