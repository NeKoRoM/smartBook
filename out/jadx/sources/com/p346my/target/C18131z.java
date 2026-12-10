package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.json.C12918ad;
import com.p346my.target.common.MyTargetConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.z */
/* JADX INFO: loaded from: classes.dex */
public final class C18131z extends AbstractC17987q1 {

    /* JADX INFO: renamed from: a */
    public volatile Map f129641a;

    /* JADX INFO: renamed from: a */
    public synchronized Map m118378a(MyTargetConfig myTargetConfig, Context context) {
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117087a("AppSetIdDataProvider: You must not call collectData method from main thread");
            return new HashMap();
        }
        if (this.f129641a != null) {
            return new HashMap(this.f129641a);
        }
        this.f129641a = new HashMap();
        final C17702a8 c17702a8M116432a = C17702a8.m116432a(context);
        final String strM116434a = c17702a8M116432a.m116434a();
        final int iM116438b = c17702a8M116432a.m116438b();
        if (!TextUtils.isEmpty(strM116434a)) {
            this.f129641a.put(C12918ad.f95488u0, strM116434a);
        }
        if (iM116438b != -1) {
            this.f129641a.put("asis", String.valueOf(iM116438b));
        }
        try {
            AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(AbstractC17733c0.f127923b, new OnSuccessListener() { // from class: com.my.target.pf
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.f128839a.m118379a(iM116438b, c17702a8M116432a, strM116434a, (AppSetIdInfo) obj);
                }
            });
        } catch (Throwable unused) {
            AbstractC17864ja.m117087a("AppSetIdDataProvider: error occurred while trying to access app set id info");
        }
        return new HashMap(this.f129641a);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m118379a(int i3, C17702a8 c17702a8, String str, AppSetIdInfo appSetIdInfo) {
        int scope = appSetIdInfo.getScope();
        if (scope != i3) {
            c17702a8.m116435a(scope);
            synchronized (this) {
                this.f129641a.put("asis", String.valueOf(scope));
            }
            AbstractC17864ja.m117087a("AppSetIdDataProvider: new scope value has been received: " + scope);
        }
        String id = appSetIdInfo.getId();
        if (id.equals(str)) {
            return;
        }
        c17702a8.m116442c(id);
        synchronized (this) {
            this.f129641a.put(C12918ad.f95488u0, id);
        }
        AbstractC17864ja.m117087a("AppSetIdDataProvider: new id value has been received: " + id);
    }
}
