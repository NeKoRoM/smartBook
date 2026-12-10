package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\n\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001J!\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"androidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", "", "Landroidx/compose/runtime/saveable/SaverScope;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/foundation/text/input/internal/undo/UndoManager;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class UndoManager$Companion$createSaver$1 implements Saver<UndoManager<Object>, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Saver f11335a;

    @Override // androidx.compose.runtime.saveable.Saver
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public UndoManager mo7504b(Object value) {
        Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) value;
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        int iIntValue3 = ((Number) list.get(2)).intValue();
        Saver saver = this.f11335a;
        List listC = CollectionsKt.m151031c();
        int i3 = 3;
        while (i3 < iIntValue2 + 3) {
            Object objMo7504b = saver.mo7504b(list.get(i3));
            Intrinsics.m151741g(objMo7504b);
            listC.add(objMo7504b);
            i3++;
        }
        List listA = CollectionsKt.m151029a(listC);
        Saver saver2 = this.f11335a;
        List listC2 = CollectionsKt.m151031c();
        while (i3 < iIntValue2 + iIntValue3 + 3) {
            Object objMo7504b2 = saver2.mo7504b(list.get(i3));
            Intrinsics.m151741g(objMo7504b2);
            listC2.add(objMo7504b2);
            i3++;
        }
        return new UndoManager(listA, CollectionsKt.m151029a(listC2), iIntValue);
    }

    @Override // androidx.compose.runtime.saveable.Saver
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object mo7503a(SaverScope saverScope, UndoManager undoManager) {
        Saver saver = this.f11335a;
        List listC = CollectionsKt.m151031c();
        listC.add(Integer.valueOf(undoManager.capacity));
        listC.add(Integer.valueOf(undoManager.undoStack.size()));
        listC.add(Integer.valueOf(undoManager.redoStack.size()));
        SnapshotStateList snapshotStateList = undoManager.undoStack;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            listC.add(saver.mo7503a(saverScope, snapshotStateList.get(i3)));
        }
        SnapshotStateList snapshotStateList2 = undoManager.redoStack;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            listC.add(saver.mo7503a(saverScope, snapshotStateList2.get(i4)));
        }
        return CollectionsKt.m151029a(listC);
    }
}
