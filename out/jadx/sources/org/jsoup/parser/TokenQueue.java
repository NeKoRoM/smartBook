package org.jsoup.parser;

import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;

/* JADX INFO: loaded from: classes14.dex */
public class TokenQueue {

    /* JADX INFO: renamed from: c */
    private static final String[] f186809c = {"*|", "|", "_", "-"};

    /* JADX INFO: renamed from: d */
    private static final String[] f186810d = {"-", "_"};

    /* JADX INFO: renamed from: a */
    private String f186811a;

    /* JADX INFO: renamed from: b */
    private int f186812b = 0;

    public TokenQueue(String str) {
        Validate.m164101i(str);
        this.f186811a = str;
    }

    /* JADX INFO: renamed from: e */
    private String m164655e(String... strArr) {
        int i3 = this.f186812b;
        boolean z2 = false;
        while (!m164665h()) {
            if (this.f186811a.charAt(this.f186812b) == '\\' && m164657q() > 1) {
                this.f186812b += 2;
                z2 = true;
            } else {
                if (!m164656m(strArr)) {
                    break;
                }
                this.f186812b++;
            }
        }
        String strSubstring = this.f186811a.substring(i3, this.f186812b);
        return z2 ? m164658r(strSubstring) : strSubstring;
    }

    /* JADX INFO: renamed from: m */
    private boolean m164656m(String... strArr) {
        return m164671o() || m164669l(strArr);
    }

    /* JADX INFO: renamed from: q */
    private int m164657q() {
        return this.f186811a.length() - this.f186812b;
    }

    /* JADX INFO: renamed from: r */
    public static String m164658r(String str) {
        StringBuilder sbM164116b = StringUtil.m164116b();
        char c3 = 0;
        for (char c4 : str.toCharArray()) {
            if (c4 == '\\') {
                if (c3 == '\\') {
                    sbM164116b.append(c4);
                    c3 = 0;
                }
            } else {
                sbM164116b.append(c4);
            }
            c3 = c4;
        }
        return StringUtil.m164128n(sbM164116b);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x007c A[LOOP:0: B:3:0x0009->B:44:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0055 A[EDGE_INSN: B:46:0x0055->B:38:0x0055 BREAK  A[LOOP:0: B:3:0x0009->B:44:0x007c], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public String m164659a(char c3, char c4) {
        char c5 = 0;
        boolean z2 = false;
        boolean z3 = false;
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        boolean z4 = false;
        while (!m164665h()) {
            char cM164660b = m164660b();
            if (c5 != '\\') {
                if (cM164660b == '\'' && cM164660b != c3 && !z2) {
                    z3 = !z3;
                } else if (cM164660b == '\"' && cM164660b != c3 && !z3) {
                    z2 = !z2;
                }
                if (!z3 && !z2 && !z4) {
                    if (cM164660b == c3) {
                        i5++;
                        if (i3 == -1) {
                            i3 = this.f186812b;
                        }
                    } else if (cM164660b == c4) {
                        i5--;
                    }
                }
                if (i5 <= 0) {
                    break;
                }
                c5 = cM164660b;
            } else if (cM164660b == 'Q') {
                z4 = true;
            } else if (cM164660b == 'E') {
                z4 = false;
            }
            if (i5 > 0 && c5 != 0) {
                i4 = this.f186812b;
            }
            if (i5 <= 0) {
                break;
                break;
            }
            c5 = cM164660b;
        }
        String strSubstring = i4 >= 0 ? this.f186811a.substring(i3, i4) : "";
        if (i5 > 0) {
            Validate.m164093a("Did not find balanced marker at '" + strSubstring + "'");
        }
        return strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public char m164660b() {
        String str = this.f186811a;
        int i3 = this.f186812b;
        this.f186812b = i3 + 1;
        return str.charAt(i3);
    }

    /* JADX INFO: renamed from: c */
    public String m164661c() {
        return m164655e(f186810d);
    }

    /* JADX INFO: renamed from: d */
    public String m164662d() {
        return m164655e(f186809c);
    }

    /* JADX INFO: renamed from: f */
    public String m164663f(String... strArr) {
        int i3 = this.f186812b;
        while (!m164665h() && !m164669l(strArr)) {
            this.f186812b++;
        }
        return this.f186811a.substring(i3, this.f186812b);
    }

    /* JADX INFO: renamed from: g */
    public boolean m164664g() {
        boolean z2 = false;
        while (m164670n()) {
            this.f186812b++;
            z2 = true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: h */
    public boolean m164665h() {
        return m164657q() == 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m164666i(String str) {
        if (!m164667j(str)) {
            return false;
        }
        this.f186812b += str.length();
        return true;
    }

    /* JADX INFO: renamed from: j */
    public boolean m164667j(String str) {
        return this.f186811a.regionMatches(true, this.f186812b, str, 0, str.length());
    }

    /* JADX INFO: renamed from: k */
    public boolean m164668k(char... cArr) {
        if (m164665h()) {
            return false;
        }
        for (char c3 : cArr) {
            if (this.f186811a.charAt(this.f186812b) == c3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean m164669l(String... strArr) {
        for (String str : strArr) {
            if (m164667j(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean m164670n() {
        return !m164665h() && StringUtil.m164123i(this.f186811a.charAt(this.f186812b));
    }

    /* JADX INFO: renamed from: o */
    public boolean m164671o() {
        return !m164665h() && Character.isLetterOrDigit(this.f186811a.charAt(this.f186812b));
    }

    /* JADX INFO: renamed from: p */
    public String m164672p() {
        String strSubstring = this.f186811a.substring(this.f186812b);
        this.f186812b = this.f186811a.length();
        return strSubstring;
    }

    public String toString() {
        return this.f186811a.substring(this.f186812b);
    }
}
