package com.json;

import com.json.mediationsdk.model.BasePlacement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.b7 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/b7;", "Lcom/ironsource/mediationsdk/model/BasePlacement;", "", "toString", "", C14170v8.f103971j, C13633jo.f100855d, "", "isDefault", "Lcom/ironsource/co;", "placementAvailabilitySettings", "<init>", "(ILjava/lang/String;ZLcom/ironsource/co;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13315b7 extends BasePlacement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13315b7(int i3, @NotNull String placementName, boolean z2, @Nullable C13368co c13368co) {
        super(i3, placementName, z2, c13368co);
        Intrinsics.m151744j(placementName, "placementName");
    }

    @Override // com.json.mediationsdk.model.BasePlacement
    @NotNull
    public String toString() {
        return super.toString() + ", placementId: " + getCom.ironsource.v8.j java.lang.String();
    }
}
