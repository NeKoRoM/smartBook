package ru.yoomoney.sdk.kassa.payments.contract;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import com.google.android.gms.drive.DriveFile;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C27123i0 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27101d0 f192136g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27154v0.a f192137h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27123i0(C27101d0 c27101d0, AbstractC27154v0.a aVar) {
        super(1);
        this.f192136g = c27101d0;
        this.f192137h = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.m151744j(it, "it");
        Context contextRequireContext = this.f192136g.requireContext();
        int i3 = SavePaymentMethodInfoActivity.f191996f;
        Context context = this.f192136g.requireContext();
        Intrinsics.m151743i(context, "requireContext()");
        AbstractC27154v0.a aVar = this.f192137h;
        String title = aVar.f192239c;
        String text = aVar.f192240d;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(text, "text");
        Intent intent = new Intent(context, (Class<?>) SavePaymentMethodInfoActivity.class);
        intent.putExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TITLE_STRING", title);
        intent.putExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TEXT_STRING", text);
        ContextCompat.startActivity(contextRequireContext, intent.setFlags(DriveFile.MODE_READ_ONLY), null);
        return Unit.f175455a;
    }
}
