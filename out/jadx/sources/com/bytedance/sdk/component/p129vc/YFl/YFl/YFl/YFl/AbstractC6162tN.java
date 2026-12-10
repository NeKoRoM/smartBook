package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.AlY.YFl;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.C6165tN;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.YFl.YFl.tN */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC6162tN {
    private final Context YFl;

    /* JADX INFO: renamed from: Sg */
    protected final List<YFl> f64751Sg = new ArrayList();

    /* JADX INFO: renamed from: tN */
    private boolean f64752tN = false;
    private final Runnable AlY = new Runnable() { // from class: com.bytedance.sdk.component.vc.YFl.YFl.YFl.YFl.tN.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (AbstractC6162tN.this) {
                try {
                    if (AbstractC6162tN.this.f64751Sg.isEmpty()) {
                        AbstractC6162tN.this.f64752tN = false;
                        return;
                    }
                    ArrayList arrayList = new ArrayList(AbstractC6162tN.this.f64751Sg);
                    AbstractC6162tN.this.f64751Sg.clear();
                    AbstractC6162tN.this.f64752tN = false;
                    AbstractC6162tN.this.AlY(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public AbstractC6162tN(Context context) {
        this.YFl = context;
    }

    private void YFl() {
        if (this.f64752tN) {
            return;
        }
        com.bytedance.sdk.component.p129vc.YFl.DSW.YFl.YFl().postDelayed(this.AlY, com.bytedance.sdk.component.p129vc.YFl.DSW.YFl.m57545Sg());
        this.f64752tN = true;
    }

    public void AlY(List<YFl> list) {
        C6165tN.YFl(m57643wN(), mo57632Sg(), list);
    }

    /* JADX INFO: renamed from: Sg */
    public abstract String mo57632Sg();

    public synchronized void YFl(YFl yFl) {
        if (yFl.DSW() != null && !TextUtils.isEmpty(yFl.mo57532tN())) {
            this.f64751Sg.add(yFl);
            YFl();
        }
    }

    /* JADX INFO: renamed from: tN */
    protected void m57642tN(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<YFl> it = this.f64751Sg.iterator();
            while (it.hasNext()) {
                YFl next = it.next();
                if (next != null) {
                    String strMo57532tN = next.mo57532tN();
                    if (!TextUtils.isEmpty(strMo57532tN) && list.contains(strMo57532tN)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            mo57632Sg();
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: wN */
    public Context m57643wN() {
        return this.YFl;
    }
}
