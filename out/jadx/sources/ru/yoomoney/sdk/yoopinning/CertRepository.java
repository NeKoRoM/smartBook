package ru.yoomoney.sdk.yoopinning;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/CertRepository;", "", "certificates", "Lkotlinx/coroutines/flow/StateFlow;", "Lru/yoomoney/sdk/yoopinning/CertificatesLists;", "getCertificates", "()Lkotlinx/coroutines/flow/StateFlow;", "updateCertificates", "", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface CertRepository {
    @NotNull
    StateFlow<CertificatesLists> getCertificates();

    void updateCertificates();
}
