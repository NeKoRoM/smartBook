package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.model.Placement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.vl */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0010¢\u0006\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/vl;", "Lcom/ironsource/b1;", "", "adUnitId", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "<init>", "(Ljava/lang/String;Lcom/ironsource/mediationsdk/model/Placement;)V", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14183vl extends C13309b1 {
    /* JADX WARN: Multi-variable type inference failed */
    public C14183vl() {
        this("", null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14183vl(@NotNull String adUnitId, @Nullable Placement placement) {
        super(IronSource.AD_UNIT.NATIVE_AD, adUnitId, placement, null, 8, null);
        Intrinsics.m151744j(adUnitId, "adUnitId");
    }

    public /* synthetic */ C14183vl(String str, Placement placement, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : placement);
    }
}
