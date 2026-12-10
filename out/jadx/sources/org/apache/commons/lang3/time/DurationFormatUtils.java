package org.apache.commons.lang3.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes2.dex */
public class DurationFormatUtils {

    /* JADX INFO: loaded from: classes12.dex */
    static class Token {

        /* JADX INFO: renamed from: c */
        private static final Token[] f185810c = new Token[0];

        /* JADX INFO: renamed from: a */
        private final Object f185811a;

        /* JADX INFO: renamed from: b */
        private int f185812b = 1;

        Token(Object obj) {
            this.f185811a = obj;
        }

        /* JADX INFO: renamed from: b */
        static boolean m163516b(Token[] tokenArr, Object obj) {
            for (Token token : tokenArr) {
                if (token.m163518d() == obj) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        int m163517c() {
            return this.f185812b;
        }

        /* JADX INFO: renamed from: d */
        Object m163518d() {
            return this.f185811a;
        }

        /* JADX INFO: renamed from: e */
        void m163519e() {
            this.f185812b++;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            if (this.f185811a.getClass() != token.f185811a.getClass() || this.f185812b != token.f185812b) {
                return false;
            }
            Object obj2 = this.f185811a;
            if (obj2 instanceof StringBuilder) {
                return obj2.toString().equals(token.f185811a.toString());
            }
            if (obj2 instanceof Number) {
                return obj2.equals(token.f185811a);
            }
            return obj2 == token.f185811a;
        }

        public int hashCode() {
            return this.f185811a.hashCode();
        }

        public String toString() {
            return StringUtils.m163101k(this.f185811a.toString(), this.f185812b);
        }
    }

    /* JADX INFO: renamed from: a */
    static String m163509a(Token[] tokenArr, long j3, long j4, long j5, long j6, long j7, long j8, long j9, boolean z2) {
        Token[] tokenArr2 = tokenArr;
        long j10 = j9;
        StringBuilder sb = new StringBuilder();
        int length = tokenArr2.length;
        int i3 = 0;
        boolean z3 = false;
        while (i3 < length) {
            Token token = tokenArr2[i3];
            Object objM163518d = token.m163518d();
            int iM163517c = token.m163517c();
            if (objM163518d instanceof StringBuilder) {
                sb.append(objM163518d.toString());
                j10 = j10;
                length = length;
                i3 = i3;
            } else {
                if (objM163518d.equals("y")) {
                    sb.append(m163514f(j3, z2, iM163517c));
                } else {
                    if (objM163518d.equals("M")) {
                        sb.append(m163514f(j4, z2, iM163517c));
                    } else if (objM163518d.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                        sb.append(m163514f(j5, z2, iM163517c));
                        z3 = false;
                    } else {
                        i3 = i3;
                        if (objM163518d.equals("H")) {
                            length = length;
                            sb.append(m163514f(j6, z2, iM163517c));
                        } else {
                            length = length;
                            if (objM163518d.equals("m")) {
                                sb.append(m163514f(j7, z2, iM163517c));
                            } else if (objM163518d.equals("s")) {
                                sb.append(m163514f(j8, z2, iM163517c));
                                j10 = j9;
                                z3 = true;
                            } else if (objM163518d.equals("S")) {
                                if (z3) {
                                    j10 = j9;
                                    sb.append(m163514f(j10, true, z2 ? Math.max(3, iM163517c) : 3));
                                } else {
                                    j10 = j9;
                                    sb.append(m163514f(j10, z2, iM163517c));
                                }
                                z3 = false;
                            } else {
                                j10 = j9;
                            }
                        }
                        j10 = j10;
                        z3 = false;
                    }
                    i3++;
                    j10 = j10;
                    length = length;
                    tokenArr2 = tokenArr;
                }
                z3 = false;
            }
            i3++;
            j10 = j10;
            length = length;
            tokenArr2 = tokenArr;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m163510b(long j3, String str) {
        return m163511c(j3, str, true);
    }

    /* JADX INFO: renamed from: c */
    public static String m163511c(long j3, String str, boolean z2) {
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        Validate.m163116d(0L, Long.MAX_VALUE, j3, "durationMillis must not be negative");
        Token[] tokenArrM163513e = m163513e(str);
        if (Token.m163516b(tokenArrM163513e, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
            long j10 = j3 / 86400000;
            j4 = j3 - (86400000 * j10);
            j5 = j10;
        } else {
            j4 = j3;
            j5 = 0;
        }
        if (Token.m163516b(tokenArrM163513e, "H")) {
            long j11 = j4 / 3600000;
            j4 -= 3600000 * j11;
            j6 = j11;
        } else {
            j6 = 0;
        }
        if (Token.m163516b(tokenArrM163513e, "m")) {
            long j12 = j4 / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            j4 -= ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS * j12;
            j7 = j12;
        } else {
            j7 = 0;
        }
        if (Token.m163516b(tokenArrM163513e, "s")) {
            long j13 = j4 / 1000;
            j9 = j4 - (1000 * j13);
            j8 = j13;
        } else {
            j8 = 0;
            j9 = j4;
        }
        return m163509a(tokenArrM163513e, 0L, 0L, j5, j6, j7, j8, j9, z2);
    }

    /* JADX INFO: renamed from: d */
    public static String m163512d(long j3) {
        return m163510b(j3, "HH:mm:ss.SSS");
    }

    /* JADX INFO: renamed from: e */
    static Token[] m163513e(String str) {
        String str2;
        ArrayList arrayList = new ArrayList(str.length());
        StringBuilder sb = null;
        Token token = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (!z2 || cCharAt == '\'') {
                if (cCharAt != '\'') {
                    if (cCharAt == 'H') {
                        str2 = "H";
                    } else if (cCharAt == 'M') {
                        str2 = "M";
                    } else if (cCharAt == 'S') {
                        str2 = "S";
                    } else if (cCharAt == 'd') {
                        str2 = DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D;
                    } else if (cCharAt == 'm') {
                        str2 = "m";
                    } else if (cCharAt == 's') {
                        str2 = "s";
                    } else if (cCharAt != 'y') {
                        if (sb == null) {
                            sb = new StringBuilder();
                            arrayList.add(new Token(sb));
                        }
                        sb.append(cCharAt);
                        str2 = null;
                    } else {
                        str2 = "y";
                    }
                } else if (z2) {
                    sb = null;
                    str2 = null;
                    z2 = false;
                } else {
                    sb = new StringBuilder();
                    arrayList.add(new Token(sb));
                    z2 = true;
                    str2 = null;
                }
                if (str2 != null) {
                    if (token == null || !token.m163518d().equals(str2)) {
                        token = new Token(str2);
                        arrayList.add(token);
                    } else {
                        token.m163519e();
                    }
                    sb = null;
                }
            } else {
                sb.append(cCharAt);
            }
        }
        if (!z2) {
            return (Token[]) arrayList.toArray(Token.f185810c);
        }
        throw new IllegalArgumentException("Unmatched quote in format: " + str);
    }

    /* JADX INFO: renamed from: f */
    private static String m163514f(long j3, boolean z2, int i3) {
        String string = Long.toString(j3);
        return z2 ? StringUtils.m163098h(string, i3, '0') : string;
    }
}
