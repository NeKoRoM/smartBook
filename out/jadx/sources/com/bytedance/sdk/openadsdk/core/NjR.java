package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.p161GA.p163tN.C6623tN;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p188tN.C6945nc;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class NjR {

    /* JADX INFO: renamed from: Sg */
    public static final Set<String> f66245Sg = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.NjR.1
        {
            add("8025677");
            add("5001121");
        }
    };
    private static boolean Wwa;
    public static InterfaceC6595GA YFl;

    @NonNull
    private String AlY;
    private int DSW;

    /* JADX INFO: renamed from: EH */
    private Integer f66246EH;

    /* JADX INFO: renamed from: GA */
    private boolean f66247GA;

    /* JADX INFO: renamed from: Ne */
    private C6623tN f66248Ne;

    @Nullable
    private String NjR;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.core.tN.AlY.YFl> VOe;
    private boolean YoT;
    private boolean aIu;

    /* JADX INFO: renamed from: eT */
    private int f66249eT;

    /* JADX INFO: renamed from: lG */
    private Integer f66250lG;

    /* JADX INFO: renamed from: nc */
    @Nullable
    private String f66251nc;
    private Bitmap pDU;

    /* JADX INFO: renamed from: qO */
    private int f66252qO;
    private boolean qsH;
    private Integer rkt;

    /* JADX INFO: renamed from: tN */
    private boolean f66253tN;

    /* JADX INFO: renamed from: vc */
    @NonNull
    private String f66254vc;

    /* JADX INFO: renamed from: wN */
    private String f66255wN;
    private String wXo;

    /* JADX INFO: loaded from: classes14.dex */
    private static class YFl {
        private static final NjR YFl = new NjR();
    }

    private NjR() {
        this.f66253tN = false;
        this.f66249eT = 0;
        this.YoT = true;
        this.f66247GA = false;
        this.pDU = null;
        this.f66246EH = null;
        this.rkt = null;
        this.f66250lG = null;
        this.f66252qO = 0;
        this.VOe = null;
        try {
            com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.YFl.m55682a(C6707lG.YFl());
        } catch (Throwable unused) {
        }
    }

    public static Pair<String, Long> AlY(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectM58907nc = m58907nc(str);
            if (jSONObjectM58907nc == null) {
                return null;
            }
            return new Pair<>(jSONObjectM58907nc.getString("value"), Long.valueOf(jSONObjectM58907nc.getLong("time")));
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.GlobalInfo", e3.getMessage());
            return null;
        }
    }

    public static boolean DSW(String str) {
        return (!com.bytedance.sdk.openadsdk.utils.VOe.YFl || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }

    /* JADX INFO: renamed from: Ne */
    public static boolean m58903Ne() {
        return Wwa;
    }

    private static void NjR(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        InterfaceC6595GA interfaceC6595GA = YFl;
        if (interfaceC6595GA != null) {
            interfaceC6595GA.fail(4000, "Data is very long, the longest is 1000");
        }
        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    @NonNull
    /* JADX INFO: renamed from: Sg */
    public static NjR m58904Sg() {
        return YFl.YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58906Sg(Integer num, int i3) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "tt_gdpr", Integer.valueOf(i3));
            com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(4, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "tt_gdpr", -1) != i3) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "tt_gdpr", Integer.valueOf(i3));
            com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(4, true);
        }
    }

    public static void VOe() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            Wwa = true;
        }
    }

    private String YFl(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String YFl(String str, long j3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectM58907nc = m58907nc(str);
            if (jSONObjectM58907nc == null) {
                return null;
            }
            if (System.currentTimeMillis() - jSONObjectM58907nc.getLong("time") <= j3) {
                return jSONObjectM58907nc.getString("value");
            }
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.GlobalInfo", e3.getMessage());
        }
        return null;
    }

    public static void YFl(InterfaceC6595GA interfaceC6595GA) {
        YFl = interfaceC6595GA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(Integer num, int i3) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "sdk_coppa", Integer.valueOf(i3));
            com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(3, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "sdk_coppa", -1) != i3) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "sdk_coppa", Integer.valueOf(i3));
            com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(3, true);
        }
    }

    public static void YFl(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.GlobalInfo", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: nc */
    private static JSONObject m58907nc(String str) {
        String strM59799Sg = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("sp_global_file", str, null);
        if (TextUtils.isEmpty(strM59799Sg)) {
            return null;
        }
        try {
            return new JSONObject(strM59799Sg);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.GlobalInfo", e3.getMessage());
            return null;
        }
    }

    private static void qsH(String str) {
        InterfaceC6595GA interfaceC6595GA;
        if (TextUtils.isEmpty(str) && (interfaceC6595GA = YFl) != null) {
            interfaceC6595GA.fail(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.GlobalInfo", "appid cannot be empty");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m58909tN(Integer num, int i3) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "global_ccpa", Integer.valueOf(i3));
            com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(5, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "global_ccpa", -1) != i3) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "global_ccpa", Integer.valueOf(i3));
            com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(5, true);
        }
    }

    @Nullable
    public String AlY() {
        if (TextUtils.isEmpty(this.AlY)) {
            String strYFl = YFl("app_id", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(strYFl)) {
                this.AlY = strYFl;
            }
        }
        return this.AlY;
    }

    public void AlY(int i3) {
        if (i3 != 0 && i3 != 1) {
            i3 = -99;
        }
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "global_coppa", Integer.valueOf(i3));
        this.f66252qO = i3;
    }

    public int DSW() {
        return C6863Sg.m59812tN() ? com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_icon_id", "icon_id", 0) : this.DSW;
    }

    /* JADX INFO: renamed from: EH */
    public boolean m58910EH() {
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: GA */
    public String m58911GA() {
        return C6863Sg.m59812tN() ? com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("sp_global_file", "extra_data", null) : this.f66251nc;
    }

    public int NjR() {
        Integer num = this.rkt;
        return num != null ? num.intValue() : com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "tt_gdpr", -1);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58912Sg(final int i3) {
        if (i3 == 0 || i3 == 1 || i3 == -1) {
            final Integer num = this.f66246EH;
            if (num == null || num.intValue() != i3) {
                this.f66246EH = Integer.valueOf(i3);
                if (C6979mn.m60185wN()) {
                    pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.NjR.2
                        @Override // java.lang.Runnable
                        public void run() {
                            NjR.this.YFl(num, i3);
                        }
                    });
                } else {
                    YFl(num, i3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58913Sg(String str) {
        this.f66255wN = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        YFl("mediation_info", str);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58914Sg(boolean z2) {
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_file", "sdk_activate_init", Boolean.valueOf(z2));
    }

    public boolean Wwa() {
        return "com.union_test.internationad".equals(Sco.m60132wN());
    }

    public void YFl(int i3) {
        if (C6863Sg.m59812tN()) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_icon_id", "icon_id", Integer.valueOf(i3));
        }
        this.DSW = i3;
    }

    public void YFl(@NonNull String str) {
        qsH(str);
        this.AlY = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        YFl("app_id", str);
        com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().AlY(7);
    }

    public void YFl(String str, com.bytedance.sdk.openadsdk.core.tN.AlY.YFl yFl) {
        try {
            if (TextUtils.isEmpty(str) || yFl == null) {
                return;
            }
            if (C6863Sg.m59812tN()) {
                C6945nc.YFl(6, str, yFl);
                return;
            }
            if (this.VOe == null) {
                synchronized (NjR.class) {
                    try {
                        if (this.VOe == null) {
                            this.VOe = new ConcurrentHashMap<>();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (this.VOe != null) {
                this.VOe.put(str, yFl);
            }
        } catch (Throwable unused) {
        }
    }

    public void YFl(boolean z2) {
        this.aIu = z2;
    }

    public boolean YFl() {
        return this.aIu;
    }

    @Nullable
    public String YoT() {
        return C6863Sg.m59812tN() ? com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("sp_global_file", "keywords", null) : this.NjR;
    }

    public int aIu() {
        Integer num = this.f66250lG;
        return num != null ? num.intValue() : com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "global_ccpa", -1);
    }

    /* JADX INFO: renamed from: eT */
    public boolean m58915eT() {
        return C6863Sg.m59812tN() ? com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_file", "is_paid", false) : this.qsH;
    }

    /* JADX INFO: renamed from: lG */
    public boolean m58916lG() {
        return f66245Sg.contains(this.AlY);
    }

    /* JADX INFO: renamed from: nc */
    public int m58917nc() {
        int iYFl = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "global_coppa", -99);
        this.f66252qO = iYFl;
        if (iYFl == -99) {
            this.f66252qO = qsH();
        }
        return this.f66252qO;
    }

    public C6623tN pDU() {
        if (this.f66248Ne == null) {
            this.f66248Ne = new C6623tN(10, 8);
        }
        return this.f66248Ne;
    }

    /* JADX INFO: renamed from: qO */
    public String m58918qO() {
        if (!TextUtils.isEmpty(this.wXo)) {
            return this.wXo;
        }
        String strYFl = com.bytedance.sdk.openadsdk.utils.NjR.YFl();
        this.wXo = strYFl;
        if (!TextUtils.isEmpty(strYFl)) {
            return this.wXo;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.NjR.YFl(strValueOf);
        this.wXo = strValueOf;
        return strValueOf;
    }

    public int qsH() {
        Integer num = this.f66246EH;
        return num != null ? num.intValue() : com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "sdk_coppa", -1);
    }

    public Bitmap rkt() {
        return C6863Sg.m59812tN() ? com.bytedance.sdk.component.utils.AlY.YFl(com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("sp_global_file", "pause_icon", null)) : this.pDU;
    }

    /* JADX INFO: renamed from: tN */
    public void m58919tN(final int i3) {
        if (i3 == 1) {
            i3 = 0;
        } else if (i3 == 0) {
            i3 = 1;
        }
        if (i3 == 0 || i3 == 1 || i3 == -1) {
            final Integer num = this.rkt;
            if (num == null || num.intValue() != i3) {
                this.rkt = Integer.valueOf(i3);
                if (C6979mn.m60185wN()) {
                    pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.NjR.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NjR.this.m58906Sg(num, i3);
                        }
                    });
                } else {
                    m58906Sg(num, i3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58920tN(@Nullable final String str) {
        NjR(str);
        if (C6979mn.m60185wN()) {
            pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.NjR.4
                @Override // java.lang.Runnable
                public void run() {
                    if (C6863Sg.m59812tN()) {
                        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_file", "extra_data", str);
                    }
                }
            });
        } else if (C6863Sg.m59812tN()) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_file", "extra_data", str);
        }
        this.f66251nc = str;
    }

    /* JADX INFO: renamed from: tN */
    public void m58921tN(boolean z2) {
        this.f66253tN = z2;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58922tN() {
        return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_file", "sdk_activate_init", true);
    }

    @NonNull
    /* JADX INFO: renamed from: vc */
    public String m58923vc() {
        if (TextUtils.isEmpty(this.f66254vc)) {
            this.f66254vc = YFl(C6707lG.YFl());
        }
        return this.f66254vc;
    }

    /* JADX INFO: renamed from: vc */
    public void m58924vc(final int i3) {
        if (i3 == 0 || i3 == 1 || i3 == -1) {
            final Integer num = this.f66250lG;
            if (num == null || num.intValue() != i3) {
                this.f66250lG = Integer.valueOf(i3);
                if (C6979mn.m60185wN()) {
                    pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.NjR.5
                        @Override // java.lang.Runnable
                        public void run() {
                            NjR.this.m58909tN(num, i3);
                        }
                    });
                } else {
                    m58909tN(num, i3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m58925vc(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (C6863Sg.m59812tN()) {
                C6945nc.YFl(6, str);
            } else if (this.VOe != null) {
                this.VOe.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: wN */
    public com.bytedance.sdk.openadsdk.core.tN.AlY.YFl m58926wN(String str) {
        try {
            if (this.VOe == null || str == null) {
                return null;
            }
            return this.VOe.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: wN */
    public String m58927wN() {
        String str = this.f66255wN;
        if (str != null) {
            return str;
        }
        String strYFl = YFl("mediation_info", Long.MAX_VALUE);
        this.f66255wN = strYFl;
        if (strYFl == null) {
            this.f66255wN = "";
        }
        return this.f66255wN;
    }

    /* JADX INFO: renamed from: wN */
    public void m58928wN(int i3) {
        if (C6863Sg.m59812tN()) {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_file", "title_bar_theme", Integer.valueOf(i3));
        }
        this.f66249eT = i3;
    }

    public void wXo() {
        try {
            if (this.VOe == null || this.VOe.size() != 0) {
                return;
            }
            this.VOe = null;
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
