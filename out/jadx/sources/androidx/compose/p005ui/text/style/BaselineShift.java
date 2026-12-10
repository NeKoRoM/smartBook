package androidx.compose.p005ui.text.style;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/text/style/BaselineShift;", "", "", "multiplier", "c", "(F)F", "", "g", "(F)Ljava/lang/String;", "", "f", "(F)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FLjava/lang/Object;)Z", "a", "F", "getMultiplier", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class BaselineShift {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final float f30512c = m23295c(0.5f);

    /* JADX INFO: renamed from: d */
    private static final float f30513d = m23295c(-0.5f);

    /* JADX INFO: renamed from: e */
    private static final float f30514e = m23295c(0.0f);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float multiplier;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/text/style/BaselineShift$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/BaselineShift;", "None", "F", "a", "()F", "getNone-y9eOQZs$annotations", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final float m23301a() {
            return BaselineShift.f30514e;
        }
    }

    private /* synthetic */ BaselineShift(float f3) {
        this.multiplier = f3;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ BaselineShift m23294b(float f3) {
        return new BaselineShift(f3);
    }

    /* JADX INFO: renamed from: c */
    public static float m23295c(float f3) {
        return f3;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m23296d(float f3, Object obj) {
        return (obj instanceof BaselineShift) && Float.compare(f3, ((BaselineShift) obj).getMultiplier()) == 0;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m23297e(float f3, float f4) {
        return Float.compare(f3, f4) == 0;
    }

    /* JADX INFO: renamed from: f */
    public static int m23298f(float f3) {
        return Float.floatToIntBits(f3);
    }

    /* JADX INFO: renamed from: g */
    public static String m23299g(float f3) {
        return "BaselineShift(multiplier=" + f3 + ')';
    }

    public boolean equals(Object obj) {
        return m23296d(this.multiplier, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ float getMultiplier() {
        return this.multiplier;
    }

    public int hashCode() {
        return m23298f(this.multiplier);
    }

    public String toString() {
        return m23299g(this.multiplier);
    }
}
