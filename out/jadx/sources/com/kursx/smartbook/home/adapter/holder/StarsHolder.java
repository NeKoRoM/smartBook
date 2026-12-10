package com.kursx.smartbook.home.adapter.holder;

import android.view.ViewGroup;
import android.widget.RatingBar;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.holder.StarsHolder;
import com.kursx.smartbook.home.databinding.ItemStarsBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/StarsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function2;", "", "", "onClickStar", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function2;)V", "Lcom/kursx/smartbook/home/databinding/ItemStarsBinding;", "l", "Lcom/kursx/smartbook/home/databinding/ItemStarsBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class StarsHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemStarsBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarsHolder(ViewGroup parent, final Function2 onClickStar) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109781l));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onClickStar, "onClickStar");
        ItemStarsBinding itemStarsBindingM103266a = ItemStarsBinding.m103266a(this.itemView);
        Intrinsics.m151743i(itemStarsBindingM103266a, "bind(...)");
        this.binding = itemStarsBindingM103266a;
        itemStarsBindingM103266a.f110008b.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: n0.w
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public final void onRatingChanged(RatingBar ratingBar, float f3, boolean z2) {
                StarsHolder.m103244g(onClickStar, this, ratingBar, f3, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m103244g(Function2 function2, StarsHolder starsHolder, RatingBar ratingBar, float f3, boolean z2) {
        Integer numM108801v = ViewExtensionsKt.m108801v(starsHolder);
        if (numM108801v != null) {
            function2.invoke(numM108801v, Integer.valueOf((int) f3));
        }
    }
}
