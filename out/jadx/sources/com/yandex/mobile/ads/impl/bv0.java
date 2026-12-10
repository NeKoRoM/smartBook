package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yandex.div.core.images.LoadReference;
import com.yandex.mobile.ads.C21220R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class bv0 extends AbstractC22656vv<AbstractC22526tv.g> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22781xu f150650a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Function1<AbstractC22526tv.g, Unit> f150651b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Function1<String, Unit> f150652c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private LoadReference f150653d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final LinearLayout f150654e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ImageView f150655f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final TextView f150656g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final ImageView f150657h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final TextView f150658i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final TextView f150659j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final ImageView f150660k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bv0(@NotNull View itemView, @NotNull C22781xu imageLoader, @NotNull Function1<? super AbstractC22526tv.g, Unit> onNetworkClick, @NotNull Function1<? super String, Unit> onWaringButtonClick) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(onNetworkClick, "onNetworkClick");
        Intrinsics.m151744j(onWaringButtonClick, "onWaringButtonClick");
        this.f150650a = imageLoader;
        this.f150651b = onNetworkClick;
        this.f150652c = onWaringButtonClick;
        View viewFindViewById = itemView.findViewById(C21220R.id.item_mediation_adapter);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.f150654e = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(C21220R.id.item_logo);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.f150655f = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(C21220R.id.item_name);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.f150656g = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(C21220R.id.navigation_icon);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        this.f150657h = (ImageView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(C21220R.id.item_info_first);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        this.f150658i = (TextView) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(C21220R.id.item_info_second);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(...)");
        this.f150659j = (TextView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(C21220R.id.item_warning_button);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(...)");
        this.f150660k = (ImageView) viewFindViewById7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134627a(bv0 this$0, AbstractC22526tv.g unit, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(unit, "$unit");
        this$0.f150652c.invoke(unit.m141215j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m134628b(bv0 this$0, AbstractC22526tv.g unit, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(unit, "$unit");
        this$0.f150651b.invoke(unit);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22656vv
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo134632a(@NotNull final AbstractC22526tv.g unit) {
        Intrinsics.m151744j(unit, "unit");
        Context context = this.itemView.getContext();
        this.f150656g.setText(unit.m141211f());
        C22147nv c22147nvM141208c = unit.m141208c();
        if (c22147nvM141208c != null) {
            this.f150658i.setVisibility(0);
            this.f150658i.setText(c22147nvM141208c.m139243d());
            this.f150658i.setTextAppearance(context, c22147nvM141208c.m139242c());
            TextView textView = this.f150658i;
            Context context2 = this.itemView.getContext();
            Intrinsics.m151743i(context2, "getContext(...)");
            textView.setTextColor(C22370rf.m140298a(context2, c22147nvM141208c.m139240a()));
            TextView textView2 = this.f150658i;
            Integer numM139241b = c22147nvM141208c.m139241b();
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, numM139241b != null ? numM139241b.intValue() : 0, 0);
        } else {
            this.f150658i.setVisibility(8);
        }
        C22021lu c22021luM141209d = unit.m141209d();
        this.f150659j.setText(c22021luM141209d.m138655c());
        this.f150659j.setTextAppearance(context, c22021luM141209d.m138654b());
        TextView textView3 = this.f150659j;
        Context context3 = this.itemView.getContext();
        Intrinsics.m151743i(context3, "getContext(...)");
        textView3.setTextColor(C22370rf.m140298a(context3, c22021luM141209d.m138653a()));
        LinearLayout linearLayout = this.f150654e;
        String strM141215j = unit.m141215j();
        linearLayout.setClickable(((strM141215j == null || StringsKt.m158041n0(strM141215j)) && unit.m141212g() == null) ? false : true);
        String strM141215j2 = unit.m141215j();
        if (strM141215j2 == null || StringsKt.m158041n0(strM141215j2)) {
            this.f150660k.setVisibility(8);
        } else {
            this.f150660k.setVisibility(0);
            this.f150654e.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.si2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    bv0.m134627a(this.f158374b, unit, view);
                }
            });
        }
        this.f150655f.setImageResource(0);
        LoadReference loadReference = this.f150653d;
        if (loadReference != null) {
            loadReference.cancel();
        }
        C22781xu c22781xu = this.f150650a;
        String strM141210e = unit.m141210e();
        if (strM141210e == null) {
            strM141210e = "";
        }
        this.f150653d = c22781xu.m142831a(strM141210e, this.f150655f);
        if (unit.m141212g() == null) {
            this.f150657h.setVisibility(8);
        } else {
            this.f150657h.setVisibility(0);
            this.f150654e.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.ti2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    bv0.m134628b(this.f158805b, unit, view);
                }
            });
        }
    }
}
