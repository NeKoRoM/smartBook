package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.transferData.TransferDataRepository;
import ru.yoomoney.sdk.kassa.payments.metrics.C27291b0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.b */
/* JADX INFO: loaded from: classes12.dex */
public final class C27822b implements InterfaceC27820a {

    /* JADX INFO: renamed from: a */
    public final TransferDataRepository f194030a;

    public C27822b(TransferDataRepository transferDataRepository) {
        Intrinsics.m151744j(transferDataRepository, "transferDataRepository");
        this.f194030a = transferDataRepository;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27820a
    /* JADX INFO: renamed from: a */
    public final AbstractC27824c mo167186a(String str) {
        Result<String> data = this.f194030a.getData(str);
        if (data instanceof Result.Success) {
            return new AbstractC27824c.d((String) ((Result.Success) data).getValue(), null, null, new C27291b0());
        }
        if (data instanceof Result.Fail) {
            return AbstractC27824c.b.f194032a;
        }
        throw new NoWhenBranchMatchedException();
    }
}
