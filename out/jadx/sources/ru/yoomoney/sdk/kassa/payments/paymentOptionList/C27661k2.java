package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.p472ui.swipe.SwipeItem;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.k2 */
/* JADX INFO: loaded from: classes9.dex */
public final class C27661k2 extends RecyclerView.ViewHolder implements SwipeItem.Presenter {

    /* JADX INFO: renamed from: l */
    public final C27698u f193625l;

    /* JADX INFO: renamed from: m */
    public boolean f193626m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27661k2(C27698u view) {
        super(view);
        Intrinsics.m151744j(view, "view");
        this.f193625l = view;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.ui.swipe.SwipeItem.Presenter
    public final View getContentContainer() {
        return this.f193625l.getContentContainer();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.ui.swipe.SwipeItem.Presenter
    public final View getSwipeMenuContainer() {
        return this.f193625l.getSwipeMenuContainer();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.ui.swipe.SwipeItem.Presenter
    public final boolean isSwipeAvailable() {
        return this.f193626m;
    }
}
