package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAction;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sn */
/* JADX INFO: loaded from: classes13.dex */
public final class C22454sn extends DivActionHandler {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22569un f158400a;

    public C22454sn(@NotNull C22382rn closeVerificationListener) {
        Intrinsics.m151744j(closeVerificationListener, "closeVerificationListener");
        this.f158400a = closeVerificationListener;
    }

    @Override // com.yandex.div.core.DivActionHandler
    public final boolean handleAction(@NotNull DivAction action, @NotNull DivViewFacade view, @NotNull ExpressionResolver expressionResolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        Expression expression = action.url;
        boolean z2 = false;
        if (expression != null) {
            String string = ((Uri) expression.mo124184c(expressionResolver)).toString();
            Intrinsics.m151743i(string, "toString(...)");
            if (Intrinsics.m151739e(string, "close_ad")) {
                this.f158400a.mo140391a();
            } else if (Intrinsics.m151739e(string, "close_dialog")) {
                this.f158400a.mo140392b();
            }
            z2 = true;
        }
        return z2 ? z2 : super.handleAction(action, view, expressionResolver);
    }
}
