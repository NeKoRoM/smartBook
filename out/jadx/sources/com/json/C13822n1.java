package com.json;

import com.json.mediationsdk.AuctionRequestParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.n1 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/n1;", "Lcom/ironsource/z4;", "Lcom/ironsource/mediationsdk/i;", "auctionRequestParams", "", "a", "Lcom/ironsource/b1;", "Lcom/ironsource/b1;", "adProperties", "<init>", "(Lcom/ironsource/b1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13822n1 implements InterfaceC14314z4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13309b1 adProperties;

    public C13822n1(@NotNull C13309b1 adProperties) {
        Intrinsics.m151744j(adProperties, "adProperties");
        this.adProperties = adProperties;
    }

    @Override // com.json.InterfaceC14314z4
    /* JADX INFO: renamed from: a */
    public void mo95834a(@NotNull AuctionRequestParams auctionRequestParams) {
        Intrinsics.m151744j(auctionRequestParams, "auctionRequestParams");
        auctionRequestParams.m96420b(this.adProperties.getAdUnitId());
        auctionRequestParams.m96415a(this.adProperties.getAdFormat().toString());
        auctionRequestParams.m96414a(Boolean.TRUE);
    }
}
