package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material3.tokens.ShapeTokens;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/material3/ShapeDefaults;", "", "<init>", "()V", "Landroidx/compose/foundation/shape/CornerBasedShape;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/shape/CornerBasedShape;", "()Landroidx/compose/foundation/shape/CornerBasedShape;", "ExtraSmall", "c", "e", "Small", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Medium", "Large", "f", "a", "ExtraLarge", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ShapeDefaults {

    /* JADX INFO: renamed from: a */
    public static final ShapeDefaults f20157a = new ShapeDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final CornerBasedShape ExtraSmall;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final CornerBasedShape Small;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final CornerBasedShape Medium;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final CornerBasedShape Large;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final CornerBasedShape ExtraLarge;

    static {
        ShapeTokens shapeTokens = ShapeTokens.f24109a;
        ExtraSmall = shapeTokens.m14590b();
        Small = shapeTokens.m14593e();
        Medium = shapeTokens.m14592d();
        Large = shapeTokens.m14591c();
        ExtraLarge = shapeTokens.m14589a();
    }

    private ShapeDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final CornerBasedShape m12673a() {
        return ExtraLarge;
    }

    /* JADX INFO: renamed from: b */
    public final CornerBasedShape m12674b() {
        return ExtraSmall;
    }

    /* JADX INFO: renamed from: c */
    public final CornerBasedShape m12675c() {
        return Large;
    }

    /* JADX INFO: renamed from: d */
    public final CornerBasedShape m12676d() {
        return Medium;
    }

    /* JADX INFO: renamed from: e */
    public final CornerBasedShape m12677e() {
        return Small;
    }
}
