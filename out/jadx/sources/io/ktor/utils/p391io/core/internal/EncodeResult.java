package io.ktor.utils.p391io.core.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.JvmInline;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081@\u0018\u00002\u00020\u0001B\u001c\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u0002H\u0086\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u0002H\u0086\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028Fø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028Fø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001a\u0010\f\u0088\u0001\b\u0092\u0001\u00020\u0007ø\u0001\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"Lio/ktor/utils/io/core/internal/EncodeResult;", "", "Lkotlin/UShort;", "characters", "bytes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(SS)I", "", "value", "c", "(I)I", "a", "(I)S", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "i", "(I)Ljava/lang/String;", "h", "other", "", "e", "(ILjava/lang/Object;)Z", "I", "getValue", "()I", "g", "f", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmInline
public final class EncodeResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: renamed from: a */
    public static final short m149006a(int i3) {
        return m149012g(i3);
    }

    /* JADX INFO: renamed from: b */
    public static final short m149007b(int i3) {
        return m149011f(i3);
    }

    /* JADX INFO: renamed from: c */
    public static int m149008c(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static int m149009d(short s2, short s3) {
        return m149008c(((s2 & 65535) << 16) | (s3 & 65535));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m149010e(int i3, Object obj) {
        return (obj instanceof EncodeResult) && i3 == ((EncodeResult) obj).getValue();
    }

    /* JADX INFO: renamed from: f */
    public static final short m149011f(int i3) {
        return UShort.m150776b((short) (i3 & Settings.DEFAULT_INITIAL_WINDOW_SIZE));
    }

    /* JADX INFO: renamed from: g */
    public static final short m149012g(int i3) {
        return UShort.m150776b((short) (i3 >>> 16));
    }

    /* JADX INFO: renamed from: h */
    public static int m149013h(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public static String m149014i(int i3) {
        return "EncodeResult(value=" + i3 + ')';
    }

    public boolean equals(Object obj) {
        return m149010e(this.value, obj);
    }

    public int hashCode() {
        return m149013h(this.value);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m149014i(this.value);
    }
}
