package androidx.compose.material3;

import androidx.compose.runtime.saveable.SaverScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"Landroidx/compose/runtime/saveable/SaverScope;", "Landroidx/compose/material3/SwipeToDismissBoxState;", "it", "Landroidx/compose/material3/SwipeToDismissBoxValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/material3/SwipeToDismissBoxState;)Landroidx/compose/material3/SwipeToDismissBoxValue;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SwipeToDismissBoxState$Companion$Saver$1 extends Lambda implements Function2<SaverScope, SwipeToDismissBoxState, SwipeToDismissBoxValue> {

    /* JADX INFO: renamed from: g */
    public static final SwipeToDismissBoxState$Companion$Saver$1 f20747g = new SwipeToDismissBoxState$Companion$Saver$1();

    SwipeToDismissBoxState$Companion$Saver$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SwipeToDismissBoxValue invoke(SaverScope saverScope, SwipeToDismissBoxState swipeToDismissBoxState) {
        return swipeToDismissBoxState.m12965b();
    }
}
