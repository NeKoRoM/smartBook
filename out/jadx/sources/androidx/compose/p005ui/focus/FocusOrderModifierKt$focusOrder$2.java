package androidx.compose.p005ui.focus;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusProperties;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/focus/FocusProperties;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class FocusOrderModifierKt$focusOrder$2 extends Lambda implements Function1<FocusProperties, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ FocusOrderToProperties f26267g;

    /* JADX INFO: renamed from: b */
    public final void m17240b(FocusProperties focusProperties) {
        this.f26267g.mo17241a(focusProperties);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m17240b((FocusProperties) obj);
        return Unit.f175455a;
    }
}
