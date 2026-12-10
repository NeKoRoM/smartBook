package androidx.compose.animation.core;

import androidx.collection.IntList;
import androidx.collection.IntObjectMap;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010!\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R&\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u0016\u0010/\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010.R\u0016\u00100\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010.R\u0016\u00103\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u00102R\u0016\u00106\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u00105R\u001c\u00109\u001a\b\u0012\u0004\u0012\u000201078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u00108R\u0018\u0010:\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0018\u0010<\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010.¨\u0006="}, m150671d2 = {"Landroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "Landroidx/collection/IntList;", "timestamps", "Landroidx/collection/IntObjectMap;", "Lkotlin/Pair;", "Landroidx/compose/animation/core/Easing;", "keyframes", "", "durationMillis", "delayMillis", "", "periodicBias", "<init>", "(Landroidx/collection/IntList;Landroidx/collection/IntObjectMap;IIF)V", "initialValue", "targetValue", "initialVelocity", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)V", "index", "j", "(I)Landroidx/compose/animation/core/Easing;", "timeMillis", "i", "(II)F", "h", "(I)I", "", "playTimeNanos", "e", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "c", "a", "Landroidx/collection/IntList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/collection/IntObjectMap;", "I", "g", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "F", "Landroidx/compose/animation/core/AnimationVector;", "valueVector", "velocityVector", "", "[F", "times", "Landroidx/compose/animation/core/MonoSpline;", "Landroidx/compose/animation/core/MonoSpline;", "monoSpline", "", "[[F", "values", "lastInitialValue", "l", "lastTargetValue", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalAnimationSpecApi
@SourceDebugExtension
public final class VectorizedMonoSplineKeyframesSpec<V extends AnimationVector> implements VectorizedDurationBasedAnimationSpec<V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final IntList timestamps;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final IntObjectMap keyframes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int durationMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int delayMillis;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float periodicBias;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private AnimationVector valueVector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private AnimationVector velocityVector;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float[] times;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private MonoSpline monoSpline;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float[][] values;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private AnimationVector lastInitialValue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private AnimationVector lastTargetValue;

    public VectorizedMonoSplineKeyframesSpec(IntList intList, IntObjectMap intObjectMap, int i3, int i4, float f3) {
        this.timestamps = intList;
        this.keyframes = intObjectMap;
        this.durationMillis = i3;
        this.delayMillis = i4;
        this.periodicBias = f3;
    }

    /* JADX INFO: renamed from: h */
    private final int m3739h(int timeMillis) {
        int iM3402b = IntListExtensionKt.m3402b(this.timestamps, timeMillis, 0, 0, 6, null);
        return iM3402b < -1 ? -(iM3402b + 2) : iM3402b;
    }

    /* JADX INFO: renamed from: i */
    private final float m3740i(int index, int timeMillis) {
        float f3;
        IntList intList = this.timestamps;
        if (index >= intList._size - 1) {
            f3 = timeMillis;
        } else {
            int iM2263a = intList.m2263a(index);
            int iM2263a2 = this.timestamps.m2263a(index + 1);
            if (timeMillis != iM2263a) {
                float f4 = iM2263a2 - iM2263a;
                return ((f4 * m3741j(index).mo3339a((timeMillis - iM2263a) / f4)) + iM2263a) / 1000;
            }
            f3 = iM2263a;
        }
        return f3 / 1000;
    }

    /* JADX INFO: renamed from: j */
    private final Easing m3741j(int index) {
        Easing easing;
        Pair pair = (Pair) this.keyframes.m2279c(this.timestamps.m2263a(index));
        return (pair == null || (easing = (Easing) pair.m150682f()) == null) ? EasingKt.m3363e() : easing;
    }

    /* JADX INFO: renamed from: k */
    private final void m3742k(AnimationVector initialValue, AnimationVector targetValue, AnimationVector initialVelocity) {
        float[] fArr;
        float[] fArr2;
        if (this.valueVector == null) {
            this.valueVector = AnimationVectorsKt.m3302g(initialValue);
            this.velocityVector = AnimationVectorsKt.m3302g(initialVelocity);
            int i3 = this.timestamps.get_size();
            float[] fArr3 = new float[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                fArr3[i4] = this.timestamps.m2263a(i4) / 1000;
            }
            this.times = fArr3;
        }
        if (this.monoSpline != null && Intrinsics.m151739e(this.lastInitialValue, initialValue) && Intrinsics.m151739e(this.lastTargetValue, targetValue)) {
            return;
        }
        boolean zM151739e = Intrinsics.m151739e(this.lastInitialValue, initialValue);
        boolean zM151739e2 = Intrinsics.m151739e(this.lastTargetValue, targetValue);
        this.lastInitialValue = initialValue;
        this.lastTargetValue = targetValue;
        int size = initialValue.getSize();
        float[][] fArr4 = null;
        if (this.values == null) {
            int i5 = this.timestamps.get_size();
            float[][] fArr5 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iM2263a = this.timestamps.m2263a(i6);
                if (iM2263a != 0) {
                    if (iM2263a != getDurationMillis()) {
                        fArr = new float[size];
                        Object objM2279c = this.keyframes.m2279c(iM2263a);
                        Intrinsics.m151741g(objM2279c);
                        AnimationVector animationVector = (AnimationVector) ((Pair) objM2279c).m150681e();
                        for (int i7 = 0; i7 < size; i7++) {
                            fArr[i7] = animationVector.mo3280a(i7);
                        }
                    } else if (this.keyframes.m2277a(iM2263a)) {
                        fArr = new float[size];
                        Object objM2279c2 = this.keyframes.m2279c(iM2263a);
                        Intrinsics.m151741g(objM2279c2);
                        AnimationVector animationVector2 = (AnimationVector) ((Pair) objM2279c2).m150681e();
                        for (int i8 = 0; i8 < size; i8++) {
                            fArr[i8] = animationVector2.mo3280a(i8);
                        }
                    } else {
                        fArr2 = new float[size];
                        for (int i9 = 0; i9 < size; i9++) {
                            fArr2[i9] = targetValue.mo3280a(i9);
                        }
                    }
                    fArr2 = fArr;
                } else if (this.keyframes.m2277a(iM2263a)) {
                    fArr = new float[size];
                    Object objM2279c3 = this.keyframes.m2279c(iM2263a);
                    Intrinsics.m151741g(objM2279c3);
                    AnimationVector animationVector3 = (AnimationVector) ((Pair) objM2279c3).m150681e();
                    for (int i10 = 0; i10 < size; i10++) {
                        fArr[i10] = animationVector3.mo3280a(i10);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[size];
                    for (int i11 = 0; i11 < size; i11++) {
                        fArr2[i11] = initialValue.mo3280a(i11);
                    }
                }
                fArr5[i6] = fArr2;
            }
            this.values = fArr5;
        } else {
            if (!zM151739e && !this.keyframes.m2277a(0)) {
                float[][] fArr6 = this.values;
                if (fArr6 == null) {
                    Intrinsics.m151734B("values");
                    fArr6 = null;
                }
                int iM3402b = IntListExtensionKt.m3402b(this.timestamps, 0, 0, 0, 6, null);
                float[] fArr7 = new float[size];
                for (int i12 = 0; i12 < size; i12++) {
                    fArr7[i12] = initialValue.mo3280a(i12);
                }
                fArr6[iM3402b] = fArr7;
            }
            if (!zM151739e2 && !this.keyframes.m2277a(getDurationMillis())) {
                float[][] fArr8 = this.values;
                if (fArr8 == null) {
                    Intrinsics.m151734B("values");
                    fArr8 = null;
                }
                int iM3402b2 = IntListExtensionKt.m3402b(this.timestamps, getDurationMillis(), 0, 0, 6, null);
                float[] fArr9 = new float[size];
                for (int i13 = 0; i13 < size; i13++) {
                    fArr9[i13] = targetValue.mo3280a(i13);
                }
                fArr8[iM3402b2] = fArr9;
            }
        }
        float[] fArr10 = this.times;
        if (fArr10 == null) {
            Intrinsics.m151734B("times");
            fArr10 = null;
        }
        float[][] fArr11 = this.values;
        if (fArr11 == null) {
            Intrinsics.m151734B("values");
        } else {
            fArr4 = fArr11;
        }
        this.monoSpline = new MonoSpline(fArr10, fArr4, this.periodicBias);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean mo3526a() {
        return AbstractC0569o.m3762a(this);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: b */
    public /* synthetic */ AnimationVector mo3527b(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return AbstractC0567m.m3760a(this, animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: c */
    public AnimationVector mo3528c(long playTimeNanos, AnimationVector initialValue, AnimationVector targetValue, AnimationVector initialVelocity) {
        int iM3718b = (int) VectorizedAnimationSpecKt.m3718b(this, playTimeNanos / 1000000);
        if (iM3718b < 0) {
            return initialVelocity;
        }
        m3742k(initialValue, targetValue, initialVelocity);
        int iM3739h = m3739h(iM3718b);
        MonoSpline monoSpline = this.monoSpline;
        if (monoSpline == null) {
            Intrinsics.m151734B("monoSpline");
            monoSpline = null;
        }
        float fM3740i = m3740i(iM3739h, iM3718b);
        AnimationVector animationVector = this.velocityVector;
        if (animationVector == null) {
            Intrinsics.m151734B("velocityVector");
            animationVector = null;
        }
        monoSpline.m3418c(fM3740i, animationVector, iM3739h);
        AnimationVector animationVector2 = this.velocityVector;
        if (animationVector2 != null) {
            return animationVector2;
        }
        Intrinsics.m151734B("velocityVector");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: d */
    public /* synthetic */ long mo3529d(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return AbstractC0568n.m3761a(this, animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: e */
    public AnimationVector mo3530e(long playTimeNanos, AnimationVector initialValue, AnimationVector targetValue, AnimationVector initialVelocity) {
        int iM3718b = (int) VectorizedAnimationSpecKt.m3718b(this, playTimeNanos / 1000000);
        if (this.keyframes.m2278b(iM3718b)) {
            Object objM2279c = this.keyframes.m2279c(iM3718b);
            Intrinsics.m151741g(objM2279c);
            return (AnimationVector) ((Pair) objM2279c).m150681e();
        }
        if (iM3718b >= getDurationMillis()) {
            return targetValue;
        }
        if (iM3718b <= 0) {
            return initialValue;
        }
        m3742k(initialValue, targetValue, initialVelocity);
        int iM3739h = m3739h(iM3718b);
        MonoSpline monoSpline = this.monoSpline;
        if (monoSpline == null) {
            Intrinsics.m151734B("monoSpline");
            monoSpline = null;
        }
        float fM3740i = m3740i(iM3739h, iM3718b);
        AnimationVector animationVector = this.valueVector;
        if (animationVector == null) {
            Intrinsics.m151734B("valueVector");
            animationVector = null;
        }
        monoSpline.m3417b(fM3740i, animationVector, iM3739h);
        AnimationVector animationVector2 = this.valueVector;
        if (animationVector2 != null) {
            return animationVector2;
        }
        Intrinsics.m151734B("valueVector");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getDelayMillis() {
        return this.delayMillis;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getDurationMillis() {
        return this.durationMillis;
    }
}
