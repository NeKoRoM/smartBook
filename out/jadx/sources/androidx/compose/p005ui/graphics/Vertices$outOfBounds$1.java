package androidx.compose.p005ui.graphics;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class Vertices$outOfBounds$1 extends Lambda implements Function1<Integer, Boolean> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ List f26744g;

    /* JADX INFO: renamed from: b */
    public final Boolean m18226b(int i3) {
        return Boolean.valueOf(i3 < 0 || i3 >= this.f26744g.size());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m18226b(((Number) obj).intValue());
    }
}
