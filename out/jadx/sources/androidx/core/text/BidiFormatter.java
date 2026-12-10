package androidx.core.text;

import android.text.SpannableStringBuilder;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class BidiFormatter {

    /* JADX INFO: renamed from: d */
    static final TextDirectionHeuristicCompat f35773d;

    /* JADX INFO: renamed from: e */
    private static final String f35774e;

    /* JADX INFO: renamed from: f */
    private static final String f35775f;

    /* JADX INFO: renamed from: g */
    static final BidiFormatter f35776g;

    /* JADX INFO: renamed from: h */
    static final BidiFormatter f35777h;

    /* JADX INFO: renamed from: a */
    private final boolean f35778a;

    /* JADX INFO: renamed from: b */
    private final int f35779b;

    /* JADX INFO: renamed from: c */
    private final TextDirectionHeuristicCompat f35780c;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f35781a;

        /* JADX INFO: renamed from: b */
        private int f35782b;

        /* JADX INFO: renamed from: c */
        private TextDirectionHeuristicCompat f35783c;

        public Builder() {
            m27565c(BidiFormatter.m27556e(Locale.getDefault()));
        }

        /* JADX INFO: renamed from: b */
        private static BidiFormatter m27564b(boolean z2) {
            return z2 ? BidiFormatter.f35777h : BidiFormatter.f35776g;
        }

        /* JADX INFO: renamed from: c */
        private void m27565c(boolean z2) {
            this.f35781a = z2;
            this.f35783c = BidiFormatter.f35773d;
            this.f35782b = 2;
        }

        /* JADX INFO: renamed from: a */
        public BidiFormatter m27566a() {
            return (this.f35782b == 2 && this.f35783c == BidiFormatter.f35773d) ? m27564b(this.f35781a) : new BidiFormatter(this.f35781a, this.f35782b, this.f35783c);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class DirectionalityEstimator {

        /* JADX INFO: renamed from: f */
        private static final byte[] f35784f = new byte[1792];

        /* JADX INFO: renamed from: a */
        private final CharSequence f35785a;

        /* JADX INFO: renamed from: b */
        private final boolean f35786b;

        /* JADX INFO: renamed from: c */
        private final int f35787c;

        /* JADX INFO: renamed from: d */
        private int f35788d;

        /* JADX INFO: renamed from: e */
        private char f35789e;

        static {
            for (int i3 = 0; i3 < 1792; i3++) {
                f35784f[i3] = Character.getDirectionality(i3);
            }
        }

        DirectionalityEstimator(CharSequence charSequence, boolean z2) {
            this.f35785a = charSequence;
            this.f35786b = z2;
            this.f35787c = charSequence.length();
        }

        /* JADX INFO: renamed from: c */
        private static byte m27567c(char c3) {
            return c3 < 1792 ? f35784f[c3] : Character.getDirectionality(c3);
        }

        /* JADX INFO: renamed from: f */
        private byte m27568f() {
            char cCharAt;
            int i3 = this.f35788d;
            do {
                int i4 = this.f35788d;
                if (i4 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f35785a;
                int i5 = i4 - 1;
                this.f35788d = i5;
                cCharAt = charSequence.charAt(i5);
                this.f35789e = cCharAt;
                if (cCharAt == '&') {
                    return Ascii.f52482FF;
                }
            } while (cCharAt != ';');
            this.f35788d = i3;
            this.f35789e = ';';
            return Ascii.f52480CR;
        }

        /* JADX INFO: renamed from: g */
        private byte m27569g() {
            char cCharAt;
            do {
                int i3 = this.f35788d;
                if (i3 >= this.f35787c) {
                    return Ascii.f52482FF;
                }
                CharSequence charSequence = this.f35785a;
                this.f35788d = i3 + 1;
                cCharAt = charSequence.charAt(i3);
                this.f35789e = cCharAt;
            } while (cCharAt != ';');
            return Ascii.f52482FF;
        }

        /* JADX INFO: renamed from: h */
        private byte m27570h() {
            char cCharAt;
            int i3 = this.f35788d;
            while (true) {
                int i4 = this.f35788d;
                if (i4 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f35785a;
                int i5 = i4 - 1;
                this.f35788d = i5;
                char cCharAt2 = charSequence.charAt(i5);
                this.f35789e = cCharAt2;
                if (cCharAt2 == '<') {
                    return Ascii.f52482FF;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i6 = this.f35788d;
                        if (i6 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f35785a;
                        int i7 = i6 - 1;
                        this.f35788d = i7;
                        cCharAt = charSequence2.charAt(i7);
                        this.f35789e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f35788d = i3;
            this.f35789e = '>';
            return Ascii.f52480CR;
        }

        /* JADX INFO: renamed from: i */
        private byte m27571i() {
            char cCharAt;
            int i3 = this.f35788d;
            while (true) {
                int i4 = this.f35788d;
                if (i4 >= this.f35787c) {
                    this.f35788d = i3;
                    this.f35789e = '<';
                    return Ascii.f52480CR;
                }
                CharSequence charSequence = this.f35785a;
                this.f35788d = i4 + 1;
                char cCharAt2 = charSequence.charAt(i4);
                this.f35789e = cCharAt2;
                if (cCharAt2 == '>') {
                    return Ascii.f52482FF;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i5 = this.f35788d;
                        if (i5 >= this.f35787c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f35785a;
                        this.f35788d = i5 + 1;
                        cCharAt = charSequence2.charAt(i5);
                        this.f35789e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        byte m27572a() {
            char cCharAt = this.f35785a.charAt(this.f35788d - 1);
            this.f35789e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f35785a, this.f35788d);
                this.f35788d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f35788d--;
            byte bM27567c = m27567c(this.f35789e);
            if (!this.f35786b) {
                return bM27567c;
            }
            char c3 = this.f35789e;
            if (c3 == '>') {
                return m27570h();
            }
            return c3 == ';' ? m27568f() : bM27567c;
        }

        /* JADX INFO: renamed from: b */
        byte m27573b() {
            char cCharAt = this.f35785a.charAt(this.f35788d);
            this.f35789e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f35785a, this.f35788d);
                this.f35788d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f35788d++;
            byte bM27567c = m27567c(this.f35789e);
            if (!this.f35786b) {
                return bM27567c;
            }
            char c3 = this.f35789e;
            if (c3 == '<') {
                return m27571i();
            }
            return c3 == '&' ? m27569g() : bM27567c;
        }

        /* JADX INFO: renamed from: d */
        int m27574d() {
            this.f35788d = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (this.f35788d < this.f35787c && i3 == 0) {
                byte bM27573b = m27573b();
                if (bM27573b != 0) {
                    if (bM27573b == 1 || bM27573b == 2) {
                        if (i5 == 0) {
                            return 1;
                        }
                    } else if (bM27573b != 9) {
                        switch (bM27573b) {
                            case 14:
                            case 15:
                                i5++;
                                i4 = -1;
                                continue;
                            case 16:
                            case 17:
                                i5++;
                                i4 = 1;
                                continue;
                            case 18:
                                i5--;
                                i4 = 0;
                                continue;
                        }
                    }
                } else if (i5 == 0) {
                    return -1;
                }
                i3 = i5;
            }
            if (i3 == 0) {
                return 0;
            }
            if (i4 != 0) {
                return i4;
            }
            while (this.f35788d > 0) {
                switch (m27572a()) {
                    case 14:
                    case 15:
                        if (i3 == i5) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i3 == i5) {
                            return 1;
                        }
                        break;
                    case 18:
                        i5++;
                        continue;
                    default:
                        continue;
                }
                i5--;
            }
            return 0;
        }

        /* JADX INFO: renamed from: e */
        int m27575e() {
            this.f35788d = this.f35787c;
            int i3 = 0;
            int i4 = 0;
            while (this.f35788d > 0) {
                byte bM27572a = m27572a();
                if (bM27572a == 0) {
                    if (i3 == 0) {
                        return -1;
                    }
                    if (i4 == 0) {
                        i4 = i3;
                    }
                } else if (bM27572a == 1 || bM27572a == 2) {
                    if (i3 == 0) {
                        return 1;
                    }
                    if (i4 == 0) {
                        i4 = i3;
                    }
                } else if (bM27572a != 9) {
                    switch (bM27572a) {
                        case 14:
                        case 15:
                            if (i4 == i3) {
                                return -1;
                            }
                            i3--;
                            break;
                        case 16:
                        case 17:
                            if (i4 == i3) {
                                return 1;
                            }
                            i3--;
                            break;
                        case 18:
                            i3++;
                            break;
                        default:
                            if (i4 == 0) {
                                i4 = i3;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    static {
        TextDirectionHeuristicCompat textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.f35809c;
        f35773d = textDirectionHeuristicCompat;
        f35774e = Character.toString((char) 8206);
        f35775f = Character.toString((char) 8207);
        f35776g = new BidiFormatter(false, 2, textDirectionHeuristicCompat);
        f35777h = new BidiFormatter(true, 2, textDirectionHeuristicCompat);
    }

    BidiFormatter(boolean z2, int i3, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        this.f35778a = z2;
        this.f35779b = i3;
        this.f35780c = textDirectionHeuristicCompat;
    }

    /* JADX INFO: renamed from: a */
    private static int m27553a(CharSequence charSequence) {
        return new DirectionalityEstimator(charSequence, false).m27574d();
    }

    /* JADX INFO: renamed from: b */
    private static int m27554b(CharSequence charSequence) {
        return new DirectionalityEstimator(charSequence, false).m27575e();
    }

    /* JADX INFO: renamed from: c */
    public static BidiFormatter m27555c() {
        return new Builder().m27566a();
    }

    /* JADX INFO: renamed from: e */
    static boolean m27556e(Locale locale) {
        return TextUtilsCompat.m27605a(locale) == 1;
    }

    /* JADX INFO: renamed from: f */
    private String m27557f(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean zMo27599a = textDirectionHeuristicCompat.mo27599a(charSequence, 0, charSequence.length());
        if (!this.f35778a && (zMo27599a || m27554b(charSequence) == 1)) {
            return f35774e;
        }
        if (this.f35778a) {
            return (!zMo27599a || m27554b(charSequence) == -1) ? f35775f : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: g */
    private String m27558g(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean zMo27599a = textDirectionHeuristicCompat.mo27599a(charSequence, 0, charSequence.length());
        if (!this.f35778a && (zMo27599a || m27553a(charSequence) == 1)) {
            return f35774e;
        }
        if (this.f35778a) {
            return (!zMo27599a || m27553a(charSequence) == -1) ? f35775f : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public boolean m27559d() {
        return (this.f35779b & 2) != 0;
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m27560h(CharSequence charSequence) {
        return m27561i(charSequence, this.f35780c, true);
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m27561i(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z2) {
        if (charSequence == null) {
            return null;
        }
        boolean zMo27599a = textDirectionHeuristicCompat.mo27599a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m27559d() && z2) {
            spannableStringBuilder.append((CharSequence) m27558g(charSequence, zMo27599a ? TextDirectionHeuristicsCompat.f35808b : TextDirectionHeuristicsCompat.f35807a));
        }
        if (zMo27599a != this.f35778a) {
            spannableStringBuilder.append(zMo27599a ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z2) {
            spannableStringBuilder.append((CharSequence) m27557f(charSequence, zMo27599a ? TextDirectionHeuristicsCompat.f35808b : TextDirectionHeuristicsCompat.f35807a));
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: j */
    public String m27562j(String str) {
        return m27563k(str, this.f35780c, true);
    }

    /* JADX INFO: renamed from: k */
    public String m27563k(String str, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z2) {
        if (str == null) {
            return null;
        }
        return m27561i(str, textDirectionHeuristicCompat, z2).toString();
    }
}
