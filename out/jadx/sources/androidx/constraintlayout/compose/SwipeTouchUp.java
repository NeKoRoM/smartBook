package androidx.constraintlayout.compose;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Landroidx/constraintlayout/compose/SwipeTouchUp;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SwipeTouchUp {

    /* JADX INFO: renamed from: c */
    private static final SwipeTouchUp f31617c = new SwipeTouchUp("autocomplete");

    /* JADX INFO: renamed from: d */
    private static final SwipeTouchUp f31618d = new SwipeTouchUp("toStart");

    /* JADX INFO: renamed from: e */
    private static final SwipeTouchUp f31619e = new SwipeTouchUp("toEnd");

    /* JADX INFO: renamed from: f */
    private static final SwipeTouchUp f31620f = new SwipeTouchUp("stop");

    /* JADX INFO: renamed from: g */
    private static final SwipeTouchUp f31621g = new SwipeTouchUp("decelerate");

    /* JADX INFO: renamed from: h */
    private static final SwipeTouchUp f31622h = new SwipeTouchUp("neverCompleteStart");

    /* JADX INFO: renamed from: i */
    private static final SwipeTouchUp f31623i = new SwipeTouchUp("neverCompleteEnd");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    public SwipeTouchUp(String str) {
        this.name = str;
    }
}
