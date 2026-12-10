package androidx.multidex;

import android.content.Context;
import bin.p016mt.signature.KillerApplication;

/* JADX INFO: loaded from: classes9.dex */
public class MultiDexApplication extends KillerApplication {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.m38479l(this);
    }
}
