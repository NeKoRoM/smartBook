package androidx.compose.p005ui.graphics.colorspace;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087@\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\t8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\u000b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorModel;", "", "", "packedValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", "e", "(JLjava/lang/Object;)Z", "a", "J", "g", "getComponentCount$annotations", "()V", "componentCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class ColorModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f26752c;

    /* JADX INFO: renamed from: d */
    private static final long f26753d;

    /* JADX INFO: renamed from: e */
    private static final long f26754e;

    /* JADX INFO: renamed from: f */
    private static final long f26755f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorModel$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/ColorModel;", "Rgb", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "Xyz", "c", "Lab", "a", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m18253a() {
            return ColorModel.f26754e;
        }

        /* JADX INFO: renamed from: b */
        public final long m18254b() {
            return ColorModel.f26752c;
        }

        /* JADX INFO: renamed from: c */
        public final long m18255c() {
            return ColorModel.f26753d;
        }
    }

    static {
        long j3 = 3;
        long j4 = j3 << 32;
        f26752c = m18246d((((long) 0) & 4294967295L) | j4);
        f26753d = m18246d((((long) 1) & 4294967295L) | j4);
        f26754e = m18246d(j4 | (((long) 2) & 4294967295L));
        f26755f = m18246d((j3 & 4294967295L) | (((long) 4) << 32));
    }

    /* JADX INFO: renamed from: d */
    public static long m18246d(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m18247e(long j3, Object obj) {
        return (obj instanceof ColorModel) && j3 == ((ColorModel) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m18248f(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: g */
    public static final int m18249g(long j3) {
        return (int) (j3 >> 32);
    }

    /* JADX INFO: renamed from: h */
    public static int m18250h(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: i */
    public static String m18251i(long j3) {
        if (m18248f(j3, f26752c)) {
            return "Rgb";
        }
        if (m18248f(j3, f26753d)) {
            return "Xyz";
        }
        if (m18248f(j3, f26754e)) {
            return "Lab";
        }
        return m18248f(j3, f26755f) ? "Cmyk" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m18247e(this.packedValue, obj);
    }

    public int hashCode() {
        return m18250h(this.packedValue);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m18251i(this.packedValue);
    }
}
