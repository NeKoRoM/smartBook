package androidx.constraintlayout.compose;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLObject;
import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001d\b\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, m150671d2 = {"Landroidx/constraintlayout/compose/DimensionDescription;", "Landroidx/constraintlayout/compose/Dimension$Coercible;", "Landroidx/constraintlayout/compose/Dimension$MinCoercible;", "Landroidx/constraintlayout/compose/Dimension$MaxCoercible;", "Landroidx/constraintlayout/compose/Dimension;", "Landroidx/compose/ui/unit/Dp;", "value", "", "valueSymbol", "<init>", "(Landroidx/compose/ui/unit/Dp;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "Landroidx/constraintlayout/core/parser/CLElement;", "a", "()Landroidx/constraintlayout/core/parser/CLElement;", "Landroidx/constraintlayout/compose/DimensionSymbol;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/constraintlayout/compose/DimensionSymbol;", "c", "getMin$constraintlayout_compose_release", "()Landroidx/constraintlayout/compose/DimensionSymbol;", "min", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMax$constraintlayout_compose_release", AppLovinMediationProvider.MAX, "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DimensionDescription implements Dimension.Coercible, Dimension.MinCoercible, Dimension.MaxCoercible, Dimension {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DimensionSymbol valueSymbol;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DimensionSymbol min;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DimensionSymbol max;

    /* JADX WARN: Multi-variable type inference failed */
    private DimensionDescription(C1840Dp c1840Dp, String str) {
        this.valueSymbol = new DimensionSymbol(c1840Dp, str, "base", null);
        this.min = new DimensionSymbol(0 == true ? 1 : 0, 0 == true ? 1 : 0, "min", 0 == true ? 1 : 0);
        this.max = new DimensionSymbol(0 == true ? 1 : 0, 0 == true ? 1 : 0, AppLovinMediationProvider.MAX, 0 == true ? 1 : 0);
    }

    public DimensionDescription(String str) {
        this(null, str);
    }

    /* JADX INFO: renamed from: a */
    public final CLElement m24062a() {
        if (this.min.m24064b() && this.max.m24064b()) {
            return this.valueSymbol.m24063a();
        }
        CLObject cLObject = new CLObject(new char[0]);
        if (!this.min.m24064b()) {
            cLObject.m24768U("min", this.min.m24063a());
        }
        if (!this.max.m24064b()) {
            cLObject.m24768U(AppLovinMediationProvider.MAX, this.max.m24063a());
        }
        cLObject.m24768U("value", this.valueSymbol.m24063a());
        return cLObject;
    }
}
