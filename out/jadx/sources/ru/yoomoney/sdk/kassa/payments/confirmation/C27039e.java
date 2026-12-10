package ru.yoomoney.sdk.kassa.payments.confirmation;

import dagger.internal.DaggerGenerated;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.InterfaceC27089t;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.e */
/* JADX INFO: loaded from: classes14.dex */
@DaggerGenerated
public final class C27039e implements C27035a.a {

    /* JADX INFO: renamed from: a */
    public final C27040f f191826a;

    public C27039e(C27040f c27040f) {
        this.f191826a = c27040f;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.confirmation.C27035a.a
    /* JADX INFO: renamed from: a */
    public final C27035a mo166927a(String str) {
        return new C27035a((InterfaceC27089t) this.f191826a.f191827a.get(), str);
    }
}
