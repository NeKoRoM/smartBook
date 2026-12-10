package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.p355ac.CrashpadServiceHelper;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b8 */
/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
public class C20529b8 implements InterfaceC20151M7<String> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20585d8 f147074a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20390Vm<String, Bundle> f147075b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Callable<List<Bundle>> f147076c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20365Um<String> f147077d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20501a8 f147078e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b8$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements InterfaceC20390Vm<String, Bundle> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public Bundle mo130123a(@NonNull String str) {
            return CrashpadServiceHelper.readCrash(str);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b8$b */
    /* JADX INFO: loaded from: classes14.dex */
    class b implements Callable<List<Bundle>> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        public List<Bundle> call() throws Exception {
            return CrashpadServiceHelper.readOldCrashes();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b8$c */
    /* JADX INFO: loaded from: classes3.dex */
    class c implements InterfaceC20365Um<String> {
        c() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(String str) {
            CrashpadServiceHelper.m130008a(str);
        }
    }

    public C20529b8(@NonNull C20585d8 c20585d8) {
        this(c20585d8, new C20501a8(), new a(), new b(), new c());
    }

    @VisibleForTesting
    public C20529b8(@NonNull C20585d8 c20585d8, @NonNull C20501a8 c20501a8, @NonNull InterfaceC20390Vm<String, Bundle> interfaceC20390Vm, @NonNull Callable<List<Bundle>> callable, @NonNull InterfaceC20365Um<String> interfaceC20365Um) {
        this.f147074a = c20585d8;
        this.f147078e = c20501a8;
        this.f147075b = interfaceC20390Vm;
        this.f147076c = callable;
        this.f147077d = interfaceC20365Um;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20151M7
    /* JADX INFO: renamed from: a */
    public void mo130779a() {
        try {
            for (Bundle bundle : this.f147076c.call()) {
                String string = bundle.getString("arg_ui");
                if (!TextUtils.isEmpty(string)) {
                    C20475Z7 c20475z7Mo130154a = this.f147078e.mo130154a(string, bundle);
                    if (c20475z7Mo130154a != null) {
                        this.f147074a.b2(c20475z7Mo130154a);
                    } else {
                        this.f147077d.mo130081b(string);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20151M7
    /* JADX INFO: renamed from: a */
    public void mo130780a(@NonNull String str) {
        C20475Z7 c20475z7Mo130154a;
        String str2 = str;
        try {
            Bundle bundleMo130123a = this.f147075b.mo130123a(str2);
            c20475z7Mo130154a = bundleMo130123a != null ? this.f147078e.mo130154a(str2, bundleMo130123a) : null;
        } catch (Throwable unused) {
        }
        if (c20475z7Mo130154a != null) {
            this.f147074a.a2(c20475z7Mo130154a);
        } else {
            this.f147077d.mo130081b(str2);
        }
    }
}
