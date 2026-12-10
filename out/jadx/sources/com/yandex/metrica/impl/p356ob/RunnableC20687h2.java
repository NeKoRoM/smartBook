package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h2 */
/* JADX INFO: loaded from: classes14.dex */
class RunnableC20687h2 implements Runnable {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147516a;

    /* JADX INFO: renamed from: b */
    private final C20766k0 f147517b;

    /* JADX INFO: renamed from: c */
    private final Bundle f147518c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19923D4 f147519d;

    RunnableC20687h2(@NonNull Context context, C20766k0 c20766k0, Bundle bundle, @NonNull C19923D4 c19923d4) {
        this.f147516a = context;
        this.f147517b = c20766k0;
        this.f147518c = bundle;
        this.f147519d = c19923d4;
    }

    @Override // java.lang.Runnable
    public void run() {
        C20321T3 c20321t3 = new C20321T3(this.f147518c);
        if (C20321T3.m131340a(c20321t3, this.f147516a)) {
            return;
        }
        C19898C4 c19898c4M130124a = C19898C4.m130124a(c20321t3);
        C20421X3 c20421x3 = new C20421X3(c20321t3);
        this.f147519d.m130155a(c19898c4M130124a, c20421x3).mo130017a(this.f147517b, c20421x3);
    }
}
