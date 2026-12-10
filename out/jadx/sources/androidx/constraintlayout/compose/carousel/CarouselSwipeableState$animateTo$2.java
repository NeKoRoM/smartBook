package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.core.AnimationSpec;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "anchors", "", "a", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class CarouselSwipeableState$animateTo$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Object f31741b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ CarouselSwipeableState f31742c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ AnimationSpec f31743d;

    CarouselSwipeableState$animateTo$2(Object obj, CarouselSwipeableState carouselSwipeableState, AnimationSpec animationSpec) {
        this.f31741b = obj;
        this.f31742c = carouselSwipeableState;
        this.f31743d = animationSpec;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Map map, Continuation continuation) throws Throwable {
        CarouselSwipeableState$animateTo$2$emit$1 carouselSwipeableState$animateTo$2$emit$1;
        CarouselSwipeableState$animateTo$2<T> carouselSwipeableState$animateTo$2;
        float fMo15227c;
        LinkedHashMap linkedHashMap;
        Object objV0;
        float fMo15227c2;
        LinkedHashMap linkedHashMap2;
        Object objV1;
        if (continuation instanceof CarouselSwipeableState$animateTo$2$emit$1) {
            carouselSwipeableState$animateTo$2$emit$1 = (CarouselSwipeableState$animateTo$2$emit$1) continuation;
            int i3 = carouselSwipeableState$animateTo$2$emit$1.f31748p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                carouselSwipeableState$animateTo$2$emit$1.f31748p = i3 - Integer.MIN_VALUE;
            } else {
                carouselSwipeableState$animateTo$2$emit$1 = new CarouselSwipeableState$animateTo$2$emit$1(this, continuation);
            }
        } else {
            carouselSwipeableState$animateTo$2$emit$1 = new CarouselSwipeableState$animateTo$2$emit$1(this, continuation);
        }
        Object obj = carouselSwipeableState$animateTo$2$emit$1.f31746n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = carouselSwipeableState$animateTo$2$emit$1.f31748p;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) carouselSwipeableState$animateTo$2$emit$1.f31745m;
            carouselSwipeableState$animateTo$2 = (CarouselSwipeableState$animateTo$2) carouselSwipeableState$animateTo$2$emit$1.f31744l;
            try {
                ResultKt.m150695b(obj);
                fMo15227c2 = carouselSwipeableState$animateTo$2.f31742c.absoluteOffset.mo15227c();
                linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (Math.abs(((Number) entry.getKey()).floatValue() - fMo15227c2) < 0.5f) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                objV1 = CollectionsKt.m151150v0(linkedHashMap2.values());
                if (objV1 == null) {
                    objV1 = carouselSwipeableState$animateTo$2.f31742c.m24331p();
                }
                carouselSwipeableState$animateTo$2.f31742c.m24308D(objV1);
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                fMo15227c = carouselSwipeableState$animateTo$2.f31742c.absoluteOffset.mo15227c();
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry2 : map.entrySet()) {
                    if (Math.abs(((Number) entry2.getKey()).floatValue() - fMo15227c) < 0.5f) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                objV0 = CollectionsKt.m151150v0(linkedHashMap.values());
                if (objV0 == null) {
                    objV0 = carouselSwipeableState$animateTo$2.f31742c.m24331p();
                }
                carouselSwipeableState$animateTo$2.f31742c.m24308D(objV0);
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        try {
            Float fM24294g = CarouselSwipeableKt.m24294g(map, this.f31741b);
            if (fM24294g == null) {
                throw new IllegalArgumentException("The target value must have an associated anchor.");
            }
            CarouselSwipeableState carouselSwipeableState = this.f31742c;
            float fFloatValue = fM24294g.floatValue();
            AnimationSpec animationSpec = this.f31743d;
            carouselSwipeableState$animateTo$2$emit$1.f31744l = this;
            carouselSwipeableState$animateTo$2$emit$1.f31745m = map;
            carouselSwipeableState$animateTo$2$emit$1.f31748p = 1;
            if (carouselSwipeableState.m24318i(fFloatValue, animationSpec, carouselSwipeableState$animateTo$2$emit$1) == objF) {
                return objF;
            }
            carouselSwipeableState$animateTo$2 = this;
            fMo15227c2 = carouselSwipeableState$animateTo$2.f31742c.absoluteOffset.mo15227c();
            linkedHashMap2 = new LinkedHashMap();
            while (r7.hasNext()) {
                if (Math.abs(((Number) entry.getKey()).floatValue() - fMo15227c2) < 0.5f) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            objV1 = CollectionsKt.m151150v0(linkedHashMap2.values());
            if (objV1 == null) {
                objV1 = carouselSwipeableState$animateTo$2.f31742c.m24331p();
            }
            carouselSwipeableState$animateTo$2.f31742c.m24308D(objV1);
            return Unit.f175455a;
        } catch (Throwable th2) {
            th = th2;
            carouselSwipeableState$animateTo$2 = this;
            fMo15227c = carouselSwipeableState$animateTo$2.f31742c.absoluteOffset.mo15227c();
            linkedHashMap = new LinkedHashMap();
            while (r7.hasNext()) {
                if (Math.abs(((Number) entry2.getKey()).floatValue() - fMo15227c) < 0.5f) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            objV0 = CollectionsKt.m151150v0(linkedHashMap.values());
            if (objV0 == null) {
                objV0 = carouselSwipeableState$animateTo$2.f31742c.m24331p();
            }
            carouselSwipeableState$animateTo$2.f31742c.m24308D(objV0);
            throw th;
        }
    }
}
