package androidx.constraintlayout.compose;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0090\u0001\u0010\u001a\u001a\u00020\u000e*\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001026\u0010\u0019\u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000e0\u0013H\u0082@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", C14170v8.h.f104159W, "Landroidx/compose/runtime/MutableFloatState;", "motionProgress", "Landroidx/constraintlayout/compose/MotionMeasurer;", "measurer", "c", "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;Landroidx/compose/runtime/MutableFloatState;Landroidx/constraintlayout/compose/MotionMeasurer;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "", "onAcceptFirstDown", "", "onDragStart", "Lkotlin/Function0;", "onDragEnd", "onDragCancel", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Lkotlin/ParameterName;", "name", "change", "dragAmount", "onDrag", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "constraintlayout-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MotionDragHandlerKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Object m24166b(PointerInputScope pointerInputScope, Function1 function1, Function1 function2, Function0 function0, Function0 function3, Function2 function4, Continuation continuation) {
        Object objM4700d = ForEachGestureKt.m4700d(pointerInputScope, new MotionDragHandlerKt$detectDragGesturesWhenNeeded$2(function1, function2, function4, function3, function0, null), continuation);
        return objM4700d == IntrinsicsKt.m151432f() ? objM4700d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public static final Modifier m24167c(Modifier modifier, final Object obj, final MutableFloatState mutableFloatState, final MotionMeasurer motionMeasurer) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m24171b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("motionPointerInput");
                inspectorInfo.getProperties().m21411c(C14170v8.h.f104159W, obj);
                inspectorInfo.getProperties().m21411c("motionProgress", mutableFloatState);
                inspectorInfo.getProperties().m21411c("measurer", motionMeasurer);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m24171b((InspectorInfo) obj2);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m24172b(Modifier modifier2, Composer composer, int i3) {
                composer.mo14936q(146198586);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(146198586, i3, -1, "androidx.constraintlayout.compose.motionPointerInput.<anonymous> (MotionDragHandler.kt:61)");
                }
                if (!motionMeasurer.getTransition().m24989E()) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer.mo14933n();
                    return modifier2;
                }
                boolean zMo14935p = composer.mo14935p(obj);
                MotionMeasurer motionMeasurer2 = motionMeasurer;
                MutableFloatState mutableFloatState2 = mutableFloatState;
                Object objMo14909L = composer.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new TransitionHandler(motionMeasurer2, mutableFloatState2);
                    composer.mo14902E(objMo14909L);
                }
                TransitionHandler transitionHandler = (TransitionHandler) objMo14909L;
                boolean zMo14935p2 = composer.mo14935p(obj);
                Object objMo14909L2 = composer.mo14909L();
                if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = ChannelKt.m158891b(-1, null, null, 6, null);
                    composer.mo14902E(objMo14909L2);
                }
                Channel channel = (Channel) objMo14909L2;
                Object obj2 = obj;
                boolean zMo14911N = composer.mo14911N(transitionHandler) | composer.mo14911N(channel);
                Object objMo14909L3 = composer.mo14909L();
                if (zMo14911N || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = new MotionDragHandlerKt$motionPointerInput$2$1$1(transitionHandler, channel, null);
                    composer.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(obj2, (Function2) objMo14909L3, composer, 0);
                Object obj3 = obj;
                boolean zMo14911N2 = composer.mo14911N(transitionHandler) | composer.mo14911N(channel);
                Object objMo14909L4 = composer.mo14909L();
                if (zMo14911N2 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                    objMo14909L4 = new MotionDragHandlerKt$motionPointerInput$2$2$1(transitionHandler, channel, null);
                    composer.mo14902E(objMo14909L4);
                }
                Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(modifier2, obj3, (Function2) objMo14909L4);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM19501d;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                return m24172b((Modifier) obj2, (Composer) obj3, ((Number) obj4).intValue());
            }
        });
    }
}
