package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.rkt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.core.C6638Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.core.model.C6714bZ;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.aIu;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p151Sg.C6280Sg;
import com.bytedance.sdk.openadsdk.p178lG.YFl.C6855Sg;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.bytedance.sdk.openadsdk.utils.pDU;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.vc */
/* JADX INFO: loaded from: classes13.dex */
public class C6579vc {
    private static volatile C6579vc YFl;
    private final Context AlY;

    /* JADX INFO: renamed from: Sg */
    private final C6280Sg f66033Sg;

    /* JADX INFO: renamed from: tN */
    private final InterfaceC6741qO<com.bytedance.sdk.openadsdk.AlY.YFl> f66034tN;

    /* JADX INFO: renamed from: wN */
    private final Map<String, AtomicInteger> f66035wN = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.vc$AlY */
    /* JADX INFO: loaded from: classes10.dex */
    public interface AlY {
        void YFl(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.vc$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    public interface Sg {
        void YFl();

        void YFl(@Nullable C6855Sg c6855Sg);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.vc$YFl */
    /* JADX INFO: loaded from: classes14.dex */
    private class YFl extends qsH {

        /* JADX INFO: renamed from: Sg */
        private final com.bytedance.sdk.openadsdk.component.p160wN.YFl f66052Sg;

        public YFl(com.bytedance.sdk.openadsdk.component.p160wN.YFl yFl) {
            super("App Open Ad Write Cache");
            this.f66052Sg = yFl;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad_materialMeta", "material" + this.f66052Sg.YFl(), com.bytedance.sdk.component.utils.YFl.YFl(this.f66052Sg.m58636Sg().mo59336ni()).toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.vc$tN */
    /* JADX INFO: loaded from: classes14.dex */
    interface tN {
        void YFl();

        void YFl(int i3, String str);
    }

    private C6579vc(Context context) {
        if (context != null) {
            this.AlY = context.getApplicationContext();
        } else {
            this.AlY = C6707lG.YFl();
        }
        this.f66033Sg = new C6280Sg(10, 8, true);
        this.f66034tN = C6707lG.m59192tN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58617Sg(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.f66035wN.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.f66035wN.put(adSlot.getCodeId(), atomicInteger);
    }

    /* JADX INFO: renamed from: Sg */
    private void m58619Sg(com.bytedance.sdk.openadsdk.component.p160wN.YFl yFl) {
        C6979mn.YFl(new YFl(yFl), 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58620Sg(@NonNull final Wwa wwa, final AdSlot adSlot, final C6714bZ c6714bZ) {
        final int iMo59319kU = wwa.mo59319kU();
        YFl(wwa, c6714bZ, new Sg() { // from class: com.bytedance.sdk.openadsdk.component.vc.5
            @Override // com.bytedance.sdk.openadsdk.component.C6579vc.Sg
            public void YFl() {
                C6579vc.this.m58617Sg(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.C6579vc.Sg
            public void YFl(C6855Sg c6855Sg) {
                com.bytedance.sdk.openadsdk.component.p160wN.YFl yFl = new com.bytedance.sdk.openadsdk.component.p160wN.YFl(iMo59319kU, wwa);
                C6579vc.this.YFl(yFl);
                com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(yFl.m58636Sg(), 1, c6714bZ);
                C6579vc.this.m58617Sg(adSlot);
            }
        });
    }

    public static C6579vc YFl(Context context) {
        if (YFl == null) {
            synchronized (C6579vc.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6579vc(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(@NonNull final Wwa wwa, final AdSlot adSlot, final C6714bZ c6714bZ) {
        final int iMo59319kU = wwa.mo59319kU();
        YFl(wwa, adSlot, c6714bZ, new tN() { // from class: com.bytedance.sdk.openadsdk.component.vc.4
            @Override // com.bytedance.sdk.openadsdk.component.C6579vc.tN
            public void YFl() {
                com.bytedance.sdk.openadsdk.component.p160wN.YFl yFl = new com.bytedance.sdk.openadsdk.component.p160wN.YFl(iMo59319kU, wwa);
                C6579vc.this.YFl(yFl);
                com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(yFl.m58636Sg(), 1, c6714bZ);
                C6579vc.this.m58617Sg(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.C6579vc.tN
            public void YFl(int i3, String str) {
                C6579vc.this.m58617Sg(adSlot);
            }
        });
    }

    public static void YFl(Wwa wwa, AlY alY) {
        YFl(wwa, alY, 0);
    }

    public static void YFl(Wwa wwa, final AlY alY, final int i3) {
        String strM55743x = wwa.BPI().m55743x();
        if (TextUtils.isEmpty(strM55743x)) {
            return;
        }
        com.bytedance.sdk.openadsdk.NjR.AlY.YFl(strM55743x).YFl(wwa.BPI().m55710E()).mo57736Sg(wwa.BPI().m55730k()).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).mo57738tN(2).YFl(new com.bytedance.sdk.component.p138wN.qsH() { // from class: com.bytedance.sdk.openadsdk.component.vc.2
            @Override // com.bytedance.sdk.component.p138wN.qsH
            public Bitmap YFl(Bitmap bitmap) {
                return i3 <= 0 ? bitmap : com.bytedance.sdk.component.adexpress.AlY.YFl.YFl(C6707lG.YFl(), bitmap, i3);
            }
        }).YFl(new C6277Sg(wwa, strM55743x, new rkt<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.component.vc.1
            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(int i4, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
                AlY alY2;
                if (interfaceC6197eT == null || interfaceC6197eT.mo57732Sg() == null || interfaceC6197eT.mo57733tN() == null || (alY2 = alY) == null) {
                    return;
                }
                alY2.YFl(interfaceC6197eT.mo57732Sg());
            }
        }));
    }

    /* JADX INFO: renamed from: tN */
    private int m58621tN(AdSlot adSlot) {
        StringBuilder sb = new StringBuilder("material_expiration_time");
        sb.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", sb.toString(), -1L) == -1 ? 0 : 1;
    }

    public boolean AlY(int i3) {
        return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "image_has_cached".concat(String.valueOf(i3)), false);
    }

    public void DSW(int i3) {
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad_materialMeta", "material".concat(String.valueOf(i3)));
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "material_expiration_time".concat(String.valueOf(i3)));
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "video_has_cached".concat(String.valueOf(i3)));
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "image_has_cached".concat(String.valueOf(i3)));
    }

    /* JADX INFO: renamed from: Sg */
    public String m58622Sg() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (C6863Sg.m59812tN()) {
            return name + "/openad_image_cache/";
        }
        return name + "//openad_image_cache/";
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m58623Sg(int i3) {
        return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "video_has_cached".concat(String.valueOf(i3)), false);
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m58624Sg(Wwa wwa) {
        if (wwa == null || wwa.mo59284VB() == null || wwa.mo59284VB().size() == 0 || TextUtils.isEmpty(wwa.mo59284VB().get(0).YFl())) {
            return false;
        }
        C6709EH c6709eh = wwa.mo59284VB().get(0);
        return YFl(c6709eh.YFl(), c6709eh.DSW());
    }

    @Nullable
    public String YFl(Wwa wwa) {
        if (wwa != null && wwa.BPI() != null && !TextUtils.isEmpty(wwa.BPI().m55741v())) {
            String strM55741v = wwa.BPI().m55741v();
            String strM55745z = wwa.BPI().m55745z();
            if (TextUtils.isEmpty(strM55745z)) {
                strM55745z = C6136wN.YFl(strM55741v);
            }
            File fileYFl = com.bytedance.sdk.openadsdk.component.DSW.YFl.YFl(strM55745z);
            if (fileYFl.exists() && fileYFl.isFile()) {
                return fileYFl.getAbsolutePath();
            }
        }
        return null;
    }

    public void YFl() {
        File[] fileArrListFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.AlY.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.vc.8
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    return name.contains("openad_image_cache") || name.contains("openad_video_cache");
                }
            })) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    C6135vc.m57516tN(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public void YFl(int i3) {
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "video_has_cached".concat(String.valueOf(i3)), Boolean.TRUE);
    }

    public void YFl(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.f66035wN.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        if (atomicInteger.get() + m58621tN(adSlot) > 0) {
            return;
        }
        atomicInteger.incrementAndGet();
        this.f66035wN.put(adSlot.getCodeId(), atomicInteger);
        final C6714bZ c6714bZ = new C6714bZ();
        c6714bZ.YFl(C6987zB.YFl());
        aIu aiu = new aIu();
        aiu.f66717nc = c6714bZ;
        aiu.AlY = 2;
        aiu.qsH = 2;
        this.f66034tN.YFl(adSlot, aiu, 3, new InterfaceC6741qO.YFl() { // from class: com.bytedance.sdk.openadsdk.component.vc.3
            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(int i3, String str) {
                C6579vc.this.m58617Sg(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, C6712Sg c6712Sg) {
                if (yFl == null || yFl.m59407tN() == null || yFl.m59407tN().size() == 0) {
                    c6712Sg.YFl(-3);
                    C6712Sg.YFl(c6712Sg);
                    return;
                }
                Wwa wwa = yFl.m59407tN().get(0);
                if (wwa == null || !wwa.mo59293Zu()) {
                    if (Wwa.m59383wN(wwa)) {
                        C6579vc.this.YFl(wwa, adSlot, c6714bZ);
                        return;
                    } else {
                        C6579vc.this.m58620Sg(wwa, adSlot, c6714bZ);
                        return;
                    }
                }
                com.bytedance.sdk.openadsdk.component.p160wN.YFl yFl2 = new com.bytedance.sdk.openadsdk.component.p160wN.YFl(wwa.mo59319kU(), wwa);
                C6579vc.this.YFl(yFl2);
                com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(yFl2.m58636Sg(), 1, c6714bZ);
                C6579vc.this.m58617Sg(adSlot);
            }
        });
    }

    public void YFl(com.bytedance.sdk.openadsdk.component.p160wN.YFl yFl) {
        if (yFl.m58636Sg() == null || Wwa.m59382vc(yFl.m58636Sg())) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "material_expiration_time" + yFl.YFl(), Long.valueOf(yFl.m58636Sg().mo59289YP()));
        m58619Sg(yFl);
    }

    public void YFl(@NonNull final Wwa wwa, AdSlot adSlot, final C6714bZ c6714bZ, final tN tNVar) {
        final C6987zB c6987zBYFl = C6987zB.YFl();
        final int iMo59319kU = wwa.mo59319kU();
        C5500Sg c5500SgBPI = wwa.BPI();
        String strM55741v = c5500SgBPI.m55741v();
        String strM55745z = c5500SgBPI.m55745z();
        if (TextUtils.isEmpty(strM55745z)) {
            strM55745z = C6136wN.YFl(strM55741v);
        }
        final File fileYFl = com.bytedance.sdk.openadsdk.component.DSW.YFl.YFl(strM55745z);
        if (fileYFl.exists()) {
            com.bytedance.sdk.openadsdk.component.DSW.YFl.YFl(fileYFl);
            YFl(iMo59319kU);
            long jM60195tN = c6987zBYFl.m60195tN();
            if (c6714bZ != null) {
                c6714bZ.YFl(jM60195tN);
                c6714bZ.YFl(1);
            }
            tNVar.YFl();
            YFl(wwa, (AlY) null);
            return;
        }
        if (C6707lG.AlY().mo59645YI(String.valueOf(iMo59319kU)) && !C6122EH.AlY(C6707lG.YFl())) {
            tNVar.YFl(100, "OnlyWifi");
            return;
        }
        C6613Sg c6613SgYFl = Wwa.YFl(fileYFl.getParent(), wwa);
        c6613SgYFl.YFl("material_meta", wwa);
        c6613SgYFl.YFl("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, new com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl() { // from class: com.bytedance.sdk.openadsdk.component.vc.6
            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55771Sg(C5501tN c5501tN, int i3) {
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
            public void YFl(C5501tN c5501tN, int i3) {
                C6579vc.this.YFl(iMo59319kU);
                long jM60195tN2 = c6987zBYFl.m60195tN();
                com.bytedance.sdk.openadsdk.component.AlY.YFl.m58294Sg(wwa, jM60195tN2, true);
                C6714bZ c6714bZ2 = c6714bZ;
                if (c6714bZ2 != null) {
                    c6714bZ2.YFl(jM60195tN2);
                    c6714bZ.YFl(2);
                }
                tNVar.YFl();
                C6579vc.YFl(wwa, (AlY) null);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
            public void YFl(C5501tN c5501tN, int i3, String str) {
                long jM60195tN2 = c6987zBYFl.m60195tN();
                com.bytedance.sdk.openadsdk.component.AlY.YFl.m58294Sg(wwa, jM60195tN2, false);
                C6714bZ c6714bZ2 = c6714bZ;
                if (c6714bZ2 != null) {
                    c6714bZ2.YFl(jM60195tN2);
                }
                tNVar.YFl(i3, str);
                try {
                    if (fileYFl.exists() && fileYFl.isFile()) {
                        C6135vc.m57516tN(fileYFl);
                    }
                } catch (Throwable unused) {
                }
            }
        });
        if (Build.VERSION.SDK_INT < 23) {
            YFl(new File(C5499tN.m55698c().getCacheDir(), "proxy_cache"));
            YFl(iMo59319kU);
            long jM60195tN2 = c6987zBYFl.m60195tN();
            com.bytedance.sdk.openadsdk.component.AlY.YFl.m58294Sg(wwa, jM60195tN2, true);
            if (c6714bZ != null) {
                c6714bZ.YFl(jM60195tN2);
                c6714bZ.YFl(2);
            }
            tNVar.YFl();
            YFl(wwa, (AlY) null);
        }
    }

    public void YFl(final Wwa wwa, final C6714bZ c6714bZ, final Sg sg) {
        final C6987zB c6987zBYFl = C6987zB.YFl();
        final int iMo59319kU = wwa.mo59319kU();
        C6709EH c6709eh = wwa.mo59284VB().get(0);
        String strDSW = c6709eh.DSW();
        String strYFl = c6709eh.YFl();
        int iM59200Sg = c6709eh.m59200Sg();
        int iM59203tN = c6709eh.m59203tN();
        String strYFl2 = TextUtils.isEmpty(strDSW) ? C6136wN.YFl(strYFl) : strDSW;
        if (TextUtils.isEmpty(strYFl2)) {
            if (sg != null) {
                sg.YFl();
                return;
            }
            return;
        }
        File fileM58298Sg = com.bytedance.sdk.openadsdk.component.DSW.YFl.m58298Sg(strYFl2);
        if (!YFl(strYFl, strDSW)) {
            pDU.YFl(new com.bytedance.sdk.openadsdk.p178lG.YFl(strYFl, c6709eh.DSW()), iM59200Sg, iM59203tN, new pDU.YFl() { // from class: com.bytedance.sdk.openadsdk.component.vc.7
                @Override // com.bytedance.sdk.openadsdk.utils.pDU.YFl
                @MainThread
                public void YFl() {
                    com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(wwa, c6987zBYFl.m60195tN(), false);
                    sg.YFl();
                }

                @Override // com.bytedance.sdk.openadsdk.utils.pDU.YFl
                @MainThread
                public void YFl(@NonNull C6855Sg c6855Sg) {
                    if (!c6855Sg.AlY()) {
                        com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(wwa, c6987zBYFl.m60195tN(), false);
                        sg.YFl();
                        return;
                    }
                    C6579vc.this.m58625tN(iMo59319kU);
                    long jM60195tN = c6987zBYFl.m60195tN();
                    com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(wwa, jM60195tN, true);
                    C6714bZ c6714bZ2 = c6714bZ;
                    if (c6714bZ2 != null) {
                        c6714bZ2.YFl(jM60195tN);
                        c6714bZ.YFl(2);
                    }
                    sg.YFl(c6855Sg);
                }
            }, fileM58298Sg.getParent());
            return;
        }
        m58625tN(iMo59319kU);
        long jM60195tN = c6987zBYFl.m60195tN();
        if (c6714bZ != null) {
            c6714bZ.YFl(jM60195tN);
            c6714bZ.YFl(1);
        }
        sg.YFl(null);
    }

    public void YFl(File file) {
        try {
            this.f66033Sg.YFl(file);
        } catch (IOException e3) {
            YoT.YFl("TTAppOpenAdCacheManager", "trimFileCache fail", e3);
        }
    }

    public boolean YFl(String str, String str2) {
        boolean z2;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = C6136wN.YFl(str);
            }
            File fileM58298Sg = com.bytedance.sdk.openadsdk.component.DSW.YFl.m58298Sg(str2);
            InputStream inputStreamYFl = com.bytedance.sdk.openadsdk.NjR.AlY.YFl(str, str2);
            if (inputStreamYFl != null) {
                try {
                    inputStreamYFl.close();
                } catch (IOException e3) {
                    YoT.YFl("TTAppOpenAdCacheManager", e3.getMessage());
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (com.bytedance.sdk.openadsdk.NjR.AlY.YFl(str, str2, fileM58298Sg.getParent())) {
                    return true;
                }
                if (new File(fileM58298Sg.getPath() + ".0").exists()) {
                    return true;
                }
            }
            return z2;
        } catch (Exception e4) {
            YoT.YFl("TTAppOpenAdCacheManager", e4.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58625tN(int i3) {
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "image_has_cached".concat(String.valueOf(i3)), Boolean.TRUE);
    }

    @Nullable
    /* JADX INFO: renamed from: vc */
    public Wwa m58626vc(int i3) {
        String strM57484tN;
        String strM59799Sg = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("tt_openad_materialMeta", "material".concat(String.valueOf(i3)), null);
        if (!TextUtils.isEmpty(strM59799Sg)) {
            try {
                strM57484tN = com.bytedance.sdk.component.utils.YFl.m57484tN(new JSONObject(strM59799Sg).optString(PglCryptUtils.KEY_MESSAGE));
            } catch (JSONException e3) {
                YoT.YFl("TTAppOpenAdCacheManager", e3.getMessage());
                strM57484tN = null;
            }
            if (!TextUtils.isEmpty(strM57484tN)) {
                try {
                    Wwa wwaYFl = C6638Sg.YFl(new JSONObject(strM57484tN));
                    if (wwaYFl != null) {
                        return wwaYFl;
                    }
                } catch (JSONException e4) {
                    YoT.YFl("TTAppOpenAdCacheManager", e4.getMessage());
                }
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: wN */
    public Wwa m58627wN(int i3) {
        long jYFl = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_openad", "material_expiration_time".concat(String.valueOf(i3)), -1L);
        Wwa wwaM58626vc = m58626vc(i3);
        if (System.currentTimeMillis() / 1000 < jYFl && wwaM58626vc != null) {
            return wwaM58626vc;
        }
        if (wwaM58626vc == null && jYFl == -1) {
            return null;
        }
        DSW(i3);
        if (wwaM58626vc == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(wwaM58626vc);
        return null;
    }
}
