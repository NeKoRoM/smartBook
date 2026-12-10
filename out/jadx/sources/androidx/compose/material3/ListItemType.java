package androidx.compose.material3;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0083@\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/material3/ListItemType;", "", "", "lines", "g", "(I)I", "other", "e", "(II)I", "", CampaignEx.JSON_KEY_AD_K, "(I)Ljava/lang/String;", "j", "", "", "h", "(ILjava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
final class ListItemType implements Comparable<ListItemType> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final int f18403d = m11995g(1);

    /* JADX INFO: renamed from: f */
    private static final int f18404f = m11995g(2);

    /* JADX INFO: renamed from: g */
    private static final int f18405g = m11995g(3);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int lines;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0080\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u00020\b8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u00020\b8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0011\u001a\u00020\b8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/material3/ListItemType$Companion;", "", "<init>", "()V", "", "hasOverline", "hasSupporting", "isSupportingMultiline", "Landroidx/compose/material3/ListItemType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZZZ)I", "OneLine", "I", "a", "()I", "TwoLine", "c", "ThreeLine", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m12002a() {
            return ListItemType.f18403d;
        }

        /* JADX INFO: renamed from: b */
        public final int m12003b() {
            return ListItemType.f18405g;
        }

        /* JADX INFO: renamed from: c */
        public final int m12004c() {
            return ListItemType.f18404f;
        }

        /* JADX INFO: renamed from: d */
        public final int m12005d(boolean hasOverline, boolean hasSupporting, boolean isSupportingMultiline) {
            if ((hasOverline && hasSupporting) || isSupportingMultiline) {
                return m12003b();
            }
            return (hasOverline || hasSupporting) ? m12004c() : m12002a();
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m11994e(int i3, int i4) {
        return Intrinsics.m151746l(i3, i4);
    }

    /* JADX INFO: renamed from: g */
    private static int m11995g(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m11996h(int i3, Object obj) {
        return (obj instanceof ListItemType) && i3 == ((ListItemType) obj).getLines();
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m11997i(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: j */
    public static int m11998j(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: k */
    public static String m11999k(int i3) {
        return "ListItemType(lines=" + i3 + ')';
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ListItemType listItemType) {
        return m12000d(listItemType.getLines());
    }

    /* JADX INFO: renamed from: d */
    public int m12000d(int i3) {
        return m11994e(this.lines, i3);
    }

    public boolean equals(Object obj) {
        return m11996h(this.lines, obj);
    }

    public int hashCode() {
        return m11998j(this.lines);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final /* synthetic */ int getLines() {
        return this.lines;
    }

    public String toString() {
        return m11999k(this.lines);
    }
}
