package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Th */
/* JADX INFO: loaded from: classes9.dex */
class C20335Th implements C20257Qd.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C19962Ei f146364a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ File f146365b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C20622ei f146366c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C20360Uh f146367d;

    C20335Th(C20360Uh c20360Uh, C19962Ei c19962Ei, File file, C20622ei c20622ei) {
        this.f146367d = c20360Uh;
        this.f146364a = c19962Ei;
        this.f146365b = file;
        this.f146366c = c20622ei;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20257Qd.a
    /* JADX INFO: renamed from: a */
    public void mo130040a() {
        C20360Uh.m131457a(this.f146367d, this.f146364a.f145088i);
        C20360Uh.m131459c(this.f146367d);
        this.f146366c.m132035a(this.f146365b);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20257Qd.a
    /* JADX INFO: renamed from: a */
    public void mo130041a(@NonNull String str, @NonNull byte[] bArr) {
        FileOutputStream fileOutputStream;
        C20360Uh.m131457a(this.f146367d, this.f146364a.f145088i);
        C20360Uh.m131459c(this.f146367d);
        this.f146367d.f146447e.mo130486a(str);
        C20360Uh c20360Uh = this.f146367d;
        File file = this.f146365b;
        c20360Uh.getClass();
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            fileOutputStream = null;
        }
        C20345U2.m131415a((Closeable) fileOutputStream);
        this.f146366c.m132035a(this.f146365b);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20257Qd.a
    @Nullable
    /* JADX INFO: renamed from: b */
    public String mo130042b() {
        return this.f146367d.f146447e.mo130493b();
    }

    @Override // com.yandex.metrica.impl.p356ob.C20257Qd.a
    /* JADX INFO: renamed from: c */
    public void mo130043c() {
        C20360Uh.m131457a(this.f146367d, this.f146364a.f145087h);
        C20360Uh.m131459c(this.f146367d);
    }
}
