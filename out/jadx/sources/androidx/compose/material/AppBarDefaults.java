package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0005\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/material/AppBarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "()F", "TopAppBarElevation", "a", "BottomAppBarElevation", "Landroidx/compose/foundation/layout/PaddingValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/layout/PaddingValues;", "()Landroidx/compose/foundation/layout/PaddingValues;", "ContentPadding", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AppBarDefaults {

    /* JADX INFO: renamed from: a */
    public static final AppBarDefaults f12116a = new AppBarDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float TopAppBarElevation = C1840Dp.m23553h(4);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float BottomAppBarElevation = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final PaddingValues ContentPadding = PaddingKt.m5387e(AppBarKt.f12121b, 0.0f, AppBarKt.f12121b, 0.0f, 10, null);

    private AppBarDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final float m9122a() {
        return BottomAppBarElevation;
    }

    /* JADX INFO: renamed from: b */
    public final PaddingValues m9123b() {
        return ContentPadding;
    }

    /* JADX INFO: renamed from: c */
    public final float m9124c() {
        return TopAppBarElevation;
    }
}
