package ru.yoomoney.sdk.kassa.payments.payment;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.C27366a;
import ru.yoomoney.sdk.kassa.payments.model.C27376f;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.f */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C27432f implements InterfaceC27428b {

    /* JADX INFO: renamed from: a */
    public final C27728i f192858a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f192859b;

    public C27432f(C27728i tokensStorage, SharedPreferences sharedPreferences) {
        Intrinsics.m151744j(tokensStorage, "tokensStorage");
        Intrinsics.m151744j(sharedPreferences, "sharedPreferences");
        this.f192858a = tokensStorage;
        this.f192859b = sharedPreferences;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b
    /* JADX INFO: renamed from: a */
    public final AbstractC27388l mo166992a() {
        String strMo167095f;
        if (!this.f192859b.contains("current_user_name")) {
            return C27366a.f192702a;
        }
        C27728i c27728i = this.f192858a;
        String string = c27728i.f193779a.getString("userAuthToken", null);
        String str = string != null ? (String) c27728i.f193781c.invoke(string) : null;
        if ((str != null && str.length() != 0 && (strMo167095f = c27728i.mo167095f()) != null && strMo167095f.length() != 0) || this.f192858a.m167154i()) {
            return new C27376f();
        }
        C27366a c27366a = C27366a.f192702a;
        mo166993a(c27366a);
        return c27366a;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b
    /* JADX INFO: renamed from: a */
    public final void mo166993a(AbstractC27388l value) {
        Intrinsics.m151744j(value, "value");
        SharedPreferences.Editor edit$lambda$0 = this.f192859b.edit();
        Intrinsics.m151743i(edit$lambda$0, "edit$lambda$0");
        if (Intrinsics.m151739e(value, C27366a.f192702a)) {
            edit$lambda$0.remove("current_user_name");
        } else if (value instanceof C27376f) {
            edit$lambda$0.putString("current_user_name", "");
        }
        edit$lambda$0.apply();
    }
}
