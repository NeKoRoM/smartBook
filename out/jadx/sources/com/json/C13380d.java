package com.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/d;", "Lcom/ironsource/ic;", "", "value", "Lcom/ironsource/vn;", "a", "Lcom/ironsource/vn;", "folderRootUrl", "<init>", "(Lcom/ironsource/vn;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13380d implements InterfaceC13585ic {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14185vn folderRootUrl;

    public C13380d(@NotNull C14185vn folderRootUrl) {
        Intrinsics.m151744j(folderRootUrl, "folderRootUrl");
        this.folderRootUrl = folderRootUrl;
    }

    @Override // com.json.InterfaceC13585ic
    @NotNull
    public String value() {
        return this.folderRootUrl.m98727a() + "/abTestMap.json";
    }
}
