package androidx.compose.material3;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/material3/MenuAnchorType;", "", "", "name", "e", "(Ljava/lang/String;)Ljava/lang/String;", "i", "", "h", "(Ljava/lang/String;)I", "other", "", "f", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class MenuAnchorType {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final String f18431c = m12021e("PrimaryNotEditable");

    /* JADX INFO: renamed from: d */
    private static final String f18432d = m12021e("PrimaryEditable");

    /* JADX INFO: renamed from: e */
    private static final String f18433e = m12021e("SecondaryEditable");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/material3/MenuAnchorType$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/MenuAnchorType;", "PrimaryNotEditable", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "PrimaryEditable", "a", "SecondaryEditable", "c", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m12027a() {
            return MenuAnchorType.f18432d;
        }

        /* JADX INFO: renamed from: b */
        public final String m12028b() {
            return MenuAnchorType.f18431c;
        }

        /* JADX INFO: renamed from: c */
        public final String m12029c() {
            return MenuAnchorType.f18433e;
        }
    }

    private /* synthetic */ MenuAnchorType(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ MenuAnchorType m12020d(String str) {
        return new MenuAnchorType(str);
    }

    /* JADX INFO: renamed from: e */
    private static String m12021e(String str) {
        return str;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m12022f(String str, Object obj) {
        return (obj instanceof MenuAnchorType) && Intrinsics.m151739e(str, ((MenuAnchorType) obj).getName());
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m12023g(String str, String str2) {
        return Intrinsics.m151739e(str, str2);
    }

    /* JADX INFO: renamed from: h */
    public static int m12024h(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public static String m12025i(String str) {
        return str;
    }

    public boolean equals(Object obj) {
        return m12022f(this.name, obj);
    }

    public int hashCode() {
        return m12024h(this.name);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ String getName() {
        return this.name;
    }

    public String toString() {
        return m12025i(this.name);
    }
}
