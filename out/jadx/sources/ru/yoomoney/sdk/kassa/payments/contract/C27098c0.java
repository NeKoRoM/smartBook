package ru.yoomoney.sdk.kassa.payments.contract;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import com.google.android.gms.drive.DriveFile;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.c0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C27098c0 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27101d0 f192029g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27098c0(C27101d0 c27101d0) {
        super(0);
        this.f192029g = c27101d0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context contextRequireContext = this.f192029g.requireContext();
        int i3 = SavePaymentMethodInfoActivity.f191996f;
        Context context = this.f192029g.requireContext();
        Intrinsics.m151743i(context, "requireContext()");
        int i4 = R.string.f191533r0;
        int i5 = R.string.f191527o0;
        Intrinsics.m151744j(context, "context");
        Intent intent = new Intent(context, (Class<?>) SavePaymentMethodInfoActivity.class);
        intent.putExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TITLE", i4);
        intent.putExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TEXT", i5);
        intent.putExtra("ru.yoo.money.android.extra.ADDITIONAL_TEXT_RES", (Serializable) null);
        ContextCompat.startActivity(contextRequireContext, intent.setFlags(DriveFile.MODE_READ_ONLY), null);
        return Unit.f175455a;
    }
}
