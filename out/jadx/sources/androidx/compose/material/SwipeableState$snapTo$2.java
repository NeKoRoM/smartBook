package androidx.compose.material;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "anchors", "", "a", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SwipeableState$snapTo$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Object f14704b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ SwipeableState f14705c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Map map, Continuation continuation) {
        SwipeableState$snapTo$2$emit$1 swipeableState$snapTo$2$emit$1;
        SwipeableState$snapTo$2<T> swipeableState$snapTo$2;
        if (continuation instanceof SwipeableState$snapTo$2$emit$1) {
            swipeableState$snapTo$2$emit$1 = (SwipeableState$snapTo$2$emit$1) continuation;
            int i3 = swipeableState$snapTo$2$emit$1.f14709o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                swipeableState$snapTo$2$emit$1.f14709o = i3 - Integer.MIN_VALUE;
            } else {
                swipeableState$snapTo$2$emit$1 = new SwipeableState$snapTo$2$emit$1(this, continuation);
            }
        } else {
            swipeableState$snapTo$2$emit$1 = new SwipeableState$snapTo$2$emit$1(this, continuation);
        }
        Object obj = swipeableState$snapTo$2$emit$1.f14707m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = swipeableState$snapTo$2$emit$1.f14709o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Float fM10214e = SwipeableKt.m10214e(map, this.f14704b);
            if (fM10214e == null) {
                throw new IllegalArgumentException("The target value must have an associated anchor.");
            }
            SwipeableState swipeableState = this.f14705c;
            float fFloatValue = fM10214e.floatValue();
            swipeableState$snapTo$2$emit$1.f14706l = this;
            swipeableState$snapTo$2$emit$1.f14709o = 1;
            if (swipeableState.m10230H(fFloatValue, swipeableState$snapTo$2$emit$1) == objF) {
                return objF;
            }
            swipeableState$snapTo$2 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            swipeableState$snapTo$2 = (SwipeableState$snapTo$2) swipeableState$snapTo$2$emit$1.f14706l;
            ResultKt.m150695b(obj);
        }
        swipeableState$snapTo$2.f14705c.m10229D(swipeableState$snapTo$2.f14704b);
        return Unit.f175455a;
    }
}
