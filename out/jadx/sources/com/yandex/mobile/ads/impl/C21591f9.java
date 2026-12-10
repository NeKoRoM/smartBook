package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f9 */
/* JADX INFO: loaded from: classes.dex */
public final class C21591f9 extends AbstractC22656vv<AbstractC22526tv.a> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Function1<String, Unit> f152322a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final TextView f152323b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final TextView f152324c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final TextView f152325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21591f9(@NotNull Function1 onAdUnitClick, @NotNull View itemView) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
        Intrinsics.m151744j(onAdUnitClick, "onAdUnitClick");
        this.f152322a = onAdUnitClick;
        View viewFindViewById = itemView.findViewById(C21220R.id.item_name);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.f152323b = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(C21220R.id.item_ad_unit_format);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.f152324c = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(C21220R.id.item_ad_unit_id);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.f152325d = (TextView) viewFindViewById3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m136118a(C21591f9 this$0, AbstractC22526tv.a unit, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(unit, "$unit");
        this$0.f152322a.invoke(unit.m141198b());
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22656vv
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo134632a(@NotNull final AbstractC22526tv.a unit) {
        Intrinsics.m151744j(unit, "unit");
        this.f152323b.setText(unit.m141199c());
        this.f152324c.setText(unit.m141197a());
        this.f152325d.setText(unit.m141198b());
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.hk2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C21591f9.m136118a(this.f153241b, unit, view);
            }
        });
    }
}
