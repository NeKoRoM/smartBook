package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.C6638Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
class AlY {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile AlY YFl;
    private final Map<Wwa, Long> AlY = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: Sg */
    private final Context f65694Sg;

    /* JADX INFO: renamed from: tN */
    private final C6489GA f65695tN;

    /* JADX INFO: loaded from: classes14.dex */
    interface YFl<T> {
        void YFl(boolean z2, T t2);
    }

    private AlY(Context context) {
        this.f65694Sg = context == null ? C6707lG.YFl() : context.getApplicationContext();
        this.f65695tN = new C6489GA("sp_full_screen_video");
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m58319Sg(Wwa wwa) {
        if (wwa != null) {
            if (C6711Ne.Wwa(wwa)) {
                return true;
            }
            C5500Sg c5500SgBPI = wwa.BPI();
            if (c5500SgBPI != null) {
                return Build.VERSION.SDK_INT >= 23 || !TextUtils.isEmpty(YFl(c5500SgBPI.m55741v(), c5500SgBPI.m55745z(), wwa.dBO()));
            }
        }
        return false;
    }

    public static AlY YFl(Context context) {
        if (YFl == null) {
            synchronized (AlY.class) {
                try {
                    if (YFl == null) {
                        YFl = new AlY(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    private File YFl(String str, int i3) {
        return new File(CacheDirFactory.getICacheDir(i3).YFl(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final boolean z2, final Wwa wwa, final long j3, String str) {
        Long lRemove = this.AlY.remove(wwa);
        final long jElapsedRealtime = lRemove == null ? 0L : SystemClock.elapsedRealtime() - lRemove.longValue();
        final String str2 = z2 ? "load_video_success" : "load_video_error";
        final String str3 = (z2 || str == null) ? null : str;
        C6897tN.YFl(str2, false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.AlY.3
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl(str2).m59842Sg(Sco.YFl(z2, wwa, jElapsedRealtime, j3, str3).toString());
            }
        });
    }

    public com.bytedance.sdk.openadsdk.core.model.YFl YFl(String str, boolean z2) {
        com.bytedance.sdk.openadsdk.core.model.YFl yFlM59401Sg;
        long jM58322tN = this.f65695tN.m58322tN(str);
        boolean zAlY = this.f65695tN.AlY(str);
        boolean zM58323vc = this.f65695tN.m58323vc(str);
        int iM58608Sg = C6576wN.m58608Sg();
        if (System.currentTimeMillis() - jM58322tN < 10500000 && !zAlY && (!z2 || iM58608Sg != 2 || !zM58323vc)) {
            try {
                String strYFl = this.f65695tN.YFl(str);
                if (!TextUtils.isEmpty(strYFl)) {
                    JSONObject jSONObject = new JSONObject(strYFl);
                    if (jSONObject.has("creatives")) {
                        yFlM59401Sg = com.bytedance.sdk.openadsdk.core.model.YFl.m59401Sg(jSONObject);
                    } else {
                        Wwa wwaYFl = C6638Sg.YFl(jSONObject);
                        com.bytedance.sdk.openadsdk.core.model.YFl yFl = new com.bytedance.sdk.openadsdk.core.model.YFl();
                        yFl.YFl(wwaYFl);
                        yFlM59401Sg = yFl;
                    }
                    if (yFlM59401Sg != null && yFlM59401Sg.AlY()) {
                        Iterator<Wwa> it = yFlM59401Sg.m59407tN().iterator();
                        while (it.hasNext()) {
                            if (!m58319Sg(it.next())) {
                                it.remove();
                            }
                        }
                        if (yFlM59401Sg.AlY()) {
                            return yFlM59401Sg;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public String YFl(Wwa wwa) {
        if (wwa == null || wwa.BPI() == null || TextUtils.isEmpty(wwa.BPI().m55741v())) {
            return null;
        }
        return YFl(wwa.BPI().m55741v(), wwa.BPI().m55745z(), wwa.dBO());
    }

    public String YFl(String str, String str2, int i3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = C6136wN.YFl(str);
        }
        File fileYFl = YFl(str2, i3);
        if (fileYFl == null || !fileYFl.exists() || !fileYFl.isFile() || fileYFl.length() <= 0) {
            return null;
        }
        return fileYFl.getAbsolutePath();
    }

    public void YFl() {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        try {
            int i3 = Build.VERSION.SDK_INT;
            boolean zDSW = com.bytedance.sdk.openadsdk.core.NjR.DSW("sp_full_screen_video");
            String str = zDSW ? "files" : "shared_prefs";
            File file = i3 >= 24 ? new File(this.f65694Sg.getDataDir(), str) : new File(this.f65694Sg.getDatabasePath("1").getParentFile().getParentFile(), str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.AlY.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_full_screen_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles2) {
                    if (zDSW) {
                        try {
                            C6135vc.m57516tN(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        String strReplace = file2.getName().replace(".xml", "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.f65694Sg.deleteSharedPreferences(strReplace);
                        } else {
                            this.f65694Sg.getSharedPreferences(strReplace, 0).edit().clear().apply();
                            C6135vc.m57516tN(file2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File cacheDir = this.f65694Sg.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.AlY.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("full_screen_video_cache");
                    }
                    return false;
                }
            })) == null) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                try {
                    C6135vc.m57516tN(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void YFl(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
        if (yFl == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        String strYFl = yFl.YFl();
        try {
            this.f65695tN.YFl(adSlot.getCodeId(), yFl.YoT().toString(), strYFl);
        } catch (Throwable unused) {
        }
    }

    public void YFl(final Wwa wwa, final YFl<Object> yFl) {
        this.AlY.put(wwa, Long.valueOf(SystemClock.elapsedRealtime()));
        if (wwa.BPI() == null || TextUtils.isEmpty(wwa.BPI().m55741v())) {
            if (yFl != null) {
                yFl.YFl(false, null);
            }
            YFl(false, wwa, -1L, null);
        } else {
            String strM55741v = wwa.BPI().m55741v();
            File fileYFl = YFl(wwa.BPI().m55745z(), wwa.dBO());
            com.bytedance.sdk.component.DSW.p111Sg.YFl yFlAlY = C6859tN.YFl().m59796Sg().AlY();
            yFlAlY.m56729Sg(strM55741v);
            yFlAlY.YFl(fileYFl.getParent(), fileYFl.getName());
            yFlAlY.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.AlY.4
                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                    if (c5913Sg.m56721vc() && c5913Sg.m56722wN() != null && c5913Sg.m56722wN().exists()) {
                        YFl yFl2 = yFl;
                        if (yFl2 != null) {
                            yFl2.YFl(true, null);
                        }
                        AlY.this.YFl(true, wwa, c5913Sg.YFl(), c5913Sg.m56719Sg());
                        return;
                    }
                    YFl yFl3 = yFl;
                    if (yFl3 != null) {
                        yFl3.YFl(false, null);
                    }
                    AlY.this.YFl(false, wwa, c5913Sg.YFl(), c5913Sg.m56719Sg());
                }

                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                    YFl yFl2 = yFl;
                    if (yFl2 != null) {
                        yFl2.YFl(false, null);
                    }
                    AlY.this.YFl(false, wwa, -2L, iOException.getMessage());
                }
            });
        }
    }

    public void YFl(String str) {
        this.f65695tN.m58324wN(str);
    }

    public void YFl(String str, Wwa wwa) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM58321Sg = this.f65695tN.m58321Sg(str);
        String strIvp = wwa != null ? wwa.ivp() : "";
        if (TextUtils.isEmpty(strM58321Sg) || TextUtils.isEmpty(strIvp) || strM58321Sg.equals(strIvp)) {
            this.f65695tN.DSW(str);
        }
    }
}
