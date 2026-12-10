package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class DefaultResponseParser {

    /* JADX INFO: loaded from: classes6.dex */
    public static class Response {

        @NonNull
        public final String mStatus;

        public Response(@NonNull String str) {
            this.mStatus = str;
        }

        public String toString() {
            return "Response{mStatus='" + this.mStatus + "'}";
        }
    }

    @Nullable
    public Response parse(@Nullable byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    return new Response(new JSONObject(new String(bArr, C16907C.UTF8_NAME)).optString("status"));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
