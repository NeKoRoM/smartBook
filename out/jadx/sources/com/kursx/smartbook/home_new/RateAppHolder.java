package com.kursx.smartbook.home_new;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/home_new/RateAppHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function2;", "", "", "onClickStar", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function2;)V", "Lcom/kursx/smartbook/home_new/RateAppView;", "l", "Lcom/kursx/smartbook/home_new/RateAppView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "home_new_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RateAppHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RateAppView view;

    /* JADX WARN: Illegal instructions before constructor call */
    public RateAppHolder(ViewGroup parent, final Function2 onClickStar) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onClickStar, "onClickStar");
        Context context = parent.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        super(new RateAppView(context, null, 0, 6, null));
        View view = this.itemView;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.kursx.smartbook.home_new.RateAppView");
        RateAppView rateAppView = (RateAppView) view;
        this.view = rateAppView;
        rateAppView.setOnClickRate(new Function1() { // from class: com.kursx.smartbook.home_new.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RateAppHolder.m103576g(this.f110500b, onClickStar, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m103576g(RateAppHolder rateAppHolder, Function2 function2, int i3) {
        Integer numValueOf = Integer.valueOf(rateAppHolder.getAdapterPosition());
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return Unit.f175455a;
        }
        function2.invoke(numValueOf, Integer.valueOf(i3));
        return Unit.f175455a;
    }
}
