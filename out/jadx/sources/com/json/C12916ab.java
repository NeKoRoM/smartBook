package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ab */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0007\u001a\u00020\nH\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/ab;", "Lcom/ironsource/ee;", "Lcom/ironsource/ee$a;", "Lorg/json/JSONObject;", "config", "epConfig", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", C13319bb.f99381a, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C12916ab implements InterfaceC13432ee, InterfaceC13432ee.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private JSONObject config = new JSONObject();

    /* JADX INFO: renamed from: c */
    private final JSONObject m90705c() {
        JSONObject jSONObjectOptJSONObject = this.config.optJSONObject(C13319bb.f99381a);
        return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
    }

    @Override // com.json.InterfaceC13355cb
    /* JADX INFO: renamed from: a */
    public int mo90706a() {
        String strOptString = m90705c().optString(C13392db.f99857b);
        Intrinsics.m151743i(strOptString, "traits.optString(ISN_CTRL_INIT_DELAY)");
        Integer numN = StringsKt.m157950n(strOptString);
        if (numN != null) {
            return numN.intValue();
        }
        return 0;
    }

    @Override // com.json.InterfaceC13432ee.a
    /* JADX INFO: renamed from: a */
    public void mo90707a(@Nullable JSONObject epConfig) {
        if (epConfig == null) {
            epConfig = this.config;
        }
        this.config = epConfig;
        IronLog.INTERNAL.verbose("setEpConfig: " + this.config);
    }

    @Override // com.json.InterfaceC13355cb
    /* JADX INFO: renamed from: b */
    public boolean mo90708b() {
        String strOptString = m90705c().optString(C13392db.f99856a);
        Intrinsics.m151743i(strOptString, "traits.optString(IS_EP_CONFIG_ENABLED)");
        String lowerCase = strOptString.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return Intrinsics.m151739e(lowerCase, C13781a.f101796g);
    }

    @Override // com.json.InterfaceC13432ee
    @NotNull
    /* JADX INFO: renamed from: config, reason: from getter */
    public JSONObject getConfig() {
        return this.config;
    }
}
