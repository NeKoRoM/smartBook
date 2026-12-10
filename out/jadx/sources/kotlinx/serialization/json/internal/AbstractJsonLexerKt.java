package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"", "token", "", "c", "(B)Ljava/lang/String;", "", "a", "(C)B", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)C", "kotlinx-serialization-json"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AbstractJsonLexerKt {
    /* JADX INFO: renamed from: a */
    public static final byte m160524a(char c3) {
        if (c3 < '~') {
            return CharMappings.CHAR_TO_TOKEN[c3];
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: b */
    public static final char m160525b(int i3) {
        if (i3 < 117) {
            return CharMappings.ESCAPE_2_CHAR[i3];
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: c */
    public static final String m160526c(byte b3) {
        if (b3 == 1) {
            return "quotation mark '\"'";
        }
        if (b3 == 2) {
            return "string escape sequence '\\'";
        }
        if (b3 == 4) {
            return "comma ','";
        }
        if (b3 == 5) {
            return "colon ':'";
        }
        if (b3 == 6) {
            return "start of the object '{'";
        }
        if (b3 == 7) {
            return "end of the object '}'";
        }
        if (b3 == 8) {
            return "start of the array '['";
        }
        if (b3 == 9) {
            return "end of the array ']'";
        }
        if (b3 == 10) {
            return "end of the input";
        }
        return b3 == 127 ? "invalid token" : "valid token";
    }
}
