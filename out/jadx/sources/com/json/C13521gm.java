package com.json;

import com.json.mediationsdk.config.ConfigFile;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C23904Xj;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.gm */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0007"}, m150671d2 = {"Lcom/ironsource/gm;", "", "", "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13521gm {

    /* JADX INFO: renamed from: com.ironsource.gm$a */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/gm$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "SDK_PLUGIN_TYPE", "c", C23904Xj.f164153f, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f100396a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String SDK_PLUGIN_TYPE = "SDKPluginType";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final String SESSION_ID = "sessionid";

        private a() {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, String> m94928a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String pluginType = ConfigFile.getConfigFile().getPluginType();
        if (pluginType != null) {
            linkedHashMap.put(a.SDK_PLUGIN_TYPE, pluginType);
        }
        String sessionId = IronSourceUtils.getSessionId();
        if (sessionId != null) {
            linkedHashMap.put("sessionid", sessionId);
        }
        return linkedHashMap;
    }
}
