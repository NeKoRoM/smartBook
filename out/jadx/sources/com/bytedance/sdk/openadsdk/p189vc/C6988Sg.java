package com.bytedance.sdk.openadsdk.p189vc;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6800tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.p148EH.YFl;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.AlY;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.json.C13467f5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.vc.Sg */
/* JADX INFO: loaded from: classes3.dex */
public class C6988Sg {
    private static volatile C6988Sg YFl;

    /* JADX INFO: renamed from: Sg */
    private final ConcurrentHashMap<String, YFl> f67581Sg = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: tN */
    private YFl f67583tN = null;
    private volatile boolean AlY = false;

    /* JADX INFO: renamed from: wN */
    private volatile HandlerThread f67585wN = null;

    /* JADX INFO: renamed from: vc */
    private volatile Handler f67584vc = null;
    private String DSW = "";
    private int qsH = 0;
    private volatile long NjR = 0;

    /* JADX INFO: renamed from: nc */
    private final Runnable f67582nc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.vc.Sg.6
        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (YFl.YFl().m60223wN()) {
                        Set<String> setKeySet = C6988Sg.this.f67581Sg.keySet();
                        if (setKeySet.size() > C6988Sg.this.qsH) {
                            C6988Sg.this.qsH = setKeySet.size();
                        }
                        HashSet hashSet = new HashSet(5);
                        ArrayList arrayList = new ArrayList(setKeySet.size());
                        arrayList.addAll(C6988Sg.this.f67581Sg.values());
                        Collections.sort(arrayList);
                        for (int i3 = 0; i3 < arrayList.size() && i3 < 5; i3++) {
                            hashSet.add(((YFl) arrayList.get(i3)).m57974Sg());
                        }
                        try {
                            for (String str : setKeySet) {
                                YFl yFl = (YFl) C6988Sg.this.f67581Sg.get(str);
                                if (yFl != null) {
                                    JSONObject jSONObjectYFl = yFl.YFl(jSONObject2);
                                    if (hashSet.contains(str)) {
                                        jSONObject.put(str, jSONObjectYFl);
                                    }
                                }
                            }
                            jSONObject.put("common", jSONObject2);
                        } catch (JSONException e3) {
                            YoT.m57490Sg(e3.getMessage());
                        }
                    } else {
                        try {
                            if (C6988Sg.this.f67583tN != null) {
                                jSONObject.put("common", C6988Sg.this.f67583tN.YFl(jSONObject2));
                            }
                        } catch (JSONException e4) {
                            YoT.m57490Sg(e4.getMessage());
                        }
                    }
                } catch (Throwable th) {
                    YoT.m57490Sg(th.getMessage());
                }
                C6988Sg.this.DSW = jSONObject.toString();
                C6988Sg.this.m60198tN().postDelayed(C6988Sg.this.f67582nc, YFl.YFl().AlY());
            } catch (OutOfMemoryError e5) {
                YoT.m57490Sg(e5.getMessage());
            }
        }
    };

    private C6988Sg() {
    }

    private void AlY() {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.NjR > 10000) {
            C6897tN.YFl("track_feature_result", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.vc.Sg.1
                @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                @Nullable
                public InterfaceC6895tN getLogStats() throws Exception {
                    C6988Sg.this.NjR = jElapsedRealtime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(C6988Sg.this.qsH));
                    return AlY.m59839Sg().YFl("track_feature_result").m59842Sg(jSONObject.toString());
                }
            });
        }
    }

    public static C6988Sg YFl() {
        if (YFl == null) {
            synchronized (C6800tN.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6988Sg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(@NonNull String str, @NonNull String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && YFl.YFl().m60221tN()) {
                m60201wN();
                if (!YFl.YFl().m60223wN()) {
                    if (this.f67583tN == null) {
                        this.f67583tN = new YFl(str2);
                    }
                    this.f67583tN.YFl(str, str3);
                } else {
                    YFl yFl = this.f67581Sg.get(str2);
                    if (yFl == null) {
                        yFl = new YFl(str2);
                    }
                    yFl.YFl(str, str3);
                    this.f67581Sg.put(str2, yFl);
                }
            }
        } catch (OutOfMemoryError e3) {
            YoT.m57490Sg(e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public Handler m60198tN() {
        if (this.f67585wN == null || !this.f67585wN.isAlive()) {
            synchronized (pDU.class) {
                try {
                    if (this.f67585wN == null || !this.f67585wN.isAlive()) {
                        this.f67585wN = new HandlerThread("csj_feature", -1);
                        this.f67585wN.start();
                        this.f67584vc = new Handler(this.f67585wN.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (this.f67584vc == null) {
            synchronized (pDU.class) {
                try {
                    if (this.f67584vc == null) {
                        this.f67584vc = new Handler(this.f67585wN.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f67584vc;
    }

    /* JADX INFO: renamed from: wN */
    private void m60201wN() {
        if (this.AlY) {
            return;
        }
        this.AlY = true;
        m60198tN().postDelayed(this.f67582nc, YFl.YFl().AlY());
    }

    /* JADX INFO: renamed from: Sg */
    public void m60202Sg() {
        try {
            if (YFl.YFl().m60221tN()) {
                m60198tN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vc.Sg.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!YFl.YFl().m60223wN()) {
                            if (C6988Sg.this.f67583tN != null) {
                                C6988Sg.this.f67583tN.YFl();
                            }
                        } else {
                            Iterator it = C6988Sg.this.f67581Sg.keySet().iterator();
                            while (it.hasNext()) {
                                YFl yFl = (YFl) C6988Sg.this.f67581Sg.get((String) it.next());
                                if (yFl != null) {
                                    yFl.YFl();
                                }
                            }
                        }
                    }
                });
            }
        } catch (OutOfMemoryError e3) {
            YoT.m57490Sg(e3.getMessage());
        }
    }

    public void YFl(@NonNull final String str, final Wwa wwa) {
        if (!TextUtils.isEmpty(str) && YFl.YFl().m60221tN() && Wwa.m59383wN(wwa)) {
            if (!YFl.YFl().Wwa() || wwa.JGG() == 8 || wwa.JGG() == 7 || wwa.JGG() == 3) {
                if ("videoPercent30".equals(str) || "videoForceBreak".equals(str)) {
                    m60198tN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vc.Sg.4
                        @Override // java.lang.Runnable
                        public void run() {
                            String strKYz = wwa.kYz();
                            String strIvp = wwa.ivp();
                            if (TextUtils.isEmpty(strKYz)) {
                                return;
                            }
                            C6988Sg.this.YFl(str, strKYz, strIvp);
                        }
                    });
                }
            }
        }
    }

    public void YFl(@NonNull final String str, final Wwa wwa, final String str2) {
        if (TextUtils.isEmpty(str) || !YFl.YFl().m60221tN()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            m60198tN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vc.Sg.5
                @Override // java.lang.Runnable
                public void run() {
                    Wwa wwa2 = wwa;
                    if (wwa2 == null || TextUtils.isEmpty(wwa2.kYz())) {
                        return;
                    }
                    C6988Sg.this.YFl(str, wwa.kYz(), wwa.ivp() + str2);
                }
            });
        }
    }

    public void YFl(@NonNull final String str, @NonNull final String str2, final String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !YFl.YFl().m60221tN()) {
            return;
        }
        if (C13467f5.f100134u.equals(str) || "click".equals(str) || "dislike".equals(str)) {
            m60198tN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vc.Sg.2
                @Override // java.lang.Runnable
                public void run() {
                    C6988Sg.this.YFl(str, str2, str3);
                }
            });
            return;
        }
        if (YFl.YFl().Wwa()) {
            if (TextUtils.isEmpty(str4)) {
                return;
            }
            if (!"rewarded_video".equals(str4) && !"fullscreen_interstitial_ad".equals(str4) && !"open_ad".equals(str4)) {
                return;
            }
        }
        if ("feed_play".equals(str) || "feed_pause".equals(str) || "feed_continue".equals(str) || "feed_over".equals(str) || "feed_break".equals(str) || "play_error".equals(str)) {
            m60198tN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vc.Sg.3
                @Override // java.lang.Runnable
                public void run() {
                    C6988Sg.this.YFl(str, str2, str3);
                }
            });
        }
    }

    public void YFl(JSONObject jSONObject) {
        if (YFl.YFl().m60221tN()) {
            try {
                jSONObject.put("feature_data", this.DSW);
                AlY();
            } catch (JSONException e3) {
                YoT.m57490Sg(e3.getMessage());
            }
        }
    }
}
