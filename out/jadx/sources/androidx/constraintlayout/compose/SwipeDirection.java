package androidx.constraintlayout.compose;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Landroidx/constraintlayout/compose/SwipeDirection;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SwipeDirection {

    /* JADX INFO: renamed from: c */
    private static final SwipeDirection f31587c = new SwipeDirection("up");

    /* JADX INFO: renamed from: d */
    private static final SwipeDirection f31588d = new SwipeDirection("down");

    /* JADX INFO: renamed from: e */
    private static final SwipeDirection f31589e = new SwipeDirection(TtmlNode.LEFT);

    /* JADX INFO: renamed from: f */
    private static final SwipeDirection f31590f = new SwipeDirection(TtmlNode.RIGHT);

    /* JADX INFO: renamed from: g */
    private static final SwipeDirection f31591g = new SwipeDirection("start");

    /* JADX INFO: renamed from: h */
    private static final SwipeDirection f31592h = new SwipeDirection(TtmlNode.END);

    /* JADX INFO: renamed from: i */
    private static final SwipeDirection f31593i = new SwipeDirection("clockwise");

    /* JADX INFO: renamed from: j */
    private static final SwipeDirection f31594j = new SwipeDirection("anticlockwise");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    public SwipeDirection(String str) {
        this.name = str;
    }
}
