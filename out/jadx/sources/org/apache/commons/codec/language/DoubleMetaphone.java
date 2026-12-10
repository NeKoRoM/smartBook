package org.apache.commons.codec.language;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes8.dex */
public class DoubleMetaphone implements StringEncoder {

    /* JADX INFO: renamed from: b */
    private static final String[] f184445b = {"GN", "KN", "PN", "WR", "PS"};

    /* JADX INFO: renamed from: c */
    private static final String[] f184446c = {"L", "R", "N", "M", "B", "H", "F", "V", "W", " "};

    /* JADX INFO: renamed from: d */
    private static final String[] f184447d = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", "IN", "IE", "EI", "ER"};

    /* JADX INFO: renamed from: e */
    private static final String[] f184448e = {"L", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "K", "S", "N", "M", "B", "Z"};

    /* JADX INFO: renamed from: a */
    private int f184449a;

    /* JADX INFO: loaded from: classes10.dex */
    public class DoubleMetaphoneResult {

        /* JADX INFO: renamed from: a */
        private final StringBuilder f184450a;

        /* JADX INFO: renamed from: b */
        private final StringBuilder f184451b;

        /* JADX INFO: renamed from: c */
        private final int f184452c;

        public DoubleMetaphoneResult(int i3) {
            this.f184450a = new StringBuilder(DoubleMetaphone.this.m162064m());
            this.f184451b = new StringBuilder(DoubleMetaphone.this.m162064m());
            this.f184452c = i3;
        }

        /* JADX INFO: renamed from: a */
        public void m162065a(char c3) {
            m162071g(c3);
            m162069e(c3);
        }

        /* JADX INFO: renamed from: b */
        public void m162066b(char c3, char c4) {
            m162071g(c3);
            m162069e(c4);
        }

        /* JADX INFO: renamed from: c */
        public void m162067c(String str) {
            m162072h(str);
            m162070f(str);
        }

        /* JADX INFO: renamed from: d */
        public void m162068d(String str, String str2) {
            m162072h(str);
            m162070f(str2);
        }

