package androidx.media3.extractor.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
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

/* JADX INFO: loaded from: classes4.dex */
final class SsaStyle {

    /* JADX INFO: renamed from: a */
    public final String f45052a;

    /* JADX INFO: renamed from: b */
    public final int f45053b;

    /* JADX INFO: renamed from: c */
    public final Integer f45054c;

    /* JADX INFO: renamed from: d */
    public final Integer f45055d;

    /* JADX INFO: renamed from: e */
    public final float f45056e;

    /* JADX INFO: renamed from: f */
    public final boolean f45057f;

    /* JADX INFO: renamed from: g */
    public final boolean f45058g;

    /* JADX INFO: renamed from: h */
    public final boolean f45059h;

    /* JADX INFO: renamed from: i */
    public final boolean f45060i;

    /* JADX INFO: renamed from: j */
    public final int f45061j;

    /* JADX INFO: loaded from: classes11.dex */
    static final class Format {

        /* JADX INFO: renamed from: a */
        public final int f45062a;

        /* JADX INFO: renamed from: b */
        public final int f45063b;

        /* JADX INFO: renamed from: c */
        public final int f45064c;

        /* JADX INFO: renamed from: d */
        public final int f45065d;

        /* JADX INFO: renamed from: e */
        public final int f45066e;

        /* JADX INFO: renamed from: f */
        public final int f45067f;

        /* JADX INFO: renamed from: g */
        public final int f45068g;

        /* JADX INFO: renamed from: h */
        public final int f45069h;

        /* JADX INFO: renamed from: i */
        public final int f45070i;

        /* JADX INFO: renamed from: j */
        public final int f45071j;

        /* JADX INFO: renamed from: k */
        public final int f45072k;

        private Format(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f45062a = i3;
            this.f45063b = i4;
            this.f45064c = i5;
            this.f45065d = i6;
            this.f45066e = i7;
            this.f45067f = i8;
            this.f45068g = i9;
            this.f45069h = i10;
            this.f45070i = i11;
            this.f45071j = i12;
            this.f45072k = i13;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:7:0x0033  */
        /* JADX INFO: renamed from: a */
        public static Format m38077a(String str) {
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

    /* JADX INFO: loaded from: classes11.dex */
    static final class Overrides {

        /* JADX INFO: renamed from: c */
        private static final Pattern f45073c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d */
        private static final Pattern f45074d = Pattern.compile(Util.m32927C("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e */
        private static final Pattern f45075e = Pattern.compile(Util.m32927C("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f */
        private static final Pattern f45076f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a */
        public final int f45077a;

        /* JADX INFO: renamed from: b */
        public final PointF f45078b;

        private Overrides(int i3, PointF pointF) {
            this.f45077a = i3;
            this.f45078b = pointF;
        }

        /* JADX INFO: renamed from: a */
        private static int m38078a(String str) {
            Matcher matcher = f45076f.matcher(str);
            if (matcher.find()) {
                return SsaStyle.m38072e((String) Assertions.m32644e(matcher.group(1)));
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public static Overrides m38079b(String str) {
            Matcher matcher = f45073c.matcher(str);
            PointF pointF = null;
            int i3 = -1;
            while (matcher.find()) {
                String str2 = (String) Assertions.m32644e(matcher.group(1));
                try {
                    PointF pointFM38080c = m38080c(str2);
                    if (pointFM38080c != null) {
                        pointF = pointFM38080c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iM38078a = m38078a(str2);
                    if (iM38078a != -1) {
                        i3 = iM38078a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new Overrides(i3, pointF);
        }

        /* JADX INFO: renamed from: c */
        private static PointF m38080c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f45074d.matcher(str);
            Matcher matcher2 = f45075e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    Log.m32764f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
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
            return new PointF(Float.parseFloat(((String) Assertions.m32644e(strGroup)).trim()), Float.parseFloat(((String) Assertions.m32644e(strGroup2)).trim()));
        }

        /* JADX INFO: renamed from: d */
        public static String m38081d(String str) {
            return f45073c.matcher(str).replaceAll("");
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
        this.f45052a = str;
        this.f45053b = i3;
        this.f45054c = num;
        this.f45055d = num2;
        this.f45056e = f3;
        this.f45057f = z2;
        this.f45058g = z3;
        this.f45059h = z4;
        this.f45060i = z5;
        this.f45061j = i4;
    }

    /* JADX INFO: renamed from: b */
    public static SsaStyle m38069b(String str, Format format) {
        Assertions.m32640a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), StringUtils.COMMA);
        int length = strArrSplit.length;
        int i3 = format.f45072k;
        if (length != i3) {
            Log.m32767i("SsaStyle", Util.m32927C("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i3), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[format.f45062a].trim();
            int i4 = format.f45063b;
            int iM38072e = i4 != -1 ? m38072e(strArrSplit[i4].trim()) : -1;
            int i5 = format.f45064c;
            Integer numM38075h = i5 != -1 ? m38075h(strArrSplit[i5].trim()) : null;
            int i6 = format.f45065d;
            Integer numM38075h2 = i6 != -1 ? m38075h(strArrSplit[i6].trim()) : null;
            int i7 = format.f45066e;
            float fM38076i = i7 != -1 ? m38076i(strArrSplit[i7].trim()) : -3.4028235E38f;
            int i8 = format.f45067f;
            boolean z2 = i8 != -1 && m38073f(strArrSplit[i8].trim());
            int i9 = format.f45068g;
            boolean z3 = i9 != -1 && m38073f(strArrSplit[i9].trim());
            int i10 = format.f45069h;
            boolean z4 = i10 != -1 && m38073f(strArrSplit[i10].trim());
            int i11 = format.f45070i;
            boolean z5 = i11 != -1 && m38073f(strArrSplit[i11].trim());
            int i12 = format.f45071j;
            return new SsaStyle(strTrim, iM38072e, numM38075h, numM38075h2, fM38076i, z2, z3, z4, z5, i12 != -1 ? m38074g(strArrSplit[i12].trim()) : -1);
        } catch (RuntimeException e3) {
            Log.m32768j("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m38070c(int i3) {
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
    private static boolean m38071d(int i3) {
        return i3 == 1 || i3 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static int m38072e(String str) {
        try {
            int i3 = Integer.parseInt(str.trim());
            if (m38070c(i3)) {
                return i3;
            }
        } catch (NumberFormatException unused) {
        }
        Log.m32767i("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m38073f(String str) {
        try {
            int i3 = Integer.parseInt(str);
            return i3 == 1 || i3 == -1;
        } catch (NumberFormatException e3) {
            Log.m32768j("SsaStyle", "Failed to parse boolean value: '" + str + "'", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m38074g(String str) {
        try {
            int i3 = Integer.parseInt(str.trim());
            if (m38071d(i3)) {
                return i3;
            }
        } catch (NumberFormatException unused) {
        }
        Log.m32767i("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static Integer m38075h(String str) {
        try {
            long j3 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            Assertions.m32640a(j3 <= 4294967295L);
            return Integer.valueOf(Color.argb(Ints.m81710d(((j3 >> 24) & 255) ^ 255), Ints.m81710d(j3 & 255), Ints.m81710d((j3 >> 8) & 255), Ints.m81710d((j3 >> 16) & 255)));
        } catch (IllegalArgumentException e3) {
            Log.m32768j("SsaStyle", "Failed to parse color expression: '" + str + "'", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private static float m38076i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e3) {
            Log.m32768j("SsaStyle", "Failed to parse font size: '" + str + "'", e3);
            return -3.4028235E38f;
        }
    }
}
