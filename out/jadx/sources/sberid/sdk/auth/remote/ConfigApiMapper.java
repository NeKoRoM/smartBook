package sberid.sdk.auth.remote;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.net.URL;
import kotlin.Metadata;
import okhttp3.Request;
import sberid.sdk.auth.model.response.ConfigModel;
import sberid.sdk.auth.network.okhttp.OkHttpConnector;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lsberid/sdk/auth/remote/ConfigApiMapper;", "", "Lsberid/sdk/auth/model/response/ConfigModel;", "a", "()Lsberid/sdk/auth/model/response/ConfigModel;", "Ljava/net/URL;", "Ljava/net/URL;", "configUrl", "Lsberid/sdk/auth/network/okhttp/OkHttpConnector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lsberid/sdk/auth/network/okhttp/OkHttpConnector;", "okHttpConnector", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class ConfigApiMapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final URL configUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OkHttpConnector okHttpConnector;

    /* JADX INFO: renamed from: a */
    public final ConfigModel m167390a() {
        return (ConfigModel) this.okHttpConnector.m167381a(new Request.Builder().url(this.configUrl).build(), ConfigModel.class);
    }
}
