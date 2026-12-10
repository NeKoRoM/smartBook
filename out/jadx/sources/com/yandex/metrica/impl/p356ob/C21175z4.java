package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z4 */
/* JADX INFO: loaded from: classes7.dex */
public class C21175z4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20003G9 f149354a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20216Om f149355b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20270R2 f149356c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C20361Ui f149357d;

    /* JADX INFO: renamed from: e */
    private long f149358e;

    public C21175z4(@NonNull Context context, @NonNull C20553c4 c20553c4) {
        this(new C20003G9(C20254Qa.m130989a(context).m130999b(c20553c4)), new C20191Nm(), new C20270R2());
    }

    public C21175z4(@NonNull C20003G9 c20003g9, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20270R2 c20270r2) {
        this.f149354a = c20003g9;
        this.f149355b = interfaceC20216Om;
        this.f149356c = c20270r2;
        this.f149358e = c20003g9.m130355j();
    }

    /* JADX INFO: renamed from: a */
    public void m133521a() {
        long jMo130849a = this.f149355b.mo130849a();
        this.f149358e = jMo130849a;
        this.f149354a.m130344d(jMo130849a).m130433c();
    }

    /* JADX INFO: renamed from: a */
    public void m133522a(@Nullable C20361Ui c20361Ui) {
        this.f149357d = c20361Ui;
    }

    /* JADX INFO: renamed from: a */
    public boolean m133523a(@Nullable Boolean bool) {
        C20361Ui c20361Ui;
        return Boolean.FALSE.equals(bool) && (c20361Ui = this.f149357d) != null && this.f149356c.m131143a(this.f149358e, c20361Ui.f146452a, "should report diagnostic");
    }
}
