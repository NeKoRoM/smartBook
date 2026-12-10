package kotlinx.serialization.json.internal;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\b\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lkotlinx/serialization/json/internal/CharMappings;", "", "<init>", "()V", "", "f", "e", "", "c", "", "esc", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IC)V", "a", "(CC)V", "", "cl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(IB)V", "(CB)V", "", "[C", "ESCAPE_2_CHAR", "", "[B", "CHAR_TO_TOKEN", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class CharMappings {

    /* JADX INFO: renamed from: a */
    public static final CharMappings f182917a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final char[] ESCAPE_2_CHAR;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final byte[] CHAR_TO_TOKEN;

    static {
        CharMappings charMappings = new CharMappings();
        f182917a = charMappings;
        ESCAPE_2_CHAR = new char[117];
        CHAR_TO_TOKEN = new byte[WebSocketProtocol.PAYLOAD_SHORT];
        charMappings.m160592f();
        charMappings.m160591e();
    }

    private CharMappings() {
    }

    /* JADX INFO: renamed from: a */
    private final void m160587a(char c3, char esc) {
        m160588b(c3, esc);
    }

    /* JADX INFO: renamed from: b */
    private final void m160588b(int c3, char esc) {
        if (esc != 'u') {
            ESCAPE_2_CHAR[esc] = (char) c3;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m160589c(char c3, byte cl) {
        m160590d(c3, cl);
    }

    /* JADX INFO: renamed from: d */
    private final void m160590d(int c3, byte cl) {
        CHAR_TO_TOKEN[c3] = cl;
    }

    /* JADX INFO: renamed from: e */
    private final void m160591e() {
        for (int i3 = 0; i3 < 33; i3++) {
            m160590d(i3, Ascii.DEL);
        }
        m160590d(9, (byte) 3);
        m160590d(10, (byte) 3);
        m160590d(13, (byte) 3);
        m160590d(32, (byte) 3);
        m160589c(',', (byte) 4);
        m160589c(':', (byte) 5);
        m160589c('{', (byte) 6);
        m160589c('}', (byte) 7);
        m160589c('[', (byte) 8);
        m160589c(']', (byte) 9);
        m160589c('\"', (byte) 1);
        m160589c('\\', (byte) 2);
    }

    /* JADX INFO: renamed from: f */
    private final void m160592f() {
        for (int i3 = 0; i3 < 32; i3++) {
            m160588b(i3, 'u');
        }
        m160588b(8, 'b');
        m160588b(9, 't');
        m160588b(10, 'n');
        m160588b(12, 'f');
        m160588b(13, 'r');
        m160587a('/', '/');
        m160587a('\"', '\"');
        m160587a('\\', '\\');
    }
}
