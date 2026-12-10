package androidx.compose.material3.carousel;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AbstractC0651d;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000f¢\u0006\u0002\b\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R.\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010(¨\u0006,"}, m150671d2 = {"Landroidx/compose/material3/carousel/CarouselState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "", "currentItem", "", "currentItemOffsetFraction", "Lkotlin/Function0;", "itemCount", "<init>", "(IFLkotlin/jvm/functions/Function0;)V", "delta", "a", "(F)F", "Landroidx/compose/foundation/MutatePriority;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/MutableState;", "f", "()Landroidx/compose/runtime/MutableState;", "setItemCountState", "(Landroidx/compose/runtime/MutableState;)V", "itemCountState", "Landroidx/compose/foundation/pager/PagerState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/pager/PagerState;", "g", "()Landroidx/compose/foundation/pager/PagerState;", "setPagerState$material3_release", "(Landroidx/compose/foundation/pager/PagerState;)V", "pagerState", "", "()Z", "isScrollInProgress", "c", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CarouselState implements ScrollableState {

    /* JADX INFO: renamed from: d */
    public static final int f22069d = 8;

    /* JADX INFO: renamed from: e */
    private static final Saver f22070e = ListSaverKt.m16547a(new Function2<SaverScope, CarouselState, List<? extends Object>>() { // from class: androidx.compose.material3.carousel.CarouselState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(SaverScope saverScope, CarouselState carouselState) {
            return CollectionsKt.m151045q(Integer.valueOf(carouselState.getPagerState().m6772u()), Float.valueOf(carouselState.getPagerState().m6773v()), Integer.valueOf(carouselState.getPagerState().mo6622E()));
        }
    }, new Function1<List, CarouselState>() { // from class: androidx.compose.material3.carousel.CarouselState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CarouselState invoke(final List list) {
            Object obj = list.get(0);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new CarouselState(iIntValue, ((Float) obj2).floatValue(), new Function0<Integer>() { // from class: androidx.compose.material3.carousel.CarouselState$Companion$Saver$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Integer invoke() {
                    Object obj3 = list.get(2);
                    Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.Int");
                    return (Integer) obj3;
                }
            });
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MutableState itemCountState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private PagerState pagerState;

    public CarouselState(int i3, float f3, Function0 function0) {
        MutableState mutableStateM15856e = SnapshotStateKt__SnapshotStateKt.m15856e(function0, null, 2, null);
        this.itemCountState = mutableStateM15856e;
        this.pagerState = PagerStateKt.m6783a(i3, f3, (Function0) mutableStateM15856e.getValue());
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: a */
    public float mo4231a(float delta) {
        return this.pagerState.mo4231a(delta);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: b */
    public boolean mo4232b() {
        return this.pagerState.mo4232b();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: c */
    public /* synthetic */ boolean mo4233c() {
        return AbstractC0651d.m4879b(this);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: d */
    public /* synthetic */ boolean mo4234d() {
        return AbstractC0651d.m4878a(this);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: e */
    public Object mo4235e(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objMo4235e = this.pagerState.mo4235e(mutatePriority, function2, continuation);
        return objMo4235e == IntrinsicsKt.m151432f() ? objMo4235e : Unit.f175455a;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final MutableState getItemCountState() {
        return this.itemCountState;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final PagerState getPagerState() {
        return this.pagerState;
    }
}
