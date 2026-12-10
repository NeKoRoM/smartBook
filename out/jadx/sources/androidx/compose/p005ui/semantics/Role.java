package androidx.compose.p005ui.semantics;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/semantics/Role;", "", "", "value", "i", "(I)I", "", "m", "(I)Ljava/lang/String;", "l", "other", "", "j", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class Role {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f29509c = m21688i(0);

    /* JADX INFO: renamed from: d */
    private static final int f29510d = m21688i(1);

    /* JADX INFO: renamed from: e */
    private static final int f29511e = m21688i(2);

    /* JADX INFO: renamed from: f */
    private static final int f29512f = m21688i(3);

    /* JADX INFO: renamed from: g */
    private static final int f29513g = m21688i(4);

    /* JADX INFO: renamed from: h */
    private static final int f29514h = m21688i(5);

    /* JADX INFO: renamed from: i */
    private static final int f29515i = m21688i(6);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/semantics/Role$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/Role;", "Button", "I", "a", "()I", "Checkbox", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Switch", "f", "RadioButton", "e", "Tab", "g", "Image", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "DropdownList", "c", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m21694a() {
            return Role.f29509c;
        }

        /* JADX INFO: renamed from: b */
        public final int m21695b() {
            return Role.f29510d;
        }

        /* JADX INFO: renamed from: c */
        public final int m21696c() {
            return Role.f29515i;
        }

        /* JADX INFO: renamed from: d */
        public final int m21697d() {
            return Role.f29514h;
        }

        /* JADX INFO: renamed from: e */
        public final int m21698e() {
            return Role.f29512f;
        }

        /* JADX INFO: renamed from: f */
        public final int m21699f() {
            return Role.f29511e;
        }

        /* JADX INFO: renamed from: g */
        public final int m21700g() {
            return Role.f29513g;
        }
    }

    private /* synthetic */ Role(int i3) {
        this.value = i3;
    }

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ Role m21687h(int i3) {
        return new Role(i3);
    }

    /* JADX INFO: renamed from: i */
    private static int m21688i(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m21689j(int i3, Object obj) {
        return (obj instanceof Role) && i3 == ((Role) obj).getValue();
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m21690k(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: l */
    public static int m21691l(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: m */
    public static String m21692m(int i3) {
        if (m21690k(i3, f29509c)) {
            return "Button";
        }
        if (m21690k(i3, f29510d)) {
            return "Checkbox";
        }
        if (m21690k(i3, f29511e)) {
            return "Switch";
        }
        if (m21690k(i3, f29512f)) {
            return "RadioButton";
        }
        if (m21690k(i3, f29513g)) {
            return "Tab";
        }
        if (m21690k(i3, f29514h)) {
            return "Image";
        }
        return m21690k(i3, f29515i) ? "DropdownList" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m21689j(this.value, obj);
    }

    public int hashCode() {
        return m21691l(this.value);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m21692m(this.value);
    }
}
