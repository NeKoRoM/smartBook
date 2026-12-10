package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ro */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R#\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u0006\u0010\n¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/ro;", "", "Lcom/ironsource/rm;", "networkSettings", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "", "", "Ljava/util/Map;", "()Ljava/util/Map;", "Lorg/json/JSONObject;", C13672kq.f100972b, "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13993ro {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C13991rm> networkSettings;

    /* JADX INFO: renamed from: com.ironsource.ro$a */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"", "kotlin.jvm.PlatformType", "networkName", "Lkotlin/Pair;", "Lcom/ironsource/rm;", "a", "(Ljava/lang/String;)Lkotlin/Pair;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<String, Pair<? extends String, ? extends C13991rm>> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f102893a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(JSONObject jSONObject) {
            super(1);
            this.f102893a = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Pair<String, C13991rm> invoke(String networkName) throws JSONException {
            Intrinsics.m151743i(networkName, "networkName");
            JSONObject jSONObject = this.f102893a.getJSONObject(networkName);
            Intrinsics.m151743i(jSONObject, "providerSettings.getJSONObject(networkName)");
            return TuplesKt.m150704a(networkName, new C13991rm(networkName, jSONObject));
        }
    }

    public C13993ro(@NotNull JSONObject providerSettings) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        Iterator<String> itKeys = providerSettings.keys();
        Intrinsics.m151743i(itKeys, "providerSettings\n          .keys()");
        Map<String, C13991rm> mapC = MapsKt.m151202C(SequencesKt.m157796D(SequencesKt.m157779c(itKeys), new a(providerSettings)));
        this.networkSettings = mapC;
        for (Map.Entry<String, C13991rm> entry : mapC.entrySet()) {
            entry.getKey();
            C13991rm value = entry.getValue();
            if (m97776b(value)) {
                value.m97760b(m97775a(value));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final C13991rm m97775a(C13991rm networkSettings) {
        return this.networkSettings.get(networkSettings.getProviderDefaultInstance());
    }

    /* JADX INFO: renamed from: b */
    private final boolean m97776b(C13991rm networkSettings) {
        return networkSettings.getIsMultipleInstances() && networkSettings.getProviderTypeForReflection().length() > 0;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, C13991rm> m97777a() {
        return this.networkSettings;
    }
}
