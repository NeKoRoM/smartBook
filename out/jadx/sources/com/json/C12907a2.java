package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.a2 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/a2;", "Lcom/ironsource/wr;", "Lorg/json/JSONObject;", "Lcom/ironsource/ur;", "Lcom/ironsource/y1;", "record", "", "a", "Lcom/ironsource/vr;", C14170v8.a.f104004s, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "", "Lcom/ironsource/mm;", "Ljava/util/Map;", "networkInstancesHistory", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C12907a2 implements InterfaceC14226wr<JSONObject>, InterfaceC14152ur<C14274y1> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C13806mm> networkInstancesHistory = new LinkedHashMap();

    @Override // com.json.InterfaceC14152ur
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo90659a(@NotNull C14274y1 record) {
        Intrinsics.m151744j(record, "record");
        String networkInstanceId = record.getNetworkInstanceId();
        Map<String, C13806mm> map = this.networkInstancesHistory;
        C13806mm c13806mm = map.get(networkInstanceId);
        if (c13806mm == null) {
            c13806mm = new C13806mm();
            map.put(networkInstanceId, c13806mm);
        }
        c13806mm.mo90659a(record.m98998a(new C14311z1()));
    }

    @Override // com.json.InterfaceC13871od
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo90658a(@NotNull EnumC14189vr mode) throws JSONException {
        Intrinsics.m151744j(mode, "mode");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, C13806mm> entry : this.networkInstancesHistory.entrySet()) {
            String key = entry.getKey();
            JSONObject jSONObjectMo90658a = entry.getValue().mo90658a(mode);
            if (jSONObjectMo90658a.length() > 0) {
                jSONObject.put(StringsKt.m158024e1(key, "_", null, 2, null), jSONObjectMo90658a);
            }
        }
        return jSONObject;
    }
}
