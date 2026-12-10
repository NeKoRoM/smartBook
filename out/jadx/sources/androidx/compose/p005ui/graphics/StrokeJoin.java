package androidx.compose.p005ui.graphics;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/graphics/StrokeJoin;", "", "", "value", "e", "(I)I", "", "i", "(I)Ljava/lang/String;", "h", "other", "", "f", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class StrokeJoin {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f26722c = m18183e(0);

    /* JADX INFO: renamed from: d */
    private static final int f26723d = m18183e(1);

    /* JADX INFO: renamed from: e */
    private static final int f26724e = m18183e(2);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/graphics/StrokeJoin$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/StrokeJoin;", "Miter", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "Round", "c", "Bevel", "a", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m18189a() {
            return StrokeJoin.f26724e;
        }

        /* JADX INFO: renamed from: b */
        public final int m18190b() {
            return StrokeJoin.f26722c;
        }

        /* JADX INFO: renamed from: c */
        public final int m18191c() {
            return StrokeJoin.f26723d;
        }
    }

    private /* synthetic */ StrokeJoin(int i3) {
        this.value = i3;
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ StrokeJoin m18182d(int i3) {
        return new StrokeJoin(i3);
    }

    /* JADX INFO: renamed from: e */
    public static int m18183e(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m18184f(int i3, Object obj) {
        return (obj instanceof StrokeJoin) && i3 == ((StrokeJoin) obj).getValue();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m18185g(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: h */
    public static int m18186h(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public static String m18187i(int i3) {
        if (m18185g(i3, f26722c)) {
            return "Miter";
        }
        if (m18185g(i3, f26723d)) {
            return "Round";
        }
        return m18185g(i3, f26724e) ? "Bevel" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m18184f(this.value, obj);
    }

    public int hashCode() {
        return m18186h(this.value);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m18187i(this.value);
    }
}
