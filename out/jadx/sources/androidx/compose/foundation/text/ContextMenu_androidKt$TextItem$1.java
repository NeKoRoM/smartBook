package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;I)Ljava/lang/String;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class ContextMenu_androidKt$TextItem$1 extends Lambda implements Function2<Composer, Integer, String> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ TextContextMenuItems f9938g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextMenu_androidKt$TextItem$1(TextContextMenuItems textContextMenuItems) {
        super(2);
        this.f9938g = textContextMenuItems;
    }

    /* JADX INFO: renamed from: b */
    public final String m7023b(Composer composer, int i3) {
        composer.mo14936q(-1451087197);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1451087197, i3, -1, "androidx.compose.foundation.text.TextItem.<anonymous> (ContextMenu.android.kt:98)");
        }
        String strM7230b = this.f9938g.m7230b(composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return strM7230b;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m7023b((Composer) obj, ((Number) obj2).intValue());
    }
}
