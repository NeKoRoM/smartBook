package androidx.compose.p005ui.input.pointer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerEventType;", "", "", "value", "h", "(I)I", "", "l", "(I)Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "other", "", "i", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class PointerEventType {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f27814c = m19341h(0);

    /* JADX INFO: renamed from: d */
    private static final int f27815d = m19341h(1);

    /* JADX INFO: renamed from: e */
    private static final int f27816e = m19341h(2);

    /* JADX INFO: renamed from: f */
    private static final int f27817f = m19341h(3);

    /* JADX INFO: renamed from: g */
    private static final int f27818g = m19341h(4);

    /* JADX INFO: renamed from: h */
    private static final int f27819h = m19341h(5);

    /* JADX INFO: renamed from: i */
    private static final int f27820i = m19341h(6);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerEventType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/input/pointer/PointerEventType;", "Unknown", "I", "g", "()I", "Press", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Release", "e", "Move", "c", "Enter", "a", "Exit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Scroll", "f", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m19347a() {
            return PointerEventType.f27818g;
        }

        /* JADX INFO: renamed from: b */
        public final int m19348b() {
            return PointerEventType.f27819h;
        }

        /* JADX INFO: renamed from: c */
        public final int m19349c() {
            return PointerEventType.f27817f;
        }

        /* JADX INFO: renamed from: d */
        public final int m19350d() {
            return PointerEventType.f27815d;
        }

        /* JADX INFO: renamed from: e */
        public final int m19351e() {
            return PointerEventType.f27816e;
        }

        /* JADX INFO: renamed from: f */
        public final int m19352f() {
            return PointerEventType.f27820i;
        }

        /* JADX INFO: renamed from: g */
        public final int m19353g() {
            return PointerEventType.f27814c;
        }
    }

    /* JADX INFO: renamed from: h */
    private static int m19341h(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m19342i(int i3, Object obj) {
        return (obj instanceof PointerEventType) && i3 == ((PointerEventType) obj).getValue();
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m19343j(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: k */
    public static int m19344k(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: l */
    public static String m19345l(int i3) {
        if (m19343j(i3, f27815d)) {
            return "Press";
        }
        if (m19343j(i3, f27816e)) {
            return "Release";
        }
        if (m19343j(i3, f27817f)) {
            return "Move";
        }
        if (m19343j(i3, f27818g)) {
            return "Enter";
        }
        if (m19343j(i3, f27819h)) {
            return "Exit";
        }
        return m19343j(i3, f27820i) ? "Scroll" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m19342i(this.value, obj);
    }

    public int hashCode() {
        return m19344k(this.value);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m19345l(this.value);
    }
}
