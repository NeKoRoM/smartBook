package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class zzbof {
    private static final Charset zzc = Charset.forName(C16907C.UTF8_NAME);
    public static final zzboc zza = new zzboe();
    public static final zzboa zzb = new zzboa() { // from class: com.google.android.gms.internal.ads.zzbod
        @Override // com.google.android.gms.internal.ads.zzboa
        public final Object zza(JSONObject jSONObject) {
            return zzbof.zza(jSONObject);
        }
    };

    static /* synthetic */ InputStream zza(JSONObject jSONObject) throws JSONException {
        return new ByteArrayInputStream(jSONObject.toString().getBytes(zzc));
    }
}
