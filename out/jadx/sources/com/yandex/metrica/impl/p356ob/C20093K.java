package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.K */
/* JADX INFO: loaded from: classes9.dex */
public class C20093K implements InterfaceC19971F2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<InterfaceC20365Um<Intent>> f145519a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Intent f145520b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Context f145521c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20739j0 f145522d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.K$a */
    /* JADX INFO: loaded from: classes.dex */
    class a implements InterfaceC20315Sm<Context, Intent> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20315Sm
        /* JADX INFO: renamed from: a */
        public void mo130629a(Context context, Intent intent) {
            Intent intent2 = intent;
            synchronized (C20093K.this) {
                C20093K.this.f145520b = intent2;
                C20093K.this.m130626a(intent2);
            }
        }
    }

    public C20093K(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context, interfaceExecutorC21005sn, new C20739j0.a());
    }

    @VisibleForTesting
    C20093K(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20739j0.a aVar) {
        this.f145519a = new ArrayList();
        this.f145520b = null;
        this.f145521c = context;
        this.f145522d = aVar.m132293a(new C20923pm(new a(), interfaceExecutorC21005sn));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m130626a(@Nullable Intent intent) {
        Iterator<InterfaceC20365Um<Intent>> it = this.f145519a.iterator();
        while (it.hasNext()) {
            it.next().mo130081b(intent);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: a */
    public synchronized void mo130194a() {
        Intent intentM132291a = this.f145522d.m132291a(this.f145521c, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.f145520b = intentM132291a;
        m130626a(intentM132291a);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: b */
    public synchronized void mo130196b() {
        this.f145520b = null;
        this.f145522d.m132292a(this.f145521c);
        m130626a(null);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public synchronized Intent m130628c(@NonNull InterfaceC20365Um<Intent> interfaceC20365Um) {
        this.f145519a.add(interfaceC20365Um);
        return this.f145520b;
    }
}
