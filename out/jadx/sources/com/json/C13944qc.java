package com.json;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.qc */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/qc;", "Lcom/ironsource/f0;", "Lcom/ironsource/oc;", "fullscreenAdInstance", "", "a", "Landroid/app/Activity;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13944qc implements InterfaceC13462f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Activity activity;

    public C13944qc(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.activity = activity;
    }

    @Override // com.json.InterfaceC13462f0
    /* JADX INFO: renamed from: a */
    public void mo94509a(@NotNull C13870oc fullscreenAdInstance) {
        Intrinsics.m151744j(fullscreenAdInstance, "fullscreenAdInstance");
        fullscreenAdInstance.m97239a(this.activity);
    }

    @Override // com.json.InterfaceC13462f0
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo94510a(C13916pl c13916pl) {
        AbstractC13413dw.m94337b(this, c13916pl);
    }

    @Override // com.json.InterfaceC13462f0
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo94511a(C13937q5 c13937q5) {
        AbstractC13413dw.m94338c(this, c13937q5);
    }
}
