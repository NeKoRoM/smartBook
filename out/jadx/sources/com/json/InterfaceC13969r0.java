package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.r0 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0002\u0007\u0003J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/r0;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "Lorg/json/JSONObject;", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13969r0 {

    /* JADX INFO: renamed from: com.ironsource.r0$a */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/r0$a;", "Lcom/ironsource/r0;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "Lorg/json/JSONObject;", "a", "Lorg/json/JSONObject;", "applicationConfig", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13969r0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final JSONObject applicationConfig;

        public a(@NotNull JSONObject applicationConfig) {
            Intrinsics.m151744j(applicationConfig, "applicationConfig");
            this.applicationConfig = applicationConfig;
        }

        @Override // com.json.InterfaceC13969r0
        @NotNull
        /* JADX INFO: renamed from: a */
        public JSONObject mo97658a() {
            JSONObject jSONObjectOptJSONObject = this.applicationConfig.optJSONObject("controllerConfig");
            return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        }

        @Override // com.json.InterfaceC13969r0
        /* JADX INFO: renamed from: b */
        public int mo97659b() {
            int iOptInt = this.applicationConfig.optInt("debugMode", 0);
            if (this.applicationConfig.optBoolean(b.DYNAMIC_ADAPTER_DEBUG_MODE, false)) {
                return 3;
            }
            return iOptInt;
        }

        @Override // com.json.InterfaceC13969r0
        @NotNull
        /* JADX INFO: renamed from: c */
        public String mo97660c() {
            String strOptString = this.applicationConfig.optString("controllerUrl");
            return strOptString == null ? "" : strOptString;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.r0$b */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/r0$b;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "DYNAMIC_CONTROLLER_URL", "c", "DYNAMIC_CONTROLLER_CONFIG", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "DYNAMIC_CONTROLLER_DEBUG_MODE", "e", "DYNAMIC_ADAPTER_DEBUG_MODE", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final b f102785a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String DYNAMIC_CONTROLLER_URL = "controllerUrl";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final String DYNAMIC_CONTROLLER_CONFIG = "controllerConfig";

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final String DYNAMIC_CONTROLLER_DEBUG_MODE = "debugMode";

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final String DYNAMIC_ADAPTER_DEBUG_MODE = "adptDebugMode";

        private b() {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    JSONObject mo97658a();

    /* JADX INFO: renamed from: b */
    int mo97659b();

    @NotNull
    /* JADX INFO: renamed from: c */
    String mo97660c();
}
