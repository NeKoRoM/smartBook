package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue;", "", "<init>", "()V", "Landroidx/compose/foundation/gestures/ContentInViewNode$Request;", "request", "", "c", "(Landroidx/compose/foundation/gestures/ContentInViewNode$Request;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "cause", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;)V", "Landroidx/compose/runtime/collection/MutableVector;", "a", "Landroidx/compose/runtime/collection/MutableVector;", "requests", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BringIntoViewRequestPriorityQueue {

    /* JADX INFO: renamed from: b */
    public static final int f6329b = MutableVector.f25241f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableVector requests = new MutableVector(new ContentInViewNode.Request[16], 0);

    /* JADX INFO: renamed from: b */
    public final void m4503b(Throwable cause) {
        MutableVector mutableVector = this.requests;
        int size = mutableVector.getSize();
        CancellableContinuation[] cancellableContinuationArr = new CancellableContinuation[size];
        for (int i3 = 0; i3 < size; i3++) {
            cancellableContinuationArr[i3] = ((ContentInViewNode.Request) mutableVector.getContent()[i3]).m4540a();
        }
        for (int i4 = 0; i4 < size; i4++) {
            cancellableContinuationArr[i4].mo158302m(cause);
        }
        if (!this.requests.m16073p()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4504c(final ContentInViewNode.Request request) {
        Rect rect = (Rect) request.m4541b().invoke();
        if (rect == null) {
            CancellableContinuation cancellableContinuationM4540a = request.m4540a();
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationM4540a.resumeWith(Result.m150685b(Unit.f175455a));
            return false;
        }
        request.m4540a().mo158298O(new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue$enqueue$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                this.f6331g.requests.m16077t(request);
            }
        });
        IntRange intRange = new IntRange(0, this.requests.getSize() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                Rect rect2 = (Rect) ((ContentInViewNode.Request) this.requests.getContent()[last]).m4541b().invoke();
                if (rect2 != null) {
                    Rect rectM17505x = rect.m17505x(rect2);
                    if (!Intrinsics.m151739e(rectM17505x, rect)) {
                        if (!Intrinsics.m151739e(rectM17505x, rect2)) {
                            CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                            int size = this.requests.getSize() - 1;
                            if (size <= last) {
                                while (true) {
                                    ((ContentInViewNode.Request) this.requests.getContent()[last]).m4540a().mo158302m(cancellationException);
                                    if (size == last) {
                                        break;
                                    }
                                    size++;
                                }
                            }
                        }
                    } else {
                        this.requests.m16058a(last + 1, request);
                        return true;
                    }
                }
                if (last != first) {
                    last--;
                }
            }
        }
        this.requests.m16058a(0, request);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m4505d() {
        IntRange intRange = new IntRange(0, this.requests.getSize() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                ((ContentInViewNode.Request) this.requests.getContent()[first]).m4540a().resumeWith(Result.m150685b(Unit.f175455a));
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        this.requests.m16065h();
    }
}
