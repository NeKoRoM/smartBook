package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V7 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C20375V7 implements InterfaceC20151M7<File> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f146479a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final File f146480b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20003G9 f146481c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20119L0 f146482d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20251Q7 f146483e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20176N7<String> f146484f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final InterfaceExecutorC21005sn f146485g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V7$a */
    /* JADX INFO: loaded from: classes4.dex */
    static class a implements InterfaceC20365Um<File> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull File file) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V7$b */
    /* JADX INFO: loaded from: classes11.dex */
    static class b implements InterfaceC20365Um<String> {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final InterfaceC20176N7<String> f146486a;

        b(@NonNull InterfaceC20176N7<String> interfaceC20176N7) {
            this.f146486a = interfaceC20176N7;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull String str) {
            String str2 = str;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.f146486a.mo130817b(str2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V7$c */
    /* JADX INFO: loaded from: classes4.dex */
    static class c implements InterfaceC20365Um<String> {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final InterfaceC20176N7<String> f146487a;

        c(@NonNull InterfaceC20176N7<String> interfaceC20176N7) {
            this.f146487a = interfaceC20176N7;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull String str) {
            String str2 = str;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.f146487a.mo130816a(str2);
        }
    }

    @VisibleForTesting
    public C20375V7(@NonNull Context context, @NonNull C20119L0 c20119l0, @NonNull C20251Q7 c20251q7, @NonNull InterfaceC20176N7<String> interfaceC20176N7, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20003G9 c20003g9) {
        this.f146479a = context;
        this.f146482d = c20119l0;
        this.f146480b = c20119l0.m130677b(context);
        this.f146483e = c20251q7;
        this.f146484f = interfaceC20176N7;
        this.f146485g = interfaceExecutorC21005sn;
        this.f146481c = c20003g9;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private void a2(@Nullable File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            fileArrListFiles = new File[0];
        } else {
            fileArrListFiles = file.listFiles(new C20350U7(this));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
        }
        for (File file2 : fileArrListFiles) {
            ((C20978rn) this.f146485g).execute(new RunnableC20528b7(file2, this.f146483e, new a(), new c(this.f146484f)));
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20151M7
    /* JADX INFO: renamed from: a */
    public synchronized void mo130779a() {
        File fileM130678b;
        if (C20345U2.m131417a(21) && (fileM130678b = this.f146482d.m130678b(this.f146479a.getFilesDir(), "YandexMetricaNativeCrashes")) != null) {
            if (!this.f146481c.m130359n()) {
                a2(fileM130678b);
                this.f146481c.m130360o();
            } else if (fileM130678b.exists()) {
                try {
                    fileM130678b.delete();
                } catch (Throwable unused) {
                }
            }
        }
        a2(this.f146480b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20151M7
    /* JADX INFO: renamed from: a */
    public void mo130780a(@NonNull File file) {
        b bVar = new b(this.f146484f);
        ((C20978rn) this.f146485g).execute(new RunnableC20528b7(file, this.f146483e, new a(), bVar));
    }
}
