package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010 \n\u0002\b\t\u001a\\\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a¶\u0001\u0010\"\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0001*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u001728\b\u0002\u0010\u001d\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0000ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a+\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040&2\u0006\u0010$\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0002¢\u0006\u0004\b'\u0010(\u001aW\u0010+\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040%2\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010*\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b-\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "initialValue", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "Landroidx/constraintlayout/compose/carousel/CarouselSwipeableState;", "h", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/constraintlayout/compose/carousel/CarouselSwipeableState;", "Landroidx/compose/ui/Modifier;", "state", "", "anchors", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Lkotlin/Function2;", "from", "to", "Landroidx/constraintlayout/compose/carousel/ThresholdConfig;", "thresholds", "Landroidx/constraintlayout/compose/carousel/ResistanceConfig;", "resistance", "Landroidx/compose/ui/unit/Dp;", "velocityThreshold", "c", "(Landroidx/compose/ui/Modifier;Landroidx/constraintlayout/compose/carousel/CarouselSwipeableState;Ljava/util/Map;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/constraintlayout/compose/carousel/ResistanceConfig;F)Landroidx/compose/ui/Modifier;", "offset", "", "", "f", "(FLjava/util/Set;)Ljava/util/List;", "lastValue", "velocity", "e", "(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F", "g", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;", "constraintlayout-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CarouselSwipeableKt {
    /* JADX INFO: renamed from: c */
    public static final Modifier m24290c(Modifier modifier, final CarouselSwipeableState carouselSwipeableState, final Map map, final Orientation orientation, final boolean z2, final boolean z3, final MutableInteractionSource mutableInteractionSource, final Function2 function2, final ResistanceConfig resistanceConfig, final float f3) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$carouselSwipeable-pPrIpRY$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m24302b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("swipeable");
                inspectorInfo.getProperties().m21411c("state", carouselSwipeableState);
                inspectorInfo.getProperties().m21411c("anchors", map);
                inspectorInfo.getProperties().m21411c("orientation", orientation);
                inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(z2));
                inspectorInfo.getProperties().m21411c("reverseDirection", Boolean.valueOf(z3));
                inspectorInfo.getProperties().m21411c("interactionSource", mutableInteractionSource);
                inspectorInfo.getProperties().m21411c("thresholds", function2);
                inspectorInfo.getProperties().m21411c("resistance", resistanceConfig);
                inspectorInfo.getProperties().m21411c("velocityThreshold", C1840Dp.m23551d(f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m24302b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$carouselSwipeable$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m24299b(Modifier modifier2, Composer composer, int i3) {
                composer.mo14936q(1858597191);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1858597191, i3, -1, "androidx.constraintlayout.compose.carousel.carouselSwipeable.<anonymous> (CarouselSwipeable.kt:567)");
                }
                if (map.isEmpty()) {
                    throw new IllegalArgumentException("You must have at least one anchor.");
                }
                if (CollectionsKt.m151130l0(map.values()).size() != map.size()) {
                    throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.");
                }
                Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
                carouselSwipeableState.m24327l(map);
                Map map2 = map;
                CarouselSwipeableState carouselSwipeableState2 = carouselSwipeableState;
                boolean zMo14935p = composer.mo14935p(carouselSwipeableState) | composer.mo14911N(map) | composer.mo14935p(resistanceConfig) | composer.mo14935p(function2) | composer.mo14935p(density) | composer.mo14939t(f3);
                CarouselSwipeableState carouselSwipeableState3 = carouselSwipeableState;
                Map map3 = map;
                ResistanceConfig resistanceConfig2 = resistanceConfig;
                Function2 function3 = function2;
                float f4 = f3;
                Object objMo14909L = composer.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    Object carouselSwipeableKt$carouselSwipeable$3$3$1 = new CarouselSwipeableKt$carouselSwipeable$3$3$1(carouselSwipeableState3, map3, resistanceConfig2, density, function3, f4, null);
                    composer.mo14902E(carouselSwipeableKt$carouselSwipeable$3$3$1);
                    objMo14909L = carouselSwipeableKt$carouselSwipeable$3$3$1;
                }
                EffectsKt.m15219d(map2, carouselSwipeableState2, (Function2) objMo14909L, composer, 0);
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean zM24339x = carouselSwipeableState.m24339x();
                DraggableState draggableState = carouselSwipeableState.getDraggableState();
                Orientation orientation2 = orientation;
                boolean z4 = z2;
                MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                boolean zMo14935p2 = composer.mo14935p(carouselSwipeableState);
                CarouselSwipeableState carouselSwipeableState4 = carouselSwipeableState;
                Object objMo14909L2 = composer.mo14909L();
                if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new CarouselSwipeableKt$carouselSwipeable$3$4$1(carouselSwipeableState4, null);
                    composer.mo14902E(objMo14909L2);
                }
                Modifier modifierM4678g = DraggableKt.m4678g(companion, draggableState, orientation2, (32 & 4) != 0 ? true : z4, (32 & 8) != 0 ? null : mutableInteractionSource2, (32 & 16) != 0 ? false : zM24339x, (32 & 32) != 0 ? DraggableKt.f6700a : null, (32 & 64) != 0 ? DraggableKt.f6701b : (Function3) objMo14909L2, (32 & 128) != 0 ? false : z3);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM4678g;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m24299b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if (r3 < ((java.lang.Number) r6.invoke(java.lang.Float.valueOf(r0), java.lang.Float.valueOf(r5))).floatValue()) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
    
        if (r3 > ((java.lang.Number) r6.invoke(java.lang.Float.valueOf(r5), java.lang.Float.valueOf(r0))).floatValue()) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return r0;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float m24292e(float f3, float f4, Set set, Function2 function2, float f5, float f6) {
        List listM24293f = m24293f(f3, set);
        int size = listM24293f.size();
        if (size == 0) {
            return f4;
        }
        if (size == 1) {
            return ((Number) listM24293f.get(0)).floatValue();
        }
        float fFloatValue = ((Number) listM24293f.get(0)).floatValue();
        float fFloatValue2 = ((Number) listM24293f.get(1)).floatValue();
        if (f4 <= f3) {
            if (f5 >= f6) {
                return fFloatValue2;
            }
        } else if (f5 <= (-f6)) {
            return fFloatValue;
        }
    }

    /* JADX INFO: renamed from: f */
    private static final List m24293f(float f3, Set set) {
        Object obj;
        Set set2 = set;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : set2) {
            if (((Number) obj2).floatValue() <= ((double) f3) + 0.001d) {
                arrayList.add(obj2);
            }
        }
        Object obj3 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            float fFloatValue = ((Number) obj).floatValue();
            int iP = CollectionsKt.m151044p(arrayList);
            if (1 <= iP) {
                int i3 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i3);
                    float fFloatValue2 = ((Number) obj4).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                        obj = obj4;
                        fFloatValue = fFloatValue2;
                    }
                    if (i3 == iP) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            obj = null;
        }
        Float f4 = (Float) obj;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj5 : set2) {
            if (((Number) obj5).floatValue() >= ((double) f3) - 0.001d) {
                arrayList2.add(obj5);
            }
        }
        if (!arrayList2.isEmpty()) {
            Object obj6 = arrayList2.get(0);
            float fFloatValue3 = ((Number) obj6).floatValue();
            int iP2 = CollectionsKt.m151044p(arrayList2);
            if (1 <= iP2) {
                int i4 = 1;
                while (true) {
                    Object obj7 = arrayList2.get(i4);
                    float fFloatValue4 = ((Number) obj7).floatValue();
                    if (Float.compare(fFloatValue3, fFloatValue4) > 0) {
                        obj6 = obj7;
                        fFloatValue3 = fFloatValue4;
                    }
                    if (i4 == iP2) {
                        break;
                    }
                    i4++;
                }
            }
            obj3 = obj6;
        }
        Float f5 = (Float) obj3;
        if (f4 == null) {
            return CollectionsKt.m151046r(f5);
        }
        if (f5 != null && !Intrinsics.m151738d(f4, f5)) {
            return CollectionsKt.m151045q(f4, f5);
        }
        return CollectionsKt.m151033e(f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Float m24294g(Map map, Object obj) {
        Object next;
        Iterator it = map.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((Map.Entry) next).getValue(), obj));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (Float) entry.getKey();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final CarouselSwipeableState m24295h(final Object obj, final AnimationSpec animationSpec, final Function1 function1, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            animationSpec = SwipeableDefaults.f31783a.m24358a();
        }
        if ((i4 & 4) != 0) {
            function1 = new Function1<Object, Boolean>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$rememberCarouselSwipeableState$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object obj2) {
                    return Boolean.TRUE;
                }
            };
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1633385233, i3, -1, "androidx.constraintlayout.compose.carousel.rememberCarouselSwipeableState (CarouselSwipeable.kt:451)");
        }
        Object[] objArr = new Object[0];
        Saver saverM24343a = CarouselSwipeableState.INSTANCE.m24343a(animationSpec, function1);
        boolean zMo14911N = ((((i3 & 14) ^ 6) > 4 && composer.mo14911N(obj)) || (i3 & 6) == 4) | composer.mo14911N(animationSpec) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(function1)) || (i3 & 384) == 256);
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<CarouselSwipeableState<Object>>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$rememberCarouselSwipeableState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final CarouselSwipeableState invoke() {
                    return new CarouselSwipeableState(obj, animationSpec, function1);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        CarouselSwipeableState carouselSwipeableState = (CarouselSwipeableState) RememberSaveableKt.m16555e(objArr, saverM24343a, null, (Function0) objMo14909L, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return carouselSwipeableState;
    }
}
