package com.yandex.mobile.ads.impl;

import android.view.View;
import androidx.annotation.LayoutRes;
import com.yandex.mobile.ads.C21220R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h92 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Function1<InterfaceC22211ov, Unit> f153117a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22781xu f153118b;

    /* JADX WARN: Multi-variable type inference failed */
    public h92(@NotNull Function1<? super InterfaceC22211ov, Unit> onAction, @NotNull C22781xu imageLoader) {
        Intrinsics.m151744j(onAction, "onAction");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        this.f153117a = onAction;
        this.f153118b = imageLoader;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC22656vv m136930a(@NotNull View itemView, @LayoutRes int i3) {
        Intrinsics.m151744j(itemView, "itemView");
        if (i3 == C21220R.layout.debug_panel_item_action_button) {
            return new C22800y(b92.f150254b, itemView);
        }
        if (i3 == C21220R.layout.debug_panel_item_switch) {
            return new tw1(itemView, new c92(this));
        }
        if (i3 == C21220R.layout.deubg_panel_item_header) {
            return new mb0(itemView);
        }
        if (i3 == C21220R.layout.deubg_panel_item_key_value) {
            return new im0(itemView);
        }
        if (i3 == C21220R.layout.debug_panel_item_mediation_adapter) {
            return new bv0(itemView, this.f153118b, new d92(this), new e92(this));
        }
        if (i3 == C21220R.layout.debug_panel_item_ad_units) {
            return new C21720h9(itemView, new f92(this));
        }
        return i3 == C21220R.layout.debug_panel_item_ad_unit ? new C21591f9(new g92(this), itemView) : new q00(itemView);
    }
}
