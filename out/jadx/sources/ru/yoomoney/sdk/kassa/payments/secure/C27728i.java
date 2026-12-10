package ru.yoomoney.sdk.kassa.payments.secure;

import android.content.SharedPreferences;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.extensions.C27268i;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;
import ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.secure.i */
/* JADX INFO: loaded from: classes12.dex */
public final class C27728i implements InterfaceC27427a, InterfaceC27823b0, InterfaceC27561g1 {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f193779a;

    /* JADX INFO: renamed from: b */
    public final Function1 f193780b;

    /* JADX INFO: renamed from: c */
    public final Function1 f193781c;

    /* JADX INFO: renamed from: d */
    public String f193782d;

    public C27728i(SharedPreferences preferences, C27725f encrypt, C27724e decrypt) {
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(encrypt, "encrypt");
        Intrinsics.m151744j(decrypt, "decrypt");
        this.f193779a = preferences;
        this.f193780b = encrypt;
        this.f193781c = decrypt;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0
    /* JADX INFO: renamed from: a */
    public final void mo167146a() {
        C27268i.m167006b(this.f193779a, "userAuthToken", null);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0
    /* JADX INFO: renamed from: a */
    public final void mo167147a(String str) {
        C27268i.m167006b(this.f193779a, "yooUserUID", str);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1
    /* JADX INFO: renamed from: a */
    public final void mo167092a(boolean z2) {
        C27268i.m167006b(this.f193779a, "isYooUserRemember", Boolean.valueOf(z2));
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1
    /* JADX INFO: renamed from: b */
    public final void mo167093b() {
        SharedPreferences sharedPreferences = this.f193779a;
        String strMo167095f = mo167095f();
        C27268i.m167006b(sharedPreferences, "paymentAuthToken", strMo167095f != null ? (String) this.f193780b.invoke(strMo167095f) : null);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0
    /* JADX INFO: renamed from: b */
    public final void mo167148b(String str) {
        C27268i.m167006b(this.f193779a, "yooUserAuthName", str);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0
    /* JADX INFO: renamed from: c */
    public final String mo167149c() {
        String string = this.f193779a.getString("yooUserAuthToken", null);
        if (string != null) {
            return (String) this.f193781c.invoke(string);
        }
        return null;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0
    /* JADX INFO: renamed from: c */
    public final void mo167150c(String str) {
        C27268i.m167006b(this.f193779a, "yooUserAvatarUrl", str);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1
    /* JADX INFO: renamed from: d */
    public final void mo167094d(String str) {
        this.f193782d = str;
        if (str == null) {
            C27268i.m167006b(this.f193779a, "paymentAuthToken", null);
        }
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a
    /* JADX INFO: renamed from: d */
    public final boolean mo167046d() {
        return this.f193782d == null && this.f193779a.getString("paymentAuthToken", null) == null;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0
    /* JADX INFO: renamed from: e */
    public final void mo167151e(String str) {
        C27268i.m167006b(this.f193779a, "yooUserAuthToken", str != null ? (String) this.f193780b.invoke(str) : null);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a
    /* JADX INFO: renamed from: e */
    public final boolean mo167047e() {
        return this.f193779a.getBoolean("isYooUserRemember", false);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1
    /* JADX INFO: renamed from: f */
    public final String mo167095f() {
        String str = this.f193782d;
        if (str != null) {
            return str;
        }
        String string = this.f193779a.getString("paymentAuthToken", null);
        if (string != null) {
            return (String) this.f193781c.invoke(string);
        }
        return null;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0
    /* JADX INFO: renamed from: g */
    public final String mo167152g() {
        return this.f193779a.getString("yooUserAuthName", null);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27823b0
    /* JADX INFO: renamed from: h */
    public final String mo167153h() {
        return this.f193779a.getString("yooUserAvatarUrl", null);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m167154i() {
        String strMo167149c = mo167149c();
        return !(strMo167149c == null || strMo167149c.length() == 0);
    }
}
