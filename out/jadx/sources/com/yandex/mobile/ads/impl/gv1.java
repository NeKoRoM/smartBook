package com.yandex.mobile.ads.impl;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
final class gv1 {

    /* JADX INFO: renamed from: a */
    public final String f152970a;

    /* JADX INFO: renamed from: b */
    public final int f152971b;

    /* JADX INFO: renamed from: c */
    @Nullable
    @ColorInt
    public final Integer f152972c;

    /* JADX INFO: renamed from: d */
    @Nullable
    @ColorInt
    public final Integer f152973d;

    /* JADX INFO: renamed from: e */
    public final float f152974e;

    /* JADX INFO: renamed from: f */
    public final boolean f152975f;

    /* JADX INFO: renamed from: g */
    public final boolean f152976g;

    /* JADX INFO: renamed from: h */
    public final boolean f152977h;

    /* JADX INFO: renamed from: i */
    public final boolean f152978i;

    /* JADX INFO: renamed from: j */
    public final int f152979j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gv1$a */
    static final class C21697a {

        /* JADX INFO: renamed from: a */
        public final int f152980a;

        /* JADX INFO: renamed from: b */
        public final int f152981b;

        /* JADX INFO: renamed from: c */
        public final int f152982c;

        /* JADX INFO: renamed from: d */
        public final int f152983d;

        /* JADX INFO: renamed from: e */
        public final int f152984e;

        /* JADX INFO: renamed from: f */
        public final int f152985f;

        /* JADX INFO: renamed from: g */
        public final int f152986g;

        /* JADX INFO: renamed from: h */
        public final int f152987h;

        /* JADX INFO: renamed from: i */
        public final int f152988i;

        /* JADX INFO: renamed from: j */
        public final int f152989j;

        /* JADX INFO: renamed from: k */
        public final int f152990k;

