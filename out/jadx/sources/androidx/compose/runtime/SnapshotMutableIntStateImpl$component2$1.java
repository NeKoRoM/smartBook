package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SnapshotMutableIntStateImpl$component2$1 extends Lambda implements Function1<Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableIntState f25081g;

    /* JADX INFO: renamed from: b */
    public final void m15811b(int i3) {
        this.f25081g.mo15326a(i3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m15811b(((Number) obj).intValue());
        return Unit.f175455a;
    }
}
