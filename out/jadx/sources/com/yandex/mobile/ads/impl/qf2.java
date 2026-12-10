package com.yandex.mobile.ads.impl;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class qf2 extends AbstractC22817y7 {

    /* JADX INFO: renamed from: k */
    private static final Pattern f157286k = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a */
    private final C21252a8 f157287a;

    /* JADX INFO: renamed from: b */
    private final C22877z7 f157288b;

    /* JADX INFO: renamed from: d */
    private uf2 f157290d;

    /* JADX INFO: renamed from: e */
    private AbstractC21456d8 f157291e;

    /* JADX INFO: renamed from: i */
    private boolean f157295i;

    /* JADX INFO: renamed from: j */
    private boolean f157296j;

    /* JADX INFO: renamed from: c */
    private final ArrayList f157289c = new ArrayList();

    /* JADX INFO: renamed from: f */
    private boolean f157292f = false;

    /* JADX INFO: renamed from: g */
    private boolean f157293g = false;

    /* JADX INFO: renamed from: h */
    private final String f157294h = UUID.randomUUID().toString();

    qf2(C22877z7 c22877z7, C21252a8 c21252a8) {
        AbstractC21456d8 vf2Var;
        this.f157288b = c22877z7;
        this.f157287a = c21252a8;
        m140046d();
        if (c21252a8.m133855a() == EnumC21315b8.f150229c || c21252a8.m133855a() == EnumC21315b8.f150231e) {
            vf2Var = new vf2(c21252a8.m133862h());
        } else {
            vf2Var = new zf2(c21252a8.m133859e(), c21252a8.m133858d());
        }
        this.f157291e = vf2Var;
        this.f157291e.mo135250a();
        rf2.m140302a().m140303a(this);
        this.f157291e.m135257a(c22877z7);
    }

    /* JADX INFO: renamed from: d */
    private void m140046d() {
        this.f157290d = new uf2(null);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22817y7
    /* JADX INFO: renamed from: a */
    public final void mo140047a() {
        if (this.f157293g) {
            return;
        }
        this.f157290d.clear();
        if (!this.f157293g) {
            this.f157289c.clear();
        }
        this.f157293g = true;
        this.f157291e.m135267e();
        rf2.m140302a().m140307c(this);
        this.f157291e.mo135263b();
        this.f157291e = null;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22817y7
    /* JADX INFO: renamed from: a */
    public final void mo140048a(View view) {
        if (this.f157293g || this.f157290d.get() == view) {
            return;
        }
        this.f157290d = new uf2(view);
        this.f157291e.m135269g();
        Collection<qf2> collectionM140304b = rf2.m140302a().m140304b();
        if (collectionM140304b == null || collectionM140304b.isEmpty()) {
            return;
        }
        for (qf2 qf2Var : collectionM140304b) {
            if (qf2Var != this && qf2Var.f157290d.get() == view) {
                qf2Var.f157290d.clear();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22817y7
    /* JADX INFO: renamed from: a */
    public final void mo140049a(View view, u80 u80Var, @Nullable String str) {
        ig2 ig2Var;
        if (this.f157293g) {
            return;
        }
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!f157286k.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
        Iterator it = this.f157289c.iterator();
        do {
            if (!it.hasNext()) {
                ig2Var = null;
                break;
            }
            ig2Var = (ig2) it.next();
        } while (ig2Var.m137476a().get() != view);
        if (ig2Var == null) {
            this.f157289c.add(new ig2(view, u80Var, str));
        }
    }

    /* JADX INFO: renamed from: a */
    final void m140050a(@NonNull JSONObject jSONObject) {
        if (this.f157296j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
        this.f157291e.m135261a(jSONObject);
        this.f157296j = true;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22817y7
    /* JADX INFO: renamed from: b */
    public final void mo140051b() {
        if (this.f157292f) {
            return;
        }
        this.f157292f = true;
        rf2.m140302a().m140305b(this);
        this.f157291e.m135251a(xg2.m142771a().m142776d());
        this.f157291e.mo135255a(this, this.f157287a);
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m140052c() {
        return this.f157289c;
    }

    /* JADX INFO: renamed from: e */
    final void m140053e() {
        if (this.f157295i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
        this.f157291e.m135268f();
        this.f157295i = true;
    }

    /* JADX INFO: renamed from: f */
    public final View m140054f() {
        return this.f157290d.get();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m140055g() {
        return this.f157292f && !this.f157293g;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m140056h() {
        return this.f157292f;
    }

    /* JADX INFO: renamed from: i */
    public final String m140057i() {
        return this.f157294h;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC21456d8 m140058j() {
        return this.f157291e;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m140059k() {
        return this.f157293g;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m140060l() {
        return this.f157288b.m143516b();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m140061m() {
        return this.f157288b.m143517c();
    }
}
