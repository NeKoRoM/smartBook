package com.json;

import com.json.AbstractC13653k7;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.logger.IronLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.w9 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/w9;", "Lcom/ironsource/k7;", "Smash", "Lcom/ironsource/vu;", "smash", "", "c", "(Lcom/ironsource/k7;)V", "", "maxSmashesToLoad", "", C13748d.f101452y, "", C13748d.f101434g, "<init>", "(IZLjava/util/List;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14208w9<Smash extends AbstractC13653k7<?>> extends AbstractC14192vu<Smash> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14208w9(int i3, boolean z2, @NotNull List<? extends Smash> waterfall) {
        super(i3, z2, waterfall);
        Intrinsics.m151744j(waterfall, "waterfall");
    }

    @Override // com.json.AbstractC14192vu
    /* JADX INFO: renamed from: c */
    public void mo97380c(@NotNull Smash smash) {
        Intrinsics.m151744j(smash, "smash");
        IronLog.INTERNAL.verbose(smash.m95654g().name() + " - Smash " + smash.m95658k() + " is ready to load");
        smash.m95649a(true);
        m98739c().add(smash);
    }
}
