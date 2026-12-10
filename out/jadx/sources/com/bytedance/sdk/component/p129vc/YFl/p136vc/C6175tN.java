package com.bytedance.sdk.component.p129vc.YFl.p136vc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.AbstractRunnableC6181wN;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.AlY;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.InterfaceC6180tN;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.vc.tN */
/* JADX INFO: loaded from: classes11.dex */
public class C6175tN implements InterfaceC6174Sg {

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC6177wN f64786Sg;
    private final Context YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.vc.tN$YFl */
    /* JADX INFO: loaded from: classes14.dex */
    @SuppressLint({"StaticFieldLeak"})
    private class YFl extends AbstractRunnableC6181wN {
        private final Map<String, String> AlY;

        /* JADX INFO: renamed from: Sg */
        private final AlY f64791Sg;

        /* JADX INFO: renamed from: tN */
        private final String f64792tN;

        private YFl(AlY alY, String str, Map<String, String> map) {
            super("AdsStats");
            this.f64791Sg = alY;
            this.f64792tN = str;
            this.AlY = map;
        }

        /* JADX INFO: renamed from: tN */
        private String m57686tN(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.f64792tN)) ? str.replace("{UID}", this.f64792tN).replace("__UID__", this.f64792tN) : str;
        }

        /* JADX INFO: renamed from: Sg */
        String m57687Sg(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(C6175tN.m57685tN().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception unused) {
                return str;
            }
        }

        boolean YFl(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.startsWith("http://") || str.startsWith("https://");
        }

        @Override // java.lang.Runnable
        public void run() {
            AlY alYYFl;
            InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
            if (interfaceC6178wNRkt == null || qsH.DSW().m57661vc() == null || !interfaceC6178wNRkt.mo57698tN() || !YFl(this.f64791Sg.m57675Sg())) {
                return;
            }
            if (this.f64791Sg.AlY() >= interfaceC6178wNRkt.mo57697tN(this.f64791Sg.m57682vc())) {
                C6175tN.this.f64786Sg.mo57690tN(this.f64791Sg);
                return;
            }
            try {
                interfaceC6178wNRkt.mo57692GA();
                if (this.f64791Sg.m57678eT()) {
                    C6175tN.this.f64786Sg.YFl(this.f64791Sg);
                }
                if (interfaceC6178wNRkt.YFl(C6175tN.this.YFl())) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strM57675Sg = this.f64791Sg.m57675Sg();
                    if (interfaceC6178wNRkt.mo57699vc() == 0) {
                        strM57675Sg = m57686tN(this.f64791Sg.m57675Sg());
                        if (this.f64791Sg.m57681tN()) {
                            strM57675Sg = m57687Sg(strM57675Sg);
                        }
                    }
                    InterfaceC6180tN interfaceC6180tNMo57696nc = interfaceC6178wNRkt.mo57696nc();
                    if (interfaceC6180tNMo57696nc == null) {
                        return;
                    }
                    interfaceC6180tNMo57696nc.YFl("User-Agent", interfaceC6178wNRkt.NjR());
                    interfaceC6180tNMo57696nc.YFl("csj_client_source_from", "1");
                    if (this.AlY != null) {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : this.AlY.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        interfaceC6180tNMo57696nc.YFl("csj_extra_info", jSONObject.toString());
                    }
                    interfaceC6180tNMo57696nc.YFl(strM57675Sg);
                    try {
                        alYYFl = interfaceC6180tNMo57696nc.YFl();
                        try {
                            interfaceC6178wNRkt.YFl(alYYFl.YFl());
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        alYYFl = null;
                    }
                    AlY alY = this.f64791Sg;
                    alY.YFl(alY.AlY() + 1);
                    if (alYYFl != null && alYYFl.YFl()) {
                        C6175tN.this.f64786Sg.mo57690tN(this.f64791Sg);
                        this.f64791Sg.m57675Sg();
                        interfaceC6178wNRkt.YFl(true, 200, System.currentTimeMillis() - jCurrentTimeMillis, this.f64791Sg);
                        return;
                    }
                    if (alYYFl != null) {
                        this.f64791Sg.m57676Sg(alYYFl.mo57701Sg());
                        this.f64791Sg.m57680tN(alYYFl.mo57702tN());
                    }
                    if (alYYFl == null || alYYFl.mo57701Sg() != 8848) {
                        this.f64791Sg.m57675Sg();
                        if (this.f64791Sg.AlY() >= interfaceC6178wNRkt.mo57697tN(this.f64791Sg.m57682vc())) {
                            C6175tN.this.f64786Sg.mo57690tN(this.f64791Sg);
                            this.f64791Sg.m57675Sg();
                        } else {
                            C6175tN.this.f64786Sg.mo57689Sg(this.f64791Sg);
                        }
                    } else {
                        alYYFl.mo57702tN();
                        C6175tN.this.f64786Sg.mo57690tN(this.f64791Sg);
                    }
                    interfaceC6178wNRkt.YFl(false, this.f64791Sg.qsH(), System.currentTimeMillis() - jCurrentTimeMillis, this.f64791Sg);
                }
            } catch (Throwable unused3) {
            }
        }
    }

    public C6175tN(Context context, InterfaceC6177wN interfaceC6177wN) {
        this.YFl = context;
        this.f64786Sg = interfaceC6177wN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(List<AlY> list, String str, boolean z2) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        for (AlY alY : list) {
            if (interfaceC6178wNRkt != null && interfaceC6178wNRkt.AlY() != null) {
                alY.YFl(z2);
                interfaceC6178wNRkt.AlY().execute(new YFl(alY, str, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static Random m57685tN() {
        if (Build.VERSION.SDK_INT < 26) {
            return new SecureRandom();
        }
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public Context YFl() {
        Context context = this.YFl;
        return context == null ? qsH.DSW().m57661vc() : context;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p136vc.InterfaceC6174Sg
    public Runnable YFl(final AlY alY, final String str, final Map<String, String> map) {
        if (alY == null || TextUtils.isEmpty(alY.YFl())) {
            return null;
        }
        return new Runnable() { // from class: com.bytedance.sdk.component.vc.YFl.vc.tN.1
            @Override // java.lang.Runnable
            public void run() {
                if (C6175tN.this.f64786Sg.YFl(alY.YFl()) != null) {
                    new YFl(alY, str, map).run();
                }
            }
        };
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p136vc.InterfaceC6174Sg
    public void YFl(String str, List<String> list, boolean z2, Map<String, String> map, int i3, String str2) {
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt == null || qsH.DSW().m57661vc() == null || interfaceC6178wNRkt.AlY() == null || !interfaceC6178wNRkt.mo57698tN() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            interfaceC6178wNRkt.AlY().execute(new YFl(new AlY(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z2, i3, str2), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p136vc.InterfaceC6174Sg
    public void YFl(final String str, final boolean z2) {
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt == null || qsH.DSW().m57661vc() == null || !interfaceC6178wNRkt.mo57698tN()) {
            return;
        }
        AbstractRunnableC6181wN abstractRunnableC6181wN = new AbstractRunnableC6181wN("trackFailedUrls") { // from class: com.bytedance.sdk.component.vc.YFl.vc.tN.2
            @Override // java.lang.Runnable
            public void run() {
                C6175tN.this.YFl(C6175tN.this.f64786Sg.YFl(), str, z2);
            }
        };
        abstractRunnableC6181wN.YFl(1);
        if (interfaceC6178wNRkt.AlY() != null) {
            interfaceC6178wNRkt.AlY().execute(abstractRunnableC6181wN);
        }
    }
}
