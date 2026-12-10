package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.Modifier;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "layoutId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/Measurable;", "a", "(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LayoutIdKt {
    /* JADX INFO: renamed from: a */
    public static final Object m19666a(Measurable measurable) {
        Object objMo19638v = measurable.mo19638v();
        LayoutIdParentData layoutIdParentData = objMo19638v instanceof LayoutIdParentData ? (LayoutIdParentData) objMo19638v : null;
        if (layoutIdParentData != null) {
            return layoutIdParentData.getLayoutId();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Modifier m19667b(Modifier modifier, Object obj) {
        return modifier.mo2732j0(new LayoutIdElement(obj));
    }
}
