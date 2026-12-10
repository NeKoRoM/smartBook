package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/compose/ui/geometry/Offset;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class DragGestureDetectorKt$detectDragGesturesAfterLongPress$2 extends Lambda implements Function1<Offset, Unit> {

    /* JADX INFO: renamed from: g */
    public static final DragGestureDetectorKt$detectDragGesturesAfterLongPress$2 f6524g = new DragGestureDetectorKt$detectDragGesturesAfterLongPress$2();

    DragGestureDetectorKt$detectDragGesturesAfterLongPress$2() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m4603b(long j3) {
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m4603b(((Offset) obj).getPackedValue());
        return Unit.f175455a;
    }
}
