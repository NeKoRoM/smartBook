package com.google.android.gms.internal.auth;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zzbz extends FastSafeParcelableJsonResponse {
    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    @Nullable
    public final byte[] toByteArray() {
        try {
            return toString().getBytes(C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            Log.e("AUTH", "Error serializing object.", e3);
            return null;
        }
    }
}
