package com.bytedance.sdk.openadsdk.core.p161GA.p163tN;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6126YI;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.component.utils.pDU;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.json.C13832nb;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {
    private static volatile YFl YFl;

    /* JADX INFO: renamed from: Sg */
    private String f66222Sg;

    /* JADX INFO: renamed from: tN */
    private final Map<Wwa, C6622Sg> f66223tN = Collections.synchronizedMap(new HashMap());
    private final Map<String, JSONObject> AlY = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: wN */
    private final AtomicBoolean f66225wN = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vc */
    private final Set<String> f66224vc = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<String, com.bytedance.sdk.component.DSW.p111Sg.YFl> DSW = new ConcurrentHashMap<>();
    private final Map<String, String> qsH = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.tN.YFl$Sg */
    /* JADX INFO: loaded from: classes6.dex */
    private static class C6622Sg {
        long AlY;

        /* JADX INFO: renamed from: Sg */
        long f66233Sg;
        long YFl;

        /* JADX INFO: renamed from: tN */
        long f66234tN;

        private C6622Sg() {
        }

        public C6622Sg AlY(long j3) {
            this.AlY = j3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public long m58894Sg() {
            return this.AlY - this.f66234tN;
        }

        /* JADX INFO: renamed from: Sg */
        public C6622Sg m58895Sg(long j3) {
            this.f66233Sg = j3;
            return this;
        }

        public long YFl() {
            return this.f66233Sg - this.YFl;
        }

        public C6622Sg YFl(long j3) {
            this.YFl = j3;
            return this;
        }

        /* JADX INFO: renamed from: tN */
        public C6622Sg m58896tN(long j3) {
            this.f66234tN = j3;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.tN.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes6.dex */
    public interface InterfaceC28299YFl {
    }

    private YFl() {
    }

    private String AlY() {
        if (TextUtils.isEmpty(this.f66222Sg)) {
            try {
                File file = new File(C6707lG.YFl().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.f66222Sg = file.getAbsolutePath();
            } catch (Throwable th) {
                YoT.YFl("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.f66222Sg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY(File file) {
        m58891wN(file);
        try {
            NjR.m58904Sg().pDU().YFl(file);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m58884Sg(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public static YFl YFl() {
        if (YFl == null) {
            synchronized (YFl.class) {
                try {
                    if (YFl == null) {
                        YFl = new YFl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File YFl(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return m58884Sg(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    private String YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit != null && strArrSplit.length == 2) {
            String str2 = strArrSplit[0];
            if (str2 != null && str2.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                str = str.substring(0, strArrSplit.length - 1);
            }
            String str3 = strArrSplit[0];
            if (str3 != null && str3.endsWith("index.html")) {
                str = strArrSplit[0];
            }
        }
        return str.replace("index.html", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject YFl(File file, boolean z2) {
        byte[] bArrAlY;
        try {
            if (!m58884Sg(file) || (bArrAlY = C6135vc.AlY(file)) == null || bArrAlY.length <= 0) {
                return null;
            }
            String strM57484tN = TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat") ? com.bytedance.sdk.component.utils.YFl.m57484tN(new String(bArrAlY)) : com.bytedance.sdk.component.AlY.YFl.m56717Sg(new String(bArrAlY), com.bytedance.sdk.openadsdk.core.YFl.m58975Sg());
            if (TextUtils.isEmpty(strM57484tN)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM57484tN);
            if (z2 && jSONObject.length() > 0) {
                this.AlY.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final InterfaceC28299YFl interfaceC28299YFl, final boolean z2) {
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.tN.YFl.3
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    private boolean YFl(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.AlY.get(str);
            if (jSONObject == null) {
                return true;
            }
            String strOptString = jSONObject.optString(str2);
            if (strOptString != null && strOptString.equalsIgnoreCase(C6136wN.YFl(file))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public File m58885tN(File file) {
        File[] fileArrListFiles;
        if (file != null && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.isFile() && "index.html".equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : fileArrListFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return m58885tN(file3);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public String m58886tN() {
        File file = new File(AlY(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: wN */
    private void m58891wN(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58892Sg() {
        if (this.f66225wN.get()) {
            return;
        }
        C6979mn.YFl(new qsH("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.GA.tN.YFl.1
            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                try {
                    String strM58886tN = YFl.this.m58886tN();
                    if (!TextUtils.isEmpty(strM58886tN)) {
                        File file = new File(strM58886tN);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null) {
                                    try {
                                        File fileM58885tN = YFl.this.m58885tN(file2);
                                        if (fileM58885tN != null && fileM58885tN.exists()) {
                                            YFl.this.qsH.put(file2.getName(), fileM58885tN.getAbsolutePath());
                                        }
                                        YFl.this.YFl(YFl.this.YFl(fileM58885tN), true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                YFl.this.f66225wN.set(true);
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public void m58893Sg(Wwa wwa) {
        if (wwa == null || wwa.BPI() == null || TextUtils.isEmpty(wwa.BPI().m55726g()) || !com.bytedance.sdk.openadsdk.aIu.YFl.YFl("can_cancel_playable", false)) {
            return;
        }
        com.bytedance.sdk.component.DSW.p111Sg.YFl yFl = this.DSW.get(wwa.BPI().m55726g());
        if (yFl != null) {
            yFl.m56731tN();
        }
    }

    public WebResourceResponse YFl(String str, String str2, String str3) {
        File fileM58885tN;
        try {
            if (this.f66225wN.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                try {
                    if ((str3.startsWith("http://") || str3.startsWith("https://")) && str3.contains("?")) {
                        str3 = str3.split("\\?")[0];
                        if (str3.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                            str3 = str3.substring(0, str3.length() - 1);
                        }
                    }
                } catch (Throwable unused) {
                }
                String strYFl = pDU.YFl(C6707lG.YFl(), str3);
                if (TextUtils.isEmpty(strYFl)) {
                    return null;
                }
                String strYFl2 = C6136wN.YFl(str);
                if (TextUtils.isEmpty(strYFl2)) {
                    return null;
                }
                String str4 = this.qsH.get(strYFl2);
                if (TextUtils.isEmpty(str4)) {
                    fileM58885tN = m58885tN(new File(m58886tN(), strYFl2));
                    if (fileM58885tN != null && fileM58885tN.exists()) {
                        this.qsH.put(strYFl2, fileM58885tN.getAbsolutePath());
                    }
                } else {
                    fileM58885tN = new File(str4);
                }
                if (fileM58885tN != null && fileM58885tN.exists()) {
                    String strYFl3 = YFl(str2);
                    if (TextUtils.isEmpty(strYFl3)) {
                        return null;
                    }
                    String strReplace = str3.replace(strYFl3, "");
                    if (!TextUtils.isEmpty(strReplace) && !strReplace.startsWith("https://") && !strReplace.startsWith("http://")) {
                        File file = new File(fileM58885tN, strReplace);
                        if (file.exists() && YFl(strYFl2, strReplace, file) && file.getCanonicalPath().startsWith(fileM58885tN.getCanonicalPath())) {
                            return new WebResourceResponse(strYFl, C13832nb.f102272N, new FileInputStream(file));
                        }
                    }
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            YoT.YFl("PlayableCache", "playable intercept error: ", th);
        }
    }

    @SuppressLint({"[ByDesign4.2]BadDomainNameVerifier"})
    public void YFl(final Wwa wwa, final InterfaceC28299YFl interfaceC28299YFl) {
        File file;
        if (wwa == null || wwa.BPI() == null || TextUtils.isEmpty(wwa.BPI().m55726g())) {
            C6618Sg.YFl(wwa, -701, (String) null);
            YFl(interfaceC28299YFl, false);
            return;
        }
        final String strM55726g = wwa.BPI().m55726g();
        if (this.f66224vc.contains(strM55726g)) {
            return;
        }
        this.f66223tN.put(wwa, new C6622Sg().YFl(System.currentTimeMillis()));
        C6618Sg.YFl(wwa);
        String strYFl = C6136wN.YFl(strM55726g);
        final File file2 = new File(m58886tN(), strYFl);
        String str = this.qsH.get(strYFl);
        if (TextUtils.isEmpty(str)) {
            file = m58885tN(file2);
            if (file != null && file.exists()) {
                this.qsH.put(strYFl, file.getAbsolutePath());
            }
        } else {
            file = new File(str);
        }
        if (file != null && file.exists()) {
            C6618Sg.YFl(wwa, -702, (String) null);
            m58891wN(file2);
            this.f66223tN.remove(wwa);
            YFl(interfaceC28299YFl, true);
            return;
        }
        try {
            C6135vc.m57516tN(file2);
        } catch (Throwable unused) {
        }
        this.f66224vc.add(strM55726g);
        File file3 = new File(AlY(), strYFl + ".zip");
        com.bytedance.sdk.component.DSW.p111Sg.YFl yFlAlY = C6859tN.YFl().m59796Sg().AlY();
        this.DSW.put(strM55726g, yFlAlY);
        yFlAlY.m56729Sg(strM55726g);
        yFlAlY.YFl(file3.getParent(), file3.getName());
        yFlAlY.YFl(7);
        yFlAlY.YFl("playable_download");
        yFlAlY.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.GA.tN.YFl.2
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, final C5913Sg c5913Sg) {
                YFl.this.f66224vc.remove(strM55726g);
                YFl.this.DSW.remove(strM55726g);
                final C6622Sg c6622Sg = (C6622Sg) YFl.this.f66223tN.remove(wwa);
                if (c6622Sg != null) {
                    c6622Sg.m58895Sg(System.currentTimeMillis());
                }
                if (c5913Sg.m56721vc() && c5913Sg.m56722wN() != null && c5913Sg.m56722wN().exists()) {
                    C6979mn.m60174Sg(new qsH("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.GA.tN.YFl.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean z2;
                            long jYFl;
                            long jM58894Sg;
                            try {
                                C6622Sg c6622Sg2 = c6622Sg;
                                if (c6622Sg2 != null) {
                                    c6622Sg2.m58896tN(System.currentTimeMillis());
                                }
                                C6126YI.YFl(c5913Sg.m56722wN().getAbsolutePath(), file2.getAbsolutePath());
                                C6622Sg c6622Sg3 = c6622Sg;
                                if (c6622Sg3 != null) {
                                    c6622Sg3.AlY(System.currentTimeMillis());
                                }
                                C6622Sg c6622Sg4 = c6622Sg;
                                if (c6622Sg4 != null) {
                                    jYFl = c6622Sg4.YFl();
                                    jM58894Sg = c6622Sg.m58894Sg();
                                } else {
                                    jYFl = 0;
                                    jM58894Sg = 0;
                                }
                                C6618Sg.YFl(wwa, jYFl, jM58894Sg);
                                C66202 c66202 = C66202.this;
                                YFl.this.AlY(file2);
                                z2 = true;
                                try {
                                    C66202 c66203 = C66202.this;
                                    File fileM58885tN = YFl.this.m58885tN(file2);
                                    if (fileM58885tN != null && fileM58885tN.exists()) {
                                        YFl.this.qsH.put(file2.getName(), fileM58885tN.getAbsolutePath());
                                    }
                                    YFl.this.YFl(YFl.this.YFl(fileM58885tN), true);
                                } catch (Throwable unused2) {
                                }
                            } catch (Throwable th) {
                                YoT.YFl("PlayableCache", "unzip error: ", th);
                                C6618Sg.YFl(wwa, -704, th.getMessage());
                                z2 = false;
                            }
                            try {
                                c5913Sg.m56722wN().delete();
                            } catch (Throwable unused3) {
                            }
                            C66202 c66204 = C66202.this;
                            YFl.this.YFl(interfaceC28299YFl, z2);
                        }
                    });
                } else {
                    C6618Sg.YFl(wwa, c5913Sg.YFl() != 0 ? c5913Sg.YFl() : -700, (String) null);
                    YFl.this.YFl(interfaceC28299YFl, false);
                }
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                YFl.this.f66224vc.remove(strM55726g);
                YFl.this.DSW.remove(strM55726g);
                YFl.this.f66223tN.remove(wwa);
                C6618Sg.YFl(wwa, -700, iOException.getMessage());
                YFl.this.YFl(interfaceC28299YFl, false);
            }
        });
    }

    public boolean YFl(Wwa wwa) {
        if (this.f66225wN.get() && wwa != null && wwa.BPI() != null && wwa.BPI().m55726g() != null) {
            try {
                if (!TextUtils.isEmpty(this.qsH.get(C6136wN.YFl(wwa.BPI().m55726g())))) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
