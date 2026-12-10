package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.applovin.impl.C4282da;

/* JADX INFO: renamed from: com.applovin.impl.adview.k */
/* JADX INFO: loaded from: classes9.dex */
public class C4157k extends View {

    /* JADX INFO: renamed from: a */
    private final C4282da f53030a;

    /* JADX INFO: renamed from: b */
    private boolean f53031b;

    /* JADX INFO: renamed from: com.applovin.impl.adview.k$a */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo45955a();

        void onFailure();
    }

    public C4157k(C4282da c4282da, Context context) {
        super(context);
        this.f53030a = c4282da;
        setClickable(false);
        setFocusable(false);
    }

    /* JADX INFO: renamed from: a */
    public void m46019a(a aVar) {
        if (this.f53031b) {
            if (aVar != null) {
                aVar.mo45955a();
                return;
            }
            return;
        }
        Drawable drawableM47257a = this.f53030a.m47257a();
        if (drawableM47257a == null) {
            if (aVar != null) {
                aVar.onFailure();
            }
        } else {
            setBackground(drawableM47257a);
            this.f53031b = true;
            if (aVar != null) {
                aVar.mo45955a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m46020a() {
        return this.f53031b;
    }

    /* JADX INFO: renamed from: b */
    public void m46021b() {
        m46019a(null);
    }

    public String getIdentifier() {
        return this.f53030a.m47258b();
    }
}
