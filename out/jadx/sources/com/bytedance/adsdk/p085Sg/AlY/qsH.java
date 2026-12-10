package com.bytedance.adsdk.p085Sg.AlY;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.YoT;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import com.json.C13832nb;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class qsH {

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC5671vc f62949Sg;
    private final DSW YFl;

    public qsH(DSW dsw, InterfaceC5671vc interfaceC5671vc) {
        this.YFl = dsw;
        this.f62949Sg = interfaceC5671vc;
    }

    @WorkerThread
    /* JADX INFO: renamed from: Sg */
    private DSW m56140Sg(Context context, String str, String str2) {
        DSW dsw;
        Pair<EnumC5670tN, InputStream> pairYFl;
        if (str2 == null || (dsw = this.YFl) == null || (pairYFl = dsw.YFl(str)) == null) {
            return null;
        }
        EnumC5670tN enumC5670tN = (EnumC5670tN) pairYFl.first;
        InputStream inputStream = (InputStream) pairYFl.second;
        YoT<DSW> yoTYFl = enumC5670tN == EnumC5670tN.ZIP ? com.bytedance.adsdk.p085Sg.qsH.YFl(context, new ZipInputStream(inputStream), str2) : com.bytedance.adsdk.p085Sg.qsH.m56271Sg(inputStream, str2);
        if (yoTYFl.YFl() != null) {
            return yoTYFl.YFl();
        }
        return null;
    }

    private YoT<DSW> YFl(Context context, String str, InputStream inputStream, String str2) throws IOException {
        DSW dsw;
        return (str2 == null || (dsw = this.YFl) == null) ? com.bytedance.adsdk.p085Sg.qsH.YFl(context, new ZipInputStream(inputStream), (String) null) : com.bytedance.adsdk.p085Sg.qsH.YFl(context, new ZipInputStream(new FileInputStream(dsw.YFl(str, inputStream, EnumC5670tN.ZIP))), str);
    }

    private YoT<DSW> YFl(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        YoT<DSW> yoTYFl;
        EnumC5670tN enumC5670tN;
        DSW dsw;
        if (str2 == null) {
            str2 = C13832nb.f102270L;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            EnumC5670tN enumC5670tN2 = EnumC5670tN.ZIP;
            yoTYFl = YFl(context, str, inputStream, str3);
            enumC5670tN = enumC5670tN2;
        } else {
            enumC5670tN = EnumC5670tN.JSON;
            yoTYFl = YFl(str, inputStream, str3);
        }
        if (str3 != null && yoTYFl.YFl() != null && (dsw = this.YFl) != null) {
            dsw.YFl(str, enumC5670tN);
        }
        return yoTYFl;
    }

    private YoT<DSW> YFl(String str, InputStream inputStream, String str2) throws IOException {
        DSW dsw;
        return (str2 == null || (dsw = this.YFl) == null) ? com.bytedance.adsdk.p085Sg.qsH.m56271Sg(inputStream, (String) null) : com.bytedance.adsdk.p085Sg.qsH.m56271Sg(new FileInputStream(dsw.YFl(str, inputStream, EnumC5670tN.JSON).getAbsolutePath()), str);
    }

    @WorkerThread
    /* JADX INFO: renamed from: tN */
    private YoT<DSW> m56141tN(Context context, String str, String str2) {
        Closeable closeable = null;
        try {
            try {
                AlY alYYFl = this.f62949Sg.YFl(str);
                if (!alYYFl.YFl()) {
                    YoT<DSW> yoT = new YoT<>(new IllegalArgumentException(alYYFl.AlY()));
                    try {
                        alYYFl.close();
                    } catch (IOException unused) {
                    }
                    return yoT;
                }
                YoT<DSW> yoTYFl = YFl(context, str, alYYFl.mo56137Sg(), alYYFl.mo56138tN(), str2);
                yoTYFl.YFl();
                try {
                    alYYFl.close();
                } catch (IOException unused2) {
                }
                return yoTYFl;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            YoT<DSW> yoT2 = new YoT<>(e3);
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException unused4) {
                }
            }
            return yoT2;
        }
    }

    @WorkerThread
    public YoT<DSW> YFl(Context context, String str, String str2) {
        DSW dswM56140Sg = m56140Sg(context, str, str2);
        return dswM56140Sg != null ? new YoT<>(dswM56140Sg) : m56141tN(context, str, str2);
    }
}
