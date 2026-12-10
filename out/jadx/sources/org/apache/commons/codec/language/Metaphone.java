package org.apache.commons.codec.language;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes12.dex */
public class Metaphone implements StringEncoder {

    /* JADX INFO: renamed from: a */
    private int f184455a;

    /* JADX INFO: renamed from: d */
    private boolean m162082d(int i3, int i4) {
        return i4 + 1 == i3;
    }

    /* JADX INFO: renamed from: e */
    private boolean m162083e(StringBuilder sb, int i3, char c3) {
        return i3 >= 0 && i3 < sb.length() - 1 && sb.charAt(i3 + 1) == c3;
    }

    /* JADX INFO: renamed from: f */
    private boolean m162084f(StringBuilder sb, int i3, char c3) {
        return i3 > 0 && i3 < sb.length() && sb.charAt(i3 - 1) == c3;
    }

    /* JADX INFO: renamed from: g */
    private boolean m162085g(StringBuilder sb, int i3) {
        return "AEIOU".indexOf(sb.charAt(i3)) >= 0;
    }

    /* JADX INFO: renamed from: i */
    private boolean m162086i(StringBuilder sb, int i3, String str) {
        if (i3 < 0 || (str.length() + i3) - 1 >= sb.length()) {
            return false;
        }
        return sb.substring(i3, str.length() + i3).equals(str);
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m162088h((String) obj);
        }
        throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    /* JADX INFO: renamed from: c */
    public int m162087c() {
        return this.f184455a;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0207  */
    /* JADX INFO: renamed from: h */
    public String m162088h(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return "";
        }
        if (length == 1) {
            return str.toUpperCase(Locale.ENGLISH);
        }
        char[] charArray = str.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuilder sb = new StringBuilder(40);
        StringBuilder sb2 = new StringBuilder(10);
        int i3 = 0;
        char c3 = charArray[0];
        if (c3 != 'A') {
            if (c3 == 'G' || c3 == 'K' || c3 == 'P') {
                if (charArray[1] == 'N') {
                    sb.append(charArray, 1, charArray.length - 1);
                } else {
                    sb.append(charArray);
                }
            } else if (c3 == 'W') {
                char c4 = charArray[1];
                if (c4 == 'R') {
                    sb.append(charArray, 1, charArray.length - 1);
                } else if (c4 == 'H') {
                    sb.append(charArray, 1, charArray.length - 1);
                    sb.setCharAt(0, 'W');
                } else {
                    sb.append(charArray);
                }
            } else if (c3 != 'X') {
                sb.append(charArray);
            } else {
                charArray[0] = 'S';
                sb.append(charArray);
            }
        } else if (charArray[1] == 'E') {
            sb.append(charArray, 1, charArray.length - 1);
        } else {
            sb.append(charArray);
        }
        int length2 = sb.length();
        while (sb2.length() < m162087c() && i3 < length2) {
            char cCharAt = sb.charAt(i3);
            if (cCharAt == 'C' || !m162084f(sb, i3, cCharAt)) {
                switch (cCharAt) {
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    case 'E':
                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                    case 'O':
                    case 'U':
                        if (i3 == 0) {
                            sb2.append(cCharAt);
                        }
                        break;
                    case 'B':
                        if (!m162084f(sb, i3, 'M') || !m162082d(length2, i3)) {
                            sb2.append(cCharAt);
                        }
                        break;
                    case 'C':
                        if (!m162084f(sb, i3, 'S') || m162082d(length2, i3) || "EIY".indexOf(sb.charAt(i3 + 1)) < 0) {
                            if (m162086i(sb, i3, "CIA")) {
                                sb2.append('X');
                            } else if (!m162082d(length2, i3) && "EIY".indexOf(sb.charAt(i3 + 1)) >= 0) {
                                sb2.append('S');
                            } else if ((m162084f(sb, i3, 'S') && m162083e(sb, i3, 'H')) || !m162083e(sb, i3, 'H')) {
                                sb2.append('K');
                            } else if (i3 == 0 && length2 >= 3 && m162085g(sb, 2)) {
                                sb2.append('K');
                            } else {
                                sb2.append('X');
                            }
                        }
                        break;
                    case 'D':
                        if (!m162082d(length2, i3 + 1) && m162083e(sb, i3, 'G')) {
                            int i4 = i3 + 2;
                            if ("EIY".indexOf(sb.charAt(i4)) < 0) {
                                sb2.append('T');
                            } else {
                                sb2.append('J');
                                i3 = i4;
                            }
                        } else {
                            sb2.append('T');
                        }
                        break;
                    case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    case 'L':
                    case 'M':
                    case 'N':
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                        sb2.append(cCharAt);
                        break;
                    case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                        int i5 = i3 + 1;
                        if ((!m162082d(length2, i5) || !m162083e(sb, i3, 'H')) && ((m162082d(length2, i5) || !m162083e(sb, i3, 'H') || m162085g(sb, i3 + 2)) && (i3 <= 0 || (!m162086i(sb, i3, "GN") && !m162086i(sb, i3, "GNED"))))) {
                            boolean zM162084f = m162084f(sb, i3, 'G');
                            if (m162082d(length2, i3) || "EIY".indexOf(sb.charAt(i5)) < 0 || zM162084f) {
                                sb2.append('K');
                            } else {
                                sb2.append('J');
                            }
                        }
                        break;
                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        if (!m162082d(length2, i3) && ((i3 <= 0 || "CSPTG".indexOf(sb.charAt(i3 - 1)) < 0) && m162085g(sb, i3 + 1))) {
                            sb2.append('H');
                        }
                        break;
                    case 'K':
                        if (i3 <= 0 || !m162084f(sb, i3, 'C')) {
                            sb2.append(cCharAt);
                        }
                        break;
                    case 'P':
                        if (!m162083e(sb, i3, 'H')) {
                            sb2.append(cCharAt);
                        } else {
                            sb2.append('F');
                        }
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                        sb2.append('K');
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                        if (m162086i(sb, i3, "SH") || m162086i(sb, i3, "SIO") || m162086i(sb, i3, "SIA")) {
                            sb2.append('X');
                        } else {
                            sb2.append('S');
                        }
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                        if (m162086i(sb, i3, "TIA") || m162086i(sb, i3, "TIO")) {
                            sb2.append('X');
                        } else if (!m162086i(sb, i3, "TCH")) {
                            if (!m162086i(sb, i3, "TH")) {
                                sb2.append('T');
                            } else {
                                sb2.append('0');
                            }
                        }
                        break;
                    case 'V':
                        sb2.append('F');
                        break;
                    case 'W':
                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                        if (!m162082d(length2, i3) && m162085g(sb, i3 + 1)) {
                            sb2.append(cCharAt);
                        }
                        break;
                    case 'X':
                        sb2.append('K');
                        sb2.append('S');
                        break;
                    case 'Z':
                        sb2.append('S');
                        break;
                }
                i3++;
            } else {
                i3++;
            }
            if (sb2.length() > m162087c()) {
                sb2.setLength(m162087c());
            }
        }
        return sb2.toString();
    }
}
