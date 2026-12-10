package androidx.compose.p005ui.autofill;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081@\u0018\u0000 \u00042\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/ui/autofill/ContentDataType;", "", "", "dataType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "", "e", "(I)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "other", "", "c", "(ILjava/lang/Object;)Z", "a", "I", "getDataType", "()I", "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class ContentDataType {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f26076c = m17017b(1);

    /* JADX INFO: renamed from: d */
    private static final int f26077d = m17017b(3);

    /* JADX INFO: renamed from: e */
    private static final int f26078e = m17017b(4);

    /* JADX INFO: renamed from: f */
    private static final int f26079f = m17017b(2);

    /* JADX INFO: renamed from: g */
    private static final int f26080g = m17017b(0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int dataType;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/autofill/ContentDataType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/autofill/ContentDataType;", "Text", "I", "a", "()I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m17022a() {
            return ContentDataType.f26076c;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m17017b(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m17018c(int i3, Object obj) {
        return (obj instanceof ContentDataType) && i3 == ((ContentDataType) obj).getDataType();
    }

    /* JADX INFO: renamed from: d */
    public static int m17019d(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static String m17020e(int i3) {
        return "ContentDataType(dataType=" + i3 + ')';
    }

    public boolean equals(Object obj) {
        return m17018c(this.dataType, obj);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ int getDataType() {
        return this.dataType;
    }

    public int hashCode() {
        return m17019d(this.dataType);
    }

    public String toString() {
        return m17020e(this.dataType);
    }
}
