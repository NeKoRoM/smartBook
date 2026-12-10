package com.yandex.metrica.impl.p356ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pm */
/* JADX INFO: loaded from: classes3.dex */
public class C20923pm extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20315Sm<Context, Intent> f148473a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f148474b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pm$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f148475a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Intent f148476b;

        a(Context context, Intent intent) {
            this.f148475a = context;
            this.f148476b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C20923pm.this.f148473a.mo130629a(this.f148475a, this.f148476b);
        }
    }

    public C20923pm(@NonNull InterfaceC20315Sm<Context, Intent> interfaceC20315Sm, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this.f148473a = interfaceC20315Sm;
        this.f148474b = interfaceExecutorC21005sn;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ((C20978rn) this.f148474b).execute(new a(context, intent));
    }
}
