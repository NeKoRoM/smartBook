package com.kursx.smartbook.home_new;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/home_new/FirstDayTrialWidgetHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onClickClose", "onClickOpen", "onClickMore", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "description", "l", "(Ljava/lang/String;)V", "Lcom/kursx/smartbook/home_new/FirstDayTrialWidgetView;", "Lcom/kursx/smartbook/home_new/FirstDayTrialWidgetView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "home_new_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FirstDayTrialWidgetHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final FirstDayTrialWidgetView view;

    /* JADX WARN: Illegal instructions before constructor call */
    public FirstDayTrialWidgetHolder(ViewGroup parent, final Function1 onClickClose, final Function1 onClickOpen, final Function1 onClickMore) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onClickClose, "onClickClose");
        Intrinsics.m151744j(onClickOpen, "onClickOpen");
        Intrinsics.m151744j(onClickMore, "onClickMore");
        Context context = parent.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        super(new FirstDayTrialWidgetView(context, null, 0, 6, null));
        View view = this.itemView;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.kursx.smartbook.home_new.FirstDayTrialWidgetView");
        FirstDayTrialWidgetView firstDayTrialWidgetView = (FirstDayTrialWidgetView) view;
        this.view = firstDayTrialWidgetView;
        firstDayTrialWidgetView.setOnClickClose(new Function0() { // from class: com.kursx.smartbook.home_new.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FirstDayTrialWidgetHolder.m103565i(this.f110487b, onClickClose);
            }
        });
        firstDayTrialWidgetView.setOnClickOpen(new Function0() { // from class: com.kursx.smartbook.home_new.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FirstDayTrialWidgetHolder.m103566j(this.f110489b, onClickOpen);
            }
        });
        firstDayTrialWidgetView.setOnClickMore(new Function0() { // from class: com.kursx.smartbook.home_new.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FirstDayTrialWidgetHolder.m103567k(this.f110491b, onClickMore);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m103565i(FirstDayTrialWidgetHolder firstDayTrialWidgetHolder, Function1 function1) {
        Integer numValueOf = Integer.valueOf(firstDayTrialWidgetHolder.getAdapterPosition());
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return Unit.f175455a;
        }
        function1.invoke(numValueOf);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m103566j(FirstDayTrialWidgetHolder firstDayTrialWidgetHolder, Function1 function1) {
        Integer numValueOf = Integer.valueOf(firstDayTrialWidgetHolder.getAdapterPosition());
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return Unit.f175455a;
        }
        function1.invoke(numValueOf);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m103567k(FirstDayTrialWidgetHolder firstDayTrialWidgetHolder, Function1 function1) {
        Integer numValueOf = Integer.valueOf(firstDayTrialWidgetHolder.getAdapterPosition());
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return Unit.f175455a;
        }
        function1.invoke(numValueOf);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: l */
    public final void m103568l(String description) {
        if (description == null || description.length() == 0) {
            return;
        }
        this.view.setDescription(description);
    }
}
