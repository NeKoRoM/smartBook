package androidx.compose.animation.core;

import androidx.collection.IntList;
import androidx.collection.IntObjectMap;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BE\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00028\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010&J/\u0010'\u001a\u00028\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u000b\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00101R\u001a\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b0\u0010,R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u00103R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u00106R\u0016\u00109\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u00108R\u0016\u0010:\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0016\u0010;\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u00108R\u0016\u0010=\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010?\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u00106R\u0016\u0010A\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u00106R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010D\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006F"}, m150671d2 = {"Landroidx/compose/animation/core/VectorizedKeyframesSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "Landroidx/collection/IntList;", "timestamps", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/animation/core/VectorizedKeyframeSpecElementInfo;", "keyframes", "", "durationMillis", "delayMillis", "Landroidx/compose/animation/core/Easing;", "defaultEasing", "Landroidx/compose/animation/core/ArcMode;", "initialArcMode", "<init>", "(Landroidx/collection/IntList;Landroidx/collection/IntObjectMap;IILandroidx/compose/animation/core/Easing;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "initialValue", "targetValue", "initialVelocity", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)V", "timeMillis", "", "i", "(I)F", "index", "", "asFraction", "j", "(IIZ)F", "h", "(I)I", "", "playTimeNanos", "e", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "c", "a", "Landroidx/collection/IntList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/collection/IntObjectMap;", "I", "g", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "Landroidx/compose/animation/core/Easing;", "", "[I", "modes", "", "[F", "times", "Landroidx/compose/animation/core/AnimationVector;", "valueVector", "velocityVector", "lastInitialValue", "l", "lastTargetValue", "m", "posArray", C13832nb.f102296q, "slopeArray", "Landroidx/compose/animation/core/ArcSpline;", "o", "Landroidx/compose/animation/core/ArcSpline;", "arcSpline", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VectorizedKeyframesSpec<V extends AnimationVector> implements VectorizedDurationBasedAnimationSpec<V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final IntList timestamps;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final IntObjectMap keyframes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int durationMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int delayMillis;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Easing defaultEasing;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int initialArcMode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int[] modes;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float[] times;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private AnimationVector valueVector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private AnimationVector velocityVector;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private AnimationVector lastInitialValue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private AnimationVector lastTargetValue;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float[] posArray;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float[] slopeArray;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private ArcSpline arcSpline;

    private VectorizedKeyframesSpec(IntList intList, IntObjectMap intObjectMap, int i3, int i4, Easing easing, int i5) {
        this.timestamps = intList;
        this.keyframes = intObjectMap;
        this.durationMillis = i3;
        this.delayMillis = i4;
        this.defaultEasing = easing;
        this.initialArcMode = i5;
    }

    public /* synthetic */ VectorizedKeyframesSpec(IntList intList, IntObjectMap intObjectMap, int i3, int i4, Easing easing, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(intList, intObjectMap, i3, i4, easing, i5);
    }

    /* JADX INFO: renamed from: h */
    private final int m3735h(int timeMillis) {
        int iM3402b = IntListExtensionKt.m3402b(this.timestamps, timeMillis, 0, 0, 6, null);
        return iM3402b < -1 ? -(iM3402b + 2) : iM3402b;
    }

    /* JADX INFO: renamed from: i */
    private final float m3736i(int timeMillis) {
        return m3737j(m3735h(timeMillis), timeMillis, false);
    }

    /* JADX INFO: renamed from: j */
    private final float m3737j(int index, int timeMillis, boolean asFraction) {
        Easing easing;
        float f3;
        IntList intList = this.timestamps;
        if (index >= intList._size - 1) {
            f3 = timeMillis;
        } else {
            int iM2263a = intList.m2263a(index);
            int iM2263a2 = this.timestamps.m2263a(index + 1);
            if (timeMillis == iM2263a) {
                f3 = iM2263a;
            } else {
                int i3 = iM2263a2 - iM2263a;
                VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo = (VectorizedKeyframeSpecElementInfo) this.keyframes.m2279c(iM2263a);
                if (vectorizedKeyframeSpecElementInfo == null || (easing = vectorizedKeyframeSpecElementInfo.getEasing()) == null) {
                    easing = this.defaultEasing;
                }
                float f4 = i3;
                float fMo3339a = easing.mo3339a((timeMillis - iM2263a) / f4);
                if (asFraction) {
                    return fMo3339a;
                }
                f3 = (f4 * fMo3339a) + iM2263a;
            }
        }
        return f3 / 1000;
    }

    /* JADX INFO: renamed from: k */
    private final void m3738k(AnimationVector initialValue, AnimationVector targetValue, AnimationVector initialVelocity) {
        float[] fArr;
        float[] fArr2;
        boolean z2 = this.arcSpline != null;
        if (this.valueVector == null) {
            this.valueVector = AnimationVectorsKt.m3302g(initialValue);
            this.velocityVector = AnimationVectorsKt.m3302g(initialVelocity);
            int i3 = this.timestamps.get_size();
            float[] fArr3 = new float[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                fArr3[i4] = this.timestamps.m2263a(i4) / 1000;
            }
            this.times = fArr3;
            int i5 = this.timestamps.get_size();
            int[] iArr = new int[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                VectorizedKeyframeSpecElementInfo vectorizedKeyframeSpecElementInfo = (VectorizedKeyframeSpecElementInfo) this.keyframes.m2279c(this.timestamps.m2263a(i6));
                int arcMode = vectorizedKeyframeSpecElementInfo != null ? vectorizedKeyframeSpecElementInfo.getArcMode() : this.initialArcMode;
                if (!ArcMode.m3306d(arcMode, ArcMode.INSTANCE.m3310a())) {
                    z2 = true;
                }
                iArr[i6] = arcMode;
            }
            this.modes = iArr;
        }
        if (z2) {
            float[] fArr4 = null;
            if (this.arcSpline != null) {
                AnimationVector animationVector = this.lastInitialValue;
                if (animationVector == null) {
                    Intrinsics.m151734B("lastInitialValue");
                    animationVector = null;
                }
                if (Intrinsics.m151739e(animationVector, initialValue)) {
                    AnimationVector animationVector2 = this.lastTargetValue;
                    if (animationVector2 == null) {
                        Intrinsics.m151734B("lastTargetValue");
                        animationVector2 = null;
                    }
                    if (Intrinsics.m151739e(animationVector2, targetValue)) {
                        return;
                    }
                }
            }
            this.lastInitialValue = initialValue;
            this.lastTargetValue = targetValue;
            int size = (initialValue.getSize() % 2) + initialValue.getSize();
            this.posArray = new float[size];
            this.slopeArray = new float[size];
            int i7 = this.timestamps.get_size();
            float[][] fArr5 = new float[i7][];
            for (int i8 = 0; i8 < i7; i8++) {
                int iM2263a = this.timestamps.m2263a(i8);
                if (iM2263a != 0) {
                    if (iM2263a != getDurationMillis()) {
                        fArr = new float[size];
                        Object objM2279c = this.keyframes.m2279c(iM2263a);
                        Intrinsics.m151741g(objM2279c);
                        AnimationVector vectorValue = ((VectorizedKeyframeSpecElementInfo) objM2279c).getVectorValue();
                        for (int i9 = 0; i9 < size; i9++) {
                            fArr[i9] = vectorValue.mo3280a(i9);
                        }
                    } else if (this.keyframes.m2277a(iM2263a)) {
                        fArr = new float[size];
                        Object objM2279c2 = this.keyframes.m2279c(iM2263a);
                        Intrinsics.m151741g(objM2279c2);
                        AnimationVector vectorValue2 = ((VectorizedKeyframeSpecElementInfo) objM2279c2).getVectorValue();
                        for (int i10 = 0; i10 < size; i10++) {
                            fArr[i10] = vectorValue2.mo3280a(i10);
                        }
                    } else {
                        fArr2 = new float[size];
                        for (int i11 = 0; i11 < size; i11++) {
                            fArr2[i11] = targetValue.mo3280a(i11);
                        }
                    }
                    fArr2 = fArr;
                } else if (this.keyframes.m2277a(iM2263a)) {
                    fArr = new float[size];
                    Object objM2279c3 = this.keyframes.m2279c(iM2263a);
                    Intrinsics.m151741g(objM2279c3);
                    AnimationVector vectorValue3 = ((VectorizedKeyframeSpecElementInfo) objM2279c3).getVectorValue();
                    for (int i12 = 0; i12 < size; i12++) {
                        fArr[i12] = vectorValue3.mo3280a(i12);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[size];
                    for (int i13 = 0; i13 < size; i13++) {
                        fArr2[i13] = initialValue.mo3280a(i13);
                    }
                }
                fArr5[i8] = fArr2;
            }
            int[] iArr2 = this.modes;
            if (iArr2 == null) {
                Intrinsics.m151734B("modes");
                iArr2 = null;
            }
            float[] fArr6 = this.times;
            if (fArr6 == null) {
                Intrinsics.m151734B("times");
            } else {
                fArr4 = fArr6;
            }
            this.arcSpline = new ArcSpline(iArr2, fArr4, fArr5);
        }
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
        long jM3718b = VectorizedAnimationSpecKt.m3718b(this, playTimeNanos / 1000000);
        if (jM3718b < 0) {
            return initialVelocity;
        }
        m3738k(initialValue, targetValue, initialVelocity);
        int i3 = 0;
        if (this.arcSpline == null) {
            AnimationVector animationVectorM3720d = VectorizedAnimationSpecKt.m3720d(this, jM3718b - 1, initialValue, targetValue, initialVelocity);
            AnimationVector animationVectorM3720d2 = VectorizedAnimationSpecKt.m3720d(this, jM3718b, initialValue, targetValue, initialVelocity);
            int size = animationVectorM3720d.getSize();
            while (i3 < size) {
                AnimationVector animationVector = this.velocityVector;
                if (animationVector == null) {
                    Intrinsics.m151734B("velocityVector");
                    animationVector = null;
                }
                animationVector.mo3284e(i3, (animationVectorM3720d.mo3280a(i3) - animationVectorM3720d2.mo3280a(i3)) * 1000.0f);
                i3++;
            }
            AnimationVector animationVector2 = this.velocityVector;
            if (animationVector2 != null) {
                return animationVector2;
            }
            Intrinsics.m151734B("velocityVector");
            return null;
        }
        float fM3736i = m3736i((int) jM3718b);
        ArcSpline arcSpline = this.arcSpline;
        if (arcSpline == null) {
            Intrinsics.m151734B("arcSpline");
            arcSpline = null;
        }
        float[] fArr = this.slopeArray;
        if (fArr == null) {
            Intrinsics.m151734B("slopeArray");
            fArr = null;
        }
        arcSpline.m3312b(fM3736i, fArr);
        float[] fArr2 = this.slopeArray;
        if (fArr2 == null) {
            Intrinsics.m151734B("slopeArray");
            fArr2 = null;
        }
        int length = fArr2.length;
        while (i3 < length) {
            AnimationVector animationVector3 = this.velocityVector;
            if (animationVector3 == null) {
                Intrinsics.m151734B("velocityVector");
                animationVector3 = null;
            }
            float[] fArr3 = this.slopeArray;
            if (fArr3 == null) {
                Intrinsics.m151734B("slopeArray");
                fArr3 = null;
            }
            animationVector3.mo3284e(i3, fArr3[i3]);
            i3++;
        }
        AnimationVector animationVector4 = this.velocityVector;
        if (animationVector4 != null) {
            return animationVector4;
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
        if (this.keyframes.m2277a(iM3718b)) {
            Object objM2279c = this.keyframes.m2279c(iM3718b);
            Intrinsics.m151741g(objM2279c);
            return ((VectorizedKeyframeSpecElementInfo) objM2279c).getVectorValue();
        }
        if (iM3718b >= getDurationMillis()) {
            return targetValue;
        }
        if (iM3718b <= 0) {
            return initialValue;
        }
        m3738k(initialValue, targetValue, initialVelocity);
        int i3 = 0;
        if (this.arcSpline == null) {
            int iM3735h = m3735h(iM3718b);
            float fM3737j = m3737j(iM3735h, iM3718b, true);
            int iM2263a = this.timestamps.m2263a(iM3735h);
            if (this.keyframes.m2277a(iM2263a)) {
                Object objM2279c2 = this.keyframes.m2279c(iM2263a);
                Intrinsics.m151741g(objM2279c2);
                initialValue = ((VectorizedKeyframeSpecElementInfo) objM2279c2).getVectorValue();
            }
            int iM2263a2 = this.timestamps.m2263a(iM3735h + 1);
            if (this.keyframes.m2277a(iM2263a2)) {
                Object objM2279c3 = this.keyframes.m2279c(iM2263a2);
                Intrinsics.m151741g(objM2279c3);
                targetValue = ((VectorizedKeyframeSpecElementInfo) objM2279c3).getVectorValue();
            }
            AnimationVector animationVector = this.valueVector;
            if (animationVector == null) {
                Intrinsics.m151734B("valueVector");
                animationVector = null;
            }
            int size = animationVector.getSize();
            while (i3 < size) {
                AnimationVector animationVector2 = this.valueVector;
                if (animationVector2 == null) {
                    Intrinsics.m151734B("valueVector");
                    animationVector2 = null;
                }
                animationVector2.mo3284e(i3, VectorConvertersKt.m3698k(initialValue.mo3280a(i3), targetValue.mo3280a(i3), fM3737j));
                i3++;
            }
            AnimationVector animationVector3 = this.valueVector;
            if (animationVector3 != null) {
                return animationVector3;
            }
            Intrinsics.m151734B("valueVector");
            return null;
        }
        float fM3736i = m3736i(iM3718b);
        ArcSpline arcSpline = this.arcSpline;
        if (arcSpline == null) {
            Intrinsics.m151734B("arcSpline");
            arcSpline = null;
        }
        float[] fArr = this.posArray;
        if (fArr == null) {
            Intrinsics.m151734B("posArray");
            fArr = null;
        }
        arcSpline.m3311a(fM3736i, fArr);
        float[] fArr2 = this.posArray;
        if (fArr2 == null) {
            Intrinsics.m151734B("posArray");
            fArr2 = null;
        }
        int length = fArr2.length;
        while (i3 < length) {
            AnimationVector animationVector4 = this.valueVector;
            if (animationVector4 == null) {
                Intrinsics.m151734B("valueVector");
                animationVector4 = null;
            }
            float[] fArr3 = this.posArray;
            if (fArr3 == null) {
                Intrinsics.m151734B("posArray");
                fArr3 = null;
            }
            animationVector4.mo3284e(i3, fArr3[i3]);
            i3++;
        }
        AnimationVector animationVector5 = this.valueVector;
        if (animationVector5 != null) {
            return animationVector5;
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
