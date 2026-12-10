package com.google.android.exoplayer2.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class SsaStyle {

    /* JADX INFO: renamed from: a */
    public final String f79035a;

    /* JADX INFO: renamed from: b */
    public final int f79036b;

    /* JADX INFO: renamed from: c */
    public final Integer f79037c;

    /* JADX INFO: renamed from: d */
    public final Integer f79038d;

    /* JADX INFO: renamed from: e */
    public final float f79039e;

    /* JADX INFO: renamed from: f */
    public final boolean f79040f;

    /* JADX INFO: renamed from: g */
    public final boolean f79041g;

    /* JADX INFO: renamed from: h */
    public final boolean f79042h;

    /* JADX INFO: renamed from: i */
    public final boolean f79043i;

    /* JADX INFO: renamed from: j */
    public final int f79044j;

    /* JADX INFO: loaded from: classes12.dex */
    static final class Format {

        /* JADX INFO: renamed from: a */
        public final int f79045a;

        /* JADX INFO: renamed from: b */
        public final int f79046b;

        /* JADX INFO: renamed from: c */
        public final int f79047c;

        /* JADX INFO: renamed from: d */
        public final int f79048d;

        /* JADX INFO: renamed from: e */
        public final int f79049e;

        /* JADX INFO: renamed from: f */
        public final int f79050f;

        /* JADX INFO: renamed from: g */
        public final int f79051g;

        /* JADX INFO: renamed from: h */
        public final int f79052h;

        /* JADX INFO: renamed from: i */
        public final int f79053i;

        /* JADX INFO: renamed from: j */
        public final int f79054j;

        /* JADX INFO: renamed from: k */
        public final int f79055k;

        private Format(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f79045a = i3;
            this.f79046b = i4;
            this.f79047c = i5;
            this.f79048d = i6;
            this.f79049e = i7;
            this.f79050f = i8;
            this.f79051g = i9;
            this.f79052h = i10;
            this.f79053i = i11;
            this.f79054j = i12;
            this.f79055k = i13;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:7:0x0033  */
        /* JADX INFO: renamed from: a */
        public static Format m72411a(String str) {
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
                String strM79169e = Ascii.m79169e(strArrSplit[i13].trim());
                strM79169e.hashCode();
                switch (strM79169e) {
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
                return new Format(i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class Overrides {

        /* JADX INFO: renamed from: c */
        private static final Pattern f79056c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d */
        private static final Pattern f79057d = Pattern.compile(Util.m73963D("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e */
        private static final Pattern f79058e = Pattern.compile(Util.m73963D("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f */
        private static final Pattern f79059f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a */
        public final int f79060a;

        /* JADX INFO: renamed from: b */
        public final PointF f79061b;

        private Overrides(int i3, PointF pointF) {
            this.f79060a = i3;
            this.f79061b = pointF;
        }

        /* JADX INFO: renamed from: a */
        private static int m72412a(String str) {
            Matcher matcher = f79059f.matcher(str);
            if (matcher.find()) {
                return SsaStyle.m72406e((String) Assertions.m73586e(matcher.group(1)));
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public static Overrides m72413b(String str) {
            Matcher matcher = f79056c.matcher(str);
            PointF pointF = null;
            int i3 = -1;
            while (matcher.find()) {
                String str2 = (String) Assertions.m73586e(matcher.group(1));
                try {
                    PointF pointFM72414c = m72414c(str2);
                    if (pointFM72414c != null) {
                        pointF = pointFM72414c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iM72412a = m72412a(str2);
                    if (iM72412a != -1) {
                        i3 = iM72412a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new Overrides(i3, pointF);
        }

        /* JADX INFO: renamed from: c */
        private static PointF m72414c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f79057d.matcher(str);
            Matcher matcher2 = f79058e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    Log.m73739f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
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
            return new PointF(Float.parseFloat(((String) Assertions.m73586e(strGroup)).trim()), Float.parseFloat(((String) Assertions.m73586e(strGroup2)).trim()));
        }

        /* JADX INFO: renamed from: d */
        public static String m72415d(String str) {
            return f79056c.matcher(str).replaceAll("");
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaAlignment {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaBorderStyle {
    }

    private SsaStyle(String str, int i3, Integer num, Integer num2, float f3, boolean z2, boolean z3, boolean z4, boolean z5, int i4) {
        this.f79035a = str;
        this.f79036b = i3;
        this.f79037c = num;
        this.f79038d = num2;
        this.f79039e = f3;
        this.f79040f = z2;
        this.f79041g = z3;
        this.f79042h = z4;
        this.f79043i = z5;
        this.f79044j = i4;
    }

    /* JADX INFO: renamed from: b */
    public static SsaStyle m72403b(String str, Format format) {
        Assertions.m73582a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), StringUtils.COMMA);
        int length = strArrSplit.length;
        int i3 = format.f79055k;
        if (length != i3) {
            Log.m73742i("SsaStyle", Util.m73963D("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i3), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[format.f79045a].trim();
            int i4 = format.f79046b;
            int iM72406e = i4 != -1 ? m72406e(strArrSplit[i4].trim()) : -1;
            int i5 = format.f79047c;
            Integer numM72409h = i5 != -1 ? m72409h(strArrSplit[i5].trim()) : null;
            int i6 = format.f79048d;
            Integer numM72409h2 = i6 != -1 ? m72409h(strArrSplit[i6].trim()) : null;
            int i7 = format.f79049e;
            float fM72410i = i7 != -1 ? m72410i(strArrSplit[i7].trim()) : -3.4028235E38f;
            int i8 = format.f79050f;
            boolean z2 = i8 != -1 && m72407f(strArrSplit[i8].trim());
            int i9 = format.f79051g;
            boolean z3 = i9 != -1 && m72407f(strArrSplit[i9].trim());
            int i10 = format.f79052h;
            boolean z4 = i10 != -1 && m72407f(strArrSplit[i10].trim());
            int i11 = format.f79053i;
            boolean z5 = i11 != -1 && m72407f(strArrSplit[i11].trim());
            int i12 = format.f79054j;
            return new SsaStyle(strTrim, iM72406e, numM72409h, numM72409h2, fM72410i, z2, z3, z4, z5, i12 != -1 ? m72408g(strArrSplit[i12].trim()) : -1);
        } catch (RuntimeException e3) {
            Log.m73743j("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m72404c(int i3) {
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
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m72405d(int i3) {
        return i3 == 1 || i3 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static int m72406e(String str) {
        try {
            int i3 = Integer.parseInt(str.trim());
            if (m72404c(i3)) {
                return i3;
            }
        } catch (NumberFormatException unused) {
        }
        Log.m73742i("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m72407f(String str) {
        try {
            int i3 = Integer.parseInt(str);
            return i3 == 1 || i3 == -1;
        } catch (NumberFormatException e3) {
            Log.m73743j("SsaStyle", "Failed to parse boolean value: '" + str + "'", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m72408g(String str) {
        try {
            int i3 = Integer.parseInt(str.trim());
            if (m72405d(i3)) {
                return i3;
            }
        } catch (NumberFormatException unused) {
        }
        Log.m73742i("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static Integer m72409h(String str) {
        try {
            long j3 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            Assertions.m73582a(j3 <= 4294967295L);
            return Integer.valueOf(Color.argb(Ints.m81710d(((j3 >> 24) & 255) ^ 255), Ints.m81710d(j3 & 255), Ints.m81710d((j3 >> 8) & 255), Ints.m81710d((j3 >> 16) & 255)));
        } catch (IllegalArgumentException e3) {
            Log.m73743j("SsaStyle", "Failed to parse color expression: '" + str + "'", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private static float m72410i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e3) {
            Log.m73743j("SsaStyle", "Failed to parse font size: '" + str + "'", e3);
            return -3.4028235E38f;
        }
    }
}
