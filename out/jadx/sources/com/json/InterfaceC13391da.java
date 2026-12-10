package com.json;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.da */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0007\nJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/da;", "", "", "eventId", "", "instanceId", "", "a", "Lcom/ironsource/qq;", "initState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13391da {

    /* JADX INFO: renamed from: com.ironsource.da$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001J\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/da$a;", "", "", C14170v8.h.f104159W, "value", "", "a", "", "Ljava/util/Map;", "data", "providerName", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Map<String, Object> data;

        public a(@NotNull String providerName) {
            Intrinsics.m151744j(providerName, "providerName");
            this.data = MapsKt.m151213r(TuplesKt.m150704a(IronSourceConstants.EVENTS_PROVIDER, providerName), TuplesKt.m150704a(IronSourceConstants.EVENTS_DEMAND_ONLY, 1));
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Map<String, Object> m94210a() {
            return MapsKt.m151205F(this.data);
        }

        /* JADX INFO: renamed from: a */
        public final void m94211a(@NotNull String key, @NotNull Object value) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(value, "value");
            this.data.put(key, value);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.da$b */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/da$b;", "Lcom/ironsource/da;", "", "eventId", "", "instanceId", "", "a", "Lcom/ironsource/qq;", "initState", "Lcom/ironsource/ge;", "Lcom/ironsource/ge;", "eventManager", "Lcom/ironsource/da$a;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/da$a;", "eventBaseData", "<init>", "(Lcom/ironsource/ge;Lcom/ironsource/da$a;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13391da {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC13513ge eventManager;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final a eventBaseData;

        public b(@NotNull InterfaceC13513ge eventManager, @NotNull a eventBaseData) {
            Intrinsics.m151744j(eventManager, "eventManager");
            Intrinsics.m151744j(eventBaseData, "eventBaseData");
            this.eventManager = eventManager;
            this.eventBaseData = eventBaseData;
        }

        @Override // com.json.InterfaceC13391da
        /* JADX INFO: renamed from: a */
        public void mo94208a(int eventId, @Nullable EnumC13958qq initState) {
            Map<String, Object> mapM94210a = this.eventBaseData.m94210a();
            mapM94210a.put(IronSourceConstants.EVENTS_EXT1, String.valueOf(initState));
            this.eventManager.mo94818a(new C13657kb(eventId, new JSONObject(MapsKt.m151201B(mapM94210a))));
        }

        @Override // com.json.InterfaceC13391da
        /* JADX INFO: renamed from: a */
        public void mo94209a(int eventId, @NotNull String instanceId) {
            Intrinsics.m151744j(instanceId, "instanceId");
            Map<String, Object> mapM94210a = this.eventBaseData.m94210a();
            mapM94210a.put("spId", instanceId);
            this.eventManager.mo94818a(new C13657kb(eventId, new JSONObject(MapsKt.m151201B(mapM94210a))));
        }
    }

    /* JADX INFO: renamed from: a */
    void mo94208a(int eventId, @Nullable EnumC13958qq initState);

    /* JADX INFO: renamed from: a */
    void mo94209a(int eventId, @NotNull String instanceId);
}
