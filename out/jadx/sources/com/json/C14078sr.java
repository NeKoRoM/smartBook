package com.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.sr */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/sr;", "Lcom/ironsource/dl;", "Lcom/ironsource/mr;", "Lcom/ironsource/t;", "input", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14078sr implements InterfaceC13402dl<AbstractC13811mr, C14087t> {
    @Override // com.json.InterfaceC13402dl
    @NotNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C14087t mo94304a(@NotNull AbstractC13811mr input) {
        EnumC14213we adProvider;
        String strM95585c;
        String strM95589g;
        String strM95591i;
        String advertiserBundleId;
        Intrinsics.m151744j(input, "input");
        EnumC14115tr enumC14115trMo97024b = input.mo97024b();
        C13646k0 adInternalInfo = input.getAdInternalInfo();
        String str = (adInternalInfo == null || (advertiserBundleId = adInternalInfo.getAdvertiserBundleId()) == null) ? "0" : advertiserBundleId;
        C13646k0 adInternalInfo2 = input.getAdInternalInfo();
        String str2 = (adInternalInfo2 == null || (strM95591i = adInternalInfo2.m95591i()) == null) ? "0" : strM95591i;
        C13646k0 adInternalInfo3 = input.getAdInternalInfo();
        String str3 = (adInternalInfo3 == null || (strM95589g = adInternalInfo3.m95589g()) == null) ? "0" : strM95589g;
        C13646k0 adInternalInfo4 = input.getAdInternalInfo();
        if (adInternalInfo4 == null || (adProvider = adInternalInfo4.getAdProvider()) == null) {
            adProvider = EnumC14213we.UnknownProvider;
        }
        EnumC14213we enumC14213we = adProvider;
        C13646k0 adInternalInfo5 = input.getAdInternalInfo();
        if (adInternalInfo5 == null || (strM95585c = adInternalInfo5.m95585c()) == null) {
            strM95585c = "0";
        }
        return new C14087t(enumC14115trMo97024b, str, str2, str3, enumC14213we, strM95585c);
    }
}
