package com.group_ib.sdk;

import android.provider.Settings;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.k0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C12558k0 implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94300b;

    /* JADX INFO: renamed from: c */
    public final String f94301c = C12508a0.m88981b(11);

    public C12558k0(MobileSdkService mobileSdkService) {
        this.f94300b = mobileSdkService;
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) throws Throwable {
        C12543h0 c12543h0;
        int i4;
        if (i3 != 64) {
            return;
        }
        synchronized (C12610x.class) {
            c12543h0 = C12610x.f94484f;
        }
        if (c12543h0 != null) {
            c12543h0.m89037a();
            this.f94300b.m88972v(c12543h0);
        }
        C12603v0 c12603v0 = this.f94300b.f94152n;
        JSONObject jSONObject = null;
        HashMap mapM89165a = c12603v0 != null ? c12603v0.m89165a() : null;
        if (mapM89165a != null) {
            String str = (String) mapM89165a.get("gssc" + C12610x.f94479a);
            if (str == null || str.isEmpty()) {
                return;
            }
            String str2 = c12543h0 != null ? c12543h0.f94273c : null;
            if (str2 != null) {
                try {
                    File file = new File(str2);
                    long length = file.length();
                    String string = Settings.Secure.getString(this.f94300b.getContentResolver(), "android_id");
                    long jAbs = 0;
                    if (length > 32) {
                        for (int i5 = 0; i5 < str.length(); i5++) {
                            long jCharAt = ((jAbs >>> 57) | (jAbs << 7)) ^ ((long) str.charAt(C12508a0.m88980a(i5)));
                            String str3 = this.f94301c;
                            jAbs = (jCharAt ^ ((long) str3.charAt(i5 % str3.length()))) ^ ((long) string.charAt(i5 % string.length()));
                        }
                        i4 = 16;
                        jAbs = Math.abs(jAbs % (length - ((long) 16)));
                    } else {
                        i4 = (int) length;
                    }
                    FileInputStream fileInputStream = new FileInputStream(file);
                    if (fileInputStream.skip(jAbs) == jAbs) {
                        byte[] bArr = new byte[i4];
                        int i6 = fileInputStream.read(bArr);
                        fileInputStream.close();
                        if (i6 > 0) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("pkg_name", c12543h0.f94271a);
                            if (c12543h0.f94283m == null) {
                                c12543h0.m89037a();
                            }
                            jSONObject2.put("apk_hash", c12543h0.f94283m);
                            jSONObject2.put("gssc", str);
                            jSONObject2.put("block", C12548i0.m89045b(bArr));
                            jSONObject = jSONObject2;
                        }
                    }
                } catch (Exception e3) {
                    C12572n1.m89095i("ApkIntegrityProvider", "failed to evaluate apk partial hash", e3);
                }
            }
            if (jSONObject != null) {
                C12572n1.m89100n("ApkIntegrityProvider", "Apk integrity data has changed");
                this.f94300b.m88960C(jSONObject);
            }
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
    }
}
