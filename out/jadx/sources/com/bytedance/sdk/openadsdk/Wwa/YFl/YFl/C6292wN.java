package com.bytedance.sdk.openadsdk.Wwa.YFl.YFl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.C6715eT;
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
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.wN */
/* JADX INFO: loaded from: classes9.dex */
public class C6292wN implements InterfaceC6291vc {
    public static Boolean YFl;

    /* JADX INFO: renamed from: vc */
    private static Boolean f65272vc;
    protected String AlY;
    private final WeakReference<Context> DSW;

    /* JADX INFO: renamed from: Sg */
    protected C6734tN f65273Sg;

    /* JADX INFO: renamed from: tN */
    protected Wwa f65274tN;

    /* JADX INFO: renamed from: wN */
    protected int f65275wN;

    public C6292wN(Context context, Wwa wwa, String str) {
        this.DSW = new WeakReference<>(context);
        this.f65274tN = wwa;
        this.f65273Sg = wwa.mo59314in();
        this.AlY = str;
        "====tag===".concat(String.valueOf(str));
        if (C6707lG.YFl() == null) {
            C6707lG.m59191Sg(context);
        }
    }

    private static boolean DSW() {
        if (f65272vc == null) {
            f65272vc = Boolean.valueOf(Sco.qsH(C6707lG.YFl()));
        }
        return f65272vc.booleanValue();
    }

    private void YFl(Map<String, Object> map) {
        Wwa wwa = this.f65274tN;
        if (wwa != null && wwa.mo59257Ja() == 0) {
            Wwa wwa2 = this.f65274tN;
            map.put("auto_click", Boolean.valueOf((wwa2 == null || wwa2.AlY()) ? false : true));
        }
        Wwa wwa3 = this.f65274tN;
        if (wwa3 != null && wwa3.mo59257Ja() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.f65275wN >= 11));
        }
        map.put("can_query_install", Integer.valueOf(DSW() ? 1 : 0));
    }

    public static boolean YFl(Context context, String str, String str2, String str3, Wwa wwa) {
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

    public static boolean YFl(Wwa wwa, String str, Context context, String str2, Map<String, Object> map) {
        Intent intentYFl;
        if (wwa != null && wwa.mo59300dU() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (intentYFl = Sco.YFl(context, str)) == null) {
                return false;
            }
            intentYFl.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                intentYFl.addFlags(DriveFile.MODE_READ_ONLY);
            }
            context.startActivity(intentYFl);
            if (map == null) {
                map = new HashMap<>();
            }
            if (wwa != null && wwa.mo59257Ja() == 0) {
                map.put("auto_click", Boolean.valueOf(!wwa.AlY()));
            }
            map.put("can_query_install", Integer.valueOf(DSW() ? 1 : 0));
            C6247tN.YFl(wwa, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public void AlY() {
        if (m58012Sg() == null) {
            return;
        }
        if (m58013tN()) {
            this.f65274tN.mo59355tN(true);
            return;
        }
        if (YFl()) {
            this.f65274tN.mo59355tN(true);
            return;
        }
        if (m58014vc()) {
            return;
        }
        if (mo58011wN()) {
            this.f65274tN.mo59355tN(true);
        } else {
            if (this.f65274tN.mo59314in() != null || this.f65274tN.Cqy() == null) {
                return;
            }
            C6708mn.YFl(m58012Sg(), this.f65274tN.Cqy(), this.f65274tN, Sco.YFl(this.AlY), this.AlY, true);
            this.f65274tN.mo59355tN(true);
        }
    }

    /* JADX INFO: renamed from: Sg */
    protected Context m58012Sg() {
        WeakReference<Context> weakReference = this.DSW;
        return (weakReference == null || weakReference.get() == null) ? C6707lG.YFl() : this.DSW.get();
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public void YFl(int i3) {
        this.f65275wN = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public void YFl(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    public boolean YFl() {
        if (this.f65273Sg == null) {
            return false;
        }
        Wwa wwa = this.f65274tN;
        if (wwa != null && wwa.mo59300dU() == 0) {
            return false;
        }
        String strM59505tN = this.f65273Sg.m59505tN();
        if (TextUtils.isEmpty(strM59505tN)) {
            return false;
        }
        Context contextM58012Sg = m58012Sg();
        if (DSW() && !Sco.m60109Sg(contextM58012Sg, strM59505tN)) {
            return false;
        }
        return YFl(this.f65274tN, strM59505tN, contextM58012Sg, this.AlY, new HashMap());
    }

    public boolean YFl(Context context, String str, String str2) {
        return YFl(context, str, str2, this.AlY, this.f65274tN);
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58013tN() {
        com.bytedance.sdk.openadsdk.core.AlY.YFl(this.f65274tN, this.AlY, 1, null);
        C6715eT c6715eTMo59237Bn = this.f65274tN.mo59237Bn();
        if (c6715eTMo59237Bn == null) {
            com.bytedance.sdk.openadsdk.core.AlY.YFl(this.f65274tN, this.AlY, -1, null);
            return false;
        }
        HashMap map = new HashMap();
        YFl(map);
        String strYFl = c6715eTMo59237Bn.YFl();
        Context contextM58012Sg = m58012Sg();
        Wwa wwa = this.f65274tN;
        if (C6290tN.YFl(contextM58012Sg, strYFl, wwa, Sco.m60103Sg(wwa), map, true)) {
            return true;
        }
        C6247tN.YFl(this.f65274tN, this.AlY, "open_fallback_url", map);
        return false;
    }

    /* JADX INFO: renamed from: vc */
    public boolean m58014vc() {
        wXo wxoAXS;
        IPMiBroadcastReceiver iPMiBroadcastReceiverYFl;
        try {
            Wwa wwa = this.f65274tN;
            if (wwa == null || (wxoAXS = wwa.AXS()) == null || TextUtils.isEmpty(wxoAXS.m59517Sg())) {
                return false;
            }
            if (wxoAXS.YFl() && this.f65274tN.mo59314in() != null && !TextUtils.isEmpty(this.f65274tN.mo59314in().m59505tN()) && (iPMiBroadcastReceiverYFl = IPMiBroadcastReceiver.YFl(m58012Sg())) != null) {
                iPMiBroadcastReceiverYFl.YFl(this.f65274tN.mo59314in().m59505tN(), this.f65274tN);
            }
            Context contextM58012Sg = m58012Sg();
            String strM59517Sg = wxoAXS.m59517Sg();
            Wwa wwa2 = this.f65274tN;
            final boolean zYFl = C6290tN.YFl(contextM58012Sg, strM59517Sg, wwa2, Sco.m60103Sg(wwa2), null, true);
            C6979mn.m60174Sg(new qsH("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.wN.1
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
            YoT.YFl("GPDownLoader", th.getMessage());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc
    /* JADX INFO: renamed from: wN */
    public boolean mo58011wN() {
        return this.f65273Sg != null && YFl(m58012Sg(), this.f65273Sg.YFl(), this.f65273Sg.m59505tN());
    }
}
