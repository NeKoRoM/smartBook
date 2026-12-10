package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAction;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uz */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C22596uz extends DivActionHandler {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22140np f159646a;

    public C22596uz(@NotNull C22529ty contentCloseListener) {
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        this.f159646a = contentCloseListener;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    @Override // com.yandex.div.core.DivActionHandler
    public final boolean handleAction(@NotNull DivAction action, @NotNull DivViewFacade view, @NotNull ExpressionResolver resolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        Expression expression = action.url;
        if (expression != null) {
            Uri uri = (Uri) expression.mo124184c(resolver);
            if (Intrinsics.m151739e(uri.getScheme(), "mobileads") && Intrinsics.m151739e(uri.getHost(), "closeDialog")) {
                this.f159646a.mo135197f();
            } else if (super.handleAction(action, view, resolver)) {
                return false;
            }
        } else if (super.handleAction(action, view, resolver)) {
            return false;
        }
        return true;
    }
}
