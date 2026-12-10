package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t0 */
/* JADX INFO: loaded from: classes14.dex */
public class C21009t0 implements InterfaceC20294S1<C21063v0.a> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21063v0 f148747a;

    public C21009t0() {
        this(new C21063v0());
    }

    @VisibleForTesting
    C21009t0(@NonNull C21063v0 c21063v0) {
        this.f148747a = c21063v0;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20294S1
    @Nullable
    /* JADX INFO: renamed from: a */
    public C21063v0.a mo130583a(int i3, @Nullable byte[] bArr, @Nullable Map map) {
        if (200 == i3) {
            this.f148747a.getClass();
            try {
                if (!C20345U2.m131420a(bArr)) {
                    return new C21063v0.a(new JSONObject(new String(bArr, C16907C.UTF8_NAME)).optString("status"));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
