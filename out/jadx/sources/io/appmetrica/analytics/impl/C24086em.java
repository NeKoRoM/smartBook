package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.em */
/* JADX INFO: loaded from: classes10.dex */
public final class C24086em {

    /* JADX INFO: renamed from: a */
    public final C24329o0 f164750a;

    /* JADX INFO: renamed from: b */
    public final C23403Cn f164751b;

    /* JADX INFO: renamed from: c */
    public final C24354p f164752c;

    /* JADX INFO: renamed from: d */
    public final C23952Zj f164753d;

    /* JADX INFO: renamed from: e */
    public final C23531I5 f164754e;

    /* JADX INFO: renamed from: f */
    public final C23942Z9 f164755f;

    public C24086em(C24329o0 c24329o0, C23403Cn c23403Cn) {
        this(c24329o0, c23403Cn, C24385q4.m145682i().m145684a(), C24385q4.m145682i().m145696m(), C24385q4.m145682i().m145690f(), C24385q4.m145682i().m145692h());
    }

    public C24086em(C24329o0 c24329o0, C23403Cn c23403Cn, C24354p c24354p, C23952Zj c23952Zj, C23531I5 c23531i5, C23942Z9 c23942z9) {
        this.f164750a = c24329o0;
        this.f164751b = c23403Cn;
        this.f164752c = c24354p;
        this.f164753d = c23952Zj;
        this.f164754e = c23531i5;
        this.f164755f = c23942z9;
    }

    /* JADX INFO: renamed from: a */
    public static Intent m145103a(Activity activity) {
        return (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.uo
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C24086em.m145104b((Activity) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final Intent m145104b(Activity activity) {
        return activity.getIntent();
    }
}
