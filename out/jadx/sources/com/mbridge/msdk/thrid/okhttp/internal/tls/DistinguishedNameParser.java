package com.mbridge.msdk.thrid.okhttp.internal.tls;

import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
final class DistinguishedNameParser {
    private int beg;
    private char[] chars;
    private int cur;

    /* JADX INFO: renamed from: dn */
    private final String f125473dn;
    private int end;
    private final int length;
    private int pos;

    DistinguishedNameParser(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f125473dn = name;
        this.length = name.length();
    }

    private String escapedAV() {
        int i3;
        int i4;
        char c3;
        int i5 = this.pos;
        this.beg = i5;
        this.end = i5;
        while (true) {
            int i6 = this.pos;
            if (i6 >= this.length) {
                char[] cArr = this.chars;
                int i7 = this.beg;
                return new String(cArr, i7, this.end - i7);
            }
            char[] cArr2 = this.chars;
            char c4 = cArr2[i6];
            if (c4 != ' ') {
                if (c4 != ';') {
                    if (c4 == '\\') {
                        int i8 = this.end;
                        this.end = i8 + 1;
                        cArr2[i8] = getEscaped();
                        this.pos++;
                    } else if (c4 != '+' && c4 != ',') {
                        int i9 = this.end;
                        this.end = i9 + 1;
                        cArr2[i9] = c4;
                        this.pos = i6 + 1;
                    }
                }
                int i10 = this.beg;
                return new String(cArr2, i10, this.end - i10);
            }
            int i11 = this.end;
            this.cur = i11;
            this.pos = i6 + 1;
            this.end = i11 + 1;
            cArr2[i11] = ' ';
            while (true) {
                i3 = this.pos;
                i4 = this.length;
                if (i3 >= i4) {
                    break;
                }
                char[] cArr3 = this.chars;
                if (cArr3[i3] != ' ') {
                    break;
                }
                int i12 = this.end;
                this.end = i12 + 1;
                cArr3[i12] = ' ';
                this.pos = i3 + 1;
            }
            if (i3 == i4 || (c3 = this.chars[i3]) == ',' || c3 == '+' || c3 == ';') {
                char[] cArr4 = this.chars;
                int i13 = this.beg;
                return new String(cArr4, i13, this.cur - i13);
            }
        }
    }

