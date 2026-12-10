package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SnapshotMutableFloatStateImpl$component2$1 extends Lambda implements Function1<Float, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableFloatState f25078g;

    /* JADX INFO: renamed from: b */
    public final void m15808b(float f3) {
        this.f25078g.mo15325o(f3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m15808b(((Number) obj).floatValue());
        return Unit.f175455a;
    }
}
