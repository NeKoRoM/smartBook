package androidx.constraintlayout.compose;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Landroidx/constraintlayout/compose/SwipeSide;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SwipeSide {

    /* JADX INFO: renamed from: c */
    private static final SwipeSide f31608c = new SwipeSide("top");

    /* JADX INFO: renamed from: d */
    private static final SwipeSide f31609d = new SwipeSide(TtmlNode.LEFT);

    /* JADX INFO: renamed from: e */
    private static final SwipeSide f31610e = new SwipeSide(TtmlNode.RIGHT);

    /* JADX INFO: renamed from: f */
    private static final SwipeSide f31611f = new SwipeSide("bottom");

    /* JADX INFO: renamed from: g */
    private static final SwipeSide f31612g = new SwipeSide("middle");

    /* JADX INFO: renamed from: h */
    private static final SwipeSide f31613h = new SwipeSide("start");

    /* JADX INFO: renamed from: i */
    private static final SwipeSide f31614i = new SwipeSide(TtmlNode.END);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    public SwipeSide(String str) {
        this.name = str;
    }
}
