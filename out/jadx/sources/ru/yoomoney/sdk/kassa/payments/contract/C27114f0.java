package ru.yoomoney.sdk.kassa.payments.contract;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.f0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C27114f0 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27101d0 f192122g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27421y f192123h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27114f0(C27101d0 c27101d0, C27421y c27421y) {
        super(1);
        this.f192122g = c27101d0;
        this.f192123h = c27421y;
    }

    /* JADX INFO: renamed from: b */
    public static final void m166971b(C27101d0 this$0, C27421y instrumentBankCard, String cvc, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(instrumentBankCard, "$instrumentBankCard");
        Intrinsics.m151744j(cvc, "$cvc");
        int i3 = C27101d0.f192037n;
        this$0.m166964g0().m167267j(new AbstractC27091a.j(instrumentBankCard, cvc));
    }

    /* JADX INFO: renamed from: a */
    public final void m166972a(final String cvc) {
        Intrinsics.m151744j(cvc, "cvc");
        C27101d0 c27101d0 = this.f192122g;
        int i3 = C27101d0.f192037n;
        c27101d0.m166956Q().f192281k.setEnabled(true);
        PrimaryButtonView primaryButtonView = this.f192122g.m166956Q().f192281k;
        final C27101d0 c27101d1 = this.f192122g;
        final C27421y c27421y = this.f192123h;
        primaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27114f0.m166971b(c27101d1, c27421y, cvc, view);
            }
        });
        View view = this.f192122g.getView();
        if (view != null) {
            C27270k.m167008a(view);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m166972a((String) obj);
        return Unit.f175455a;
    }
}
