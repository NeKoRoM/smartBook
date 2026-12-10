package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m150671d2 = {"Lio/ktor/network/tls/TLSAlertLevel;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "()I", "Companion", "f", "g", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public enum TLSAlertLevel {
    WARNING(1),
    FATAL(2);


    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final TLSAlertLevel[] f168741d;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int code;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lio/ktor/network/tls/TLSAlertLevel$Companion;", "", "<init>", "()V", "", "code", "Lio/ktor/network/tls/TLSAlertLevel;", "a", "(I)Lio/ktor/network/tls/TLSAlertLevel;", "", "byCode", "[Lio/ktor/network/tls/TLSAlertLevel;", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TLSAlertLevel m147854a(int code) {
            TLSAlertLevel tLSAlertLevel = (code < 0 || code >= 256) ? null : TLSAlertLevel.f168741d[code];
            if (tLSAlertLevel != null) {
                return tLSAlertLevel;
            }
            throw new IllegalArgumentException("Invalid TLS record type code: " + code);
        }
    }

    static {
        TLSAlertLevel tLSAlertLevel;
        TLSAlertLevel[] tLSAlertLevelArr = new TLSAlertLevel[256];
        for (int i3 = 0; i3 < 256; i3++) {
            TLSAlertLevel[] tLSAlertLevelArrValues = values();
            int length = tLSAlertLevelArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    tLSAlertLevel = null;
                    break;
                }
                tLSAlertLevel = tLSAlertLevelArrValues[i4];
                if (tLSAlertLevel.code == i3) {
                    break;
                } else {
                    i4++;
                }
            }
            tLSAlertLevelArr[i3] = tLSAlertLevel;
        }
        f168741d = tLSAlertLevelArr;
    }

    TLSAlertLevel(int i3) {
        this.code = i3;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCode() {
        return this.code;
    }
}
