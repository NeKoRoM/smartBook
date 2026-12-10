package ru.yoomoney.sdk.kassa.payments.contract;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.google.android.gms.drive.DriveFile;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.utils.WebViewActivity;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.b0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C27095b0 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27101d0 f192013g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27095b0(C27101d0 c27101d0) {
        super(1);
        this.f192013g = c27101d0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.m151744j(it, "it");
        Context contextRequireContext = this.f192013g.requireContext();
        int i3 = WebViewActivity.f194131j;
        Context contextRequireContext2 = this.f192013g.requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext()");
        TestParameters testParameters = this.f192013g.f192041f;
        if (testParameters == null) {
            Intrinsics.m151734B("testParameters");
            testParameters = null;
        }
        ContextCompat.startActivity(contextRequireContext, WebViewActivity.C27859a.m167193a(contextRequireContext2, it, null, testParameters).setFlags(DriveFile.MODE_READ_ONLY), null);
        return Unit.f175455a;
    }
}
