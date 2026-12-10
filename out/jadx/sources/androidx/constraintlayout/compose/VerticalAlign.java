package androidx.constraintlayout.compose;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Landroidx/constraintlayout/compose/VerticalAlign;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getName$constraintlayout_compose_release", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class VerticalAlign {

    /* JADX INFO: renamed from: c */
    private static final VerticalAlign f31640c = new VerticalAlign("top");

    /* JADX INFO: renamed from: d */
    private static final VerticalAlign f31641d = new VerticalAlign("bottom");

    /* JADX INFO: renamed from: e */
    private static final VerticalAlign f31642e = new VerticalAlign(TtmlNode.CENTER);

    /* JADX INFO: renamed from: f */
    private static final VerticalAlign f31643f = new VerticalAlign("baseline");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    public VerticalAlign(String str) {
        this.name = str;
    }
}
