package androidx.compose.foundation.relocation;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@ExperimentalFoundationApi
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterImpl;", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "<init>", "()V", "Landroidx/compose/ui/geometry/Rect;", "rect", "", "a", "(Landroidx/compose/ui/geometry/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/relocation/BringIntoViewRequesterNode;", "Landroidx/compose/runtime/collection/MutableVector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/runtime/collection/MutableVector;", "modifiers", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class BringIntoViewRequesterImpl implements BringIntoViewRequester {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableVector modifiers = new MutableVector(new BringIntoViewRequesterNode[16], 0);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r7 >= r2) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0063 -> B:20:0x0066). Please report as a decompilation issue!!! */
    @Override // androidx.compose.foundation.relocation.BringIntoViewRequester
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo6801a(Rect rect, Continuation continuation) {
        BringIntoViewRequesterImpl$bringIntoView$1 bringIntoViewRequesterImpl$bringIntoView$1;
        int size;
        Object[] content;
        Rect rect2;
        int i3;
        if (continuation instanceof BringIntoViewRequesterImpl$bringIntoView$1) {
            bringIntoViewRequesterImpl$bringIntoView$1 = (BringIntoViewRequesterImpl$bringIntoView$1) continuation;
            int i4 = bringIntoViewRequesterImpl$bringIntoView$1.f9403r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bringIntoViewRequesterImpl$bringIntoView$1.f9403r = i4 - Integer.MIN_VALUE;
            } else {
                bringIntoViewRequesterImpl$bringIntoView$1 = new BringIntoViewRequesterImpl$bringIntoView$1(this, continuation);
            }
        } else {
            bringIntoViewRequesterImpl$bringIntoView$1 = new BringIntoViewRequesterImpl$bringIntoView$1(this, continuation);
        }
        Object obj = bringIntoViewRequesterImpl$bringIntoView$1.f9401p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = bringIntoViewRequesterImpl$bringIntoView$1.f9403r;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            MutableVector mutableVector = this.modifiers;
            size = mutableVector.getSize();
            if (size > 0) {
                content = mutableVector.getContent();
                rect2 = rect;
                i3 = 0;
                BringIntoViewRequesterNode bringIntoViewRequesterNode = (BringIntoViewRequesterNode) content[i3];
                bringIntoViewRequesterImpl$bringIntoView$1.f9397l = rect2;
                bringIntoViewRequesterImpl$bringIntoView$1.f9398m = content;
                bringIntoViewRequesterImpl$bringIntoView$1.f9399n = size;
                bringIntoViewRequesterImpl$bringIntoView$1.f9400o = i3;
                bringIntoViewRequesterImpl$bringIntoView$1.f9403r = 1;
                if (ScrollIntoView.m6826a(bringIntoViewRequesterNode, rect2, bringIntoViewRequesterImpl$bringIntoView$1) == objF) {
                    return objF;
                }
                i3++;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = bringIntoViewRequesterImpl$bringIntoView$1.f9400o;
            size = bringIntoViewRequesterImpl$bringIntoView$1.f9399n;
            content = (Object[]) bringIntoViewRequesterImpl$bringIntoView$1.f9398m;
            Rect rect3 = (Rect) bringIntoViewRequesterImpl$bringIntoView$1.f9397l;
            ResultKt.m150695b(obj);
            rect2 = rect3;
            i3++;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final MutableVector getModifiers() {
        return this.modifiers;
    }
}
