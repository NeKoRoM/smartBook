package androidx.compose.animation.core;

import androidx.collection.MutableObjectList;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"S", "", "frameTimeNanos", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class SeekableTransitionState$animateOneFrameLambda$1 extends Lambda implements Function1<Long, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SeekableTransitionState f5095g;

    /* JADX INFO: renamed from: b */
    public final void m3504b(long j3) {
        long j4 = j3 - this.f5095g.lastFrameTimeNanos;
        this.f5095g.lastFrameTimeNanos = j3;
        long jE = MathKt.m151832e(j4 / ((double) this.f5095g.durationScale));
        if (this.f5095g.initialValueAnimations.m2574g()) {
            MutableObjectList mutableObjectList = this.f5095g.initialValueAnimations;
            SeekableTransitionState seekableTransitionState = this.f5095g;
            Object[] objArr = mutableObjectList.content;
            int i3 = mutableObjectList._size;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                SeekableTransitionState.SeekingAnimationState seekingAnimationState = (SeekableTransitionState.SeekingAnimationState) objArr[i5];
                seekableTransitionState.m3451L(seekingAnimationState, jE);
                seekingAnimationState.m3499k(true);
            }
            Transition transition = this.f5095g.transition;
            if (transition != null) {
                transition.m3597R();
            }
            MutableObjectList mutableObjectList2 = this.f5095g.initialValueAnimations;
            int i6 = mutableObjectList2._size;
            Object[] objArr2 = mutableObjectList2.content;
            IntRange intRangeU = RangesKt.m151920u(0, i6);
            int first = intRangeU.getFirst();
            int last = intRangeU.getLast();
            if (first <= last) {
                while (true) {
                    objArr2[first - i4] = objArr2[first];
                    if (((SeekableTransitionState.SeekingAnimationState) objArr2[first]).getIsComplete()) {
                        i4++;
                    }
                    if (first == last) {
                        break;
                    } else {
                        first++;
                    }
                }
            }
            ArraysKt.m150888y(objArr2, null, i6 - i4, i6);
            mutableObjectList2._size -= i4;
        }
        SeekableTransitionState.SeekingAnimationState seekingAnimationState2 = this.f5095g.currentAnimation;
        if (seekingAnimationState2 != null) {
            seekingAnimationState2.m3500l(this.f5095g.getTotalDurationNanos());
            this.f5095g.m3451L(seekingAnimationState2, jE);
            this.f5095g.m3454Q(seekingAnimationState2.getValue());
            if (seekingAnimationState2.getValue() == 1.0f) {
                this.f5095g.currentAnimation = null;
            }
            this.f5095g.m3453N();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m3504b(((Number) obj).longValue());
        return Unit.f175455a;
    }
}
