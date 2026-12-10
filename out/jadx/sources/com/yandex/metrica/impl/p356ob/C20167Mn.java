package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mn */
/* JADX INFO: loaded from: classes13.dex */
public class C20167Mn extends AbstractC19917Cn<String> {
    public C20167Mn(int i3, @NonNull String str, @NonNull C20066Im c20066Im) {
        super(i3, str, c20066Im);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20242Pn
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String mo130191a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
            if (bytes.length <= super.m130149b()) {
                return str;
            }
            String str2 = new String(bytes, 0, super.m130149b(), C16907C.UTF8_NAME);
            try {
                if (this.f144948c.m133570c()) {
                    this.f144948c.m133569c("\"%s\" %s exceeded limit of %d bytes", super.m130148a(), str, Integer.valueOf(super.m130149b()));
                }
            } catch (UnsupportedEncodingException unused) {
            }
            return str2;
        } catch (UnsupportedEncodingException unused2) {
            return str;
        }
    }
}
