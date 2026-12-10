package com.json.mediationsdk.model;

import com.json.C13368co;
import com.json.C13633jo;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/mediationsdk/model/InterstitialPlacement;", "Lcom/ironsource/mediationsdk/model/BasePlacement;", "", C14170v8.f103971j, "", C13633jo.f100855d, "", "isDefault", "Lcom/ironsource/co;", "placementAvailabilitySettings", "<init>", "(ILjava/lang/String;ZLcom/ironsource/co;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class InterstitialPlacement extends BasePlacement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterstitialPlacement(int i3, @NotNull String placementName, boolean z2, @Nullable C13368co c13368co) {
        super(i3, placementName, z2, c13368co);
        Intrinsics.m151744j(placementName, "placementName");
    }
}
