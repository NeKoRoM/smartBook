package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C18236r {

    /* JADX INFO: renamed from: a */
    boolean f130060a = false;

    /* JADX INFO: renamed from: b */
    String f130061b;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.r$a */
    class a implements c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C18237r0 f130062a;

        a(C18237r0 c18237r0) {
            this.f130062a = c18237r0;
        }

        @Override // com.p346my.tracker.obfuscated.C18236r.c
        /* JADX INFO: renamed from: a */
        public void mo118872a() {
            C18276z0.m119114a("FirebaseAppInstanceIdProvider: retrieving firebase app instance id finished unsuccessfully");
        }

        @Override // com.p346my.tracker.obfuscated.C18236r.c
        /* JADX INFO: renamed from: a */
        public void mo118873a(String str) {
            C18236r.this.f130061b = str;
            this.f130062a.m118905j(str);
            C18276z0.m119114a("FirebaseAppInstanceIdProvider: retrieved firebase app instance id %" + C18236r.this.f130061b);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.r$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final boolean f130064a;

        static {
            boolean zEquals;
            try {
                zEquals = FirebaseAnalytics.class.equals(FirebaseAnalytics.class);
            } catch (Throwable th) {
                C18276z0.m119115a("FirebaseHelper: error occurred while working with FirebaseAnalytics", th);
                zEquals = false;
            }
            f130064a = zEquals;
        }

        /* JADX INFO: renamed from: a */
        static void m118874a(Context context, final c cVar) {
            try {
                C18276z0.m119114a("FirebaseHelper: retrieving firebase app instance id");
                FirebaseAnalytics.getInstance(context).m82347a().addOnCompleteListener(C18181g.f129835b, new OnCompleteListener() { // from class: com.my.tracker.obfuscated.j3
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        C18236r.b.m118875a(cVar, task);
                    }
                });
            } catch (Throwable th) {
                C18276z0.m119115a("FirebaseHelper: retrieving firebase app instance id error", th);
                cVar.mo118872a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m118875a(c cVar, Task task) {
            if (task.isComplete() && task.isSuccessful()) {
                cVar.mo118873a((String) task.getResult());
            } else {
                cVar.mo118872a();
            }
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.r$c */
    /* JADX INFO: loaded from: classes9.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo118872a();

        /* JADX INFO: renamed from: a */
        void mo118873a(String str);
    }

    C18236r() {
    }

    /* JADX INFO: renamed from: a */
    public void m118869a(Context context) {
        if (this.f130060a) {
            return;
        }
        C18237r0 c18237r0M118877a = C18237r0.m118877a(context);
        String strM118900h = c18237r0M118877a.m118900h();
        this.f130061b = strM118900h;
        if (!TextUtils.isEmpty(strM118900h)) {
            C18276z0.m119114a("FirebaseAppInstanceIdProvider: retrieved cached firebase app instance id " + this.f130061b);
        }
        if (!b.f130064a) {
            C18276z0.m119114a("FirebaseAppInstanceIdProvider: firebase analytics is not available");
        } else {
            b.m118874a(context, new a(c18237r0M118877a));
            this.f130060a = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118870a(C18242s0 c18242s0, Context context) {
        if (TextUtils.isEmpty(this.f130061b)) {
            return;
        }
        c18242s0.m118982i(this.f130061b);
    }

    /* JADX INFO: renamed from: b */
    public void m118871b(Context context) {
    }
}
