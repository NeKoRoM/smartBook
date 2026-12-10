package com.kursx.smartbook.reader.holder.fb2;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.DisplayManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/fb2/EmptyHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "abTesting", "Lcom/kursx/smartbook/shared/ABTesting;", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/ABTesting;)V", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EmptyHolder extends RecyclerView.ViewHolder {
    public EmptyHolder(ViewGroup parent, ABTesting abTesting) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(abTesting, "abTesting");
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, DisplayManager.f117298a.m108240b(abTesting.m108127j("en"))));
        super(frameLayout);
    }
}
