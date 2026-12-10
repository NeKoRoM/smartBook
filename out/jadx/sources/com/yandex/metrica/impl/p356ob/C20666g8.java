package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.p355ac.CrashpadHelper;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class C20666g8 {

    /* JADX INFO: renamed from: m */
    private static final Set<String> f147447m;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147448a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f147449b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final File f147450c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final List<String> f147451d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final File f147452e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final File f147453f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final InterfaceC20390Vm<Void, String> f147454g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20896om f147455h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20639f8 f147456i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final Callable<String> f147457j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20450Y7 f147458k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C20119L0 f147459l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements InterfaceC20390Vm<Void, String> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public String mo130123a(Void r2) {
            return CrashpadHelper.getLibraryVersion();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8$b */
    /* JADX INFO: loaded from: classes5.dex */
    class b implements Callable<String> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            return CrashpadHelper.getLibDirInsideApk();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8$c */
    @VisibleForTesting
    static class c implements InterfaceC20390Vm<File, Boolean> {
        c() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Boolean mo130123a(File file) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8$d */
    /* JADX INFO: loaded from: classes2.dex */
    @VisibleForTesting
    static class d implements InterfaceC20390Vm<File, Boolean> {

        /* JADX INFO: renamed from: a */
        private final String f147460a;

        public d(String str) {
            this.f147460a = str;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
        /* JADX INFO: renamed from: a */
        public Boolean mo130123a(File file) {
            return Boolean.valueOf(!file.getName().endsWith(this.f147460a));
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f147447m = hashSet;
        hashSet.add("armeabi-v7a");
        hashSet.add("arm64-v8a");
        hashSet.add("x86");
        hashSet.add("x86_64");
    }

    public C20666g8(@NonNull Context context, @NonNull C20119L0 c20119l0, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context, c20119l0, interfaceExecutorC21005sn, Arrays.asList("libappmetrica_crashpad_handler.so", "libappmetrica_handler.so"));
    }

    private C20666g8(@NonNull Context context, @NonNull C20119L0 c20119l0, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull List<String> list) {
        this(context, interfaceExecutorC21005sn, list, c20119l0, c20119l0.m130676a(c20119l0.m130674a(context), list.get(0)), c20119l0.m130678b(context.getCacheDir(), "appmetrica_crashpad_handler_extracted"), new a(), new b(), new C20896om(f147447m));
    }

    private C20666g8(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull List<String> list, @NonNull C20119L0 c20119l0, @Nullable File file, @Nullable File file2, @NonNull InterfaceC20390Vm<Void, String> interfaceC20390Vm, @NonNull Callable<String> callable, @NonNull C20896om c20896om) {
        this(context, interfaceExecutorC21005sn, list, file, file2, interfaceC20390Vm, callable, c20896om, new C20639f8(context, file2), new C20450Y7(), c20119l0);
    }

    @VisibleForTesting
    C20666g8(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull List<String> list, @Nullable File file, @Nullable File file2, @NonNull InterfaceC20390Vm<Void, String> interfaceC20390Vm, @NonNull Callable<String> callable, @NonNull C20896om c20896om, @NonNull C20639f8 c20639f8, @NonNull C20450Y7 c20450y7, @NonNull C20119L0 c20119l0) {
        this.f147448a = context;
        this.f147449b = interfaceExecutorC21005sn;
        this.f147451d = list;
        this.f147450c = file;
        this.f147452e = context.getCacheDir();
        this.f147453f = file2;
        this.f147454g = interfaceC20390Vm;
        this.f147457j = callable;
        this.f147455h = c20896om;
        this.f147456i = c20639f8;
        this.f147458k = c20450y7;
        this.f147459l = c20119l0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    @Nullable
    /* JADX INFO: renamed from: a */
    private C20774k8 m132167a() {
        boolean executable;
        File file;
        File file2 = this.f147450c;
        if (file2 != null && file2.exists()) {
            return new C20774k8(this.f147450c.getAbsolutePath(), false, null);
        }
        SystemClock.elapsedRealtime();
        String str = "-" + this.f147454g.mo130123a(null);
        String strM132738a = this.f147455h.m132738a();
        if (strM132738a == null) {
            return null;
        }
        File file3 = this.f147453f;
        if (file3 == null) {
            executable = false;
        } else if (file3.exists()) {
            executable = true;
        } else if (this.f147453f.mkdirs() && (file = this.f147452e) != null && file.setExecutable(true, false)) {
            executable = this.f147453f.setExecutable(true, false);
        } else {
            executable = false;
        }
        if (!executable) {
            return null;
        }
        ((C20978rn) this.f147449b).execute(new RunnableC20693h8(this, new d(str)));
        for (String str2 : this.f147451d) {
            String strM132109a = this.f147456i.m132109a(String.format("lib/%s/%s", strM132738a, str2), str2 + str);
            SystemClock.elapsedRealtime();
            if (strM132109a != null) {
                return new C20774k8(strM132109a, false, null);
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    private File m132168c() {
        String strCall;
        try {
            strCall = this.f147457j.call();
        } catch (Throwable unused) {
            strCall = null;
        }
        if (TextUtils.isEmpty(strCall)) {
            return null;
        }
        this.f147459l.getClass();
        return new File(strCall);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m132169a(@NonNull InterfaceC20390Vm<File, Boolean> interfaceC20390Vm) {
        File[] fileArrListFiles;
        File file = this.f147453f;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (interfaceC20390Vm.mo130123a(file2).booleanValue()) {
                file2.delete();
            }
        }
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: b */
    public C20774k8 m132170b() {
        C20425X7 c20425x7;
        C20774k8 c20774k8 = null;
        if (C20345U2.m131417a(29)) {
            File fileM132168c = m132168c();
            if (fileM132168c == null) {
                return null;
            }
            for (String str : this.f147451d) {
                this.f147459l.getClass();
                File file = new File(fileM132168c, str);
                if (file.exists()) {
                    return new C20774k8(file.getAbsolutePath(), true, null);
                }
            }
            return null;
        }
        if (!C20345U2.m131417a(23)) {
            return m132167a();
        }
        C20450Y7 c20450y7 = this.f147458k;
        Context context = this.f147448a;
        String strM132738a = this.f147455h.m132738a();
        c20450y7.getClass();
        try {
            String[] strArrM132574a = AbstractC20801l8.m132574a(context, strM132738a);
            c20425x7 = new C20425X7(strArrM132574a[0], strArrM132574a[1], Environment.getDataDirectory().getAbsolutePath());
        } catch (Throwable unused) {
            c20425x7 = null;
        }
        if (c20425x7 != null) {
            File fileM132168c2 = m132168c();
            if (fileM132168c2 != null) {
                for (String str2 : this.f147451d) {
                    this.f147459l.getClass();
                    File file2 = new File(fileM132168c2, str2);
                    if (file2.exists()) {
                        c20774k8 = new C20774k8(file2.getAbsolutePath(), false, c20425x7);
                        break;
                    }
                }
            } else {
                c20774k8 = new C20774k8("stub", false, c20425x7);
            }
        }
        if (c20774k8 == null || c20774k8.f147873d == null) {
            return m132167a();
        }
        ((C20978rn) this.f147449b).execute(new RunnableC20693h8(this, new c()));
        return c20774k8;
    }
}
