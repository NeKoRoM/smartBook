package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.d5 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/d5;", "Lcom/ironsource/e5;", "Lkotlin/Result;", "Lcom/ironsource/b5;", "a", "()Ljava/lang/Object;", "", "Ljava/lang/String;", "encryptedAuctionResponse", "Lcom/ironsource/oo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/oo;", "providerName", "<init>", "(Ljava/lang/String;Lcom/ironsource/oo;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13386d5 implements InterfaceC13423e5 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String encryptedAuctionResponse;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13882oo providerName;

    public C13386d5(@NotNull String encryptedAuctionResponse, @NotNull InterfaceC13882oo providerName) {
        Intrinsics.m151744j(encryptedAuctionResponse, "encryptedAuctionResponse");
        Intrinsics.m151744j(providerName, "providerName");
        this.encryptedAuctionResponse = encryptedAuctionResponse;
        this.providerName = providerName;
    }

    @Override // com.json.InterfaceC13423e5
    @NotNull
    /* JADX INFO: renamed from: a */
    public Object mo94190a() {
        Object objM150685b;
        String strM98928c = C14246xa.m98926b().m98928c();
        Intrinsics.m151743i(strM98928c, "getInstance().mediationKey");
        C13914pj c13914pj = new C13914pj(new C14097t9(this.encryptedAuctionResponse, strM98928c));
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(c13914pj.mo93770a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e == null) {
            return C13313b5.INSTANCE.m93649a((JSONObject) objM150685b, this.providerName.value());
        }
        C13582i9.m95343d().m95345a(thM150688e);
        return thM150688e instanceof IllegalArgumentException ? Result.m150685b(ResultKt.m150694a(new C13433ef(C13547hb.f100549a.m95126d()))) : Result.m150685b(ResultKt.m150694a(new C13433ef(C13547hb.f100549a.m95131h())));
    }
}
