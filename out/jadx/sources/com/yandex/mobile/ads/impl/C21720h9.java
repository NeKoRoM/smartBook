package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h9 */
/* JADX INFO: loaded from: classes14.dex */
public final class C21720h9 extends AbstractC22656vv<AbstractC22526tv.b> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Function0<Unit> f153110a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final TextView f153111b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21720h9(@NotNull View itemView, @NotNull Function0<Unit> onAdUnitsClick) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
        Intrinsics.m151744j(onAdUnitsClick, "onAdUnitsClick");
        this.f153110a = onAdUnitsClick;
        View viewFindViewById = itemView.findViewById(C21220R.id.item_text);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.f153111b = (TextView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m136919a(C21720h9 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.f153110a.invoke();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22656vv
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo134632a(@NotNull AbstractC22526tv.b unit) {
        Intrinsics.m151744j(unit, "unit");
        this.f153111b.setText(this.itemView.getContext().getString(C21220R.string.ad_units));
        this.f153111b.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.al2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C21720h9.m136919a(this.f149989b, view);
            }
        });
    }
}
