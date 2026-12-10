package androidx.compose.foundation.gestures;

import androidx.collection.MutableObjectFloatMap;
import androidx.collection.ObjectFloatMap;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aF\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\n\u0010\u000b\u001a0\u0010\r\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0087@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aH\u0010\u0019\u001a\u00020\t\"\u0004\b\u0000\u0010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\"\u0010\u0018\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015H\u0082@¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010 \u001a\u00020\u0002\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010\"\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0002¢\u0006\u0004\b\"\u0010!\" \u0010(\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "", "velocity", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchoredDragScope", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "anchors", "latestTarget", "", "h", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;FLandroidx/compose/foundation/gestures/AnchoredDragScope;Landroidx/compose/foundation/gestures/DraggableAnchors;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "i", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "target", "j", "(FF)F", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", C13832nb.f102296q, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/MapDraggableAnchors;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/foundation/gestures/MapDraggableAnchors;", "K", "Landroidx/collection/ObjectFloatMap;", "m", "(Landroidx/collection/ObjectFloatMap;)F", "l", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "a", "Lkotlin/jvm/functions/Function1;", "AlwaysDrag", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnchoredDraggableKt {

    /* JADX INFO: renamed from: a */
    private static final Function1 f6208a = new Function1<PointerInputChange, Boolean>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableKt$AlwaysDrag$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(PointerInputChange pointerInputChange) {
            return Boolean.TRUE;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Object m4422h(AnchoredDraggableState anchoredDraggableState, float f3, final AnchoredDragScope anchoredDragScope, DraggableAnchors draggableAnchors, Object obj, Continuation continuation) {
        Object objM3547b;
        float fMo4667e = draggableAnchors.mo4667e(obj);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.f175966b = Float.isNaN(anchoredDraggableState.m4483s()) ? 0.0f : anchoredDraggableState.m4483s();
        if (!Float.isNaN(fMo4667e)) {
            float f4 = floatRef.f175966b;
            if (f4 != fMo4667e && (objM3547b = SuspendAnimationKt.m3547b(f4, fMo4667e, f3, anchoredDraggableState.getSnapAnimationSpec(), new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4430b(float f5, float f6) {
                    anchoredDragScope.mo4412a(f5, f6);
                    floatRef.f175966b = f5;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m4430b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                    return Unit.f175455a;
                }
            }, continuation)) == IntrinsicsKt.m151432f()) {
                return objM3547b;
            }
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: i */
    public static final Object m4423i(AnchoredDraggableState anchoredDraggableState, Object obj, float f3, Continuation continuation) {
        AnchoredDraggableKt$animateToWithDecay$1 anchoredDraggableKt$animateToWithDecay$1;
        Ref.FloatRef floatRef;
        if (continuation instanceof AnchoredDraggableKt$animateToWithDecay$1) {
            anchoredDraggableKt$animateToWithDecay$1 = (AnchoredDraggableKt$animateToWithDecay$1) continuation;
            int i3 = anchoredDraggableKt$animateToWithDecay$1.f6220o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableKt$animateToWithDecay$1.f6220o = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableKt$animateToWithDecay$1 = new AnchoredDraggableKt$animateToWithDecay$1(continuation);
            }
        } else {
            anchoredDraggableKt$animateToWithDecay$1 = new AnchoredDraggableKt$animateToWithDecay$1(continuation);
        }
        AnchoredDraggableKt$animateToWithDecay$1 anchoredDraggableKt$animateToWithDecay$2 = anchoredDraggableKt$animateToWithDecay$1;
        Object obj2 = anchoredDraggableKt$animateToWithDecay$2.f6219n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = anchoredDraggableKt$animateToWithDecay$2.f6220o;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.f175966b = f3;
            AnchoredDraggableKt$animateToWithDecay$2 anchoredDraggableKt$animateToWithDecay$3 = new AnchoredDraggableKt$animateToWithDecay$2(anchoredDraggableState, f3, floatRef2, null);
            anchoredDraggableKt$animateToWithDecay$2.f6218m = floatRef2;
            anchoredDraggableKt$animateToWithDecay$2.f6217l = f3;
            anchoredDraggableKt$animateToWithDecay$2.f6220o = 1;
            if (AnchoredDraggableState.m4470k(anchoredDraggableState, obj, null, anchoredDraggableKt$animateToWithDecay$3, anchoredDraggableKt$animateToWithDecay$2, 2, null) == objF) {
                return objF;
            }
            floatRef = floatRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = anchoredDraggableKt$animateToWithDecay$2.f6217l;
            floatRef = (Ref.FloatRef) anchoredDraggableKt$animateToWithDecay$2.f6218m;
            ResultKt.m150695b(obj2);
        }
        return Boxing.m151436d(f3 - floatRef.f175966b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final float m4424j(float f3, float f4) {
        if (f4 == 0.0f) {
            return 0.0f;
        }
        return f4 > 0.0f ? RangesKt.m151906g(f3, f4) : RangesKt.m151902c(f3, f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final MapDraggableAnchors m4425k() {
        return new MapDraggableAnchors(new MutableObjectFloatMap(0, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[DONT_INVERT, PHI: r2
      0x004c: PHI (r2v3 float) = (r2v2 float), (r2v4 float) binds: [B:10:0x0025, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[LOOP:0: B:9:0x0017->B:21:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[EDGE_INSN: B:24:0x0051->B:22:0x0051 BREAK  A[LOOP:0: B:9:0x0017->B:21:0x004e], SYNTHETIC] */
    /* JADX INFO: renamed from: l */
    public static final float m4426l(ObjectFloatMap objectFloatMap) {
        if (objectFloatMap.get_size() == 1) {
            return Float.NaN;
        }
        float[] fArr = objectFloatMap.values;
        long[] jArr = objectFloatMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        float f3 = Float.NEGATIVE_INFINITY;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            float f4 = fArr[(i3 << 3) + i5];
                            if (f4 >= f3) {
                                f3 = f4;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[DONT_INVERT, PHI: r2
      0x004c: PHI (r2v3 float) = (r2v2 float), (r2v4 float) binds: [B:10:0x0025, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[LOOP:0: B:9:0x0017->B:21:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[EDGE_INSN: B:24:0x0051->B:22:0x0051 BREAK  A[LOOP:0: B:9:0x0017->B:21:0x004e], SYNTHETIC] */
    /* JADX INFO: renamed from: m */
    public static final float m4427m(ObjectFloatMap objectFloatMap) {
        if (objectFloatMap.get_size() == 1) {
            return Float.NaN;
        }
        float[] fArr = objectFloatMap.values;
        long[] jArr = objectFloatMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        float f3 = Float.POSITIVE_INFINITY;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            float f4 = fArr[(i3 << 3) + i5];
                            if (f4 <= f3) {
                                f3 = f4;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public static final Object m4428n(Function0 function0, Function2 function2, Continuation continuation) {
        AnchoredDraggableKt$restartable$1 anchoredDraggableKt$restartable$1;
        if (continuation instanceof AnchoredDraggableKt$restartable$1) {
            anchoredDraggableKt$restartable$1 = (AnchoredDraggableKt$restartable$1) continuation;
            int i3 = anchoredDraggableKt$restartable$1.f6233m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableKt$restartable$1.f6233m = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableKt$restartable$1 = new AnchoredDraggableKt$restartable$1(continuation);
            }
        } else {
            anchoredDraggableKt$restartable$1 = new AnchoredDraggableKt$restartable$1(continuation);
        }
        Object obj = anchoredDraggableKt$restartable$1.f6232l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = anchoredDraggableKt$restartable$1.f6233m;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                AnchoredDraggableKt$restartable$2 anchoredDraggableKt$restartable$2 = new AnchoredDraggableKt$restartable$2(function0, function2, null);
                anchoredDraggableKt$restartable$1.f6233m = 1;
                if (CoroutineScopeKt.m158413g(anchoredDraggableKt$restartable$2, anchoredDraggableKt$restartable$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (AnchoredDragFinishedSignal unused) {
        }
        return Unit.f175455a;
    }
}
