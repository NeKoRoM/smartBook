package androidx.compose.p005ui.text.style;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextDirection;", "", "", "value", "h", "(I)I", "", "l", "(I)Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "other", "", "i", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class TextDirection {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f30582c = m23444h(1);

    /* JADX INFO: renamed from: d */
    private static final int f30583d = m23444h(2);

    /* JADX INFO: renamed from: e */
    private static final int f30584e = m23444h(3);

    /* JADX INFO: renamed from: f */
    private static final int f30585f = m23444h(4);

    /* JADX INFO: renamed from: g */
    private static final int f30586g = m23444h(5);

    /* JADX INFO: renamed from: h */
    private static final int f30587h = m23444h(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextDirection$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/TextDirection;", "Ltr", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "Rtl", "e", "Content", "a", "ContentOrLtr", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ContentOrRtl", "c", "Unspecified", "f", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m23450a() {
            return TextDirection.f30584e;
        }

        /* JADX INFO: renamed from: b */
        public final int m23451b() {
            return TextDirection.f30585f;
        }

        /* JADX INFO: renamed from: c */
        public final int m23452c() {
            return TextDirection.f30586g;
        }

        /* JADX INFO: renamed from: d */
        public final int m23453d() {
            return TextDirection.f30582c;
        }

        /* JADX INFO: renamed from: e */
        public final int m23454e() {
            return TextDirection.f30583d;
        }

        /* JADX INFO: renamed from: f */
        public final int m23455f() {
            return TextDirection.f30587h;
        }
    }

    private /* synthetic */ TextDirection(int i3) {
        this.value = i3;
    }

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ TextDirection m23443g(int i3) {
        return new TextDirection(i3);
    }

    /* JADX INFO: renamed from: h */
    public static int m23444h(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m23445i(int i3, Object obj) {
        return (obj instanceof TextDirection) && i3 == ((TextDirection) obj).getValue();
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m23446j(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: k */
    public static int m23447k(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: l */
    public static String m23448l(int i3) {
        if (m23446j(i3, f30582c)) {
            return "Ltr";
        }
        if (m23446j(i3, f30583d)) {
            return "Rtl";
        }
        if (m23446j(i3, f30584e)) {
            return "Content";
        }
        if (m23446j(i3, f30585f)) {
            return "ContentOrLtr";
        }
        if (m23446j(i3, f30586g)) {
            return "ContentOrRtl";
        }
        return m23446j(i3, f30587h) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m23445i(this.value, obj);
    }

    public int hashCode() {
        return m23447k(this.value);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m23448l(this.value);
    }
}
