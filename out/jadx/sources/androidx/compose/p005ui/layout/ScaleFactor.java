package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\b\u0087@\u0018\u0000 \u000e2\u00020\u0001:\u0001\u001bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u0018\u0010\u0015\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/layout/ScaleFactor;", "", "", "packedValue", "a", "(J)J", "", "f", "(J)Ljava/lang/String;", "", "e", "(J)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLjava/lang/Object;)Z", "J", "getPackedValue$annotations", "()V", "", "c", "(J)F", "getScaleX$annotations", "scaleX", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getScaleY$annotations", "scaleY", "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class ScaleFactor {

    /* JADX INFO: renamed from: c */
    private static final long f28178c = ScaleFactorKt.m19834a(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: renamed from: a */
    public static long m19827a(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19828b(long j3, Object obj) {
        return (obj instanceof ScaleFactor) && j3 == ((ScaleFactor) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: c */
    public static final float m19829c(long j3) {
        if (!(j3 != f28178c)) {
            InlineClassHelperKt.m19569b("ScaleFactor is unspecified");
        }
        return Float.intBitsToFloat((int) (j3 >> 32));
    }

    /* JADX INFO: renamed from: d */
    public static final float m19830d(long j3) {
        if (!(j3 != f28178c)) {
            InlineClassHelperKt.m19569b("ScaleFactor is unspecified");
        }
        return Float.intBitsToFloat((int) (j3 & 4294967295L));
    }

    /* JADX INFO: renamed from: e */
    public static int m19831e(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: f */
    public static String m19832f(long j3) {
        return "ScaleFactor(" + ScaleFactorKt.m19836c(m19829c(j3)) + ", " + ScaleFactorKt.m19836c(m19830d(j3)) + ')';
    }

    public boolean equals(Object obj) {
        return m19828b(this.packedValue, obj);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m19831e(this.packedValue);
    }

    public String toString() {
        return m19832f(this.packedValue);
    }
}
