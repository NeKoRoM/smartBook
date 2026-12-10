package com.bytedance.sdk.component.DSW.p112tN;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.AlY.C5912wN;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.tN.vc */
/* JADX INFO: loaded from: classes2.dex */
public class C5925vc {
    private boolean AlY;
    private Context DSW;

    /* JADX INFO: renamed from: qO */
    private int f63899qO;
    private C5926wN qsH;

    /* JADX INFO: renamed from: tN */
    private YFl f63900tN;

    /* JADX INFO: renamed from: wN */
    private InterfaceC5920Sg f63902wN;

    /* JADX INFO: renamed from: Sg */
    private long f63895Sg = 0;

    /* JADX INFO: renamed from: vc */
    private boolean f63901vc = false;
    private int NjR = 0;

    /* JADX INFO: renamed from: nc */
    private long f63898nc = 19700101000L;

    /* JADX INFO: renamed from: eT */
    private int f63896eT = 0;
    private HashMap<String, Integer> YoT = new HashMap<>();

    /* JADX INFO: renamed from: GA */
    private HashMap<String, Integer> f63894GA = new HashMap<>();
    private int pDU = 0;

    /* JADX INFO: renamed from: EH */
    private HashMap<String, Integer> f63893EH = new HashMap<>();
    private HashMap<String, Integer> rkt = new HashMap<>();

