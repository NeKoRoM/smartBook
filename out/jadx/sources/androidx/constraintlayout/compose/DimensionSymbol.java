package androidx.constraintlayout.compose;

import android.util.Log;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLNumber;
import androidx.constraintlayout.core.parser.CLString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, m150671d2 = {"Landroidx/constraintlayout/compose/DimensionSymbol;", "", "Landroidx/compose/ui/unit/Dp;", "value", "", "symbol", "debugName", "<init>", "(Landroidx/compose/ui/unit/Dp;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Landroidx/constraintlayout/core/parser/CLElement;", "a", "()Landroidx/constraintlayout/core/parser/CLElement;", "Landroidx/compose/ui/unit/Dp;", "Ljava/lang/String;", "c", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DimensionSymbol {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private C1840Dp value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String symbol;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String debugName;

    private DimensionSymbol(C1840Dp c1840Dp, String str, String str2) {
        this.value = c1840Dp;
        this.symbol = str;
        this.debugName = str2;
    }

    public /* synthetic */ DimensionSymbol(C1840Dp c1840Dp, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(c1840Dp, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final CLElement m24063a() {
        C1840Dp c1840Dp = this.value;
        if (c1840Dp != null) {
            return new CLNumber(c1840Dp.getValue());
        }
        String str = this.symbol;
        if (str != null) {
            return CLString.m24804z(str);
        }
        Log.e("CCL", "DimensionDescription: Null value & symbol for " + this.debugName + ". Using WrapContent.");
        return CLString.m24804z("wrap");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m24064b() {
        return this.value == null && this.symbol == null;
    }
}
