package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V6 */
/* JADX INFO: loaded from: classes13.dex */
public class C20374V6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20119L0 f146475a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20349U6 f146476b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Context f146477c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20572cn f146478d;

    public C20374V6(@NonNull Context context) {
        this(context, new C20119L0(), new C20349U6(), C20572cn.m131896a(context));
    }

    @VisibleForTesting
    C20374V6(@NonNull Context context, @NonNull C20119L0 c20119l0, @NonNull C20349U6 c20349u6, @NonNull C20572cn c20572cn) {
        this.f146477c = context;
        this.f146475a = c20119l0;
        this.f146476b = c20349u6;
        this.f146478d = c20572cn;
    }

    /* JADX INFO: renamed from: a */
    public void m131475a(@NonNull C20876o2.f fVar) {
        PrintWriter printWriter;
        File fileM130675a = this.f146475a.m130675a(this.f146477c, "appmetrica_crashes");
        if (!this.f146476b.m131443a(fileM130675a)) {
            return;
        }
        C20346U3 c20346u3M131341a = fVar.m132708a().m131341a();
        String str = c20346u3M131341a.m131439g() + "-" + c20346u3M131341a.m131440h();
        C20516an c20516anM131897a = this.f146478d.m131897a(str);
        try {
            c20516anM131897a.m131796a();
            this.f146475a.getClass();
            printWriter = new PrintWriter(new BufferedOutputStream(new FileOutputStream(new File(fileM130675a, str))));
            try {
                printWriter.write(new C20026H7(fVar.m132712b(), fVar.m132708a(), fVar.m132713c()).m130406k());
                C20345U2.m131415a((Closeable) printWriter);
                c20516anM131897a.m131798c();
            } catch (Throwable unused) {
                C20345U2.m131415a((Closeable) printWriter);
                c20516anM131897a.m131798c();
            }
        } catch (Throwable unused2) {
            printWriter = null;
        }
    }
}
