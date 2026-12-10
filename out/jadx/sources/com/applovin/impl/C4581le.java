package com.applovin.impl;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.le */
/* JADX INFO: loaded from: classes14.dex */
public class C4581le extends AbstractViewOnClickListenerC4284dc {

    /* JADX INFO: renamed from: f */
    private final C4507je f56071f;

    /* JADX INFO: renamed from: g */
    private List f56072g;

    /* JADX INFO: renamed from: h */
    private final List f56073h;

    /* JADX INFO: renamed from: i */
    private final List f56074i;

    /* JADX INFO: renamed from: j */
    private final List f56075j;

    /* JADX INFO: renamed from: k */
    private final List f56076k;

    /* JADX INFO: renamed from: l */
    private SpannedString f56077l;

    /* JADX INFO: renamed from: com.applovin.impl.le$a */
    /* JADX INFO: loaded from: classes12.dex */
    public enum a {
        INTEGRATIONS,
        PERMISSIONS,
        CONFIGURATION,
        DEPENDENCIES,
        TEST_ADS,
        COUNT
    }

    C4581le(C4507je c4507je, Context context) {
        super(context);
        this.f56071f = c4507je;
        if (c4507je.m49041q() == C4507je.a.INVALID_INTEGRATION) {
            SpannableString spannableString = new SpannableString("Tap for more information");
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
            this.f56077l = new SpannedString(spannableString);
        } else {
            this.f56077l = new SpannedString("");
        }
        this.f56072g = m49535g();
        this.f56073h = m49527b(c4507je.m49038n());
        this.f56074i = m49532e();
        this.f56075j = m49525a(c4507je.m49030f());
        this.f56076k = m49537j();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    private int m49522a(boolean z2) {
        return z2 ? C5388R.drawable.applovin_ic_check_mark_bordered : C5388R.drawable.applovin_ic_x_mark;
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m49523a(C4507je.b bVar) {
        C4245cc.b bVarM46813a = C4245cc.m46813a();
        if (bVar == C4507je.b.READY) {
            bVarM46813a.m46827a(this.f53947a);
        }
        return bVarM46813a.m46839d("Test Mode").m46837c(bVar.m49056c()).m46836c(bVar.m49057d()).m46834b("Restart Required").m46829a(bVar.m49055b()).m46830a(true).m46831a();
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m49524a(String str, String str2, boolean z2, boolean z3) {
        return C4245cc.m46814a(z2 ? C4245cc.c.RIGHT_DETAIL : C4245cc.c.DETAIL).m46839d(str).m46828a(z2 ? null : this.f56077l).m46834b("Instructions").m46829a(str2).m46826a(z2 ? C5388R.drawable.applovin_ic_check_mark_bordered : m49528c(z3)).m46832b(z2 ? AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_checkmarkColor, this.f53947a) : m49530d(z3)).m46830a(!z2).m46831a();
    }

    /* JADX INFO: renamed from: a */
    private List m49525a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4785o6 c4785o6 = (C4785o6) it.next();
                arrayList.add(m49524a(c4785o6.m50375b(), c4785o6.m50374a(), c4785o6.m50376c(), true));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private int m49526b(boolean z2) {
        return AbstractC5118t3.m52562a(z2 ? C5388R.color.applovin_sdk_checkmarkColor : C5388R.color.applovin_sdk_xmarkColor, this.f53947a);
    }

    /* JADX INFO: renamed from: b */
    private List m49527b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4400gh c4400gh = (C4400gh) it.next();
                arrayList.add(m49524a(c4400gh.m48287b(), c4400gh.m48286a(), c4400gh.m48288c(), true));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private int m49528c(boolean z2) {
        return z2 ? C5388R.drawable.applovin_ic_x_mark : C5388R.drawable.applovin_ic_warning;
    }

    /* JADX INFO: renamed from: c */
    private C4245cc m49529c(List list) {
        return C4245cc.m46813a().m46839d("Region/VPN Required").m46837c(CollectionUtils.implode(list, ", ", list.size())).m46831a();
    }

    /* JADX INFO: renamed from: d */
    private int m49530d(boolean z2) {
        return AbstractC5118t3.m52562a(z2 ? C5388R.color.applovin_sdk_xmarkColor : C5388R.color.applovin_sdk_warningColor, this.f53947a);
    }

    /* JADX INFO: renamed from: d */
    private C4245cc m49531d() {
        C4245cc.b bVarM46837c = C4245cc.m46813a().m46839d("Adapter").m46837c(this.f56071f.m49027c());
        if (TextUtils.isEmpty(this.f56071f.m49027c())) {
            bVarM46837c.m46826a(m49522a(this.f56071f.m49016A())).m46832b(m49526b(this.f56071f.m49016A()));
        }
        return bVarM46837c.m46831a();
    }

    /* JADX INFO: renamed from: e */
    private List m49532e() {
        ArrayList arrayList = new ArrayList(1);
        if (this.f56071f.m49019D()) {
            arrayList.add(m49524a("Java 8", "For optimal performance, please enable Java 8 support. See: https://developers.applovin.com/en/android/overview/integration", C5018j.m51993w0(), true));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    private C4245cc m49533f() {
        if (this.f56071f.m49022G()) {
            return null;
        }
        return C4245cc.m46813a().m46839d("Initialization Status").m46837c(m49534f(this.f56071f.m49033i())).m46830a(false).m46831a();
    }

    /* JADX INFO: renamed from: f */
    private String m49534f(int i3) {
        if (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() == i3 || MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() == i3 || MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() == i3) {
            return "Initialized";
        }
        if (MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() == i3) {
            return "Failure";
        }
        return MaxAdapter.InitializationStatus.INITIALIZING.getCode() == i3 ? "Initializing..." : "Not Initialized";
    }

    /* JADX INFO: renamed from: g */
    private List m49535g() {
        ArrayList arrayList = new ArrayList(3);
        CollectionUtils.addObjectIfExists(m49536i(), arrayList);
        CollectionUtils.addObjectIfExists(m49531d(), arrayList);
        CollectionUtils.addObjectIfExists(m49533f(), arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private C4245cc m49536i() {
        C4245cc.b bVarM46837c = C4245cc.m46813a().m46839d("SDK").m46837c(this.f56071f.m49040p());
        if (TextUtils.isEmpty(this.f56071f.m49040p())) {
            bVarM46837c.m46826a(m49522a(this.f56071f.m49020E())).m46832b(m49526b(this.f56071f.m49020E()));
        }
        return bVarM46837c.m46831a();
    }

    /* JADX INFO: renamed from: j */
    private List m49537j() {
        ArrayList arrayList = new ArrayList(3);
        if (StringUtils.isValidString(this.f56071f.m49046v())) {
            arrayList.add(C4245cc.m46814a(C4245cc.c.DETAIL).m46839d(this.f56071f.m49046v()).m46831a());
        }
        if (this.f56071f.m49049y() == C4507je.b.NOT_SUPPORTED) {
            return arrayList;
        }
        if (this.f56071f.m49043s() != null) {
            arrayList.add(m49529c(this.f56071f.m49043s()));
        }
        arrayList.add(m49523a(this.f56071f.m49049y()));
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49538a(C4541kb c4541kb) {
        return c4541kb.m49243b() == a.TEST_ADS.ordinal() && c4541kb.m49242a() == this.f56076k.size() - 1;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: b */
    protected int mo46357b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: c */
    protected List mo46358c(int i3) {
        if (i3 == a.INTEGRATIONS.ordinal()) {
            return this.f56072g;
        }
        if (i3 == a.PERMISSIONS.ordinal()) {
            return this.f56073h;
        }
        if (i3 == a.CONFIGURATION.ordinal()) {
            return this.f56074i;
        }
        return i3 == a.DEPENDENCIES.ordinal() ? this.f56075j : this.f56076k;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: d */
    protected int mo46359d(int i3) {
        if (i3 == a.INTEGRATIONS.ordinal()) {
            return this.f56072g.size();
        }
        if (i3 == a.PERMISSIONS.ordinal()) {
            return this.f56073h.size();
        }
        if (i3 == a.CONFIGURATION.ordinal()) {
            return this.f56074i.size();
        }
        return i3 == a.DEPENDENCIES.ordinal() ? this.f56075j.size() : this.f56076k.size();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: e */
    protected C4245cc mo46360e(int i3) {
        if (i3 == a.INTEGRATIONS.ordinal()) {
            return new C4365fj("INTEGRATIONS");
        }
        if (i3 == a.PERMISSIONS.ordinal()) {
            return new C4365fj("PERMISSIONS");
        }
        if (i3 == a.CONFIGURATION.ordinal()) {
            return new C4365fj("CONFIGURATION");
        }
        return i3 == a.DEPENDENCIES.ordinal() ? new C4365fj("DEPENDENCIES") : new C4365fj("TEST ADS");
    }

    /* JADX INFO: renamed from: h */
    public C4507je m49539h() {
        return this.f56071f;
    }

    /* JADX INFO: renamed from: k */
    public void m49540k() {
        this.f56072g = m49535g();
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }
}
