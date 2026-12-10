package androidx.compose.material3.internal;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\b\u0001\u0018\u0000 B*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001rBs\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\"2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010!\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b%\u0010&J^\u0010/\u001a\u00020\"2\b\b\u0002\u0010(\u001a\u00020'2B\u0010.\u001a>\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u00020)¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b/\u00100J{\u00102\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00028\u00002\b\b\u0002\u0010(\u001a\u00020'2W\u0010.\u001aS\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u000201¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005¢\u0006\u0004\b7\u00106R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010;R\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010O\u001a\u00020J8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR+\u0010\u0014\u001a\u00028\u00002\u0006\u0010P\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010\u001a\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010TR\u001b\u0010[\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b/\u0010X\u001a\u0004\bZ\u0010TR+\u0010\u0013\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010\\\u001a\u0004\b]\u0010\u001e\"\u0004\b^\u0010_R\u001b\u0010b\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010X\u001a\u0004\ba\u0010\u001eR+\u0010e\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\\\u001a\u0004\bc\u0010\u001e\"\u0004\bd\u0010_R/\u0010h\u001a\u0004\u0018\u00018\u00002\b\u0010P\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010R\u001a\u0004\bf\u0010T\"\u0004\bg\u0010VR7\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010R\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010mR\u0011\u0010q\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006s"}, m150671d2 = {"Landroidx/compose/material3/internal/AnchoredDraggableState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "l", "(FLjava/lang/Object;F)Ljava/lang/Object;", "m", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "H", "(Ljava/lang/Object;)Z", "A", "()F", "Landroidx/compose/material3/internal/DraggableAnchors;", "newAnchors", "newTarget", "", "I", "(Landroidx/compose/material3/internal/DraggableAnchors;Ljava/lang/Object;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/MutatePriority;", "dragPriority", "Lkotlin/Function3;", "Landroidx/compose/material3/internal/AnchoredDragScope;", "anchors", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "j", "(Ljava/lang/Object;Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "z", "(F)F", C13832nb.f102296q, "a", "Lkotlin/jvm/functions/Function1;", "getPositionalThreshold$material3_release", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getVelocityThreshold$material3_release", "()Lkotlin/jvm/functions/Function0;", "c", "Landroidx/compose/animation/core/AnimationSpec;", TtmlNode.TAG_P, "()Landroidx/compose/animation/core/AnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "r", "Landroidx/compose/material3/internal/InternalMutatorMutex;", "e", "Landroidx/compose/material3/internal/InternalMutatorMutex;", "dragMutex", "Landroidx/compose/foundation/gestures/DraggableState;", "f", "Landroidx/compose/foundation/gestures/DraggableState;", "u", "()Landroidx/compose/foundation/gestures/DraggableState;", "draggableState", "<set-?>", "g", "Landroidx/compose/runtime/MutableState;", "s", "()Ljava/lang/Object;", "C", "(Ljava/lang/Object;)V", "h", "Landroidx/compose/runtime/State;", "x", CampaignEx.JSON_KEY_AD_Q, "closestValue", "Landroidx/compose/runtime/MutableFloatState;", "w", "F", "(F)V", CampaignEx.JSON_KEY_AD_K, "getProgress", NotificationCompat.CATEGORY_PROGRESS, "v", "E", "lastVelocity", "t", "D", "dragTarget", "o", "()Landroidx/compose/material3/internal/DraggableAnchors;", "B", "(Landroidx/compose/material3/internal/DraggableAnchors;)V", "Landroidx/compose/material3/internal/AnchoredDragScope;", "anchoredDragScope", "y", "()Z", "isAnimationRunning", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class AnchoredDraggableState<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function1 positionalThreshold;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 velocityThreshold;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnimationSpec animationSpec;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 confirmValueChange;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState currentValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final InternalMutatorMutex dragMutex = new InternalMutatorMutex();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DraggableState draggableState = new AnchoredDraggableState$draggableState$1(this);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final State targetValue = SnapshotStateKt.m15822e(new Function0<T>() { // from class: androidx.compose.material3.internal.AnchoredDraggableState$targetValue$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objM13678t = this.f22256g.m13678t();
            if (objM13678t != null) {
                return objM13678t;
            }
            AnchoredDraggableState anchoredDraggableState = this.f22256g;
            float fM13692w = anchoredDraggableState.m13692w();
            return !Float.isNaN(fM13692w) ? anchoredDraggableState.m13676l(fM13692w, anchoredDraggableState.m13689s(), 0.0f) : anchoredDraggableState.m13689s();
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final State closestValue = SnapshotStateKt.m15822e(new Function0<T>() { // from class: androidx.compose.material3.internal.AnchoredDraggableState$closestValue$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objM13678t = this.f22248g.m13678t();
            if (objM13678t != null) {
                return objM13678t;
            }
            AnchoredDraggableState anchoredDraggableState = this.f22248g;
            float fM13692w = anchoredDraggableState.m13692w();
            return !Float.isNaN(fM13692w) ? anchoredDraggableState.m13677m(fM13692w, anchoredDraggableState.m13689s()) : anchoredDraggableState.m13689s();
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableFloatState offset = PrimitiveSnapshotStateKt.m15370a(Float.NaN);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final State progress = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Float>() { // from class: androidx.compose.material3.internal.AnchoredDraggableState$progress$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            float fMo13774e = this.f22255g.m13685o().mo13774e(this.f22255g.m13689s());
            float fMo13774e2 = this.f22255g.m13685o().mo13774e(this.f22255g.m13687q()) - fMo13774e;
            float fAbs = Math.abs(fMo13774e2);
            float f3 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fM13679A = (this.f22255g.m13679A() - fMo13774e) / fMo13774e2;
                if (fM13679A < 1.0E-6f) {
                    f3 = 0.0f;
                } else if (fM13679A <= 0.999999f) {
                    f3 = fM13679A;
                }
            }
            return Float.valueOf(f3);
        }
    });

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableFloatState lastVelocity = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState dragTarget = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState anchors = SnapshotStateKt__SnapshotStateKt.m15856e(AnchoredDraggableKt.m13654i(), null, 2, null);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final AnchoredDragScope anchoredDragScope = new AnchoredDragScope() { // from class: androidx.compose.material3.internal.AnchoredDraggableState$anchoredDragScope$1
        @Override // androidx.compose.material3.internal.AnchoredDragScope
        /* JADX INFO: renamed from: a */
        public void mo13644a(float newOffset, float lastKnownVelocity) {
            this.f22247a.m13664F(newOffset);
            this.f22247a.m13663E(lastKnownVelocity);
        }
    };

    /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableState$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
    final class C13261 extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: g */
        public static final C13261 f22215g = new C13261();

        C13261() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableState$2 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
    final class C13272 extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: g */
        public static final C13272 f22216g = new C13272();

        C13272() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    public AnchoredDraggableState(Object obj, Function1 function1, Function0 function0, AnimationSpec animationSpec, Function1 function2) {
        this.positionalThreshold = function1;
        this.velocityThreshold = function0;
        this.animationSpec = animationSpec;
        this.confirmValueChange = function2;
        this.currentValue = SnapshotStateKt__SnapshotStateKt.m15856e(obj, null, 2, null);
    }

    /* JADX INFO: renamed from: B */
    private final void m13660B(DraggableAnchors draggableAnchors) {
        this.anchors.setValue(draggableAnchors);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m13661C(Object obj) {
        this.currentValue.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m13662D(Object obj) {
        this.dragTarget.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final void m13663E(float f3) {
        this.lastVelocity.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m13664F(float f3) {
        this.offset.mo15325o(f3);
    }

    /* JADX INFO: renamed from: H */
    private final boolean m13665H(final Object targetValue) {
        return this.dragMutex.m13803e(new Function0<Unit>() { // from class: androidx.compose.material3.internal.AnchoredDraggableState$trySnapTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168229invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168229invoke() {
                AnchoredDragScope anchoredDragScope = this.f22257g.anchoredDragScope;
                AnchoredDraggableState anchoredDraggableState = this.f22257g;
                Object obj = targetValue;
                float fMo13774e = anchoredDraggableState.m13685o().mo13774e(obj);
                if (!Float.isNaN(fMo13774e)) {
                    AbstractC1346b.m13906a(anchoredDragScope, fMo13774e, 0.0f, 2, null);
                    anchoredDraggableState.m13662D(null);
                }
                anchoredDraggableState.m13661C(obj);
            }
        });
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m13666J(AnchoredDraggableState anchoredDraggableState, DraggableAnchors draggableAnchors, Object obj, int i3, Object obj2) {
        if ((i3 & 2) != 0 && (Float.isNaN(anchoredDraggableState.m13692w()) || (obj = draggableAnchors.mo13771b(anchoredDraggableState.m13692w())) == null)) {
            obj = anchoredDraggableState.m13693x();
        }
        anchoredDraggableState.m13681I(draggableAnchors, obj);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m13675k(AnchoredDraggableState anchoredDraggableState, Object obj, MutatePriority mutatePriority, Function4 function4, Continuation continuation, int i3, Object obj2) throws Throwable {
        if ((i3 & 2) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return anchoredDraggableState.m13683j(obj, mutatePriority, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final Object m13676l(float offset, Object currentValue, float velocity) {
        Object objMo13770a;
        DraggableAnchors draggableAnchorsM13685o = m13685o();
        float fMo13774e = draggableAnchorsM13685o.mo13774e(currentValue);
        float fFloatValue = ((Number) this.velocityThreshold.invoke()).floatValue();
        if (fMo13774e == offset || Float.isNaN(fMo13774e)) {
            return currentValue;
        }
        if (fMo13774e < offset) {
            if (velocity >= fFloatValue) {
                Object objMo13770a2 = draggableAnchorsM13685o.mo13770a(offset, true);
                Intrinsics.m151741g(objMo13770a2);
                return objMo13770a2;
            }
            objMo13770a = draggableAnchorsM13685o.mo13770a(offset, true);
            Intrinsics.m151741g(objMo13770a);
            if (offset < Math.abs(fMo13774e + Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(draggableAnchorsM13685o.mo13774e(objMo13770a) - fMo13774e)))).floatValue()))) {
                return currentValue;
            }
        } else {
            if (velocity <= (-fFloatValue)) {
                Object objMo13770a3 = draggableAnchorsM13685o.mo13770a(offset, false);
                Intrinsics.m151741g(objMo13770a3);
                return objMo13770a3;
            }
            objMo13770a = draggableAnchorsM13685o.mo13770a(offset, false);
            Intrinsics.m151741g(objMo13770a);
            float fAbs = Math.abs(fMo13774e - Math.abs(((Number) this.positionalThreshold.invoke(Float.valueOf(Math.abs(fMo13774e - draggableAnchorsM13685o.mo13774e(objMo13770a))))).floatValue()));
            if (offset < 0.0f) {
                if (Math.abs(offset) < fAbs) {
                    return currentValue;
                }
            } else if (offset > fAbs) {
                return currentValue;
            }
        }
        return objMo13770a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final Object m13677m(float offset, Object currentValue) {
        Object objMo13770a;
        DraggableAnchors draggableAnchorsM13685o = m13685o();
        float fMo13774e = draggableAnchorsM13685o.mo13774e(currentValue);
        if (fMo13774e == offset || Float.isNaN(fMo13774e)) {
            return currentValue;
        }
        if (fMo13774e < offset) {
            objMo13770a = draggableAnchorsM13685o.mo13770a(offset, true);
            if (objMo13770a == null) {
                return currentValue;
            }
        } else {
            objMo13770a = draggableAnchorsM13685o.mo13770a(offset, false);
            if (objMo13770a == null) {
                return currentValue;
            }
        }
        return objMo13770a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final Object m13678t() {
        return this.dragTarget.getValue();
    }

    /* JADX INFO: renamed from: A */
    public final float m13679A() {
        if (Float.isNaN(m13692w())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return m13692w();
    }

    /* JADX INFO: renamed from: G */
    public final Object m13680G(float f3, Continuation continuation) throws Throwable {
        Object objM13689s = m13689s();
        Object objM13676l = m13676l(m13679A(), objM13689s, f3);
        if (((Boolean) this.confirmValueChange.invoke(objM13676l)).booleanValue()) {
            Object objM13651f = AnchoredDraggableKt.m13651f(this, objM13676l, f3, continuation);
            return objM13651f == IntrinsicsKt.m151432f() ? objM13651f : Unit.f175455a;
        }
        Object objM13651f2 = AnchoredDraggableKt.m13651f(this, objM13689s, f3, continuation);
        return objM13651f2 == IntrinsicsKt.m151432f() ? objM13651f2 : Unit.f175455a;
    }

    /* JADX INFO: renamed from: I */
    public final void m13681I(DraggableAnchors newAnchors, Object newTarget) {
        if (Intrinsics.m151739e(m13685o(), newAnchors)) {
            return;
        }
        m13660B(newAnchors);
        if (m13665H(newTarget)) {
            return;
        }
        m13662D(newTarget);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m13682i(MutatePriority mutatePriority, Function3 function3, Continuation continuation) throws Throwable {
        AnchoredDraggableState$anchoredDrag$1 anchoredDraggableState$anchoredDrag$1;
        AnchoredDraggableState<T> anchoredDraggableState;
        Object objMo13771b;
        Object objMo13771b2;
        if (continuation instanceof AnchoredDraggableState$anchoredDrag$1) {
            anchoredDraggableState$anchoredDrag$1 = (AnchoredDraggableState$anchoredDrag$1) continuation;
            int i3 = anchoredDraggableState$anchoredDrag$1.f22225o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$1.f22225o = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuation);
            }
        } else {
            anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuation);
        }
        Object obj = anchoredDraggableState$anchoredDrag$1.f22223m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = anchoredDraggableState$anchoredDrag$1.f22225o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anchoredDraggableState = (AnchoredDraggableState) anchoredDraggableState$anchoredDrag$1.f22222l;
            try {
                ResultKt.m150695b(obj);
                objMo13771b2 = anchoredDraggableState.m13685o().mo13771b(anchoredDraggableState.m13692w());
                if (objMo13771b2 != null && Math.abs(anchoredDraggableState.m13692w() - anchoredDraggableState.m13685o().mo13774e(objMo13771b2)) <= 0.5f && ((Boolean) anchoredDraggableState.confirmValueChange.invoke(objMo13771b2)).booleanValue()) {
                    anchoredDraggableState.m13661C(objMo13771b2);
                }
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                objMo13771b = anchoredDraggableState.m13685o().mo13771b(anchoredDraggableState.m13692w());
                if (objMo13771b != null) {
                    anchoredDraggableState.m13661C(objMo13771b);
                }
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        try {
            InternalMutatorMutex internalMutatorMutex = this.dragMutex;
            AnchoredDraggableState$anchoredDrag$2 anchoredDraggableState$anchoredDrag$2 = new AnchoredDraggableState$anchoredDrag$2(this, function3, null);
            anchoredDraggableState$anchoredDrag$1.f22222l = this;
            anchoredDraggableState$anchoredDrag$1.f22225o = 1;
            if (internalMutatorMutex.m13802d(mutatePriority, anchoredDraggableState$anchoredDrag$2, anchoredDraggableState$anchoredDrag$1) == objF) {
                return objF;
            }
            anchoredDraggableState = this;
            objMo13771b2 = anchoredDraggableState.m13685o().mo13771b(anchoredDraggableState.m13692w());
            if (objMo13771b2 != null) {
                anchoredDraggableState.m13661C(objMo13771b2);
            }
            return Unit.f175455a;
        } catch (Throwable th2) {
            th = th2;
            anchoredDraggableState = this;
            objMo13771b = anchoredDraggableState.m13685o().mo13771b(anchoredDraggableState.m13692w());
            if (objMo13771b != null && Math.abs(anchoredDraggableState.m13692w() - anchoredDraggableState.m13685o().mo13774e(objMo13771b)) <= 0.5f && ((Boolean) anchoredDraggableState.confirmValueChange.invoke(objMo13771b)).booleanValue()) {
                anchoredDraggableState.m13661C(objMo13771b);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m13683j(Object obj, MutatePriority mutatePriority, Function4 function4, Continuation continuation) throws Throwable {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        AnchoredDraggableState<T> anchoredDraggableState;
        Object objMo13771b;
        Object objMo13771b2;
        if (continuation instanceof AnchoredDraggableState$anchoredDrag$3) {
            anchoredDraggableState$anchoredDrag$3 = (AnchoredDraggableState$anchoredDrag$3) continuation;
            int i3 = anchoredDraggableState$anchoredDrag$3.f22237o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$3.f22237o = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuation);
            }
        } else {
            anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuation);
        }
        Object obj2 = anchoredDraggableState$anchoredDrag$3.f22235m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = anchoredDraggableState$anchoredDrag$3.f22237o;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            if (m13685o().mo13772c(obj)) {
                try {
                    InternalMutatorMutex internalMutatorMutex = this.dragMutex;
                    AnchoredDraggableState$anchoredDrag$4 anchoredDraggableState$anchoredDrag$4 = new AnchoredDraggableState$anchoredDrag$4(this, obj, function4, null);
                    anchoredDraggableState$anchoredDrag$3.f22234l = this;
                    anchoredDraggableState$anchoredDrag$3.f22237o = 1;
                    if (internalMutatorMutex.m13802d(mutatePriority, anchoredDraggableState$anchoredDrag$4, anchoredDraggableState$anchoredDrag$3) == objF) {
                        return objF;
                    }
                    anchoredDraggableState = this;
                    anchoredDraggableState.m13662D(null);
                    objMo13771b2 = anchoredDraggableState.m13685o().mo13771b(anchoredDraggableState.m13692w());
                    if (objMo13771b2 != null) {
                        anchoredDraggableState.m13661C(objMo13771b2);
                    }
                } catch (Throwable th) {
                    th = th;
                    anchoredDraggableState = this;
                    anchoredDraggableState.m13662D(null);
                    objMo13771b = anchoredDraggableState.m13685o().mo13771b(anchoredDraggableState.m13692w());
                    if (objMo13771b != null) {
                        anchoredDraggableState.m13661C(objMo13771b);
                    }
                    throw th;
                }
            } else {
                m13661C(obj);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anchoredDraggableState = (AnchoredDraggableState) anchoredDraggableState$anchoredDrag$3.f22234l;
            try {
                ResultKt.m150695b(obj2);
                anchoredDraggableState.m13662D(null);
                objMo13771b2 = anchoredDraggableState.m13685o().mo13771b(anchoredDraggableState.m13692w());
                if (objMo13771b2 != null && Math.abs(anchoredDraggableState.m13692w() - anchoredDraggableState.m13685o().mo13774e(objMo13771b2)) <= 0.5f && ((Boolean) anchoredDraggableState.confirmValueChange.invoke(objMo13771b2)).booleanValue()) {
                    anchoredDraggableState.m13661C(objMo13771b2);
                }
            } catch (Throwable th2) {
                th = th2;
                anchoredDraggableState.m13662D(null);
                objMo13771b = anchoredDraggableState.m13685o().mo13771b(anchoredDraggableState.m13692w());
                if (objMo13771b != null && Math.abs(anchoredDraggableState.m13692w() - anchoredDraggableState.m13685o().mo13774e(objMo13771b)) <= 0.5f && ((Boolean) anchoredDraggableState.confirmValueChange.invoke(objMo13771b)).booleanValue()) {
                    anchoredDraggableState.m13661C(objMo13771b);
                }
                throw th;
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: n */
    public final float m13684n(float delta) {
        float fM13695z = m13695z(delta);
        float fM13692w = Float.isNaN(m13692w()) ? 0.0f : m13692w();
        m13664F(fM13695z);
        return fM13695z - fM13692w;
    }

    /* JADX INFO: renamed from: o */
    public final DraggableAnchors m13685o() {
        return (DraggableAnchors) this.anchors.getValue();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final AnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    /* JADX INFO: renamed from: q */
    public final Object m13687q() {
        return this.closestValue.getValue();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Function1 getConfirmValueChange() {
        return this.confirmValueChange;
    }

    /* JADX INFO: renamed from: s */
    public final Object m13689s() {
        return this.currentValue.getValue();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final DraggableState getDraggableState() {
        return this.draggableState;
    }

    /* JADX INFO: renamed from: v */
    public final float m13691v() {
        return this.lastVelocity.mo15227c();
    }

    /* JADX INFO: renamed from: w */
    public final float m13692w() {
        return this.offset.mo15227c();
    }

    /* JADX INFO: renamed from: x */
    public final Object m13693x() {
        return this.targetValue.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m13694y() {
        return m13678t() != null;
    }

    /* JADX INFO: renamed from: z */
    public final float m13695z(float delta) {
        return RangesKt.m151911l((Float.isNaN(m13692w()) ? 0.0f : m13692w()) + delta, m13685o().mo13773d(), m13685o().mo13775f());
    }
}
