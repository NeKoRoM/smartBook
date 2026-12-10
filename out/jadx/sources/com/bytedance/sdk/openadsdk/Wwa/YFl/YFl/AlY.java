package com.bytedance.sdk.openadsdk.Wwa.YFl.YFl;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.YoT;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.C6734tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.wXo;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.google.android.gms.drive.DriveFile;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class AlY implements InterfaceC6291vc {
    private final WeakReference<Context> DSW;

    /* JADX INFO: renamed from: Sg */
    protected Wwa f65267Sg;
    protected C6734tN YFl;

    /* JADX INFO: renamed from: tN */
    protected String f65268tN;

    /* JADX INFO: renamed from: vc */
    protected int f65269vc;
    protected boolean AlY = false;

    /* JADX INFO: renamed from: wN */
    protected final AtomicBoolean f65270wN = new AtomicBoolean(false);
    private boolean qsH = false;

    public AlY(Context context, Wwa wwa, String str) {
        this.DSW = new WeakReference<>(context);
        this.f65267Sg = wwa;
        this.YFl = wwa.mo59314in();
        this.f65268tN = str;
        "====tag===".concat(String.valueOf(str));
        if (C6707lG.YFl() == null) {
            C6707lG.m59191Sg(context);
        }
    }

    private void YFl(Map<String, Object> map) {
        Wwa wwa = this.f65267Sg;
        if (wwa != null && wwa.mo59257Ja() == 0) {
            Wwa wwa2 = this.f65267Sg;
            map.put("auto_click", Boolean.valueOf((wwa2 == null || wwa2.AlY()) ? false : true));
        }
        Wwa wwa3 = this.f65267Sg;
        if (wwa3 != null && wwa3.mo59257Ja() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.f65269vc >= 11));
        }
        map.put("can_query_install", 1);
    }

    public static boolean YFl(Context context, String str, String str2, String str3, Wwa wwa) {
        if (C6290tN.YFl()) {
            return C6292wN.YFl(context, str, str2, str3, wwa);
        }
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(DriveFile.MODE_READ_ONLY);
                context.startActivity(intent);
                C6247tN.m57909Sg(wwa, str3, "store_open", (JSONObject) null);
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri uri = Uri.parse("market://details?id=".concat(str2));
                intent2.setData(uri);
                Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent2, 65536).iterator();
                while (it.hasNext()) {
                    if (it.next().activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(uri);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(DriveFile.MODE_READ_ONLY);
                        }
                        context.startActivity(intent3);
                        C6247tN.m57909Sg(wwa, str3, "store_open", (JSONObject) null);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public void AlY() {
        if (m58009tN() == null) {
            return;
        }
        if (mo58008Sg()) {
            this.f65270wN.set(true);
            this.f65267Sg.mo59355tN(true);
            return;
        }
        if (YFl()) {
            this.f65267Sg.mo59355tN(true);
            return;
        }
        if (m58010vc()) {
            return;
        }
        if (mo58011wN()) {
            this.f65267Sg.mo59355tN(true);
        } else {
            if (this.f65267Sg.mo59314in() != null || this.f65267Sg.Cqy() == null) {
                return;
            }
            C6708mn.YFl(m58009tN(), this.f65267Sg.Cqy(), this.f65267Sg, Sco.YFl(this.f65268tN), this.f65268tN, true);
            this.f65267Sg.mo59355tN(true);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public boolean mo58008Sg() {
        com.bytedance.sdk.openadsdk.core.AlY.YFl(this.f65267Sg, this.f65268tN, 1, null);
        if (this.f65267Sg.mo59237Bn() == null) {
            com.bytedance.sdk.openadsdk.core.AlY.YFl(this.f65267Sg, this.f65268tN, -1, null);
            return false;
        }
        String strYFl = this.f65267Sg.mo59237Bn().YFl();
        if (TextUtils.isEmpty(strYFl)) {
            Wwa wwa = this.f65267Sg;
            com.bytedance.sdk.openadsdk.core.AlY.YFl(wwa, this.f65268tN, -2, wwa.mo59237Bn().AlY());
        } else {
            Uri uri = Uri.parse(strYFl);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            Sco.C6961Sg c6961SgM60105Sg = Sco.m60105Sg(m58009tN(), intent);
            if (c6961SgM60105Sg.f67534Sg > 0) {
                if (!(m58009tN() instanceof Activity)) {
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                }
                try {
                    Map<String, Object> map = new HashMap<>();
                    YFl(map);
                    map.put("matched_count", Integer.valueOf(c6961SgM60105Sg.f67534Sg));
                    map.put("url", strYFl);
                    ComponentName componentName = c6961SgM60105Sg.YFl;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    C6247tN.YFl(this.f65267Sg, this.f65268tN, "open_url_app", map);
                    m58009tN().startActivity(intent);
                    YoT.YFl().YFl(map).YFl(this.f65267Sg, this.f65268tN);
                    C6247tN.YFl("dp_start_act_success", this.f65267Sg, this.f65268tN, map);
                    return true;
                } catch (Throwable th) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", th.getMessage());
                        jSONObject.put("intent", intent.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.AlY.YFl(this.f65267Sg, this.f65268tN, -4, jSONObject);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                com.bytedance.sdk.openadsdk.core.AlY.YFl(this.f65267Sg, this.f65268tN, -3, jSONObject2);
            }
        }
        if (this.AlY && !this.f65270wN.get()) {
            return false;
        }
        this.AlY = true;
        Map<String, Object> map2 = new HashMap<>();
        YFl(map2);
        C6247tN.YFl(this.f65267Sg, this.f65268tN, "open_fallback_url", map2);
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public void YFl(int i3) {
        this.f65269vc = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public void YFl(boolean z2) {
        this.qsH = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public boolean YFl() {
        Intent intentYFl;
        if (this.YFl == null) {
            return false;
        }
        Wwa wwa = this.f65267Sg;
        if (wwa != null && wwa.mo59300dU() == 0) {
            return false;
        }
        String strM59505tN = this.YFl.m59505tN();
        if (TextUtils.isEmpty(strM59505tN) || !Sco.m60109Sg(m58009tN(), strM59505tN) || (intentYFl = Sco.YFl(m58009tN(), strM59505tN)) == null) {
            return false;
        }
        intentYFl.putExtra("START_ONLY_FOR_ANDROID", true);
        try {
            m58009tN().startActivity(intentYFl);
            HashMap map = new HashMap();
            YFl(map);
            C6247tN.YFl(this.f65267Sg, this.f65268tN, "click_open", map);
            return true;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("GPDownLoader", th.getMessage());
            return false;
        }
    }

    public boolean YFl(Context context, String str, String str2) {
        return YFl(context, str, str2, this.f65268tN, this.f65267Sg);
    }

    /* JADX INFO: renamed from: tN */
    protected Context m58009tN() {
        WeakReference<Context> weakReference = this.DSW;
        return (weakReference == null || weakReference.get() == null) ? C6707lG.YFl() : this.DSW.get();
    }

    /* JADX INFO: renamed from: vc */
    public boolean m58010vc() {
        wXo wxoAXS;
        IPMiBroadcastReceiver iPMiBroadcastReceiverYFl;
        try {
            Wwa wwa = this.f65267Sg;
            if (wwa == null || (wxoAXS = wwa.AXS()) == null || TextUtils.isEmpty(wxoAXS.m59517Sg())) {
                return false;
            }
            if (wxoAXS.YFl() && this.f65267Sg.mo59314in() != null && !TextUtils.isEmpty(this.f65267Sg.mo59314in().m59505tN()) && (iPMiBroadcastReceiverYFl = IPMiBroadcastReceiver.YFl(m58009tN())) != null) {
                iPMiBroadcastReceiverYFl.YFl(this.f65267Sg.mo59314in().m59505tN(), this.f65267Sg);
            }
            final boolean zYFl = C6289Sg.YFl(m58009tN(), wxoAXS.m59517Sg(), this.f65267Sg);
            C6979mn.m60174Sg(new qsH("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zYFl) {
                        NjR.YFl("oem_store", "1");
                    } else {
                        NjR.YFl("oem_store", "-2");
                    }
                }
            });
            return zYFl;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("GPDownLoader", th.getMessage());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    /* JADX INFO: renamed from: wN */
    public boolean mo58011wN() {
        this.f65270wN.set(true);
        return this.YFl != null && YFl(m58009tN(), this.YFl.YFl(), this.YFl.m59505tN());
    }
}
