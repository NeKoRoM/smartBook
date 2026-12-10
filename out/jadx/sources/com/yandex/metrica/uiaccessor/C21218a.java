package com.yandex.metrica.uiaccessor;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: renamed from: com.yandex.metrica.uiaccessor.a */
/* JADX INFO: loaded from: classes7.dex */
public class C21218a implements InterfaceC21219b {

    /* JADX INFO: renamed from: a */
    private final a f149496a;

    /* JADX INFO: renamed from: b */
    private FragmentManager.FragmentLifecycleCallbacks f149497b;

    /* JADX INFO: renamed from: com.yandex.metrica.uiaccessor.a$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface a {
        void fragmentAttached(Activity activity);
    }

    public C21218a(a aVar) {
        this.f149496a = aVar;
    }

    @Override // com.yandex.metrica.uiaccessor.InterfaceC21219b
    public void subscribe(Activity activity) {
        if (activity instanceof FragmentActivity) {
            if (this.f149497b == null) {
                this.f149497b = new FragmentLifecycleCallback(this.f149496a, activity);
            }
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            supportFragmentManager.m30980P1(this.f149497b);
            supportFragmentManager.m31027r1(this.f149497b, true);
        }
    }

    @Override // com.yandex.metrica.uiaccessor.InterfaceC21219b
    public void unsubscribe(Activity activity) {
        if (!(activity instanceof FragmentActivity) || this.f149497b == null) {
            return;
        }
        ((FragmentActivity) activity).getSupportFragmentManager().m30980P1(this.f149497b);
    }
}
