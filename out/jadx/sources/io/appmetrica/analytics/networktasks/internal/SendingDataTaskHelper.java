package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.p387io.Compressor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class SendingDataTaskHelper {

    /* JADX INFO: renamed from: a */
    private final RequestBodyEncrypter f166288a;

    /* JADX INFO: renamed from: b */
    private final Compressor f166289b;

    /* JADX INFO: renamed from: c */
    private final TimeProvider f166290c;

    /* JADX INFO: renamed from: d */
    private final RequestDataHolder f166291d;

    /* JADX INFO: renamed from: e */
    private final ResponseDataHolder f166292e;

    /* JADX INFO: renamed from: f */
    private final NetworkResponseHandler f166293f;

    public SendingDataTaskHelper(@NonNull RequestBodyEncrypter requestBodyEncrypter, @NonNull Compressor compressor, @NonNull TimeProvider timeProvider, @NonNull RequestDataHolder requestDataHolder, @NonNull ResponseDataHolder responseDataHolder, @NonNull NetworkResponseHandler<DefaultResponseParser.Response> networkResponseHandler) {
        this.f166288a = requestBodyEncrypter;
        this.f166289b = compressor;
        this.f166290c = timeProvider;
        this.f166291d = requestDataHolder;
        this.f166292e = responseDataHolder;
        this.f166293f = networkResponseHandler;
    }

    public SendingDataTaskHelper(@NonNull RequestBodyEncrypter requestBodyEncrypter, @NonNull Compressor compressor, @NonNull RequestDataHolder requestDataHolder, @NonNull ResponseDataHolder responseDataHolder, @NonNull NetworkResponseHandler<DefaultResponseParser.Response> networkResponseHandler) {
        this(requestBodyEncrypter, compressor, new SystemTimeProvider(), requestDataHolder, responseDataHolder, networkResponseHandler);
    }

    public boolean isResponseValid() {
        DefaultResponseParser.Response response = (DefaultResponseParser.Response) this.f166293f.handle(this.f166292e);
        return response != null && "accepted".equals(response.mStatus);
    }

    public void onPerformRequest() {
        this.f166291d.applySendTime(this.f166290c.currentTimeMillis());
    }

    public boolean prepareAndSetPostData(@NonNull byte[] bArr) {
        byte[] bArrEncrypt;
        try {
            byte[] bArrCompress = this.f166289b.compress(bArr);
            if (bArrCompress == null || (bArrEncrypt = this.f166288a.encrypt(bArrCompress)) == null) {
                return false;
            }
            this.f166291d.setPostData(bArrEncrypt);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
