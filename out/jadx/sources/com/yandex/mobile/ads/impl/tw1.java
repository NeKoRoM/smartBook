package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.yandex.mobile.ads.C21220R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class tw1 extends AbstractC22656vv<AbstractC22526tv.h> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Function2<AbstractC22526tv.h.a, Boolean, Unit> f159013a;

    /* JADX INFO: renamed from: b */
    @SuppressLint({"UseSwitchCompatOrMaterialCode"})
    @NotNull
    private final Switch f159014b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tw1(@NotNull View itemView, @NotNull Function2<? super AbstractC22526tv.h.a, ? super Boolean, Unit> onCheckedChange) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
        Intrinsics.m151744j(onCheckedChange, "onCheckedChange");
        this.f159013a = onCheckedChange;
        View viewFindViewById = itemView.findViewById(C21220R.id.item_switch);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.f159014b = (Switch) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141247a(tw1 this$0, AbstractC22526tv.h unit, CompoundButton compoundButton, boolean z2) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(unit, "$unit");
        this$0.f159013a.invoke(unit.m141217b(), Boolean.valueOf(z2));
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22656vv
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo134632a(@NotNull final AbstractC22526tv.h unit) {
        Intrinsics.m151744j(unit, "unit");
        this.f159014b.setOnCheckedChangeListener(null);
        this.f159014b.setText(unit.m141218c());
        this.f159014b.setChecked(unit.m141216a());
        this.f159014b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.yandex.mobile.ads.impl.vt2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                tw1.m141247a(this.f160296a, unit, compoundButton, z2);
            }
        });
    }
}
