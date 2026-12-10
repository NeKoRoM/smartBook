package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "size", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILandroidx/compose/ui/unit/LayoutDirection;)Ljava/lang/Integer;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class Arrangement$Absolute$aligned$1 extends Lambda implements Function2<Integer, LayoutDirection, Integer> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Alignment.Horizontal f7247g;

    /* JADX INFO: renamed from: b */
    public final Integer m5041b(int i3, LayoutDirection layoutDirection) {
        return Integer.valueOf(this.f7247g.mo16924a(0, i3, layoutDirection));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m5041b(((Number) obj).intValue(), (LayoutDirection) obj2);
    }
}
