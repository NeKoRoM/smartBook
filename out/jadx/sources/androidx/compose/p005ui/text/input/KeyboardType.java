package androidx.compose.p005ui.text.input;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/text/input/KeyboardType;", "", "", "value", "l", "(I)I", "", TtmlNode.TAG_P, "(I)Ljava/lang/String;", "o", "other", "", "m", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class KeyboardType {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f30355c = m23073l(0);

    /* JADX INFO: renamed from: d */
    private static final int f30356d = m23073l(1);

    /* JADX INFO: renamed from: e */
    private static final int f30357e = m23073l(2);

    /* JADX INFO: renamed from: f */
    private static final int f30358f = m23073l(3);

    /* JADX INFO: renamed from: g */
    private static final int f30359g = m23073l(4);

    /* JADX INFO: renamed from: h */
    private static final int f30360h = m23073l(5);

    /* JADX INFO: renamed from: i */
    private static final int f30361i = m23073l(6);

    /* JADX INFO: renamed from: j */
    private static final int f30362j = m23073l(7);

    /* JADX INFO: renamed from: k */
    private static final int f30363k = m23073l(8);

    /* JADX INFO: renamed from: l */
    private static final int f30364l = m23073l(9);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR&\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR&\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR&\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR&\u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR&\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR&\u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR&\u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\bR&\u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, m150671d2 = {"Landroidx/compose/ui/text/input/KeyboardType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/KeyboardType;", "Unspecified", "I", "i", "()I", "getUnspecified-PjHm6EE$annotations", "Text", "h", "getText-PjHm6EE$annotations", "Ascii", "a", "getAscii-PjHm6EE$annotations", "Number", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getNumber-PjHm6EE$annotations", "Phone", "g", "getPhone-PjHm6EE$annotations", "Uri", "j", "getUri-PjHm6EE$annotations", "Email", "c", "getEmail-PjHm6EE$annotations", "Password", "f", "getPassword-PjHm6EE$annotations", "NumberPassword", "e", "getNumberPassword-PjHm6EE$annotations", "Decimal", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getDecimal-PjHm6EE$annotations", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m23079a() {
            return KeyboardType.f30357e;
        }

        /* JADX INFO: renamed from: b */
        public final int m23080b() {
            return KeyboardType.f30364l;
        }

        /* JADX INFO: renamed from: c */
        public final int m23081c() {
            return KeyboardType.f30361i;
        }

        /* JADX INFO: renamed from: d */
        public final int m23082d() {
            return KeyboardType.f30358f;
        }

        /* JADX INFO: renamed from: e */
        public final int m23083e() {
            return KeyboardType.f30363k;
        }

        /* JADX INFO: renamed from: f */
        public final int m23084f() {
            return KeyboardType.f30362j;
        }

        /* JADX INFO: renamed from: g */
        public final int m23085g() {
            return KeyboardType.f30359g;
        }

        /* JADX INFO: renamed from: h */
        public final int m23086h() {
            return KeyboardType.f30356d;
        }

        /* JADX INFO: renamed from: i */
        public final int m23087i() {
            return KeyboardType.f30355c;
        }

        /* JADX INFO: renamed from: j */
        public final int m23088j() {
            return KeyboardType.f30360h;
        }
    }

    private /* synthetic */ KeyboardType(int i3) {
        this.value = i3;
    }

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ KeyboardType m23072k(int i3) {
        return new KeyboardType(i3);
    }

    /* JADX INFO: renamed from: l */
    private static int m23073l(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m23074m(int i3, Object obj) {
        return (obj instanceof KeyboardType) && i3 == ((KeyboardType) obj).getValue();
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m23075n(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: o */
    public static int m23076o(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: p */
    public static String m23077p(int i3) {
        if (m23075n(i3, f30355c)) {
            return "Unspecified";
        }
        if (m23075n(i3, f30356d)) {
            return "Text";
        }
        if (m23075n(i3, f30357e)) {
            return "Ascii";
        }
        if (m23075n(i3, f30358f)) {
            return "Number";
        }
        if (m23075n(i3, f30359g)) {
            return "Phone";
        }
        if (m23075n(i3, f30360h)) {
            return "Uri";
        }
        if (m23075n(i3, f30361i)) {
            return "Email";
        }
        if (m23075n(i3, f30362j)) {
            return "Password";
        }
        if (m23075n(i3, f30363k)) {
            return "NumberPassword";
        }
        return m23075n(i3, f30364l) ? "Decimal" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m23074m(this.value, obj);
    }

    public int hashCode() {
        return m23076o(this.value);
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m23077p(this.value);
    }
}