    /* JADX INFO: renamed from: lG */
    private boolean f63897lG = true;
    private Map<String, Integer> Wwa = new HashMap();
    Handler YFl = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.sdk.component.DSW.tN.vc.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            C5925vc.this.m56753Sg(message.arg1 != 0);
        }
    };

    private C5925vc() {
    }

    public C5925vc(int i3) {
        this.f63899qO = i3;
    }

    private boolean AlY(String str) {
        Map<String, String> mapDSW = DSW();
        if (mapDSW == null) {
            return false;
        }
        String str2 = mapDSW.get(str);
        return (TextUtils.isEmpty(str2) || this.Wwa.get(str2) == null || this.Wwa.get(str2).intValue() < 3) ? false : true;
    }

    private void NjR() {
        SharedPreferences sharedPreferences = this.DSW.getSharedPreferences(YFl(), 0);
        this.NjR = sharedPreferences.getInt("tnc_probe_cmd", 0);
        this.f63898nc = sharedPreferences.getLong("tnc_probe_version", 19700101000L);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56752Sg(String str) {
        Map<String, String> mapDSW;
        if (TextUtils.isEmpty(str) || (mapDSW = DSW()) == null || !mapDSW.containsValue(str)) {
            return;
        }
        if (this.Wwa.get(str) == null) {
            this.Wwa.put(str, 1);
        } else {
            this.Wwa.put(str, Integer.valueOf(this.Wwa.get(str).intValue() + 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m56753Sg(boolean z2) {
        AlY alYM56759vc = m56759vc();
        if (alYM56759vc == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z2 || this.f63895Sg + (((long) alYM56759vc.f63877eT) * 1000) <= jElapsedRealtime) {
            this.f63895Sg = jElapsedRealtime;
            qsH.YFl().YFl(this.f63899qO, this.DSW).m56749tN();
        }
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m56754Sg(int i3) {
        if (i3 < 100 || i3 >= 1000) {
            return true;
        }
        AlY alYM56759vc = m56759vc();
        return (alYM56759vc == null || TextUtils.isEmpty(alYM56759vc.f63875GA) || !alYM56759vc.f63875GA.contains(String.valueOf(i3))) ? false : true;
    }

    private String YFl(AbstractC5941GA abstractC5941GA) {
        if (abstractC5941GA == null || abstractC5941GA.mo56825Sg() == null || abstractC5941GA.mo56825Sg().YFl() == null) {
            return "";
        }
        try {
            return InetAddress.getByName(abstractC5941GA.mo56825Sg().YFl().getHost()).getHostAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    private void YFl(AbstractC5940EH abstractC5940EH, String str) {
        String[] strArrSplit;
        int i3;
        long j3;
        AlY alYM56759vc;
        if (abstractC5940EH != null && this.f63897lG) {
            String strYFl = abstractC5940EH.YFl("tnc-cmd", null);
            if (TextUtils.isEmpty(strYFl) || (strArrSplit = strYFl.split("@")) == null || strArrSplit.length != 2) {
                return;
            }
            try {
                i3 = Integer.parseInt(strArrSplit[0]);
                try {
                    j3 = Long.parseLong(strArrSplit[1]);
                } catch (Throwable unused) {
                    j3 = 0;
                }
            } catch (Throwable unused2) {
                i3 = 0;
            }
            if (j3 <= this.f63898nc) {
                return;
            }
            this.NjR = i3;
            this.f63898nc = j3;
            this.DSW.getSharedPreferences(YFl(), 0).edit().putInt("tnc_probe_cmd", i3).putLong("tnc_probe_version", j3).apply();
            if (this.NjR != 10000 || (alYM56759vc = m56759vc()) == null) {
                return;
            }
            Random random = new Random(System.currentTimeMillis());
            int i4 = alYM56759vc.YoT;
            YFl(true, i4 > 0 ? ((long) random.nextInt(i4)) * 1000 : 0L);
        }
    }

    private void YFl(boolean z2, long j3) {
        if (this.YFl.hasMessages(10000)) {
            return;
        }
        Message messageObtainMessage = this.YFl.obtainMessage();
        messageObtainMessage.what = 10000;
        messageObtainMessage.arg1 = z2 ? 1 : 0;
        if (j3 > 0) {
            this.YFl.sendMessageDelayed(messageObtainMessage, j3);
        } else {
            this.YFl.sendMessage(messageObtainMessage);
        }
    }

    private boolean YFl(int i3) {
        return i3 >= 200 && i3 < 400;
    }

    /* JADX INFO: renamed from: nc */
    private void m56755nc() {
        this.f63896eT = 0;
        this.YoT.clear();
        this.f63894GA.clear();
        this.pDU = 0;
        this.f63893EH.clear();
        this.rkt.clear();
    }

    /* JADX INFO: renamed from: tN */
    private void m56756tN(String str) {
        if (!TextUtils.isEmpty(str) && this.Wwa.containsKey(str)) {
            this.Wwa.put(str, 0);
        }
    }

    public InterfaceC5920Sg AlY() {
        return this.f63902wN;
    }

    public Map<String, String> DSW() {
        AlY alYM56759vc = m56759vc();
        if (alYM56759vc != null) {
            return alYM56759vc.AlY;
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56757Sg() {
        return this.f63900tN;
    }

    public String YFl() {
        return "ttnet_tnc_config" + this.f63899qO;
    }

    public String YFl(String str) {
        String protocol;
        Map<String, String> mapDSW;
        if (TextUtils.isEmpty(str) || str.contains("/network/get_network") || str.contains("/get_domains/v4") || str.contains("/ies/speed")) {
            return str;
        }
        String host = null;
        try {
            URL url = new URL(str);
            protocol = url.getProtocol();
            try {
                host = url.getHost();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            protocol = null;
        }
        if (TextUtils.isEmpty(protocol)) {
            return str;
        }
        if ((!"http".equals(protocol) && !HttpRequest.DEFAULT_SCHEME.equals(protocol)) || TextUtils.isEmpty(host) || AlY(host) || (mapDSW = DSW()) == null || !mapDSW.containsKey(host)) {
            return str;
        }
        String str2 = mapDSW.get(host);
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String str3 = protocol + "://" + host;
        return str.startsWith(str3) ? str.replaceFirst(str3, protocol + "://" + str2) : str;
    }

    public synchronized void YFl(Context context, boolean z2) {
        try {
            if (!this.f63901vc) {
                this.DSW = context;
                this.f63897lG = z2;
                this.qsH = new C5926wN(context, z2, this.f63899qO);
                if (z2) {
                    NjR();
                }
                this.f63900tN = qsH.YFl().YFl(this.f63899qO, this.DSW);
                this.f63901vc = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void YFl(InterfaceC5920Sg interfaceC5920Sg) {
        this.f63902wN = interfaceC5920Sg;
    }

    public synchronized void YFl(AbstractC5941GA abstractC5941GA, AbstractC5940EH abstractC5940EH) {
        URL urlYFl;
        if (abstractC5941GA == null || abstractC5940EH == null) {
            return;
        }
        if (this.f63897lG) {
            if (C5912wN.YFl(this.DSW)) {
                try {
                    urlYFl = abstractC5941GA.mo56825Sg().YFl();
                } catch (Exception unused) {
                    urlYFl = null;
                }
                if (urlYFl == null) {
                    return;
                }
                String protocol = urlYFl.getProtocol();
                String host = urlYFl.getHost();
                String path = urlYFl.getPath();
                String strYFl = YFl(abstractC5941GA);
                int iMo56822tN = abstractC5940EH.mo56822tN();
                if ("http".equals(protocol) || HttpRequest.DEFAULT_SCHEME.equals(protocol)) {
                    if (TextUtils.isEmpty(strYFl)) {
                        return;
                    }
                    AlY alYM56759vc = m56759vc();
                    if (alYM56759vc != null && alYM56759vc.f63876Sg) {
                        YFl(abstractC5940EH, host);
                    }
                    if (alYM56759vc == null) {
                        return;
                    }
                    this.YoT.size();
                    this.f63894GA.size();
                    this.f63893EH.size();
                    this.rkt.size();
                    if (iMo56822tN > 0) {
                        if (YFl(iMo56822tN)) {
                            if (this.f63896eT > 0 || this.pDU > 0) {
                                m56755nc();
                            }
                            m56756tN(host);
                            return;
                        }
                        if (!m56754Sg(iMo56822tN)) {
                            this.pDU++;
                            this.f63893EH.put(path, 0);
                            this.rkt.put(strYFl, 0);
                            if (this.pDU >= alYM56759vc.qsH && this.f63893EH.size() >= alYM56759vc.NjR && this.rkt.size() >= alYM56759vc.f63878nc) {
                                YFl(false, 0L);
                                m56755nc();
                            }
                            m56752Sg(host);
                        }
                    }
                }
            }
        }
    }

    public synchronized void YFl(AbstractC5941GA abstractC5941GA, Exception exc) {
        URL urlYFl;
        if (abstractC5941GA != null) {
            if (abstractC5941GA.mo56825Sg() != null && exc != null) {
                if (this.f63897lG) {
                    if (C5912wN.YFl(this.DSW)) {
                        try {
                            urlYFl = abstractC5941GA.mo56825Sg().YFl();
                        } catch (Exception unused) {
                            urlYFl = null;
                        }
                        if (urlYFl == null) {
                            return;
                        }
                        String protocol = urlYFl.getProtocol();
                        String host = urlYFl.getHost();
                        String path = urlYFl.getPath();
                        String strYFl = YFl(abstractC5941GA);
                        if ("http".equals(protocol) || HttpRequest.DEFAULT_SCHEME.equals(protocol)) {
                            AlY alYM56759vc = m56759vc();
                            if (alYM56759vc == null) {
                                return;
                            }
                            this.YoT.size();
                            this.f63894GA.size();
                            this.f63893EH.size();
                            this.rkt.size();
                            this.f63896eT++;
                            this.YoT.put(path, 0);
                            this.f63894GA.put(strYFl, 0);
                            if (this.f63896eT >= alYM56759vc.f63881wN && this.YoT.size() >= alYM56759vc.f63880vc && this.f63894GA.size() >= alYM56759vc.DSW) {
                                YFl(false, 0L);
                                m56755nc();
                            }
                            m56752Sg(host);
                        }
                    }
                }
            }
        }
    }

    public void YFl(boolean z2) {
        this.AlY = z2;
    }

    public C5926wN qsH() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m56758tN() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: vc */
    public AlY m56759vc() {
        C5926wN c5926wN = this.qsH;
        if (c5926wN != null) {
            return c5926wN.m56763tN();
        }
        return null;
    }

    /* JADX INFO: renamed from: wN */
    public void m56760wN() {
        this.Wwa.clear();
    }
}
