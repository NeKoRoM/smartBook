package com.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.u5 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/u5;", "Lcom/ironsource/f0;", "Lcom/ironsource/q5;", "bannerAdInstance", "", "a", "Lcom/ironsource/du;", "Lcom/ironsource/du;", "viewBinder", "<init>", "(Lcom/ironsource/du;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14130u5 implements InterfaceC13462f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13411du viewBinder;

    public C14130u5(@NotNull InterfaceC13411du viewBinder) {
        Intrinsics.m151744j(viewBinder, "viewBinder");
        this.viewBinder = viewBinder;
    }

    @Override // com.json.InterfaceC13462f0
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo94509a(C13870oc c13870oc) {
        AbstractC13413dw.m94336a(this, c13870oc);
    }

    @Override // com.json.InterfaceC13462f0
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo94510a(C13916pl c13916pl) {
        AbstractC13413dw.m94337b(this, c13916pl);
    }

    @Override // com.json.InterfaceC13462f0
    /* JADX INFO: renamed from: a */
    public void mo94511a(@NotNull C13937q5 bannerAdInstance) {
        Intrinsics.m151744j(bannerAdInstance, "bannerAdInstance");
        bannerAdInstance.m97585a(this.viewBinder);
    }
}
