package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.metadata.C13781a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.fd */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/fd;", "", "Lorg/json/JSONObject;", "metaDataJson", "", "a", "Lcom/ironsource/vi;", "Lcom/ironsource/vi;", "globalDataWriter", "<init>", "(Lcom/ironsource/vi;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13475fd {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14180vi globalDataWriter;

    public C13475fd(@NotNull C14180vi globalDataWriter) {
        Intrinsics.m151744j(globalDataWriter, "globalDataWriter");
        this.globalDataWriter = globalDataWriter;
    }

    /* JADX INFO: renamed from: a */
    public final void m94659a(@NotNull JSONObject metaDataJson) {
        Intrinsics.m151744j(metaDataJson, "metaDataJson");
        if (metaDataJson.has(C13781a.f101798i)) {
            try {
                Object objRemove = metaDataJson.remove(C13781a.f101798i);
                Intrinsics.m151742h(objRemove, "null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                ArrayList arrayList = (ArrayList) objRemove;
                if (arrayList.isEmpty()) {
                    return;
                }
                Object obj = arrayList.get(0);
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.String");
                this.globalDataWriter.m98708d((String) obj);
            } catch (ClassCastException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error("got the following error " + e3.getMessage());
            }
        }
    }
}
