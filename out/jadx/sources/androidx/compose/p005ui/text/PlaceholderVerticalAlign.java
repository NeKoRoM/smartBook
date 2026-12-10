package androidx.compose.p005ui.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/text/PlaceholderVerticalAlign;", "", "", "value", "h", "(I)I", "", "l", "(I)Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "other", "", "i", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class PlaceholderVerticalAlign {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f29748c = m22175h(1);

    /* JADX INFO: renamed from: d */
    private static final int f29749d = m22175h(2);

    /* JADX INFO: renamed from: e */
    private static final int f29750e = m22175h(3);

    /* JADX INFO: renamed from: f */
    private static final int f29751f = m22175h(4);

    /* JADX INFO: renamed from: g */
    private static final int f29752g = m22175h(5);

    /* JADX INFO: renamed from: h */
    private static final int f29753h = m22175h(6);

    /* JADX INFO: renamed from: i */
    private static final int f29754i = m22175h(7);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/text/PlaceholderVerticalAlign$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/PlaceholderVerticalAlign;", "AboveBaseline", "I", "a", "()I", "Top", "g", "Bottom", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Center", "c", "TextTop", "f", "TextBottom", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "TextCenter", "e", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m22181a() {
            return PlaceholderVerticalAlign.f29748c;
        }

        /* JADX INFO: renamed from: b */
        public final int m22182b() {
            return PlaceholderVerticalAlign.f29750e;
        }

        /* JADX INFO: renamed from: c */
        public final int m22183c() {
            return PlaceholderVerticalAlign.f29751f;
        }

        /* JADX INFO: renamed from: d */
        public final int m22184d() {
            return PlaceholderVerticalAlign.f29753h;
        }

        /* JADX INFO: renamed from: e */
        public final int m22185e() {
            return PlaceholderVerticalAlign.f29754i;
        }

        /* JADX INFO: renamed from: f */
        public final int m22186f() {
            return PlaceholderVerticalAlign.f29752g;
        }

        /* JADX INFO: renamed from: g */
        public final int m22187g() {
            return PlaceholderVerticalAlign.f29749d;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m22175h(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m22176i(int i3, Object obj) {
        return (obj instanceof PlaceholderVerticalAlign) && i3 == ((PlaceholderVerticalAlign) obj).getValue();
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m22177j(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: k */
    public static int m22178k(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: l */
    public static String m22179l(int i3) {
        if (m22177j(i3, f29748c)) {
            return "AboveBaseline";
        }
        if (m22177j(i3, f29749d)) {
            return "Top";
        }
        if (m22177j(i3, f29750e)) {
            return "Bottom";
        }
        if (m22177j(i3, f29751f)) {
            return "Center";
        }
        if (m22177j(i3, f29752g)) {
            return "TextTop";
        }
        if (m22177j(i3, f29753h)) {
            return "TextBottom";
        }
        return m22177j(i3, f29754i) ? "TextCenter" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m22176i(this.value, obj);
    }

    public int hashCode() {
        return m22178k(this.value);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m22179l(this.value);
    }
}
