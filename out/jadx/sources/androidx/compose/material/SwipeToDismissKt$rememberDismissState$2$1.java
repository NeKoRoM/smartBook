package androidx.compose.material;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/material/DismissState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/material/DismissState;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SwipeToDismissKt$rememberDismissState$2$1 extends Lambda implements Function0<DismissState> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ DismissValue f14592g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f14593h;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DismissState invoke() {
        return new DismissState(this.f14592g, this.f14593h);
    }
}
