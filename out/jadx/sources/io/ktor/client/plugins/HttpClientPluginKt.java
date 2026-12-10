package io.ktor.client.plugins;

import com.json.C12918ad;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0006\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a9\u0010\b\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\b\u0010\u0007\" \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m150671d2 = {"", "B", "F", "Lio/ktor/client/HttpClient;", "Lio/ktor/client/plugins/HttpClientPlugin;", C12918ad.f95393E, "c", "(Lio/ktor/client/HttpClient;Lio/ktor/client/plugins/HttpClientPlugin;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/util/AttributeKey;", "Lio/ktor/util/Attributes;", "a", "Lio/ktor/util/AttributeKey;", "()Lio/ktor/util/AttributeKey;", "PLUGIN_INSTALLED_LIST", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpClientPluginKt {

    /* JADX INFO: renamed from: a */
    private static final AttributeKey f166792a = new AttributeKey("ApplicationPluginRegistry");

    /* JADX INFO: renamed from: a */
    public static final AttributeKey m146315a() {
        return f166792a;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m146316b(HttpClient httpClient, HttpClientPlugin plugin) {
        Intrinsics.m151744j(httpClient, "<this>");
        Intrinsics.m151744j(plugin, "plugin");
        Object objM146317c = m146317c(httpClient, plugin);
        if (objM146317c != null) {
            return objM146317c;
        }
        throw new IllegalStateException("Plugin " + plugin + " is not installed. Consider using `install(" + plugin.getKey() + ")` in client config first.");
    }

    /* JADX INFO: renamed from: c */
    public static final Object m146317c(HttpClient httpClient, HttpClientPlugin plugin) {
        Intrinsics.m151744j(httpClient, "<this>");
        Intrinsics.m151744j(plugin, "plugin");
        Attributes attributes = (Attributes) httpClient.getAttributes().mo148042e(f166792a);
        if (attributes != null) {
            return attributes.mo148042e(plugin.getKey());
        }
        return null;
    }
}
