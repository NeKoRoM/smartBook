package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Im */
/* JADX INFO: loaded from: classes2.dex */
public class C20066Im extends AbstractC19866Am {

    /* JADX INFO: renamed from: d */
    private static final int[] f145414d = {3, 6, 4};

    /* JADX INFO: renamed from: e */
    private static final C20066Im f145415e = new C20066Im("");

    public C20066Im() {
        this("");
    }

    public C20066Im(@Nullable String str) {
        super(str);
    }

    /* JADX INFO: renamed from: g */
    public static C20066Im m130544g() {
        return f145415e;
    }

    /* JADX INFO: renamed from: a */
    public void m130545a(@NonNull C20383Vf.d dVar, String str) {
        String string;
        for (C20383Vf.d.a aVar : dVar.f146531d) {
            if (aVar != null) {
                for (int i3 : f145414d) {
                    if (aVar.f146535d == i3) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append(": ");
                        if (aVar.f146535d == 3 && TextUtils.isEmpty(aVar.f146536e)) {
                            string = "Native crash of app";
                        } else if (aVar.f146535d == 4) {
                            StringBuilder sb2 = new StringBuilder(aVar.f146536e);
                            byte[] bArr = aVar.f146537f;
                            if (bArr != null) {
                                String str2 = new String(bArr);
                                if (!TextUtils.isEmpty(str2)) {
                                    sb2.append(" with value ");
                                    sb2.append(str2);
                                }
                            }
                            string = sb2.toString();
                        } else {
                            string = aVar.f146536e;
                        }
                        sb.append(string);
                        m133566b(sb.toString());
                        break;
                    }
                }
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC21195zo
    /* JADX INFO: renamed from: b */
    public String mo130546b() {
        return MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA;
    }
}
