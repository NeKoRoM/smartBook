package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.C5021k;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: renamed from: com.applovin.impl.e5 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC4314e5 {

    /* JADX INFO: renamed from: com.applovin.impl.e5$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements OnSuccessListener {
        a() {
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(AppSetIdInfo appSetIdInfo) {
            C5021k.m52109a(new C5021k.b(appSetIdInfo.getId(), appSetIdInfo.getScope()));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47475a(final Context context) {
        new Thread(new Runnable() { // from class: com.applovin.impl.bv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4314e5.m47476b(context);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47476b(Context context) {
        C5021k.m52108a(AbstractC4567l0.m49345b(context));
        if (AbstractC5325yp.m54238a("com.google.android.gms.appset.AppSet")) {
            try {
                AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(new a());
            } catch (Throwable unused) {
            }
        }
    }
}