    private int getByte(int i3) {
        int i4;
        int i5;
        int i6 = i3 + 1;
        if (i6 >= this.length) {
            throw new IllegalStateException("Malformed DN: " + this.f125473dn);
        }
        char[] cArr = this.chars;
        char c3 = cArr[i3];
        if (c3 >= '0' && c3 <= '9') {
            i4 = c3 - '0';
        } else if (c3 >= 'a' && c3 <= 'f') {
            i4 = c3 - 'W';
        } else {
            if (c3 < 'A' || c3 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f125473dn);
            }
            i4 = c3 - '7';
        }
        char c4 = cArr[i6];
        if (c4 >= '0' && c4 <= '9') {
            i5 = c4 - '0';
        } else if (c4 >= 'a' && c4 <= 'f') {
            i5 = c4 - 'W';
        } else {
            if (c4 < 'A' || c4 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f125473dn);
            }
            i5 = c4 - '7';
        }
        return (i4 << 4) + i5;
    }

    private char getEscaped() {
        int i3 = this.pos + 1;
        this.pos = i3;
        if (i3 == this.length) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f125473dn);
        }
        char c3 = this.chars[i3];
        if (c3 == ' ' || c3 == '%' || c3 == '\\' || c3 == '_' || c3 == '\"' || c3 == '#') {
            return c3;
        }
        switch (c3) {
            case '*':
            case '+':
            case ',':
                return c3;
            default:
                switch (c3) {
                    case ';':
                    case C13864o6.f102389f /* 60 */:
                    case '=':
                    case IronSourceConstants.RETRY_LIMIT /* 62 */:
                        return c3;
                    default:
                        return getUTF8();
                }
        }
    }

    private char getUTF8() {
        int i3;
        int i4;
        int i5 = getByte(this.pos);
        this.pos++;
        if (i5 < 128) {
            return (char) i5;
        }
        if (i5 < 192 || i5 > 247) {
            return '?';
        }
        if (i5 <= 223) {
            i3 = i5 & 31;
            i4 = 1;
        } else if (i5 <= 239) {
            i3 = i5 & 15;
            i4 = 2;
        } else {
            i3 = i5 & 7;
            i4 = 3;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = this.pos;
            int i8 = i7 + 1;
            this.pos = i8;
            if (i8 == this.length || this.chars[i8] != '\\') {
                return '?';
            }
            int i9 = i7 + 2;
            this.pos = i9;
            int i10 = getByte(i9);
            this.pos++;
            if ((i10 & PsExtractor.AUDIO_STREAM) != 128) {
                return '?';
            }
            i3 = (i3 << 6) + (i10 & 63);
        }
        return (char) i3;
    }

    private String hexAV() {
        char[] cArr;
        char c3;
        int i3 = this.pos;
        if (i3 + 4 >= this.length) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f125473dn);
        }
        this.beg = i3;
        this.pos = i3 + 1;
        while (true) {
            int i4 = this.pos;
            if (i4 == this.length || (c3 = (cArr = this.chars)[i4]) == '+' || c3 == ',' || c3 == ';') {
                this.end = i4;
                break;
            }
            if (c3 == ' ') {
                this.end = i4;
                this.pos = i4 + 1;
                while (true) {
                    int i5 = this.pos;
                    if (i5 >= this.length || this.chars[i5] != ' ') {
                        break;
                    }
                    this.pos = i5 + 1;
                }
            } else {
                if (c3 >= 'A' && c3 <= 'F') {
                    cArr[i4] = (char) (c3 + ' ');
                }
                this.pos = i4 + 1;
            }
        }
        int i6 = this.end;
        int i7 = this.beg;
        int i8 = i6 - i7;
        if (i8 < 5 || (i8 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f125473dn);
        }
        int i9 = i8 / 2;
        byte[] bArr = new byte[i9];
        int i10 = i7 + 1;
        for (int i11 = 0; i11 < i9; i11++) {
            bArr[i11] = (byte) getByte(i10);
            i10 += 2;
        }
        return new String(this.chars, this.beg, i8);
    }

    private String nextAT() {
        int i3;
        int i4;
        int i5;
        int i6;
        char c3;
        int i7;
        int i8;
        char c4;
        char c5;
        while (true) {
            i3 = this.pos;
            i4 = this.length;
            if (i3 >= i4 || this.chars[i3] != ' ') {
                break;
            }
            this.pos = i3 + 1;
        }
        if (i3 == i4) {
            return null;
        }
        this.beg = i3;
        this.pos = i3 + 1;
        while (true) {
            i5 = this.pos;
            i6 = this.length;
            if (i5 >= i6 || (c5 = this.chars[i5]) == '=' || c5 == ' ') {
                break;
            }
            this.pos = i5 + 1;
        }
        if (i5 >= i6) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f125473dn);
        }
        this.end = i5;
        if (this.chars[i5] == ' ') {
            while (true) {
                i7 = this.pos;
                i8 = this.length;
                if (i7 >= i8 || (c4 = this.chars[i7]) == '=' || c4 != ' ') {
                    break;
                }
                this.pos = i7 + 1;
            }
            if (this.chars[i7] != '=' || i7 == i8) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f125473dn);
            }
        }
        this.pos++;
        while (true) {
            int i9 = this.pos;
            if (i9 >= this.length || this.chars[i9] != ' ') {
                break;
            }
            this.pos = i9 + 1;
        }
        int i10 = this.end;
        int i11 = this.beg;
        if (i10 - i11 > 4) {
            char[] cArr = this.chars;
            if (cArr[i11 + 3] == '.' && (((c3 = cArr[i11]) == 'O' || c3 == 'o') && ((cArr[i11 + 1] == 'I' || cArr[i11 + 1] == 'i') && (cArr[i11 + 2] == 'D' || cArr[i11 + 2] == 'd')))) {
                this.beg = i11 + 4;
            }
        }
        char[] cArr2 = this.chars;
        int i12 = this.beg;
        return new String(cArr2, i12, i10 - i12);
    }

    private String quotedAV() {
        int i3 = this.pos + 1;
        this.pos = i3;
        this.beg = i3;
        this.end = i3;
        while (true) {
            int i4 = this.pos;
            if (i4 == this.length) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f125473dn);
            }
            char[] cArr = this.chars;
            char c3 = cArr[i4];
            if (c3 == '\"') {
                this.pos = i4 + 1;
                while (true) {
                    int i5 = this.pos;
                    if (i5 >= this.length || this.chars[i5] != ' ') {
                        break;
                    }
                    this.pos = i5 + 1;
                }
                char[] cArr2 = this.chars;
                int i6 = this.beg;
                return new String(cArr2, i6, this.end - i6);
            }
            if (c3 == '\\') {
                cArr[this.end] = getEscaped();
            } else {
                cArr[this.end] = c3;
            }
            this.pos++;
            this.end++;
        }
    }

    public String findMostSpecific(String str) {
        String strQuotedAV;
        this.pos = 0;
        this.beg = 0;
        this.end = 0;
        this.cur = 0;
        this.chars = this.f125473dn.toCharArray();
        String strNextAT = nextAT();
        if (strNextAT == null) {
            return null;
        }
        do {
            int i3 = this.pos;
            if (i3 == this.length) {
                return null;
            }
            char c3 = this.chars[i3];
            if (c3 == '\"') {
                strQuotedAV = quotedAV();
            } else if (c3 != '#') {
                strQuotedAV = (c3 == '+' || c3 == ',' || c3 == ';') ? "" : escapedAV();
            } else {
                strQuotedAV = hexAV();
            }
            if (str.equalsIgnoreCase(strNextAT)) {
                return strQuotedAV;
            }
            int i4 = this.pos;
            if (i4 >= this.length) {
                return null;
            }
            char c4 = this.chars[i4];
            if (c4 != ',' && c4 != ';' && c4 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f125473dn);
            }
            this.pos = i4 + 1;
            strNextAT = nextAT();
        } while (strNextAT != null);
        throw new IllegalStateException("Malformed DN: " + this.f125473dn);
    }
}
