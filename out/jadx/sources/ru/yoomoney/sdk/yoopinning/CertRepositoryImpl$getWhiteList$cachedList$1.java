package ru.yoomoney.sdk.yoopinning;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
/* synthetic */ class CertRepositoryImpl$getWhiteList$cachedList$1 extends FunctionReferenceImpl implements Function1<String, List<? extends String>> {
    CertRepositoryImpl$getWhiteList$cachedList$1(CertRepositoryImpl certRepositoryImpl) {
        super(1, certRepositoryImpl, CertRepositoryImpl.class, "decryptCerts", "decryptCerts(Ljava/lang/String;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final List invoke(String p2) {
        Intrinsics.m151744j(p2, "p0");
        return ((CertRepositoryImpl) this.receiver).decryptCerts(p2);
    }
}
