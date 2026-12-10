package androidx.compose.p005ui.unit;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.ui.unit.Dp */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0097\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/ui/unit/Dp;", "", "", "value", "h", "(F)F", "other", "", "g", "(FF)I", "", "l", "(F)Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "(F)I", "", "", "i", "(FLjava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getValue", "()F", "c", "Companion", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class C1840Dp implements Comparable<C1840Dp> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final float f30630d = m23553h(0.0f);

    /* JADX INFO: renamed from: f */
    private static final float f30631f = m23553h(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: g */
    private static final float f30632g = m23553h(Float.NaN);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float value;

    /* JADX INFO: renamed from: androidx.compose.ui.unit.Dp$Companion, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR&\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/unit/Dp$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "Hairline", "F", "a", "()F", "getHairline-D9Ej5fM$annotations", "Infinity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getInfinity-D9Ej5fM$annotations", "Unspecified", "c", "getUnspecified-D9Ej5fM$annotations", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final float m23560a() {
            return C1840Dp.f30630d;
        }

        /* JADX INFO: renamed from: b */
        public final float m23561b() {
            return C1840Dp.f30631f;
        }

        /* JADX INFO: renamed from: c */
        public final float m23562c() {
            return C1840Dp.f30632g;
        }
    }

    private /* synthetic */ C1840Dp(float f3) {
        this.value = f3;
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ C1840Dp m23551d(float f3) {
        return new C1840Dp(f3);
    }

    /* JADX INFO: renamed from: g */
    public static int m23552g(float f3, float f4) {
        return Float.compare(f3, f4);
    }

    /* JADX INFO: renamed from: h */
    public static float m23553h(float f3) {
        return f3;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m23554i(float f3, Object obj) {
        return (obj instanceof C1840Dp) && Float.compare(f3, ((C1840Dp) obj).getValue()) == 0;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m23555j(float f3, float f4) {
        return Float.compare(f3, f4) == 0;
    }

    /* JADX INFO: renamed from: k */
    public static int m23556k(float f3) {
        return Float.floatToIntBits(f3);
    }

    /* JADX INFO: renamed from: l */
    public static String m23557l(float f3) {
        if (Float.isNaN(f3)) {
            return "Dp.Unspecified";
        }
        return f3 + ".dp";
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C1840Dp c1840Dp) {
        return m23558e(c1840Dp.getValue());
    }

    /* JADX INFO: renamed from: e */
    public int m23558e(float f3) {
        return m23552g(this.value, f3);
    }

    public boolean equals(Object obj) {
        return m23554i(this.value, obj);
    }

    public int hashCode() {
        return m23556k(this.value);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final /* synthetic */ float getValue() {
        return this.value;
    }

    public String toString() {
        return m23557l(this.value);
    }
}
