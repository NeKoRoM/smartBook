package androidx.compose.p005ui.draganddrop;

import android.view.DragEvent;
import androidx.compose.p005ui.geometry.OffsetKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0004*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "Landroid/view/DragEvent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/draganddrop/DragAndDropEvent;)Landroid/view/DragEvent;", "Landroidx/compose/ui/geometry/Offset;", "a", "(Landroidx/compose/ui/draganddrop/DragAndDropEvent;)J", "positionInRoot", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DragAndDrop_androidKt {
    /* JADX INFO: renamed from: a */
    public static final long m17103a(DragAndDropEvent dragAndDropEvent) {
        return OffsetKt.m17475a(dragAndDropEvent.getDragEvent().getX(), dragAndDropEvent.getDragEvent().getY());
    }

    /* JADX INFO: renamed from: b */
    public static final DragEvent m17104b(DragAndDropEvent dragAndDropEvent) {
        return dragAndDropEvent.getDragEvent();
    }
}
