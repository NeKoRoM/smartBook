package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X6 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class C20424X6 implements InterfaceC20399W6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<InterfaceC20365Um<String>> f146731a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20612e8 f146732b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20365Um<String> f146733c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X6$a */
    class a implements InterfaceC20365Um<String> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull String str) {
            C20424X6.m131596a(C20424X6.this, str);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20424X6(@NonNull Context context) {
        String str;
        String strM132248a = C20711i.m132248a(context);
        File noBackupFilesDir = C20345U2.m131417a(21) ? context.getNoBackupFilesDir() : context.getFilesDir();
        if (noBackupFilesDir == null) {
            str = null;
        } else {
            str = noBackupFilesDir.getAbsolutePath() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + "appmetrica_native_crashes";
        }
        this(new C20612e8(strM132248a, str));
    }

    @VisibleForTesting
    C20424X6(@NonNull C20612e8 c20612e8) {
        this.f146731a = new ArrayList();
        this.f146733c = new a();
        this.f146732b = c20612e8;
    }

    /* JADX INFO: renamed from: a */
    static void m131596a(C20424X6 c20424x6, String str) {
        ArrayList arrayList;
        synchronized (c20424x6) {
            arrayList = new ArrayList(c20424x6.f146731a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC20365Um) it.next()).mo130081b(str);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: a */
    public void mo130194a() {
        this.f146732b.m132008a(this.f146733c);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20399W6
    /* JADX INFO: renamed from: a */
    public synchronized void mo131558a(@NonNull InterfaceC20365Um<String> interfaceC20365Um) {
        this.f146731a.add(interfaceC20365Um);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: b */
    public void mo130196b() {
        this.f146732b.m132009b(this.f146733c);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20399W6
    /* JADX INFO: renamed from: b */
    public synchronized void mo131559b(@NonNull InterfaceC20365Um<String> interfaceC20365Um) {
        this.f146731a.remove(interfaceC20365Um);
    }
}
