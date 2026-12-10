package com.yandex.metrica.impl.p356ob;

import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Q7 */
/* JADX INFO: loaded from: classes7.dex */
public final class C20251Q7 implements InterfaceC20390Vm<File, String> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C20101K7 f145929a;

    /* JADX INFO: renamed from: b */
    private final C20226P7 f145930b;

    public C20251Q7(@NotNull C20101K7 c20101k7, @NotNull C20226P7 c20226p7) {
        this.f145929a = c20101k7;
        this.f145930b = c20226p7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
    /* JADX INFO: renamed from: a */
    public String mo130123a(File file) {
        return this.f145930b.mo130154a(file, this.f145929a);
    }
}
