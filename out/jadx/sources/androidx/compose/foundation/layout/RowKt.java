package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\" \u0010\u0016\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "Landroidx/compose/ui/Alignment$Vertical;", "verticalAlignment", "Landroidx/compose/ui/layout/MeasurePolicy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "", "isPrioritizing", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "Landroidx/compose/ui/unit/Constraints;", "a", "(ZIIII)J", "Landroidx/compose/ui/layout/MeasurePolicy;", "getDefaultRowMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "getDefaultRowMeasurePolicy$annotations", "()V", "DefaultRowMeasurePolicy", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RowKt {

    /* JADX INFO: renamed from: a */
    private static final MeasurePolicy f7713a = new RowMeasurePolicy(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l());

    /* JADX INFO: renamed from: a */
    public static final long m5431a(boolean z2, int i3, int i4, int i5, int i6) {
        return !z2 ? ConstraintsKt.m23530a(i3, i5, i4, i6) : Constraints.INSTANCE.m23526b(i3, i5, i4, i6);
    }

    /* JADX INFO: renamed from: b */
    public static final MeasurePolicy m5432b(Arrangement.Horizontal horizontal, Alignment.Vertical vertical, Composer composer, int i3) {
        MeasurePolicy measurePolicy;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-837807694, i3, -1, "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:122)");
        }
        if (Intrinsics.m151739e(horizontal, Arrangement.f7231a.m5026g()) && Intrinsics.m151739e(vertical, Alignment.INSTANCE.m16920l())) {
            composer.mo14936q(-849081669);
            composer.mo14933n();
            measurePolicy = f7713a;
        } else {
            composer.mo14936q(-849030798);
            boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(horizontal)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(vertical)) || (i3 & 48) == 32);
            Object objMo14909L = composer.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new RowMeasurePolicy(horizontal, vertical);
                composer.mo14902E(objMo14909L);
            }
            measurePolicy = (RowMeasurePolicy) objMo14909L;
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return measurePolicy;
    }
}
