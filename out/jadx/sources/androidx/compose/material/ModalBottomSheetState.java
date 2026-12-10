package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import com.json.C13588if;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001-BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b\u0013\u0010\u0011J\"\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010&\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010*\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010\u001eR\u0014\u0010,\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001e¨\u0006."}, m150671d2 = {"Landroidx/compose/material/ModalBottomSheetState;", "", "Landroidx/compose/material/ModalBottomSheetValue;", "initialValue", "Landroidx/compose/ui/unit/Density;", "density", "Lkotlin/Function1;", "", "confirmValueChange", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "isSkipHalfExpanded", "<init>", "(Landroidx/compose/material/ModalBottomSheetValue;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/AnimationSpec;Z)V", "", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "c", "target", "velocity", "a", "(Landroidx/compose/material/ModalBottomSheetValue;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/AnimationSpec;", "getAnimationSpec$material_release", "()Landroidx/compose/animation/core/AnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "j", "()Z", "Landroidx/compose/material/AnchoredDraggableState;", "Landroidx/compose/material/AnchoredDraggableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/material/AnchoredDraggableState;", "anchoredDraggableState", "e", "()Landroidx/compose/material/ModalBottomSheetValue;", "currentValue", "g", "targetValue", CampaignEx.JSON_KEY_AD_K, C13588if.f100689k, "f", "hasHalfExpandedState", "Companion", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ModalBottomSheetState {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final int f13521e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AnimationSpec animationSpec;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isSkipHalfExpanded;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnchoredDraggableState anchoredDraggableState;

    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetState$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/compose/material/ModalBottomSheetValue;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material/ModalBottomSheetValue;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
    final class C10851 extends Lambda implements Function1<ModalBottomSheetValue, Boolean> {

        /* JADX INFO: renamed from: g */
        public static final C10851 f13525g = new C10851();

        C10851() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ModalBottomSheetValue modalBottomSheetValue) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000f\u0012\u0002\b\u00030\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/material/ModalBottomSheetState$Companion;", "", "<init>", "()V", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlin/Function1;", "Landroidx/compose/material/ModalBottomSheetValue;", "", "confirmValueChange", "skipHalfExpanded", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material/ModalBottomSheetState;", "a", "(Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/unit/Density;)Landroidx/compose/runtime/saveable/Saver;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Saver m9828a(final AnimationSpec animationSpec, final Function1 confirmValueChange, final boolean skipHalfExpanded, final Density density) {
            return SaverKt.m16590a(new Function2<SaverScope, ModalBottomSheetState, ModalBottomSheetValue>() { // from class: androidx.compose.material.ModalBottomSheetState$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ModalBottomSheetValue invoke(SaverScope saverScope, ModalBottomSheetState modalBottomSheetState) {
                    return modalBottomSheetState.m9820e();
                }
            }, new Function1<ModalBottomSheetValue, ModalBottomSheetState>() { // from class: androidx.compose.material.ModalBottomSheetState$Companion$Saver$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ModalBottomSheetState invoke(ModalBottomSheetValue modalBottomSheetValue) {
                    return new ModalBottomSheetState(modalBottomSheetValue, density, confirmValueChange, animationSpec, skipHalfExpanded);
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13531a;

        static {
            int[] iArr = new int[ModalBottomSheetValue.values().length];
            try {
                iArr[ModalBottomSheetValue.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13531a = iArr;
        }
    }

    public ModalBottomSheetState(ModalBottomSheetValue modalBottomSheetValue, final Density density, Function1 function1, AnimationSpec animationSpec, boolean z2) {
        this.animationSpec = animationSpec;
        this.isSkipHalfExpanded = z2;
        this.anchoredDraggableState = new AnchoredDraggableState(modalBottomSheetValue, new Function1<Float, Float>() { // from class: androidx.compose.material.ModalBottomSheetState$anchoredDraggableState$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Float m9831b(float f3) {
                return Float.valueOf(density.mo4383D1(ModalBottomSheetKt.f13452a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m9831b(((Number) obj).floatValue());
            }
        }, new Function0<Float>() { // from class: androidx.compose.material.ModalBottomSheetState$anchoredDraggableState$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(density.mo4383D1(ModalBottomSheetKt.f13453b));
            }
        }, animationSpec, function1);
        if (z2 && modalBottomSheetValue == ModalBottomSheetValue.HalfExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to HalfExpanded if skipHalfExpanded is set to true.");
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m9816b(ModalBottomSheetState modalBottomSheetState, ModalBottomSheetValue modalBottomSheetValue, float f3, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f3 = modalBottomSheetState.anchoredDraggableState.m9092v();
        }
        return modalBottomSheetState.m9817a(modalBottomSheetValue, f3, continuation);
    }

    /* JADX INFO: renamed from: a */
    public final Object m9817a(ModalBottomSheetValue modalBottomSheetValue, float f3, Continuation continuation) throws Throwable {
        Object objM9052f = AnchoredDraggableKt.m9052f(this.anchoredDraggableState, modalBottomSheetValue, f3, continuation);
        return objM9052f == IntrinsicsKt.m151432f() ? objM9052f : Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m9818c(Continuation continuation) {
        Object objM9816b;
        DraggableAnchors draggableAnchorsM9086o = this.anchoredDraggableState.m9086o();
        ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.Expanded;
        return (draggableAnchorsM9086o.mo9541c(modalBottomSheetValue) && (objM9816b = m9816b(this, modalBottomSheetValue, 0.0f, continuation, 2, null)) == IntrinsicsKt.m151432f()) ? objM9816b : Unit.f175455a;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final AnchoredDraggableState getAnchoredDraggableState() {
        return this.anchoredDraggableState;
    }

    /* JADX INFO: renamed from: e */
    public final ModalBottomSheetValue m9820e() {
        return (ModalBottomSheetValue) this.anchoredDraggableState.m9090s();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9821f() {
        return this.anchoredDraggableState.m9086o().mo9541c(ModalBottomSheetValue.HalfExpanded);
    }

    /* JADX INFO: renamed from: g */
    public final ModalBottomSheetValue m9822g() {
        return (ModalBottomSheetValue) this.anchoredDraggableState.m9094x();
    }

    /* JADX INFO: renamed from: h */
    public final Object m9823h(Continuation continuation) {
        Object objM9816b;
        return (m9821f() && (objM9816b = m9816b(this, ModalBottomSheetValue.HalfExpanded, 0.0f, continuation, 2, null)) == IntrinsicsKt.m151432f()) ? objM9816b : Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    public final Object m9824i(Continuation continuation) {
        Object objM9816b = m9816b(this, ModalBottomSheetValue.Hidden, 0.0f, continuation, 2, null);
        return objM9816b == IntrinsicsKt.m151432f() ? objM9816b : Unit.f175455a;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsSkipHalfExpanded() {
        return this.isSkipHalfExpanded;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9826k() {
        return this.anchoredDraggableState.m9090s() != ModalBottomSheetValue.Hidden;
    }
}
