package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.z0 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J,\u0010\t\u001a\u00020\b2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0006H\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/z0;", "Lcom/ironsource/a1;", "", "", "get", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "", "a", C14170v8.h.f104159W, "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Ljava/util/Map;", "data", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14310z0 implements InterfaceC12906a1 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final String f104801c = "ext_";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> data = new HashMap();

    @Override // com.json.InterfaceC12906a1
    /* JADX INFO: renamed from: a */
    public void mo90655a(@NotNull String key, @NotNull String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        this.data.put(key, value);
    }

    @Override // com.json.InterfaceC12906a1
    /* JADX INFO: renamed from: a */
    public void mo90656a(@NotNull HashMap<String, String> params) {
        Intrinsics.m151744j(params, "params");
        this.data.putAll(params);
    }

    @Override // com.json.InterfaceC12906a1
    /* JADX INFO: renamed from: b */
    public void mo90657b(@NotNull String key, @NotNull String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        this.data.put("ext_" + key, value);
    }

    @Override // com.json.InterfaceC12906a1
    @NotNull
    public Map<String, String> get() {
        return this.data;
    }
}
