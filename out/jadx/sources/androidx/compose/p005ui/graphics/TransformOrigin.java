package androidx.compose.p005ui.graphics;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\b\u0087@\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/graphics/TransformOrigin;", "", "", "packedValue", "c", "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLjava/lang/Object;)Z", "a", "J", "getPackedValue$annotations", "()V", "", "f", "(J)F", "pivotFractionX", "g", "pivotFractionY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class TransformOrigin {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f26737c = TransformOriginKt.m18219a(0.5f, 0.5f);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/graphics/TransformOrigin$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/TransformOrigin;", "Center", "J", "a", "()J", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m18218a() {
            return TransformOrigin.f26737c;
        }
    }

    private /* synthetic */ TransformOrigin(long j3) {
        this.packedValue = j3;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ TransformOrigin m18209b(long j3) {
        return new TransformOrigin(j3);
    }

    /* JADX INFO: renamed from: c */
    public static long m18210c(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m18211d(long j3, Object obj) {
        return (obj instanceof TransformOrigin) && j3 == ((TransformOrigin) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m18212e(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: f */
    public static final float m18213f(long j3) {
        return Float.intBitsToFloat((int) (j3 >> 32));
    }

    /* JADX INFO: renamed from: g */
    public static final float m18214g(long j3) {
        return Float.intBitsToFloat((int) (j3 & 4294967295L));
    }

    /* JADX INFO: renamed from: h */
    public static int m18215h(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: i */
    public static String m18216i(long j3) {
        return "TransformOrigin(packedValue=" + j3 + ')';
    }

    public boolean equals(Object obj) {
        return m18211d(this.packedValue, obj);
    }

    public int hashCode() {
        return m18215h(this.packedValue);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m18216i(this.packedValue);
    }
}
