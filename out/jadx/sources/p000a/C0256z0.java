package p000a;

import android.content.Intent;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import spay.sdk.RedirectActivity;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0256z0 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ SPayButton f1325g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0256z0(SPayButton sPayButton) {
        super(1);
        this.f1325g = sPayButton;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.m151744j(it, "it");
        this.f1325g.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(SPayButton.SDK_REDIRECT_URI), this.f1325g.getContext(), RedirectActivity.class));
        return Unit.f175455a;
    }
}
