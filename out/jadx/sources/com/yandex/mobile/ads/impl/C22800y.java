package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y */
/* JADX INFO: loaded from: classes4.dex */
public final class C22800y extends AbstractC22656vv<AbstractC22526tv.c> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Function1<AbstractC22526tv.c.a, Unit> f161167a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final TextView f161168b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22800y(@NotNull Function1 onButtonClick, @NotNull View itemView) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
        Intrinsics.m151744j(onButtonClick, "onButtonClick");
        this.f161167a = onButtonClick;
        View viewFindViewById = itemView.findViewById(C21220R.id.item_button);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.f161168b = (TextView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142936a(C22800y this$0, AbstractC22526tv.c unit, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(unit, "$unit");
        this$0.f161167a.invoke(unit.m141200a());
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22656vv
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo134632a(@NotNull final AbstractC22526tv.c unit) {
        Intrinsics.m151744j(unit, "unit");
        this.f161168b.setText(unit.m141201b());
        this.f161168b.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.ex2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C22800y.m142936a(this.f152201b, unit, view);
            }
        });
    }
}
