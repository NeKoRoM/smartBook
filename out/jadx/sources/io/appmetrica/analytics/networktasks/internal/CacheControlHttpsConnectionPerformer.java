package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.download.Command;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.network.internal.Response;
import io.appmetrica.analytics.networktasks.impl.C24683a;
import java.util.List;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes14.dex */
public class CacheControlHttpsConnectionPerformer {

    /* JADX INFO: renamed from: a */
    private final C24683a f166248a;

    /* JADX INFO: renamed from: b */
    private final SSLSocketFactory f166249b;

    /* JADX INFO: loaded from: classes8.dex */
    public interface Client {
        @Nullable
        String getOldETag();

        void onError();

        void onNotModified();

        void onResponse(@NonNull String str, @NonNull byte[] bArr);
    }

    CacheControlHttpsConnectionPerformer(C24683a c24683a, SSLSocketFactory sSLSocketFactory) {
        this.f166248a = c24683a;
        this.f166249b = sSLSocketFactory;
    }

    public CacheControlHttpsConnectionPerformer(@Nullable SSLSocketFactory sSLSocketFactory) {
        this(new C24683a(), sSLSocketFactory);
    }

    public void performConnection(@NonNull String str, @NonNull Client client) {
        String str2;
        try {
            C24683a c24683a = this.f166248a;
            String oldETag = client.getOldETag();
            SSLSocketFactory sSLSocketFactory = this.f166249b;
            c24683a.getClass();
            Response responseM146046a = C24683a.m146046a(oldETag, str, sSLSocketFactory);
            int code = responseM146046a.getCode();
            if (code != 200) {
                if (code != 304) {
                    client.onError();
                    return;
                } else {
                    client.onNotModified();
                    return;
                }
            }
            List list = (List) CollectionUtils.getFromMapIgnoreCase(responseM146046a.getHeaders(), Command.HTTP_HEADER_ETAG);
            if (list == null || list.size() <= 0 || (str2 = (String) list.get(0)) == null) {
                str2 = "";
            }
            client.onResponse(str2, responseM146046a.getResponseData());
        } catch (Throwable unused) {
        }
    }
}
