package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/runtime/RelativeGroupPath;", "Landroidx/compose/runtime/SourceInformationGroupPath;", "parent", "", "index", "<init>", "(Landroidx/compose/runtime/SourceInformationGroupPath;I)V", "a", "Landroidx/compose/runtime/SourceInformationGroupPath;", "getParent", "()Landroidx/compose/runtime/SourceInformationGroupPath;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getIndex", "()I", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class RelativeGroupPath extends SourceInformationGroupPath {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SourceInformationGroupPath parent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int index;

    public RelativeGroupPath(SourceInformationGroupPath sourceInformationGroupPath, int i3) {
        super(null);
        this.parent = sourceInformationGroupPath;
        this.index = i3;
    }
}
