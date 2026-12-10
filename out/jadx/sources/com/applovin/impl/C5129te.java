package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxDebuggerActivity;
import com.applovin.sdk.AppLovinSdkUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.drive.DriveFile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.te */
/* JADX INFO: loaded from: classes.dex */
public class C5129te implements C4276d4.e {

    /* JADX INFO: renamed from: m */
    private static WeakReference f59243m;

    /* JADX INFO: renamed from: n */
    private static final AtomicBoolean f59244n = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    private final C5018j f59245a;

    /* JADX INFO: renamed from: b */
    private final C5030n f59246b;

    /* JADX INFO: renamed from: c */
    private final Context f59247c;

    /* JADX INFO: renamed from: d */
    private final C5092se f59248d;

    /* JADX INFO: renamed from: h */
    private boolean f59251h;

    /* JADX INFO: renamed from: j */
    private boolean f59253j;

    /* JADX INFO: renamed from: k */
    private Map f59254k;

    /* JADX INFO: renamed from: l */
    private final C5300y0 f59255l;

    /* JADX INFO: renamed from: f */
    private final Map f59249f = new HashMap();

    /* JADX INFO: renamed from: g */
    private final AtomicBoolean f59250g = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    private int f59252i = 2;

    /* JADX INFO: renamed from: com.applovin.impl.te$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a extends AbstractC4815p {
        a() {
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxDebuggerActivity) {
                C5030n.m52222g("AppLovinSdk", "Started mediation debugger");
                if (!C5129te.this.m52636c() || C5129te.f59243m.get() != activity) {
                    MaxDebuggerActivity maxDebuggerActivity = (MaxDebuggerActivity) activity;
                    WeakReference unused = C5129te.f59243m = new WeakReference(maxDebuggerActivity);
                    maxDebuggerActivity.setListAdapter(C5129te.this.f59248d, C5129te.this.f59245a.m52054e());
                }
                C5129te.f59244n.set(false);
            }
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxDebuggerActivity) {
                C5030n.m52222g("AppLovinSdk", "Mediation debugger destroyed");
                WeakReference unused = C5129te.f59243m = null;
            }
        }
    }

    public C5129te(C5018j c5018j) {
        this.f59245a = c5018j;
        this.f59246b = c5018j.m52003I();
        Context contextM51984m = C5018j.m51984m();
        this.f59247c = contextM51984m;
        C5092se c5092se = new C5092se(contextM51984m);
        this.f59248d = c5092se;
        this.f59255l = new C5300y0(c5018j, c5092se);
    }

    /* JADX INFO: renamed from: a */
    private List m52625a(List list, C5018j c5018j) {
        List<String> adUnitIds;
        if (c5018j.m52093x0().get()) {
            adUnitIds = c5018j.m52058f0().getInitializationAdUnitIds();
        } else {
            adUnitIds = c5018j.m52000G() != null ? c5018j.m52000G().getAdUnitIds() : null;
        }
        if (adUnitIds == null || adUnitIds.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(adUnitIds.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5336z c5336z = (C5336z) it.next();
            if (adUnitIds.contains(c5336z.m54295c())) {
                arrayList.add(c5336z);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private List m52626a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        for (String str : JsonUtils.getList(jSONObject, "required_app_ads_txt_entries", new ArrayList())) {
            C5263x0 c5263x0 = new C5263x0(str);
            if (c5263x0.m53662h()) {
                arrayList.add(c5263x0);
            } else if (C5030n.m52216a()) {
                this.f59246b.m52230b("MediationDebuggerService", "app-ads.txt entry passed down for validation is misformatted: " + str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private List m52627a(JSONObject jSONObject, C5018j c5018j) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "networks", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            if (jSONObject2 != null) {
                C4507je c4507je = new C4507je(jSONObject2, c5018j);
                arrayList.add(c4507je);
                this.f59249f.put(c4507je.m49026b(), c4507je);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private List m52628a(JSONObject jSONObject, List list, C5018j c5018j) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "ad_units", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new C5336z(jSONObject2, this.f59249f, c5018j));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52629a(DialogInterface dialogInterface, int i3) {
        m52647h();
    }

    /* JADX INFO: renamed from: a */
    private void m52631a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4507je c4507je = (C4507je) it.next();
            if (c4507je.m49016A() && c4507je.m49041q() == C4507je.a.INVALID_INTEGRATION) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.k60
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55726b.m52637d();
                    }
                }, TimeUnit.SECONDS.toMillis(2L));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m52636c() {
        WeakReference weakReference = f59243m;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m52637d() {
        Activity activityM52072m0 = this.f59245a.m52072m0();
        if (activityM52072m0 == null || activityM52072m0.isFinishing()) {
            C5030n.m52223h("AppLovinSdk", "MAX Mediation Debugger has flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this log will only be shown in your development builds. Live apps will not be affected.");
        } else {
            new AlertDialog.Builder(activityM52072m0).setTitle("Review Integration Errors").setMessage("Looks like MAX Mediation Debugger flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this prompt will only be shown in your development builds. Live apps will not be affected.").setPositiveButton("Show Mediation Debugger", new DialogInterface.OnClickListener() { // from class: com.applovin.impl.l60
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    this.f56036b.m52629a(dialogInterface, i3);
                }
            }).setNegativeButton("DISMISS", (DialogInterface.OnClickListener) null).create().show();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m52639f() {
        this.f59245a.m52054e().m50753a(new a());
    }

    /* JADX INFO: renamed from: a */
    public List m52640a(String str) {
        Map map = this.f59254k;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return (List) this.f59254k.get(str);
    }

    @Override // com.applovin.impl.C4276d4.e
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
        if (C5030n.m52216a()) {
            this.f59246b.m52230b("MediationDebuggerService", "Unable to fetch mediation debugger info: server returned " + i3);
        }
        C5030n.m52223h("AppLovinSdk", "Unable to show mediation debugger.");
        this.f59248d.m52480a(null, null, null, null, null, null, null, null, false, this.f59245a);
        this.f59250g.set(false);
    }

    @Override // com.applovin.impl.C4276d4.e
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo47089a(String str, JSONObject jSONObject, int i3) {
        List listM52627a = m52627a(jSONObject, this.f59245a);
        List listM52628a = m52628a(jSONObject, listM52627a, this.f59245a);
        List listM52625a = m52625a(listM52628a, this.f59245a);
        List listM52626a = m52626a(jSONObject);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "alert", (JSONObject) null);
        this.f59248d.m52480a(listM52627a, listM52628a, listM52625a, listM52626a, JsonUtils.getString(jSONObject2, "title", null), JsonUtils.getString(jSONObject2, PglCryptUtils.KEY_MESSAGE, null), JsonUtils.getString(jSONObject, "account_id", null), JsonUtils.getBoolean(jSONObject, "complies_with_google_families_policy", null), JsonUtils.getBoolean(jSONObject, "should_display_cmp_details", Boolean.TRUE).booleanValue(), this.f59245a);
        if (!listM52626a.isEmpty()) {
            this.f59255l.m54050a();
        }
        if (m52646g()) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.j60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55392b.m52647h();
                }
            }, TimeUnit.SECONDS.toMillis(this.f59252i));
        } else {
            m52631a(listM52627a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52643a(Map map) {
        this.f59254k = map;
        m52645e();
        if (m52636c() || !f59244n.compareAndSet(false, true)) {
            C5030n.m52223h("AppLovinSdk", "Mediation debugger is already showing");
            return;
        }
        if (!this.f59253j) {
            m52639f();
            this.f59253j = true;
        }
        Intent intent = new Intent(this.f59247c, (Class<?>) MaxDebuggerActivity.class);
        intent.setFlags(DriveFile.MODE_READ_ONLY);
        C5030n.m52222g("AppLovinSdk", "Starting mediation debugger...");
        this.f59247c.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public void m52644a(boolean z2, int i3) {
        this.f59251h = z2;
        this.f59252i = i3;
    }

    /* JADX INFO: renamed from: e */
    public void m52645e() {
        if (this.f59250g.compareAndSet(false, true)) {
            this.f59245a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4727mm(this, this.f59245a), C5137tm.b.OTHER);
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m52646g() {
        return this.f59251h;
    }

    /* JADX INFO: renamed from: h */
    public void m52647h() {
        m52643a((Map) null);
    }

    public String toString() {
        return "MediationDebuggerService{, listAdapter=" + this.f59248d + "}";
    }
}
