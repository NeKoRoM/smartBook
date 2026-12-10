package androidx.compose.material3;

import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/compose/material3/SwipeToDismissBoxValue;", "it", "Landroidx/compose/material3/SwipeToDismissBoxState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/SwipeToDismissBoxValue;)Landroidx/compose/material3/SwipeToDismissBoxState;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SwipeToDismissBoxState$Companion$Saver$2 extends Lambda implements Function1<SwipeToDismissBoxValue, SwipeToDismissBoxState> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Density f20748g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f20749h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function1 f20750i;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SwipeToDismissBoxState invoke(SwipeToDismissBoxValue swipeToDismissBoxValue) {
        return new SwipeToDismissBoxState(swipeToDismissBoxValue, this.f20748g, this.f20749h, this.f20750i);
    }
}
