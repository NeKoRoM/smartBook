package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C18171e {

    /* JADX INFO: renamed from: a */
    final AtomicReference<String> f129801a = new AtomicReference<>();

    /* JADX INFO: renamed from: b */
    final AtomicReference<Integer> f129802b = new AtomicReference<>(-1);

    /* JADX INFO: renamed from: c */
    boolean f129803c = false;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final boolean f129804a;

        static {
            boolean z2 = false;
            try {
                if (AppSet.class.equals(AppSet.class) && AppSetIdClient.class.equals(AppSetIdClient.class) && AppSetIdInfo.class.equals(AppSetIdInfo.class)) {
                    z2 = true;
                }
            } catch (Throwable th) {
                C18276z0.m119115a("AppSetIdProvider: error occurred while working with App Set library classes", th);
            }
            f129804a = z2;
        }
    }

    C18171e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m118552a(C18237r0 c18237r0, AppSetIdInfo appSetIdInfo) {
        int scope = appSetIdInfo.getScope();
        if (scope != this.f129802b.getAndSet(Integer.valueOf(scope)).intValue()) {
            c18237r0.m118879a(scope);
        }
        String id = appSetIdInfo.getId();
        if (!id.equals(this.f129801a.getAndSet(id))) {
            c18237r0.m118897f(id);
            C18276z0.m119114a("AppSetIdProvider: new id value has been received: " + id);
        }
        synchronized (this.f129801a) {
            this.f129801a.notify();
        }
    }

    /* JADX INFO: renamed from: a */
    void m118553a() {
        try {
            String str = this.f129801a.get();
            if (TextUtils.isEmpty(str)) {
                synchronized (this.f129801a) {
                    this.f129801a.wait(300L);
                }
                C18276z0.m119114a("AppSetIdProvider: timeout for collecting id has exceeded");
                return;
            }
            C18276z0.m119114a("AppSetIdProvider: app set id has been collected, value: " + str);
        } catch (Throwable th) {
            C18276z0.m119115a("AppSetIdProvider: attempt to block thread retrieving app set id finished unsuccessfully", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118554a(Context context) {
        if (this.f129803c) {
            return;
        }
        m118556b(context);
        this.f129803c = true;
    }

    /* JADX INFO: renamed from: a */
    public void m118555a(C18242s0 c18242s0, Context context) {
        StringBuilder sb;
        String str;
        if (TextUtils.isEmpty(this.f129801a.get()) || this.f129802b.get().intValue() == -1) {
            sb = new StringBuilder();
            sb.append("AppSetIdProvider: App Set ID ");
            sb.append(this.f129801a.get());
            sb.append(" and Scope ");
            sb.append(this.f129802b.get());
            str = " were not sent due to its values";
        } else {
            c18242s0.m118933a(this.f129801a.get(), this.f129802b.get().intValue());
            sb = new StringBuilder();
            sb.append("AppSetIdProvider: App Set ID ");
            sb.append(this.f129801a.get());
            sb.append(" and Scope ");
            sb.append(this.f129802b.get());
            str = " set to proto builder successfully";
        }
        sb.append(str);
        C18276z0.m119114a(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    void m118556b(Context context) {
        final C18237r0 c18237r0M118877a = C18237r0.m118877a(context);
        this.f129801a.set(c18237r0M118877a.m118891d());
        if (!a.f129804a) {
            C18276z0.m119114a("AppSetIdProvider: app set library is not available");
            return;
        }
        try {
            AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(C18181g.f129836c, new OnSuccessListener() { // from class: com.my.tracker.obfuscated.u1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.f130284a.m118552a(c18237r0M118877a, (AppSetIdInfo) obj);
                }
            });
        } catch (Throwable th) {
            C18276z0.m119115a("AppSetIdProvider: error occurred while trying to access app set id info", th);
        }
        m118553a();
    }

    /* JADX INFO: renamed from: c */
    public void m118557c(Context context) {
    }
}
