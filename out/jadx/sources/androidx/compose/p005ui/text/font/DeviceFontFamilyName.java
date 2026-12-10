package androidx.compose.p005ui.text.font;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e\u0088\u0001\u000f\u0092\u0001\u00020\u0002¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/text/font/DeviceFontFamilyName;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/lang/String;", "", "c", "(Ljava/lang/String;)I", "other", "", "a", "(Ljava/lang/String;Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
public final class DeviceFontFamilyName {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: a */
    public static boolean m22781a(String str, Object obj) {
        return (obj instanceof DeviceFontFamilyName) && Intrinsics.m151739e(str, ((DeviceFontFamilyName) obj).getName());
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m22782b(String str, String str2) {
        return Intrinsics.m151739e(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static int m22783c(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: d */
    public static String m22784d(String str) {
        return "DeviceFontFamilyName(name=" + str + ')';
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final /* synthetic */ String getName() {
        return this.name;
    }

    public boolean equals(Object obj) {
        return m22781a(this.name, obj);
    }

    public int hashCode() {
        return m22783c(this.name);
    }

    public String toString() {
        return m22784d(this.name);
    }
}
