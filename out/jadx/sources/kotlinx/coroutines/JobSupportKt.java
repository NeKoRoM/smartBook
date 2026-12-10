package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0012¨\u0006\u0015"}, m150671d2 = {"", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "Lkotlinx/coroutines/internal/Symbol;", "a", "Lkotlinx/coroutines/internal/Symbol;", "COMPLETING_ALREADY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "COMPLETING_WAITING_CHILDREN", "c", "COMPLETING_RETRY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "TOO_LATE_TO_CANCEL", "e", "SEALED", "Lkotlinx/coroutines/Empty;", "f", "Lkotlinx/coroutines/Empty;", "EMPTY_NEW", "EMPTY_ACTIVE", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class JobSupportKt {

    /* JADX INFO: renamed from: a */
    private static final Symbol f180795a = new Symbol("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b */
    public static final Symbol f180796b = new Symbol("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c */
    private static final Symbol f180797c = new Symbol("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d */
    private static final Symbol f180798d = new Symbol("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e */
    private static final Symbol f180799e = new Symbol("SEALED");

    /* JADX INFO: renamed from: f */
    private static final Empty f180800f = new Empty(false);

    /* JADX INFO: renamed from: g */
    private static final Empty f180801g = new Empty(true);

    /* JADX INFO: renamed from: g */
    public static final Object m158641g(Object obj) {
        return obj instanceof Incomplete ? new IncompleteStateBox((Incomplete) obj) : obj;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m158642h(Object obj) {
        Incomplete incomplete;
        IncompleteStateBox incompleteStateBox = obj instanceof IncompleteStateBox ? (IncompleteStateBox) obj : null;
        return (incompleteStateBox == null || (incomplete = incompleteStateBox.state) == null) ? obj : incomplete;
    }
}
