package ru.yoomoney.sdk.kassa.payments.contract;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.model.C27411s;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.g0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C27117g0 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27101d0 f192128g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27117g0(C27101d0 c27101d0) {
        super(1);
        this.f192128g = c27101d0;
    }

    /* JADX INFO: renamed from: b */
    public static final void m166973b(C27101d0 this$0, String cvc, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(cvc, "$cvc");
        int i3 = C27101d0.f192037n;
        this$0.m166964g0().m167267j(new AbstractC27091a.h(new C27411s(cvc)));
    }

    /* JADX INFO: renamed from: a */
    public final void m166974a(final String cvc) {
        Intrinsics.m151744j(cvc, "cvc");
        C27101d0 c27101d0 = this.f192128g;
        int i3 = C27101d0.f192037n;
        c27101d0.m166956Q().f192281k.setEnabled(true);
        PrimaryButtonView primaryButtonView = this.f192128g.m166956Q().f192281k;
        final C27101d0 c27101d1 = this.f192128g;
        primaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27117g0.m166973b(c27101d1, cvc, view);
            }
        });
        View view = this.f192128g.getView();
        if (view != null) {
            C27270k.m167008a(view);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m166974a((String) obj);
        return Unit.f175455a;
    }
}
