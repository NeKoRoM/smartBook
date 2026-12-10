package com.json;

import com.json.sdk.controller.InterfaceC14040f;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.l0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/l0;", "", "", InterfaceC14040f.b.AD_ID, "Lcom/ironsource/k0;", "a", "", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13683l0 {

    /* JADX INFO: renamed from: com.ironsource.l0$a */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/l0$a;", "", "Lcom/ironsource/k0;", "adInfo", "", "a", "Lorg/json/JSONObject;", "json", "Lcom/ironsource/j1;", "adStatus", "", InterfaceC14040f.b.AD_ID, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo95786a(@NotNull EnumC13610j1 adStatus, @NotNull String adId);

        /* JADX INFO: renamed from: a */
        void mo95787a(@NotNull C13646k0 adInfo);

        /* JADX INFO: renamed from: a */
        void mo95788a(@NotNull JSONObject json, @NotNull EnumC13610j1 adStatus, @NotNull String adId);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    C13646k0 mo95784a(@NotNull String adId);

    @NotNull
    /* JADX INFO: renamed from: a */
    List<C13646k0> mo95785a();
}
