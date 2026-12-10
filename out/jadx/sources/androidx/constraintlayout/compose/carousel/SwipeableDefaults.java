package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\r\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m150671d2 = {"Landroidx/constraintlayout/compose/carousel/SwipeableDefaults;", "", "<init>", "()V", "", "", "anchors", "factorAtMin", "factorAtMax", "Landroidx/constraintlayout/compose/carousel/ResistanceConfig;", "c", "(Ljava/util/Set;FF)Landroidx/constraintlayout/compose/carousel/ResistanceConfig;", "Landroidx/compose/animation/core/SpringSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/SpringSpec;", "a", "()Landroidx/compose/animation/core/SpringSpec;", "AnimationSpec", "Landroidx/compose/ui/unit/Dp;", "F", "()F", "VelocityThreshold", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SwipeableDefaults {

    /* JADX INFO: renamed from: a */
    public static final SwipeableDefaults f31783a = new SwipeableDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SpringSpec AnimationSpec = new SpringSpec(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float VelocityThreshold = C1840Dp.m23553h(125);

    private SwipeableDefaults() {
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ResistanceConfig m24357d(SwipeableDefaults swipeableDefaults, Set set, float f3, float f4, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f3 = 10.0f;
        }
        if ((i3 & 4) != 0) {
            f4 = 10.0f;
        }
        return swipeableDefaults.m24360c(set, f3, f4);
    }

    /* JADX INFO: renamed from: a */
    public final SpringSpec m24358a() {
        return AnimationSpec;
    }

    /* JADX INFO: renamed from: b */
    public final float m24359b() {
        return VelocityThreshold;
    }

    /* JADX INFO: renamed from: c */
    public final ResistanceConfig m24360c(Set anchors, float factorAtMin, float factorAtMax) {
        if (anchors.size() <= 1) {
            return null;
        }
        Set set = anchors;
        Float fL0 = CollectionsKt.m151098L0(set);
        Intrinsics.m151741g(fL0);
        float fFloatValue = fL0.floatValue();
        Float fO0 = CollectionsKt.m151101O0(set);
        Intrinsics.m151741g(fO0);
        return new ResistanceConfig(fFloatValue - fO0.floatValue(), factorAtMin, factorAtMax);
    }
}
