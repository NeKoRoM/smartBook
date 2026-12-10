package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: renamed from: com.applovin.impl.r */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4895r {

    /* JADX INFO: renamed from: com.applovin.impl.r$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a extends AbstractC4815p {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Class f57627a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ b f57628b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4858q f57629c;

        a(Class cls, b bVar, C4858q c4858q) {
            this.f57627a = cls;
            this.f57628b = bVar;
            this.f57629c = c4858q;
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (this.f57627a.isInstance(activity)) {
                this.f57628b.mo49144a(activity);
            }
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (!this.f57627a.isInstance(activity) || activity.isChangingConfigurations()) {
                return;
            }
            this.f57629c.m50755b(this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r$b */
    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo49144a(Activity activity);
    }

    /* JADX INFO: renamed from: a */
    public static Activity m50932a(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m50933a(Context context, Class cls) {
        Intent intent = new Intent(context, (Class<?>) cls);
        if (!(context instanceof Activity)) {
            intent.setFlags(DriveFile.MODE_READ_ONLY);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public static void m50934a(Context context, Class cls, C4858q c4858q, b bVar) {
        c4858q.m50753a(new a(cls, bVar, c4858q));
        m50933a(context, cls);
    }

    /* JADX INFO: renamed from: a */
    public static void m50935a(boolean z2, Activity activity) {
        if (!z2 || !AbstractC5340z3.m54347b()) {
            activity.getWindow().getDecorView().setSystemUiVisibility(5894);
            return;
        }
        WindowInsetsController insetsController = activity.getWindow().getInsetsController();
        if (insetsController == null) {
            activity.getWindow().getDecorView().setSystemUiVisibility(5894);
        } else {
            insetsController.setSystemBarsBehavior(2);
            insetsController.hide(WindowInsets.Type.systemBars());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50936a(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isChangingConfigurations() || (AbstractC5340z3.m54350d() && activity.isDestroyed());
    }
}
