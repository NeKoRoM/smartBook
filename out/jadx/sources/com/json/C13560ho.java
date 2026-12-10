package com.json;

import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ho */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/ho;", "Lcom/ironsource/w1;", "Lcom/ironsource/u1;", NotificationCompat.CATEGORY_EVENT, "", "", "", "a", "Ljava/lang/String;", C13633jo.f100855d, "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13560ho implements InterfaceC14200w1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String placementName;

    public C13560ho(@NotNull String placementName) {
        Intrinsics.m151744j(placementName, "placementName");
        this.placementName = placementName;
    }

    @Override // com.json.InterfaceC14200w1
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(@Nullable EnumC14126u1 event) {
        HashMap map = new HashMap();
        map.put("placement", this.placementName);
        return map;
    }
}
