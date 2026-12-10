package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I7 */
/* JADX INFO: loaded from: classes14.dex */
public class C20051I7 implements InterfaceC20390Vm<File, C20026H7>, InterfaceC20365Um<File> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
    @Nullable
    /* JADX INFO: renamed from: a */
    public C20026H7 mo130123a(@NonNull File file) {
        String strM131466a = C20368V0.m131466a(file);
        if (!TextUtils.isEmpty(strM131466a)) {
            try {
                return new C20026H7(strM131466a);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
    /* JADX INFO: renamed from: b */
    public void mo130081b(@NonNull File file) {
        try {
            file.delete();
        } catch (Throwable unused) {
        }
    }
}
