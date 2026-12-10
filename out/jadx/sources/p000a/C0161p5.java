package p000a;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p000a.C0161p5;
import spay.sdk.view.CardLogoCompositeView;
import spay.sdk.view.InterfaceC27909b;

/* JADX INFO: renamed from: a.p5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0161p5 extends AbstractC0102j6<C0217v1> {

    /* JADX INFO: renamed from: m */
    public final C0040d5 f897m;

    /* JADX INFO: renamed from: n */
    public final Function1 f898n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0161p5(C0040d5 viewBinding, C0130m4.a cardPositionListener) {
        super(viewBinding);
        Intrinsics.m151744j(viewBinding, "viewBinding");
        Intrinsics.m151744j(cardPositionListener, "cardPositionListener");
        this.f897m = viewBinding;
        this.f898n = cardPositionListener;
    }

    /* JADX INFO: renamed from: g */
    public static final void m130g(C0161p5 this$0, C0217v1 item, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(item, "$item");
        this$0.f898n.invoke(item);
    }

    @Override // p000a.AbstractC0102j6
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void mo106f(final C0217v1 item) {
        Intrinsics.m151744j(item, "item");
        C0040d5 c0040d5 = this.f897m;
        CardView cardView = c0040d5.f300d;
        Resources resources = this.f568l.getRoot().getResources();
        Intrinsics.m151743i(resources, "itemViewBinding.root.resources");
        cardView.setCardBackgroundColor(ResourcesCompat.m27011d(resources, item.f1162a, null));
        c0040d5.f301e.setImageResource(item.f1163b);
        c0040d5.f302f.setText(StringsKt.m158044o1(item.f1164c).toString());
        AppCompatTextView appCompatTextView = c0040d5.f303g;
        InterfaceC0153o7.a aVar = item.f1166e;
        Context context = this.f568l.getRoot().getContext();
        Intrinsics.m151743i(context, "itemViewBinding.root.context");
        appCompatTextView.setText(C0253y7.m157b(aVar, context));
        CardLogoCompositeView cardLogoCompositeView = c0040d5.f298b;
        InterfaceC27909b.a.m167481a(cardLogoCompositeView, item.f1165d, cardLogoCompositeView.f194732b, cardLogoCompositeView.f194733c, cardLogoCompositeView.f194734d);
        ConstraintLayout constraintLayout = c0040d5.f299c;
        constraintLayout.setClickable(true);
        constraintLayout.setFocusable(true);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: b.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0161p5.m130g(this.f49644b, item, view);
            }
        });
    }
}
