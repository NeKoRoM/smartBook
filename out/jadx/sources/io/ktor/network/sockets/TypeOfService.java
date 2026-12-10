package io.ktor.network.sockets;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001\u0014B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/network/sockets/TypeOfService;", "", "Lkotlin/UByte;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(B)B", "", "f", "(B)Ljava/lang/String;", "", "e", "(B)I", "other", "", "c", "(BLjava/lang/Object;)Z", "a", "B", "getValue-w2LRezQ", "()B", "Companion", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmInline
public final class TypeOfService {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final byte f168626c = m147723b((byte) 0);

    /* JADX INFO: renamed from: d */
    private static final byte f168627d = m147723b((byte) 2);

    /* JADX INFO: renamed from: e */
    private static final byte f168628e = m147723b((byte) 4);

    /* JADX INFO: renamed from: f */
    private static final byte f168629f = m147723b((byte) 8);

    /* JADX INFO: renamed from: g */
    private static final byte f168630g = m147723b(Ascii.DLE);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final byte value;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m150671d2 = {"Lio/ktor/network/sockets/TypeOfService$Companion;", "", "<init>", "()V", "Lio/ktor/network/sockets/TypeOfService;", "UNDEFINED", "B", "a", "()B", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final byte m147729a() {
            return TypeOfService.f168626c;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte m147723b(byte b3) {
        return b3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m147724c(byte b3, Object obj) {
        return (obj instanceof TypeOfService) && b3 == ((TypeOfService) obj).getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m147725d(byte b3, byte b4) {
        return b3 == b4;
    }

    /* JADX INFO: renamed from: e */
    public static int m147726e(byte b3) {
        return UByte.m150708d(b3);
    }

    /* JADX INFO: renamed from: f */
    public static String m147727f(byte b3) {
        return "TypeOfService(value=" + ((Object) UByte.m150709e(b3)) + ')';
    }

    public boolean equals(Object obj) {
        return m147724c(this.value, obj);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ byte getValue() {
        return this.value;
    }

    public int hashCode() {
        return m147726e(this.value);
    }

    public String toString() {
        return m147727f(this.value);
    }
}
