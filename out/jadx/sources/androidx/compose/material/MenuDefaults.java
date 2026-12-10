package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/compose/material/MenuDefaults;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/PaddingValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/layout/PaddingValues;", "a", "()Landroidx/compose/foundation/layout/PaddingValues;", "DropdownMenuItemContentPadding", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MenuDefaults {

    /* JADX INFO: renamed from: a */
    public static final MenuDefaults f13403a = new MenuDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final PaddingValues DropdownMenuItemContentPadding = PaddingKt.m5384b(MenuKt.f13407c, C1840Dp.m23553h(0));

    private MenuDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final PaddingValues m9765a() {
        return DropdownMenuItemContentPadding;
    }
}
