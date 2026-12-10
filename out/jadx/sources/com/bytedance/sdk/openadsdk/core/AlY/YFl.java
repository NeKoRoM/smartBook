package com.bytedance.sdk.openadsdk.core.AlY;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.p163tN.C6623tN;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.AlY;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.google.android.gms.games.GamesActivityResultCodes;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {
    private final List<String> YFl = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: Sg */
    private final C6623tN f66063Sg = new C6623tN(5, 5, true);

    /* JADX INFO: renamed from: tN */
    private final ConcurrentHashMap<String, Long> f66064tN = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.AlY.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes14.dex */
    private static class C28295YFl {
        private static final YFl YFl = new YFl();
    }

    public static YFl YFl() {
        return C28295YFl.YFl;
    }

    private File YFl(Context context, boolean z2) {
        String str;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (C6863Sg.m59812tN()) {
            str = name + "/music";
        } else {
            str = name + "//music";
        }
        return C6135vc.YFl(context, z2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final int i3, final long j3, final int i4, final String str) {
        C6897tN.YFl("music_preload_finish", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.AlY.YFl.3
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i3);
                long j4 = j3;
                if (j4 != -1) {
                    jSONObject.put("load_duration", j4);
                }
                AlY alYM59842Sg = AlY.m59839Sg().YFl("music_preload_finish").m59842Sg(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    alYM59842Sg.m59841Sg(i4);
                    alYM59842Sg.m59847vc(str);
                }
                alYM59842Sg.YFl();
                return alYM59842Sg;
            }
        });
    }

    private void YFl(Wwa wwa) {
        Wwa.YFl yFlMo59327lu;
        String strM59390eT;
        if (wwa == null || (yFlMo59327lu = wwa.mo59327lu()) == null || (strM59390eT = yFlMo59327lu.m59390eT()) == null || !strM59390eT.contains("music_url")) {
            return;
        }
        m58640tN();
        String strAlY = yFlMo59327lu.AlY();
        if (TextUtils.isEmpty(strAlY)) {
            try {
                new JSONObject().put("result", 0);
            } catch (JSONException e3) {
                YoT.YFl("MusicCacheManager", e3.getMessage());
            }
            YFl(0, -1L, GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED, "music url string is null");
            return;
        }
        File fileM58638Sg = m58638Sg(strAlY);
        if (fileM58638Sg == null) {
            return;
        }
        fileM58638Sg.getPath();
        if (YFl(fileM58638Sg)) {
            YFl(2, -1L, -1, null);
        } else {
            YFl(wwa, strAlY, fileM58638Sg);
        }
    }

    private void YFl(Wwa wwa, String str, File file) {
        if (m58637tN(str)) {
            this.f66064tN.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.DSW.p111Sg.YFl yFlAlY = C6859tN.YFl().m59796Sg().AlY();
            yFlAlY.m56729Sg(str);
            yFlAlY.YFl(file.getParent(), file.getName());
            yFlAlY.m56732tN(str);
            this.YFl.add(str);
            yFlAlY.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.AlY.YFl.1
                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                    c5913Sg.m56720tN();
                    c5913Sg.YFl();
                    String strM56728Sg = abstractC5917tN.m56728Sg();
                    Long l2 = (Long) YFl.this.f66064tN.get(strM56728Sg);
                    if (c5913Sg.m56721vc() && c5913Sg.m56722wN() != null && c5913Sg.m56722wN().exists()) {
                        c5913Sg.m56722wN();
                        if (l2 != null) {
                            YFl.this.f66064tN.remove(strM56728Sg);
                            YFl.this.YFl(1, SystemClock.elapsedRealtime() - l2.longValue(), -1, null);
                        }
                        try {
                            C6135vc.m57515Sg(c5913Sg.m56722wN());
                        } catch (IOException e3) {
                            YoT.YFl("MusicCacheManager", e3.getMessage());
                        }
                    }
                    if (c5913Sg.m56721vc() || l2 == null) {
                        return;
                    }
                    YFl.this.YFl(0, SystemClock.elapsedRealtime() - l2.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                    Long l2 = (Long) YFl.this.f66064tN.get(abstractC5917tN.m56728Sg());
                    if (l2 != null) {
                        YFl.this.YFl(0, SystemClock.elapsedRealtime() - l2.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private boolean YFl(File file) {
        return file.exists() && file.length() != 0;
    }

    /* JADX INFO: renamed from: tN */
    private boolean m58637tN(String str) {
        return !this.YFl.contains(str);
    }

    /* JADX INFO: renamed from: Sg */
    public File m58638Sg(String str) {
        String str2;
        String strYFl = C6136wN.YFl(str);
        if (strYFl == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (C6863Sg.m59812tN()) {
            str2 = name + "/music/";
        } else {
            str2 = name + "//music/";
        }
        return C6135vc.YFl(C6707lG.YFl(), C6863Sg.m59812tN(), str2, strYFl);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58639Sg() {
        File fileYFl = YFl(C6707lG.YFl(), C6863Sg.m59812tN());
        fileYFl.getAbsolutePath();
        try {
            this.f66063Sg.YFl(fileYFl);
        } catch (IOException e3) {
            YoT.YFl("MusicCacheManager", "trimFileCache fail", e3);
        }
    }

    public InputStream YFl(String str) {
        File fileM58638Sg = m58638Sg(str);
        if (fileM58638Sg != null && YFl(fileM58638Sg)) {
            try {
                return new FileInputStream(fileM58638Sg);
            } catch (Exception e3) {
                YoT.YFl("MusicCacheManager", e3.getMessage());
            }
        }
        return null;
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
        List<Wwa> listM59407tN = yFl.m59407tN();
        if (listM59407tN == null || listM59407tN.size() == 0) {
            return;
        }
        for (int i3 = 0; i3 < listM59407tN.size(); i3++) {
            Wwa wwa = listM59407tN.get(i3);
            if (wwa != null) {
                YFl(wwa);
            }
        }
    }

    public void YFl(final boolean z2) {
        C6897tN.YFl("music_cache", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.AlY.YFl.4
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z2);
                AlY alYM59842Sg = AlY.m59839Sg().YFl("music_cache").m59842Sg(jSONObject.toString());
                alYM59842Sg.YFl();
                return alYM59842Sg;
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public void m58640tN() {
        C6897tN.YFl("music_preload_start", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.AlY.YFl.2
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                AlY alYYFl = AlY.m59839Sg().YFl("music_preload_start");
                alYYFl.YFl();
                return alYYFl;
            }
        });
    }
}