        /* JADX INFO: renamed from: e */
        public void m162069e(char c3) {
            if (this.f184451b.length() < this.f184452c) {
                this.f184451b.append(c3);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m162070f(String str) {
            int length = this.f184452c - this.f184451b.length();
            if (str.length() <= length) {
                this.f184451b.append(str);
            } else {
                this.f184451b.append(str.substring(0, length));
            }
        }

        /* JADX INFO: renamed from: g */
        public void m162071g(char c3) {
            if (this.f184450a.length() < this.f184452c) {
                this.f184450a.append(c3);
            }
        }

        /* JADX INFO: renamed from: h */
        public void m162072h(String str) {
            int length = this.f184452c - this.f184450a.length();
            if (str.length() <= length) {
                this.f184450a.append(str);
            } else {
                this.f184450a.append(str.substring(0, length));
            }
        }

        /* JADX INFO: renamed from: i */
        public String m162073i() {
            return this.f184451b.toString();
        }

        /* JADX INFO: renamed from: j */
        public String m162074j() {
            return this.f184450a.toString();
        }

        /* JADX INFO: renamed from: k */
        public boolean m162075k() {
            return this.f184450a.length() >= this.f184452c && this.f184451b.length() >= this.f184452c;
        }
    }

    /* JADX INFO: renamed from: A */
    private int m162033A(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        int i4 = i3 + 2;
        if (m162061c(str, i4) == 'H') {
            int i5 = i3 + 3;
            if (m162047j(str, i5, 2, "OO", "ER", "EN", "UY", "ED", "EM")) {
                if (m162047j(str, i5, 2, "ER", "EN")) {
                    doubleMetaphoneResult.m162068d("X", "SK");
                } else {
                    doubleMetaphoneResult.m162067c("SK");
                }
            } else if (i3 != 0 || m162040H(m162061c(str, 3)) || m162061c(str, 3) == 'W') {
                doubleMetaphoneResult.m162065a('X');
            } else {
                doubleMetaphoneResult.m162066b('X', 'S');
            }
        } else if (m162047j(str, i4, 1, "I", "E", "Y")) {
            doubleMetaphoneResult.m162065a('S');
        } else {
            doubleMetaphoneResult.m162067c("SK");
        }
        return i3 + 3;
    }

    /* JADX INFO: renamed from: B */
    private int m162034B(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        if (m162047j(str, i3, 4, "TION") || m162047j(str, i3, 3, "TIA", "TCH")) {
            doubleMetaphoneResult.m162065a('X');
            return i3 + 3;
        }
        if (!m162047j(str, i3, 2, "TH") && !m162047j(str, i3, 3, "TTH")) {
            doubleMetaphoneResult.m162065a('T');
            int i4 = i3 + 1;
            return m162047j(str, i4, 1, RequestConfiguration.MAX_AD_CONTENT_RATING_T, "D") ? i3 + 2 : i4;
        }
        int i5 = i3 + 2;
        if (m162047j(str, i5, 2, "OM", "AM") || m162047j(str, 0, 4, "VAN ", "VON ") || m162047j(str, 0, 3, "SCH")) {
            doubleMetaphoneResult.m162065a('T');
            return i5;
        }
        doubleMetaphoneResult.m162066b('0', 'T');
        return i5;
    }

    /* JADX INFO: renamed from: C */
    private int m162035C(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        int i4 = 2;
        if (!m162047j(str, i3, 2, "WR")) {
            if (i3 == 0) {
                int i5 = i3 + 1;
                if (m162040H(m162061c(str, i5)) || m162047j(str, i3, 2, "WH")) {
                    if (m162040H(m162061c(str, i5))) {
                        doubleMetaphoneResult.m162066b('A', 'F');
                    } else {
                        doubleMetaphoneResult.m162065a('A');
                    }
                    return i5;
                }
            }
            if ((i3 == str.length() - 1 && m162040H(m162061c(str, i3 - 1))) || m162047j(str, i3 - 1, 5, "EWSKI", "EWSKY", "OWSKI", "OWSKY") || m162047j(str, 0, 3, "SCH")) {
                doubleMetaphoneResult.m162069e('F');
            } else {
                i4 = 4;
                if (m162047j(str, i3, 4, "WICZ", "WITZ")) {
                    doubleMetaphoneResult.m162068d("TS", "FX");
                }
            }
            return i3 + 1;
        }
        doubleMetaphoneResult.m162065a('R');
        return i3 + i4;
    }

    /* JADX INFO: renamed from: D */
    private int m162036D(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        if (i3 == 0) {
            doubleMetaphoneResult.m162065a('S');
            return i3 + 1;
        }
        if (i3 != str.length() - 1 || (!m162047j(str, i3 - 3, 3, "IAU", "EAU") && !m162047j(str, i3 - 2, 2, "AU", "OU"))) {
            doubleMetaphoneResult.m162067c("KS");
        }
        int i4 = i3 + 1;
        return m162047j(str, i4, 1, "C", "X") ? i3 + 2 : i4;
    }

    /* JADX INFO: renamed from: E */
    private int m162037E(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3, boolean z2) {
        int i4 = i3 + 1;
        if (m162061c(str, i4) == 'H') {
            doubleMetaphoneResult.m162065a('J');
            return i3 + 2;
        }
        if (m162047j(str, i4, 2, "ZO", "ZI", "ZA") || (z2 && i3 > 0 && m162061c(str, i3 - 1) != 'T')) {
            doubleMetaphoneResult.m162068d("S", "TS");
        } else {
            doubleMetaphoneResult.m162065a('S');
        }
        if (m162061c(str, i4) == 'Z') {
            i4 = i3 + 2;
        }
        return i4;
    }

    /* JADX INFO: renamed from: F */
    private boolean m162038F(String str) {
        for (String str2 : f184445b) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    private boolean m162039G(String str) {
        return str.indexOf(87) > -1 || str.indexOf(75) > -1 || str.indexOf("CZ") > -1 || str.indexOf("WITZ") > -1;
    }

    /* JADX INFO: renamed from: H */
    private boolean m162040H(char c3) {
        return "AEIOUY".indexOf(c3) != -1;
    }

    /* JADX INFO: renamed from: d */
    private String m162041d(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return null;
        }
        return strTrim.toUpperCase(Locale.ENGLISH);
    }

    /* JADX INFO: renamed from: e */
    private boolean m162042e(String str, int i3) {
        if (m162047j(str, i3, 4, "CHIA")) {
            return true;
        }
        if (i3 <= 1) {
            return false;
        }
        int i4 = i3 - 2;
        if (m162040H(m162061c(str, i4)) || !m162047j(str, i3 - 1, 3, "ACH")) {
            return false;
        }
        char cM162061c = m162061c(str, i3 + 2);
        return !(cM162061c == 'I' || cM162061c == 'E') || m162047j(str, i4, 6, "BACHER", "MACHER");
    }

    /* JADX INFO: renamed from: f */
    private boolean m162043f(String str, int i3) {
        if (i3 != 0) {
            return false;
        }
        int i4 = i3 + 1;
        return (m162047j(str, i4, 5, "HARAC", "HARIS") || m162047j(str, i4, 3, "HOR", "HYM", "HIA", "HEM")) && !m162047j(str, 0, 5, "CHORE");
    }

    /* JADX INFO: renamed from: g */
    private boolean m162044g(String str, int i3) {
        if (!m162047j(str, 0, 4, "VAN ", "VON ") && !m162047j(str, 0, 3, "SCH") && !m162047j(str, i3 - 2, 6, "ORCHES", "ARCHIT", "ORCHID")) {
            int i4 = i3 + 2;
            if (!m162047j(str, i4, 1, RequestConfiguration.MAX_AD_CONTENT_RATING_T, "S")) {
                if (!m162047j(str, i3 - 1, 1, "A", "O", "U", "E") && i3 != 0) {
                    return false;
                }
                if (!m162047j(str, i4, 1, f184446c) && i3 + 1 != str.length() - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private boolean m162045h(String str, int i3) {
        if (i3 == str.length() - 3 && m162047j(str, i3 - 1, 4, "ILLO", "ILLA", "ALLE")) {
            return true;
        }
        return (m162047j(str, str.length() - 2, 2, "AS", "OS") || m162047j(str, str.length() - 1, 1, "A", "O")) && m162047j(str, i3 - 1, 4, "ALLE");
    }

    /* JADX INFO: renamed from: i */
    private boolean m162046i(String str, int i3) {
        int i4 = i3 + 1;
        if (m162061c(str, i4) == 'M') {
            return true;
        }
        return m162047j(str, i3 + (-1), 3, "UMB") && (i4 == str.length() - 1 || m162047j(str, i3 + 2, 2, "ER"));
    }

    /* JADX INFO: renamed from: j */
    protected static boolean m162047j(String str, int i3, int i4, String... strArr) {
        int i5;
        if (i3 < 0 || (i5 = i4 + i3) > str.length()) {
            return false;
        }
        String strSubstring = str.substring(i3, i5);
        for (String str2 : strArr) {
            if (strSubstring.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    private int m162048n(DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        if (i3 == 0) {
            doubleMetaphoneResult.m162065a('A');
        }
        return i3 + 1;
    }

    /* JADX INFO: renamed from: o */
    private int m162049o(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        if (m162042e(str, i3)) {
            doubleMetaphoneResult.m162065a('K');
        } else if (i3 == 0 && m162047j(str, i3, 6, "CAESAR")) {
            doubleMetaphoneResult.m162065a('S');
        } else {
            if (m162047j(str, i3, 2, "CH")) {
                return m162051q(str, doubleMetaphoneResult, i3);
            }
            if (!m162047j(str, i3, 2, "CZ") || m162047j(str, i3 - 2, 4, "WICZ")) {
                int i4 = i3 + 1;
                if (m162047j(str, i4, 3, "CIA")) {
                    doubleMetaphoneResult.m162065a('X');
                } else {
                    if (m162047j(str, i3, 2, "CC") && (i3 != 1 || m162061c(str, 0) != 'M')) {
                        return m162050p(str, doubleMetaphoneResult, i3);
                    }
                    if (m162047j(str, i3, 2, "CK", "CG", "CQ")) {
                        doubleMetaphoneResult.m162065a('K');
                    } else if (!m162047j(str, i3, 2, "CI", "CE", "CY")) {
                        doubleMetaphoneResult.m162065a('K');
                        if (!m162047j(str, i4, 2, " C", " Q", " G")) {
                            if (!m162047j(str, i4, 1, "C", "K", "Q") || m162047j(str, i4, 2, "CE", "CI")) {
                                return i4;
                            }
                        }
                    } else if (m162047j(str, i3, 3, "CIO", "CIE", "CIA")) {
                        doubleMetaphoneResult.m162066b('S', 'X');
                    } else {
                        doubleMetaphoneResult.m162065a('S');
                    }
                }
                return i3 + 3;
            }
            doubleMetaphoneResult.m162066b('S', 'X');
        }
        return i3 + 2;
    }

    /* JADX INFO: renamed from: p */
    private int m162050p(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        int i4 = i3 + 2;
        if (!m162047j(str, i4, 1, "I", "E", "H") || m162047j(str, i4, 2, "HU")) {
            doubleMetaphoneResult.m162065a('K');
            return i4;
        }
        if ((i3 == 1 && m162061c(str, i3 - 1) == 'A') || m162047j(str, i3 - 1, 5, "UCCEE", "UCCES")) {
            doubleMetaphoneResult.m162067c("KS");
        } else {
            doubleMetaphoneResult.m162065a('X');
        }
        return i3 + 3;
    }

    /* JADX INFO: renamed from: q */
    private int m162051q(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        if (i3 > 0 && m162047j(str, i3, 4, "CHAE")) {
            doubleMetaphoneResult.m162066b('K', 'X');
        } else {
            if (!m162043f(str, i3) && !m162044g(str, i3)) {
                if (i3 <= 0) {
                    doubleMetaphoneResult.m162065a('X');
                } else if (m162047j(str, 0, 2, "MC")) {
                    doubleMetaphoneResult.m162065a('K');
                } else {
                    doubleMetaphoneResult.m162066b('X', 'K');
                }
                return i3 + 2;
            }
            doubleMetaphoneResult.m162065a('K');
        }
        return i3 + 2;
    }

    /* JADX INFO: renamed from: r */
    private int m162052r(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        if (!m162047j(str, i3, 2, "DG")) {
            if (m162047j(str, i3, 2, "DT", "DD")) {
                doubleMetaphoneResult.m162065a('T');
                return i3 + 2;
            }
            doubleMetaphoneResult.m162065a('T');
            return i3 + 1;
        }
        int i4 = i3 + 2;
        if (m162047j(str, i4, 1, "I", "E", "Y")) {
            doubleMetaphoneResult.m162065a('J');
            return i3 + 3;
        }
        doubleMetaphoneResult.m162067c("TK");
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
    /* JADX INFO: renamed from: s */
    private int m162053s(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3, boolean z2) {
        int i4 = i3 + 1;
        if (m162061c(str, i4) == 'H') {
            return m162054t(str, doubleMetaphoneResult, i3);
        }
        if (m162061c(str, i4) == 'N') {
            if (i3 == 1 && m162040H(m162061c(str, 0)) && !z2) {
                doubleMetaphoneResult.m162068d("KN", "N");
            } else if (m162047j(str, i3 + 2, 2, "EY") || m162061c(str, i4) == 'Y' || z2) {
                doubleMetaphoneResult.m162067c("KN");
            } else {
                doubleMetaphoneResult.m162068d("N", "KN");
            }
        } else if (m162047j(str, i4, 2, "LI") && !z2) {
            doubleMetaphoneResult.m162068d("KL", "L");
        } else if (i3 == 0 && (m162061c(str, i4) == 'Y' || m162047j(str, i4, 2, f184447d))) {
            doubleMetaphoneResult.m162066b('K', 'J');
        } else if ((m162047j(str, i4, 2, "ER") || m162061c(str, i4) == 'Y') && !m162047j(str, 0, 6, "DANGER", "RANGER", "MANGER")) {
            int i5 = i3 - 1;
            if (!m162047j(str, i5, 1, "E", "I") && !m162047j(str, i5, 3, "RGY", "OGY")) {
                doubleMetaphoneResult.m162066b('K', 'J');
            } else {
                if (m162047j(str, i4, 1, "E", "I", "Y") && !m162047j(str, i3 - 1, 4, "AGGI", "OGGI")) {
                    if (m162061c(str, i4) != 'G') {
                        doubleMetaphoneResult.m162065a('K');
                        return i4;
                    }
                    int i6 = i3 + 2;
                    doubleMetaphoneResult.m162065a('K');
                    return i6;
                }
                if (!m162047j(str, 0, 4, "VAN ", "VON ") || m162047j(str, 0, 3, "SCH") || m162047j(str, i4, 2, "ET")) {
                    doubleMetaphoneResult.m162065a('K');
                } else if (m162047j(str, i4, 3, "IER")) {
                    doubleMetaphoneResult.m162065a('J');
                } else {
                    doubleMetaphoneResult.m162066b('J', 'K');
                }
            }
        } else {
            if (m162047j(str, i4, 1, "E", "I", "Y")) {
            }
            if (m162047j(str, 0, 4, "VAN ", "VON ")) {
                doubleMetaphoneResult.m162065a('K');
            } else {
                doubleMetaphoneResult.m162065a('K');
            }
        }
        return i3 + 2;
    }

    /* JADX INFO: renamed from: t */
    private int m162054t(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        if (i3 > 0 && !m162040H(m162061c(str, i3 - 1))) {
            doubleMetaphoneResult.m162065a('K');
        } else {
            if (i3 == 0) {
                int i4 = i3 + 2;
                if (m162061c(str, i4) == 'I') {
                    doubleMetaphoneResult.m162065a('J');
                    return i4;
                }
                doubleMetaphoneResult.m162065a('K');
                return i4;
            }
            if ((i3 <= 1 || !m162047j(str, i3 - 2, 1, "B", "H", "D")) && ((i3 <= 2 || !m162047j(str, i3 - 3, 1, "B", "H", "D")) && (i3 <= 3 || !m162047j(str, i3 - 4, 1, "B", "H")))) {
                if (i3 > 2 && m162061c(str, i3 - 1) == 'U' && m162047j(str, i3 - 3, 1, "C", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "L", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T)) {
                    doubleMetaphoneResult.m162065a('F');
                } else if (i3 > 0 && m162061c(str, i3 - 1) != 'I') {
                    doubleMetaphoneResult.m162065a('K');
                }
            }
        }
        return i3 + 2;
    }

    /* JADX INFO: renamed from: u */
    private int m162055u(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        if ((i3 != 0 && !m162040H(m162061c(str, i3 - 1))) || !m162040H(m162061c(str, i3 + 1))) {
            return i3 + 1;
        }
        doubleMetaphoneResult.m162065a('H');
        return i3 + 2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX INFO: renamed from: v */
    private int m162056v(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3, boolean z2) {
        if (m162047j(str, i3, 4, "JOSE") || m162047j(str, 0, 4, "SAN ")) {
            if ((i3 == 0 && m162061c(str, i3 + 4) == ' ') || str.length() == 4 || m162047j(str, 0, 4, "SAN ")) {
                doubleMetaphoneResult.m162065a('H');
            } else {
                doubleMetaphoneResult.m162066b('J', 'H');
            }
            return i3 + 1;
        }
        if (i3 != 0 || m162047j(str, i3, 4, "JOSE")) {
            int i4 = i3 - 1;
            if (m162040H(m162061c(str, i4)) && !z2) {
                int i5 = i3 + 1;
                if (m162061c(str, i5) == 'A' || m162061c(str, i5) == 'O') {
                    doubleMetaphoneResult.m162066b('J', 'H');
                } else if (i3 == str.length() - 1) {
                    doubleMetaphoneResult.m162066b('J', ' ');
                } else if (!m162047j(str, i3 + 1, 1, f184448e)) {
                    doubleMetaphoneResult.m162065a('J');
                }
            } else if (i3 == str.length() - 1) {
                doubleMetaphoneResult.m162066b('J', ' ');
            } else if (!m162047j(str, i3 + 1, 1, f184448e) && !m162047j(str, i4, 1, "S", "K", "L")) {
                doubleMetaphoneResult.m162065a('J');
            }
        } else {
            doubleMetaphoneResult.m162066b('J', 'A');
        }
        int i6 = i3 + 1;
        return m162061c(str, i6) == 'J' ? i3 + 2 : i6;
    }

    /* JADX INFO: renamed from: w */
    private int m162057w(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        int i4 = i3 + 1;
        if (m162061c(str, i4) != 'L') {
            doubleMetaphoneResult.m162065a('L');
            return i4;
        }
        if (m162045h(str, i3)) {
            doubleMetaphoneResult.m162071g('L');
        } else {
            doubleMetaphoneResult.m162065a('L');
        }
        return i3 + 2;
    }

    /* JADX INFO: renamed from: x */
    private int m162058x(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3) {
        int i4 = i3 + 1;
        if (m162061c(str, i4) == 'H') {
            doubleMetaphoneResult.m162065a('F');
            return i3 + 2;
        }
        doubleMetaphoneResult.m162065a('P');
        if (m162047j(str, i4, 1, "P", "B")) {
            i4 = i3 + 2;
        }
        return i4;
    }

    /* JADX INFO: renamed from: y */
    private int m162059y(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3, boolean z2) {
        if (i3 != str.length() - 1 || z2 || !m162047j(str, i3 - 2, 2, "IE") || m162047j(str, i3 - 4, 2, "ME", RequestConfiguration.MAX_AD_CONTENT_RATING_MA)) {
            doubleMetaphoneResult.m162065a('R');
        } else {
            doubleMetaphoneResult.m162069e('R');
        }
        int i4 = i3 + 1;
        return m162061c(str, i4) == 'R' ? i3 + 2 : i4;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX INFO: renamed from: z */
    private int m162060z(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i3, boolean z2) {
        int i4;
        if (!m162047j(str, i3 - 1, 3, "ISL", "YSL")) {
            if (i3 != 0 || !m162047j(str, i3, 5, "SUGAR")) {
                if (m162047j(str, i3, 2, "SH")) {
                    if (m162047j(str, i3 + 1, 4, "HEIM", "HOEK", "HOLM", "HOLZ")) {
                        doubleMetaphoneResult.m162065a('S');
                    } else {
                        doubleMetaphoneResult.m162065a('X');
                    }
                } else {
                    if (m162047j(str, i3, 3, "SIO", "SIA") || m162047j(str, i3, 4, "SIAN")) {
                        if (z2) {
                            doubleMetaphoneResult.m162065a('S');
                        } else {
                            doubleMetaphoneResult.m162066b('S', 'X');
                        }
                        return i3 + 3;
                    }
                    if (i3 == 0 && m162047j(str, i3 + 1, 1, "M", "N", "L", "W")) {
                        doubleMetaphoneResult.m162066b('S', 'X');
                        i4 = i3 + 1;
                        if (!m162047j(str, i4, 1, "Z")) {
                            return i4;
                        }
                    } else {
                        int i5 = i3 + 1;
                        if (m162047j(str, i5, 1, "Z")) {
                            doubleMetaphoneResult.m162066b('S', 'X');
                            i4 = i3 + 1;
                            if (!m162047j(str, i4, 1, "Z")) {
                                return i4;
                            }
                        } else {
                            if (m162047j(str, i3, 2, "SC")) {
                                return m162033A(str, doubleMetaphoneResult, i3);
                            }
                            if (i3 == str.length() - 1 && m162047j(str, i3 - 2, 2, "AI", "OI")) {
                                doubleMetaphoneResult.m162069e('S');
                            } else {
                                doubleMetaphoneResult.m162065a('S');
                            }
                            if (!m162047j(str, i5, 1, "S", "Z")) {
                                return i5;
                            }
                        }
                    }
                }
                return i3 + 2;
            }
            doubleMetaphoneResult.m162066b('X', 'S');
        }
        return i3 + 1;
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m162062k((String) obj);
        }
        throw new EncoderException("DoubleMetaphone encode parameter is not of type String");
    }

    /* JADX INFO: renamed from: c */
    protected char m162061c(String str, int i3) {
        if (i3 < 0 || i3 >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i3);
    }

    /* JADX INFO: renamed from: k */
    public String m162062k(String str) {
        return m162063l(str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [org.apache.commons.codec.language.DoubleMetaphone] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    /* JADX INFO: renamed from: l */
    public String m162063l(String str, boolean z2) {
        int i3;
        ?? M162041d = m162041d(str);
        if (M162041d == 0) {
            return null;
        }
        boolean zM162039G = m162039G(M162041d);
        ?? M162038F = m162038F(M162041d);
        DoubleMetaphoneResult doubleMetaphoneResult = new DoubleMetaphoneResult(m162064m());
        while (!doubleMetaphoneResult.m162075k() && M162038F <= M162041d.length() - 1) {
            char cCharAt = M162041d.charAt(M162038F);
            if (cCharAt == 199) {
                doubleMetaphoneResult.m162065a('S');
            } else if (cCharAt != 209) {
                switch (cCharAt) {
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    case 'E':
                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                    case 'O':
                    case 'U':
                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                        M162038F = m162048n(doubleMetaphoneResult, M162038F);
                        break;
                    case 'B':
                        doubleMetaphoneResult.m162065a('P');
                        i3 = M162038F + 1;
                        M162038F = m162061c(M162041d, i3) != 'B' ? i3 : M162038F + 2;
                        break;
                    case 'C':
                        M162038F = m162049o(M162041d, doubleMetaphoneResult, M162038F);
                        break;
                    case 'D':
                        M162038F = m162052r(M162041d, doubleMetaphoneResult, M162038F);
                        break;
                    case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                        doubleMetaphoneResult.m162065a('F');
                        i3 = M162038F + 1;
                        if (m162061c(M162041d, i3) != 'F') {
                        }
                        break;
                    case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                        M162038F = m162053s(M162041d, doubleMetaphoneResult, M162038F, zM162039G);
                        break;
                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        M162038F = m162055u(M162041d, doubleMetaphoneResult, M162038F);
                        break;
                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                        M162038F = m162056v(M162041d, doubleMetaphoneResult, M162038F, zM162039G);
                        break;
                    case 'K':
                        doubleMetaphoneResult.m162065a('K');
                        i3 = M162038F + 1;
                        if (m162061c(M162041d, i3) != 'K') {
                        }
                        break;
                    case 'L':
                        M162038F = m162057w(M162041d, doubleMetaphoneResult, M162038F);
                        break;
                    case 'M':
                        doubleMetaphoneResult.m162065a('M');
                        if (!m162046i(M162041d, M162038F)) {
                        }
                        break;
                    case 'N':
                        doubleMetaphoneResult.m162065a('N');
                        i3 = M162038F + 1;
                        if (m162061c(M162041d, i3) != 'N') {
                        }
                        break;
                    case 'P':
                        M162038F = m162058x(M162041d, doubleMetaphoneResult, M162038F);
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                        doubleMetaphoneResult.m162065a('K');
                        i3 = M162038F + 1;
                        if (m162061c(M162041d, i3) != 'Q') {
                        }
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                        M162038F = m162059y(M162041d, doubleMetaphoneResult, M162038F, zM162039G);
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                        M162038F = m162060z(M162041d, doubleMetaphoneResult, M162038F, zM162039G);
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                        M162038F = m162034B(M162041d, doubleMetaphoneResult, M162038F);
                        break;
                    case 'V':
                        doubleMetaphoneResult.m162065a('F');
                        i3 = M162038F + 1;
                        if (m162061c(M162041d, i3) != 'V') {
                        }
                        break;
                    case 'W':
                        M162038F = m162035C(M162041d, doubleMetaphoneResult, M162038F);
                        break;
                    case 'X':
                        M162038F = m162036D(M162041d, doubleMetaphoneResult, M162038F);
                        break;
                    case 'Z':
                        M162038F = m162037E(M162041d, doubleMetaphoneResult, M162038F, zM162039G);
                        break;
                    default:
                        break;
                }
            } else {
                doubleMetaphoneResult.m162065a('N');
            }
            M162038F++;
        }
        return z2 ? doubleMetaphoneResult.m162073i() : doubleMetaphoneResult.m162074j();
    }

    /* JADX INFO: renamed from: m */
    public int m162064m() {
        return this.f184449a;
    }
}
