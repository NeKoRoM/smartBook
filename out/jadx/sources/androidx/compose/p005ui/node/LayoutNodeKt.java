package androidx.compose.p005ui.node;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DensityKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/Owner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/unit/Density;", "a", "Landroidx/compose/ui/unit/Density;", "DefaultDensity", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutNodeKt {

    /* JADX INFO: renamed from: a */
    private static final Density f28390a = DensityKt.m23547b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: b */
    public static final Owner m20266b(LayoutNode layoutNode) {
        Owner owner = layoutNode.getOwner();
        if (owner != null) {
            return owner;
        }
        InlineClassHelperKt.m19570c("LayoutNode should be attached to an owner");
        throw new KotlinNothingValueException();
    }
}
