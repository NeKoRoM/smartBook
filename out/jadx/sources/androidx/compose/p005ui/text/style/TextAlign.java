package androidx.compose.p005ui.text.style;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextAlign;", "", "", "value", "i", "(I)I", "", "m", "(I)Ljava/lang/String;", "l", "other", "", "j", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class TextAlign {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f30568c = m23415i(1);

    /* JADX INFO: renamed from: d */
    private static final int f30569d = m23415i(2);

    /* JADX INFO: renamed from: e */
    private static final int f30570e = m23415i(3);

    /* JADX INFO: renamed from: f */
    private static final int f30571f = m23415i(4);

    /* JADX INFO: renamed from: g */
    private static final int f30572g = m23415i(5);

    /* JADX INFO: renamed from: h */
    private static final int f30573h = m23415i(6);

    /* JADX INFO: renamed from: i */
    private static final int f30574i = m23415i(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextAlign$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/TextAlign;", "Left", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "Right", "e", "Center", "a", "Justify", "c", "Start", "f", "End", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Unspecified", "g", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m23421a() {
            return TextAlign.f30570e;
        }

        /* JADX INFO: renamed from: b */
        public final int m23422b() {
            return TextAlign.f30573h;
        }

        /* JADX INFO: renamed from: c */
        public final int m23423c() {
            return TextAlign.f30571f;
        }

        /* JADX INFO: renamed from: d */
        public final int m23424d() {
            return TextAlign.f30568c;
        }

        /* JADX INFO: renamed from: e */
        public final int m23425e() {
            return TextAlign.f30569d;
        }

        /* JADX INFO: renamed from: f */
        public final int m23426f() {
            return TextAlign.f30572g;
        }

        /* JADX INFO: renamed from: g */
        public final int m23427g() {
            return TextAlign.f30574i;
        }
    }

    private /* synthetic */ TextAlign(int i3) {
        this.value = i3;
    }

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ TextAlign m23414h(int i3) {
        return new TextAlign(i3);
    }

    /* JADX INFO: renamed from: i */
    public static int m23415i(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m23416j(int i3, Object obj) {
        return (obj instanceof TextAlign) && i3 == ((TextAlign) obj).getValue();
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m23417k(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: l */
    public static int m23418l(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: m */
    public static String m23419m(int i3) {
        if (m23417k(i3, f30568c)) {
            return "Left";
        }
        if (m23417k(i3, f30569d)) {
            return "Right";
        }
        if (m23417k(i3, f30570e)) {
            return "Center";
        }
        if (m23417k(i3, f30571f)) {
            return "Justify";
        }
        if (m23417k(i3, f30572g)) {
            return "Start";
        }
        if (m23417k(i3, f30573h)) {
            return "End";
        }
        return m23417k(i3, f30574i) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m23416j(this.value, obj);
    }

    public int hashCode() {
        return m23418l(this.value);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m23419m(this.value);
    }
}
