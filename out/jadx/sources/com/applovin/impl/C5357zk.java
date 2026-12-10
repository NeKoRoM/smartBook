package com.applovin.impl;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.zk */
/* JADX INFO: loaded from: classes13.dex */
final class C5357zk {

    /* JADX INFO: renamed from: a */
    public final String f60909a;

    /* JADX INFO: renamed from: b */
    public final int f60910b;

    /* JADX INFO: renamed from: c */
    public final Integer f60911c;

    /* JADX INFO: renamed from: d */
    public final float f60912d;

    /* JADX INFO: renamed from: e */
    public final boolean f60913e;

    /* JADX INFO: renamed from: f */
    public final boolean f60914f;

    /* JADX INFO: renamed from: g */
    public final boolean f60915g;

    /* JADX INFO: renamed from: h */
    public final boolean f60916h;

    /* JADX INFO: renamed from: com.applovin.impl.zk$a */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a {

        /* JADX INFO: renamed from: a */
        public final int f60917a;

        /* JADX INFO: renamed from: b */
        public final int f60918b;

        /* JADX INFO: renamed from: c */
        public final int f60919c;

        /* JADX INFO: renamed from: d */
        public final int f60920d;

        /* JADX INFO: renamed from: e */
        public final int f60921e;

        /* JADX INFO: renamed from: f */
        public final int f60922f;

        /* JADX INFO: renamed from: g */
        public final int f60923g;

        /* JADX INFO: renamed from: h */
        public final int f60924h;

        /* JADX INFO: renamed from: i */
        public final int f60925i;

        private a(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f60917a = i3;
            this.f60918b = i4;
            this.f60919c = i5;
            this.f60920d = i6;
            this.f60921e = i7;
            this.f60922f = i8;
            this.f60923g = i9;
            this.f60924h = i10;
            this.f60925i = i11;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:7:0x002e  */
        /* JADX INFO: renamed from: a */
        public static a m54502a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), StringUtils.COMMA);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                String lowerCase = Ascii.toLowerCase(strArrSplit[i11].trim());
                lowerCase.hashCode();
                switch (lowerCase) {
                    case "italic":
                        i8 = i11;
                        break;
                    case "underline":
                        i9 = i11;
                        break;
                    case "strikeout":
                        i10 = i11;
                        break;
                    case "primarycolour":
                        i5 = i11;
                        break;
                    case "bold":
                        i7 = i11;
                        break;
                    case "name":
                        i3 = i11;
                        break;
                    case "fontsize":
                        i6 = i11;
                        break;
                    case "alignment":
                        i4 = i11;
                        break;
                }
            }
            if (i3 != -1) {
                return new a(i3, i4, i5, i6, i7, i8, i9, i10, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.zk$b */
    /* JADX INFO: loaded from: classes10.dex */
    static final class b {

        /* JADX INFO: renamed from: c */
        private static final Pattern f60926c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d */
        private static final Pattern f60927d = Pattern.compile(AbstractC5288xp.m53934a("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e */
        private static final Pattern f60928e = Pattern.compile(AbstractC5288xp.m53934a("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f */
        private static final Pattern f60929f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a */
        public final int f60930a;

        /* JADX INFO: renamed from: b */
        public final PointF f60931b;

        private b(int i3, PointF pointF) {
            this.f60930a = i3;
            this.f60931b = pointF;
        }

        /* JADX INFO: renamed from: a */
        private static int m54503a(String str) {
            Matcher matcher = f60929f.matcher(str);
            if (matcher.find()) {
                return C5357zk.m54498b((String) AbstractC4198b1.m46363a((Object) matcher.group(1)));
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public static b m54504b(String str) {
            Matcher matcher = f60926c.matcher(str);
            PointF pointF = null;
            int i3 = -1;
            while (matcher.find()) {
                String str2 = (String) AbstractC4198b1.m46363a((Object) matcher.group(1));
                try {
                    PointF pointFM54505c = m54505c(str2);
                    if (pointFM54505c != null) {
                        pointF = pointFM54505c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iM54503a = m54503a(str2);
                    if (iM54503a != -1) {
                        i3 = iM54503a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i3, pointF);
        }

        /* JADX INFO: renamed from: c */
        private static PointF m54505c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f60927d.matcher(str);
            Matcher matcher2 = f60928e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    AbstractC4791oc.m50450c("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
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
            return new PointF(Float.parseFloat(((String) AbstractC4198b1.m46363a((Object) strGroup)).trim()), Float.parseFloat(((String) AbstractC4198b1.m46363a((Object) strGroup2)).trim()));
        }

        /* JADX INFO: renamed from: d */
        public static String m54506d(String str) {
            return f60926c.matcher(str).replaceAll("");
        }
    }

    private C5357zk(String str, int i3, Integer num, float f3, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f60909a = str;
        this.f60910b = i3;
        this.f60911c = num;
        this.f60912d = f3;
        this.f60913e = z2;
        this.f60914f = z3;
        this.f60915g = z4;
        this.f60916h = z5;
    }

    /* JADX INFO: renamed from: a */
    public static C5357zk m54496a(String str, a aVar) {
        AbstractC4198b1.m46366a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), StringUtils.COMMA);
        int length = strArrSplit.length;
        int i3 = aVar.f60925i;
        if (length != i3) {
            AbstractC4791oc.m50452d("SsaStyle", AbstractC5288xp.m53934a("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i3), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f60917a].trim();
            int i4 = aVar.f60918b;
            int iM54498b = i4 != -1 ? m54498b(strArrSplit[i4].trim()) : -1;
            int i5 = aVar.f60919c;
            Integer numM54500d = i5 != -1 ? m54500d(strArrSplit[i5].trim()) : null;
            int i6 = aVar.f60920d;
            float fM54501e = i6 != -1 ? m54501e(strArrSplit[i6].trim()) : -3.4028235E38f;
            int i7 = aVar.f60921e;
            boolean z2 = i7 != -1 && m54499c(strArrSplit[i7].trim());
            int i8 = aVar.f60922f;
            boolean z3 = i8 != -1 && m54499c(strArrSplit[i8].trim());
            int i9 = aVar.f60923g;
            boolean z4 = i9 != -1 && m54499c(strArrSplit[i9].trim());
            int i10 = aVar.f60924h;
            return new C5357zk(strTrim, iM54498b, numM54500d, fM54501e, z2, z3, z4, i10 != -1 && m54499c(strArrSplit[i10].trim()));
        } catch (RuntimeException e3) {
            AbstractC4791oc.m50451c("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m54497a(int i3) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m54498b(String str) {
        try {
            int i3 = Integer.parseInt(str.trim());
            if (m54497a(i3)) {
                return i3;
            }
        } catch (NumberFormatException unused) {
        }
        AbstractC4791oc.m50452d("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m54499c(String str) {
        try {
            int i3 = Integer.parseInt(str);
            return i3 == 1 || i3 == -1;
        } catch (NumberFormatException e3) {
            AbstractC4791oc.m50451c("SsaStyle", "Failed to parse boolean value: '" + str + "'", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Integer m54500d(String str) {
        try {
            long j3 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            AbstractC4198b1.m46366a(j3 <= 4294967295L);
            return Integer.valueOf(Color.argb(AbstractC5126tb.m52615a(((j3 >> 24) & 255) ^ 255), AbstractC5126tb.m52615a(j3 & 255), AbstractC5126tb.m52615a((j3 >> 8) & 255), AbstractC5126tb.m52615a((j3 >> 16) & 255)));
        } catch (IllegalArgumentException e3) {
            AbstractC4791oc.m50451c("SsaStyle", "Failed to parse color expression: '" + str + "'", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static float m54501e(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e3) {
            AbstractC4791oc.m50451c("SsaStyle", "Failed to parse font size: '" + str + "'", e3);
            return -3.4028235E38f;
        }
    }
}
