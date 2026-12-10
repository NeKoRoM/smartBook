package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a7 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23964a7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23532I6 f164342a;

    /* JADX INFO: renamed from: b */
    public final List f164343b;

    /* JADX INFO: renamed from: c */
    public final boolean f164344c;

    public C23964a7(InterfaceC23532I6 interfaceC23532I6, ArrayList arrayList, boolean z2) {
        this.f164342a = interfaceC23532I6;
        this.f164343b = arrayList;
        this.f164344c = z2;
    }

    /* JADX INFO: renamed from: a */
    public final String m144857a(Context context, InterfaceC23891X6 interfaceC23891X6) {
        File parentFile;
        try {
            File fileMo144244a = this.f164342a.mo144244a(context, interfaceC23891X6.mo144654b());
            if (!fileMo144244a.exists() && (parentFile = fileMo144244a.getParentFile()) != null && (parentFile.exists() || parentFile.mkdirs())) {
                m144858a(context, interfaceC23891X6.mo144653a(), fileMo144244a);
            }
            return fileMo144244a.getPath();
        } catch (Throwable unused) {
            return interfaceC23891X6.mo144654b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144858a(Context context, String str, File file) {
        List list = this.f164343b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File fileMo144244a = ((InterfaceC23532I6) it.next()).mo144244a(context, str);
            if (fileMo144244a.exists()) {
                try {
                    if (this.f164344c) {
                        FileUtils.copyToNullable(fileMo144244a, file);
                    } else {
                        FileUtils.move(fileMo144244a, file);
                    }
                    String path = fileMo144244a.getPath();
                    String path2 = file.getPath();
                    for (String str2 : CollectionsKt.m151045q("-journal", "-shm", "-wal")) {
                        File file2 = new File(path + str2);
                        File file3 = new File(path2 + str2);
                        if (this.f164344c) {
                            FileUtils.copyToNullable(file2, file3);
                        } else {
                            FileUtils.move(file2, file3);
                        }
                    }
                    return;
                } catch (Throwable unused) {
                }
            }
        }
    }
}