        private C21697a(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f152980a = i3;
            this.f152981b = i4;
            this.f152982c = i5;
            this.f152983d = i6;
            this.f152984e = i7;
            this.f152985f = i8;
            this.f152986g = i9;
            this.f152987h = i10;
            this.f152988i = i11;
            this.f152989j = i12;
            this.f152990k = i13;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:7:0x0033  */
        @Nullable
        /* JADX INFO: renamed from: a */
        public static C21697a m136835a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), StringUtils.COMMA);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            for (int i13 = 0; i13 < strArrSplit.length; i13++) {
                String strM137755b = C21863je.m137755b(strArrSplit[i13].trim());
                strM137755b.getClass();
                switch (strM137755b) {
                    case "italic":
                        i9 = i13;
                        break;
                    case "underline":
                        i10 = i13;
                        break;
                    case "strikeout":
                        i11 = i13;
                        break;
                    case "primarycolour":
                        i5 = i13;
                        break;
                    case "bold":
                        i8 = i13;
                        break;
                    case "name":
                        i3 = i13;
                        break;
                    case "fontsize":
                        i7 = i13;
                        break;
                    case "borderstyle":
                        i12 = i13;
                        break;
                    case "alignment":
                        i4 = i13;
                        break;
                    case "outlinecolour":
                        i6 = i13;
                        break;
                }
            }
            if (i3 != -1) {
                return new C21697a(i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gv1$b */
    static final class C21698b {

        /* JADX INFO: renamed from: c */
        private static final Pattern f152991c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d */
        private static final Pattern f152992d;

        /* JADX INFO: renamed from: e */
        private static final Pattern f152993e;

        /* JADX INFO: renamed from: f */
        private static final Pattern f152994f;

        /* JADX INFO: renamed from: a */
        public final int f152995a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final PointF f152996b;

        static {
            int i3 = u12.f159069a;
            Locale locale = Locale.US;
            f152992d = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
            f152993e = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
            f152994f = Pattern.compile("\\\\an(\\d+)");
        }

        private C21698b(int i3, @Nullable PointF pointF) {
            this.f152995a = i3;
            this.f152996b = pointF;
        }

        /* JADX INFO: renamed from: a */
        public static C21698b m136836a(String str) {
            int i3;
            Matcher matcher = f152991c.matcher(str);
            PointF pointF = null;
            int i4 = -1;
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                try {
                    PointF pointFM136837b = m136837b(strGroup);
                    if (pointFM136837b != null) {
                        pointF = pointFM136837b;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    Matcher matcher2 = f152994f.matcher(strGroup);
                    if (matcher2.find()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        try {
                            i3 = Integer.parseInt(strGroup2.trim());
                            switch (i3) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                    break;
                                default:
                                    oo0.m139506d("SsaStyle", "Ignoring unknown alignment: " + strGroup2);
                                    break;
                            }
                        } catch (NumberFormatException unused2) {
                        }
                        i3 = -1;
                    } else {
                        i3 = -1;
                    }
                    if (i3 != -1) {
                        i4 = i3;
                    } else {
                        continue;
                    }
                } catch (RuntimeException unused3) {
                }
            }
            return new C21698b(i4, pointF);
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        private static PointF m136837b(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f152992d.matcher(str);
            Matcher matcher2 = f152993e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    oo0.m139505c("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            strGroup.getClass();
            float f3 = Float.parseFloat(strGroup.trim());
            strGroup2.getClass();
            return new PointF(f3, Float.parseFloat(strGroup2.trim()));
        }

        /* JADX INFO: renamed from: c */
        public static String m136838c(String str) {
            return f152991c.matcher(str).replaceAll("");
        }
    }

    private gv1(String str, int i3, @Nullable @ColorInt Integer num, @Nullable @ColorInt Integer num2, float f3, boolean z2, boolean z3, boolean z4, boolean z5, int i4) {
        this.f152970a = str;
        this.f152971b = i3;
        this.f152972c = num;
        this.f152973d = num2;
        this.f152974e = f3;
        this.f152975f = z2;
        this.f152976g = z3;
        this.f152977h = z4;
        this.f152978i = z5;
        this.f152979j = i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0137, code lost:
    
        if (r3 != 3) goto L66;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0068. Please report as an issue. */
    @Nullable
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gv1 m136832a(String str, C21697a c21697a) {
        int i3;
        float f3;
        int i4;
        String strTrim;
        if (!str.startsWith("Style:")) {
            throw new IllegalArgumentException();
        }
        String[] strArrSplit = TextUtils.split(str.substring(6), StringUtils.COMMA);
        int length = strArrSplit.length;
        int i5 = c21697a.f152990k;
        if (length != i5) {
            int length2 = strArrSplit.length;
            int i6 = u12.f159069a;
            Locale locale = Locale.US;
            oo0.m139506d("SsaStyle", "Skipping malformed 'Style:' line (expected " + i5 + " values, found " + length2 + "): '" + str + "'");
            return null;
        }
        try {
            String strTrim2 = strArrSplit[c21697a.f152980a].trim();
            int i7 = c21697a.f152981b;
            if (i7 != -1) {
                String strTrim3 = strArrSplit[i7].trim();
                try {
                    i3 = Integer.parseInt(strTrim3.trim());
                    switch (i3) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                            break;
                        default:
                            oo0.m139506d("SsaStyle", "Ignoring unknown alignment: " + strTrim3);
                            i3 = -1;
                            break;
                    }
                } catch (NumberFormatException unused) {
                }
            } else {
                i3 = -1;
            }
            int i8 = c21697a.f152982c;
            Integer numM136834b = i8 != -1 ? m136834b(strArrSplit[i8].trim()) : null;
            int i9 = c21697a.f152983d;
            Integer numM136834b2 = i9 != -1 ? m136834b(strArrSplit[i9].trim()) : null;
            int i10 = c21697a.f152984e;
            if (i10 != -1) {
                String strTrim4 = strArrSplit[i10].trim();
                try {
                    f3 = Float.parseFloat(strTrim4);
                } catch (NumberFormatException e3) {
                    oo0.m139504b("SsaStyle", "Failed to parse font size: '" + strTrim4 + "'", e3);
                    f3 = -3.4028235E38f;
                }
            } else {
                f3 = -3.4028235E38f;
            }
            int i11 = c21697a.f152985f;
            boolean z2 = i11 != -1 && m136833a(strArrSplit[i11].trim());
            int i12 = c21697a.f152986g;
            boolean z3 = i12 != -1 && m136833a(strArrSplit[i12].trim());
            int i13 = c21697a.f152987h;
            boolean z4 = i13 != -1 && m136833a(strArrSplit[i13].trim());
            int i14 = c21697a.f152988i;
            boolean z5 = i14 != -1 && m136833a(strArrSplit[i14].trim());
            int i15 = c21697a.f152989j;
            if (i15 != -1) {
                strTrim = strArrSplit[i15].trim();
                try {
                    i4 = Integer.parseInt(strTrim.trim());
                    if (i4 != 1) {
                    }
                } catch (NumberFormatException unused2) {
                }
            } else {
                i4 = -1;
            }
            return new gv1(strTrim2, i3, numM136834b, numM136834b2, f3, z2, z3, z4, z5, i4);
        } catch (RuntimeException e4) {
            oo0.m139504b("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e4);
            return null;
        }
        oo0.m139506d("SsaStyle", "Ignoring unknown BorderStyle: " + strTrim);
        i4 = -1;
        return new gv1(strTrim2, i3, numM136834b, numM136834b2, f3, z2, z3, z4, z5, i4);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m136833a(String str) {
        try {
            int i3 = Integer.parseInt(str);
            return i3 == 1 || i3 == -1;
        } catch (NumberFormatException e3) {
            oo0.m139504b("SsaStyle", "Failed to parse boolean value: '" + str + "'", e3);
            return false;
        }
    }

    @Nullable
    @ColorInt
    /* JADX INFO: renamed from: b */
    public static Integer m136834b(String str) {
        try {
            long j3 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            if (j3 > 4294967295L) {
                throw new IllegalArgumentException();
            }
            return Integer.valueOf(Color.argb(sl0.m140780a(((j3 >> 24) & 255) ^ 255), sl0.m140780a(j3 & 255), sl0.m140780a((j3 >> 8) & 255), sl0.m140780a((j3 >> 16) & 255)));
        } catch (IllegalArgumentException e3) {
            oo0.m139504b("SsaStyle", "Failed to parse color expression: '" + str + "'", e3);
            return null;
        }
    }
}
