package com.bytedance.sdk.component.DSW.p112tN;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.AlY.C5912wN;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.C6130lG;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.json.C14107tj;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class YFl implements HandlerC6128bZ.YFl {
    private static InterfaceC5924tN NjR;

    /* JADX INFO: renamed from: nc */
    private static ThreadPoolExecutor f63882nc;
    private static boolean qsH;

    /* JADX INFO: renamed from: EH */
    private int f63883EH;

    /* JADX INFO: renamed from: Sg */
    private final boolean f63885Sg;
    private final Context YoT;
    private com.bytedance.sdk.component.DSW.YFl pDU;

    /* JADX INFO: renamed from: tN */
    private volatile boolean f63887tN = false;
    private boolean AlY = true;

    /* JADX INFO: renamed from: wN */
    private boolean f63889wN = false;

    /* JADX INFO: renamed from: vc */
    private long f63888vc = 0;
    private long DSW = 0;

    /* JADX INFO: renamed from: eT */
    private AtomicBoolean f63886eT = new AtomicBoolean(false);

    /* JADX INFO: renamed from: GA */
    private volatile boolean f63884GA = false;
    final HandlerC6128bZ YFl = com.bytedance.sdk.component.qsH.YFl.YFl.YFl().YFl(this, "tt-net");

    public YFl(Context context, int i3) {
        this.YoT = context;
        this.f63885Sg = C6130lG.YFl(context);
        this.f63883EH = i3;
    }

    private void AlY(boolean z2) {
        if (this.f63889wN) {
            return;
        }
        if (this.AlY) {
            this.AlY = false;
            this.f63888vc = 0L;
            this.DSW = 0L;
        }
        long j3 = z2 ? 360000L : 43200000L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f63888vc > j3) {
            if (jCurrentTimeMillis - this.DSW > UnityAdsConstants.Timeout.INIT_TIMEOUT_MS || !this.f63884GA) {
                m56749tN();
            }
        }
    }

    public static ExecutorService DSW() {
        InterfaceC5924tN interfaceC5924tN = NjR;
        ExecutorService threadPool = interfaceC5924tN != null ? interfaceC5924tN.getThreadPool() : null;
        if (threadPool != null) {
            return threadPool;
        }
        if (f63882nc == null) {
            synchronized (YFl.class) {
                try {
                    if (f63882nc == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        f63882nc = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f63882nc;
    }

    private com.bytedance.sdk.component.DSW.YFl NjR() {
        if (this.pDU == null) {
            com.bytedance.sdk.component.DSW.YFl.C28271YFl c28271YFl = new com.bytedance.sdk.component.DSW.YFl.C28271YFl();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.pDU = c28271YFl.YFl(10L, timeUnit).m56737Sg(10L, timeUnit).m56738tN(10L, timeUnit).YFl();
        }
        return this.pDU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m56744Sg(int i3) {
        HandlerC6128bZ handlerC6128bZ = this.YFl;
        if (handlerC6128bZ != null) {
            handlerC6128bZ.sendEmptyMessage(i3);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m56746Sg(boolean z2) {
        qsH = z2;
    }

    private String YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "https://" + str + "/get_domains/v4/";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final int i3) {
        String[] strArrM56750vc = m56750vc();
        if (strArrM56750vc == null || strArrM56750vc.length <= i3) {
            m56744Sg(102);
            return;
        }
        String str = strArrM56750vc[i3];
        if (TextUtils.isEmpty(str)) {
            m56744Sg(102);
            return;
        }
        try {
            String strYFl = YFl(str);
            if (TextUtils.isEmpty(strYFl)) {
                m56744Sg(102);
                return;
            }
            C5915Sg c5915SgM56734tN = NjR().m56734tN();
            c5915SgM56734tN.m56729Sg(strYFl);
            YFl(c5915SgM56734tN);
            c5915SgM56734tN.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.component.DSW.tN.YFl.3
                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                    JSONObject jSONObject;
                    if (c5913Sg == null || !c5913Sg.m56721vc()) {
                        YFl.this.YFl(i3 + 1);
                        return;
                    }
                    String string = null;
                    try {
                        jSONObject = new JSONObject(c5913Sg.AlY());
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        YFl.this.YFl(i3 + 1);
                        return;
                    }
                    try {
                        string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                    } catch (Exception unused2) {
                    }
                    if (!"success".equals(string)) {
                        YFl.this.YFl(i3 + 1);
                        return;
                    }
                    try {
                        if (YFl.this.YFl(jSONObject)) {
                            YFl.this.m56744Sg(101);
                        } else {
                            YFl.this.YFl(i3 + 1);
                        }
                    } catch (Exception unused3) {
                    }
                }

                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                    YFl.this.YFl(i3 + 1);
                }
            });
        } catch (Throwable th) {
            th.toString();
        }
    }

    private void YFl(C5915Sg c5915Sg) {
        if (c5915Sg == null) {
            return;
        }
        Address addressYFl = qsH.YFl().YFl(this.f63883EH).AlY() != null ? qsH.YFl().YFl(this.f63883EH).AlY().YFl(this.YoT) : null;
        if (addressYFl != null && addressYFl.hasLatitude() && addressYFl.hasLongitude()) {
            StringBuilder sb = new StringBuilder();
            sb.append(addressYFl.getLatitude());
            c5915Sg.YFl("latitude", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(addressYFl.getLongitude());
            c5915Sg.YFl("longitude", sb2.toString());
            String locality = addressYFl.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                c5915Sg.YFl("city", Uri.encode(locality));
            }
        }
        if (this.f63887tN) {
            c5915Sg.YFl("force", "1");
        }
        try {
            c5915Sg.YFl("abi", Build.SUPPORTED_ABIS[0]);
        } catch (Throwable unused) {
        }
        if (qsH.YFl().YFl(this.f63883EH).AlY() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(qsH.YFl().YFl(this.f63883EH).AlY().YFl());
            c5915Sg.YFl(C14107tj.SESSION_HISTORY_KEY_AD_ID, sb3.toString());
            c5915Sg.YFl("device_platform", qsH.YFl().YFl(this.f63883EH).AlY().mo56740tN());
            c5915Sg.YFl("channel", qsH.YFl().YFl(this.f63883EH).AlY().mo56739Sg());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(qsH.YFl().YFl(this.f63883EH).AlY().AlY());
            c5915Sg.YFl("version_code", sb4.toString());
            c5915Sg.YFl("custom_info_1", qsH.YFl().YFl(this.f63883EH).AlY().mo56742wN());
        }
    }

    public static void YFl(InterfaceC5924tN interfaceC5924tN) {
        NjR = interfaceC5924tN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YFl(Object obj) throws Exception {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!"success".equals(jSONObject.getString(PglCryptUtils.KEY_MESSAGE))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor editorEdit = this.YoT.getSharedPreferences("ss_app_config", 0).edit();
            editorEdit.putLong("last_refresh_time", System.currentTimeMillis());
            editorEdit.apply();
        }
        if (qsH.YFl().YFl(this.f63883EH).qsH() == null) {
            return true;
        }
        qsH.YFl().YFl(this.f63883EH).qsH().YFl(jSONObject2);
        return true;
    }

    private boolean qsH() {
        String[] strArrM56750vc = m56750vc();
        if (strArrM56750vc != null && strArrM56750vc.length != 0) {
            YFl(0);
        }
        return false;
    }

    public synchronized void AlY() {
        if (this.f63884GA) {
            return;
        }
        this.f63884GA = true;
        long j3 = this.YoT.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j3 > jCurrentTimeMillis) {
            j3 = jCurrentTimeMillis;
        }
        this.f63888vc = j3;
        try {
            if (qsH.YFl().YFl(this.f63883EH).qsH() != null) {
                qsH.YFl().YFl(this.f63883EH).qsH().YFl();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    synchronized void m56747Sg() {
        if (System.currentTimeMillis() - this.f63888vc > 3600000) {
            this.f63888vc = System.currentTimeMillis();
            try {
                if (qsH.YFl().YFl(this.f63883EH).qsH() != null) {
                    qsH.YFl().YFl(this.f63883EH).qsH().m56762Sg();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void YFl() {
        YFl(false);
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        int i3 = message.what;
        if (i3 == 101) {
            this.f63889wN = false;
            this.f63888vc = System.currentTimeMillis();
            if (this.AlY) {
                YFl();
            }
            this.f63886eT.set(false);
            return;
        }
        if (i3 != 102) {
            return;
        }
        this.f63889wN = false;
        if (this.AlY) {
            YFl();
        }
        this.f63886eT.set(false);
    }

    public synchronized void YFl(boolean z2) {
        if (this.f63885Sg) {
            AlY(z2);
            return;
        }
        if (this.f63888vc <= 0) {
            try {
                DSW().execute(new Runnable() { // from class: com.bytedance.sdk.component.DSW.tN.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        YFl.this.m56747Sg();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    void m56748tN(boolean z2) {
        AlY();
        this.f63889wN = true;
        if (!z2) {
            this.YFl.sendEmptyMessage(102);
            return;
        }
        try {
            qsH();
        } catch (Exception unused) {
            this.f63886eT.set(false);
        }
    }

    /* JADX INFO: renamed from: tN */
    public boolean m56749tN() {
        this.f63886eT.get();
        DSW().execute(new Runnable() { // from class: com.bytedance.sdk.component.DSW.tN.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                boolean zYFl = C5912wN.YFl(YFl.this.YoT);
                if (zYFl) {
                    YFl.this.DSW = System.currentTimeMillis();
                    if (YFl.this.f63886eT.compareAndSet(false, true)) {
                        YFl.this.m56748tN(zYFl);
                    }
                }
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: vc */
    public String[] m56750vc() {
        String[] strArrMo56741vc = qsH.YFl().YFl(this.f63883EH).AlY() != null ? qsH.YFl().YFl(this.f63883EH).AlY().mo56741vc() : null;
        return (strArrMo56741vc == null || strArrMo56741vc.length <= 0) ? new String[0] : strArrMo56741vc;
    }

    /* JADX INFO: renamed from: wN */
    public void m56751wN() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.f63885Sg) {
                AlY();
            } else {
                m56747Sg();
            }
        } catch (Throwable unused) {
        }
    }
}
