package com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.p069a.C5602a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.p068b.C5599a;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.a.a.b */
/* JADX INFO: loaded from: classes11.dex */
public class C5612b extends AbstractC5574d<Pair<Uri, UpdatePackage>, Pair<InterfaceC5601a, UpdatePackage>> {

    /* JADX INFO: renamed from: g */
    private C5598b f62768g;

    /* JADX INFO: renamed from: h */
    private File f62769h;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Object mo55971a(InterfaceC5570b<Pair<InterfaceC5601a, UpdatePackage>> interfaceC5570b, Pair<Uri, UpdatePackage> pair) throws Throwable {
        GeckoLogger.m56087d("gecko-debug-tag", "start download full single file channel:", ((UpdatePackage) pair.second).getChannel());
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        String string = ((Uri) pair.first).toString();
        long length = updatePackage.getFullPackage().getLength();
        File file = this.f62769h;
        StringBuilder sb = new StringBuilder();
        sb.append(updatePackage.getAccessKey());
        String str = File.separator;
        sb.append(str);
        sb.append(updatePackage.getChannel());
        sb.append(str);
        sb.append(updatePackage.getVersion());
        sb.append("--updating");
        File file2 = new File(file, sb.toString());
        file2.mkdirs();
        InterfaceC5601a interfaceC5601aM56036a = C5602a.m56036a(new File(file2, "res" + str + m56052a(updatePackage, string)), length);
        try {
            this.f62768g.f62719d.downloadFile(string, length, new BufferOutputStream(interfaceC5601aM56036a));
            try {
                try {
                    Object objMo55975a = interfaceC5570b.mo55975a(new Pair<>(interfaceC5601aM56036a, updatePackage));
                    try {
                        interfaceC5601aM56036a.mo56034e();
                    } catch (Exception e3) {
                        GeckoLogger.m56090w("gecko-debug-tag", "DownloadFullSingleFile-release:", e3);
                    }
                    return objMo55975a;
                } catch (Exception e4) {
                    throw e4;
                }
            } catch (Throwable th) {
                try {
                    interfaceC5601aM56036a.mo56034e();
                } catch (Exception e5) {
                    GeckoLogger.m56090w("gecko-debug-tag", "DownloadFullSingleFile-release:", e5);
                }
                throw th;
            }
        } catch (Throwable th2) {
            interfaceC5601aM56036a.mo56034e();
            throw new C5599a("download full single file failed! url:" + string + ", channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", caused by:" + th2.getMessage(), th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m56052a(UpdatePackage updatePackage, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("url empty, channel:" + updatePackage.getChannel());
        }
        int iLastIndexOf = str.lastIndexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (iLastIndexOf == -1) {
            throw new RuntimeException("url path illegal, url:".concat(str));
        }
        String strSubstring = str.substring(iLastIndexOf + 1);
        if (TextUtils.isEmpty(strSubstring)) {
            throw new RuntimeException("url path illegal, url:".concat(str));
        }
        return strSubstring;
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final void mo55986a(Object... objArr) {
        super.mo55986a(objArr);
        this.f62768g = (C5598b) objArr[0];
        this.f62769h = (File) objArr[1];
    }
}
