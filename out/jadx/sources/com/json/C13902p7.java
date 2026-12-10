package com.json;

import com.json.AbstractC13653k7;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.p7 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B/\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/p7;", "Lcom/ironsource/k7;", "Smash", "Lcom/ironsource/vu;", "smash", "", "c", "(Lcom/ironsource/k7;)V", "", "e", "h", "Z", "isBidderReached", "", "maxSmashesToLoad", C13748d.f101452y, "", C13748d.f101434g, "<init>", "(IZLjava/util/List;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13902p7<Smash extends AbstractC13653k7<?>> extends AbstractC14192vu<Smash> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isBidderReached;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13902p7(int i3, boolean z2, @NotNull List<? extends Smash> waterfall, boolean z3) {
        super(i3, z2, waterfall);
        Intrinsics.m151744j(waterfall, "waterfall");
        this.isBidderReached = z3;
    }

    public /* synthetic */ C13902p7(int i3, boolean z2, List list, boolean z3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, z2, list, (i4 & 8) != 0 ? false : z3);
    }

    @Override // com.json.AbstractC14192vu
    /* JADX INFO: renamed from: c */
    public void mo97380c(@NotNull Smash smash) {
        String str;
        Intrinsics.m151744j(smash, "smash");
        if (!smash.m95667w()) {
            IronLog.INTERNAL.verbose(smash.m95654g().name() + " - Smash " + smash.mo94947c() + " (non-bidder) is ready to load");
            smash.m95649a(true);
            m98739c().add(smash);
            return;
        }
        this.isBidderReached = true;
        if (m98740d() == 0) {
            str = "Advanced Loading: Starting to load bidder " + smash.mo94947c() + ". No other instances will be loaded at the same time.";
            smash.m95649a(true);
            m98739c().add(smash);
        } else {
            str = "Advanced Loading: Won't start loading bidder " + smash.mo94947c() + " as a non bidder is being loaded";
        }
        IronLog.INTERNAL.verbose(smash.m95654g().name() + " - " + str);
        IronSourceUtils.sendAutomationLog(str);
    }

    @Override // com.json.AbstractC14192vu
    /* JADX INFO: renamed from: e */
    public boolean mo97381e() {
        return super.mo97381e() || this.isBidderReached;
    }
}
