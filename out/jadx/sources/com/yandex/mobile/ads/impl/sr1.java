package com.yandex.mobile.ads.impl;

import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public final class sr1 implements InterfaceC22134nk {

    /* JADX INFO: renamed from: j */
    private static final HashSet<File> f158437j = new HashSet<>();

    /* JADX INFO: renamed from: a */
    private final File f158438a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC22564uk f158439b;

    /* JADX INFO: renamed from: c */
    private final C21618fl f158440c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final C22701wk f158441d;

    /* JADX INFO: renamed from: e */
    private final HashMap<String, ArrayList<InterfaceC22134nk.b>> f158442e;

    /* JADX INFO: renamed from: f */
    private final Random f158443f;

    /* JADX INFO: renamed from: g */
    private final boolean f158444g;

    /* JADX INFO: renamed from: h */
    private long f158445h;

    /* JADX INFO: renamed from: i */
    private InterfaceC22134nk.a f158446i;

    sr1(File file, ym0 ym0Var, C21618fl c21618fl, @Nullable C22701wk c22701wk) {
        if (!m140824c(file)) {
            throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
        }
        this.f158438a = file;
        this.f158439b = ym0Var;
        this.f158440c = c21618fl;
        this.f158441d = c22701wk;
        this.f158442e = new HashMap<>();
        this.f158443f = new Random();
        this.f158444g = true;
        this.f158445h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new rr1(this, conditionVariable).start();
        conditionVariable.block();
    }

    public sr1(File file, ym0 ym0Var, @Nullable s20 s20Var) {
        this(file, ym0Var, new C21618fl(s20Var, file), new C22701wk(s20Var));
    }

    /* JADX INFO: renamed from: a */
    private void m140816a(ur1 ur1Var) {
        this.f158440c.m136230c(ur1Var.f149983b).m135863a(ur1Var);
        ArrayList<InterfaceC22134nk.b> arrayList = this.f158442e.get(ur1Var.f149983b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo139185a(this, ur1Var);
            }
        }
        this.f158439b.mo139185a(this, ur1Var);
    }

    /* JADX INFO: renamed from: a */
    private static void m140817a(File file) throws InterfaceC22134nk.a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        oo0.m139503b("SimpleCache", str);
        throw new InterfaceC22134nk.a(str);
    }

    /* JADX INFO: renamed from: a */
    private void m140818a(File file, boolean z2, @Nullable File[] fileArr, @Nullable HashMap map) {
        long j3;
        long j4;
        if (fileArr == null || fileArr.length == 0) {
            if (z2) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z2 && name.indexOf(46) == -1) {
                m140818a(file2, false, file2.listFiles(), map);
            } else if (!z2 || (!name.startsWith("monetization_cached_content_index.exi") && !name.endsWith(".uid"))) {
                C22632vk c22632vk = map != null ? (C22632vk) map.remove(name) : null;
                if (c22632vk != null) {
                    j4 = c22632vk.f159892a;
                    j3 = c22632vk.f159893b;
                } else {
                    j3 = -9223372036854775807L;
                    j4 = -1;
                }
                ur1 ur1VarM141754a = ur1.m141754a(file2, j4, j3, this.f158440c);
                if (ur1VarM141754a != null) {
                    m140816a(ur1VarM141754a);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static long m140819b(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m140820b() {
        long j3;
        if (!this.f158438a.exists()) {
            try {
                m140817a(this.f158438a);
            } catch (InterfaceC22134nk.a e3) {
                this.f158446i = e3;
                return;
            }
        }
        File[] fileArrListFiles = this.f158438a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f158438a;
            oo0.m139503b("SimpleCache", str);
            this.f158446i = new InterfaceC22134nk.a(str);
            return;
        }
        int length = fileArrListFiles.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                j3 = -1;
                break;
            }
            File file = fileArrListFiles[i3];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    j3 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    oo0.m139503b("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
            i3++;
        }
        this.f158445h = j3;
        if (j3 == -1) {
            try {
                this.f158445h = m140819b(this.f158438a);
            } catch (IOException e4) {
                String str2 = "Failed to create cache UID: " + this.f158438a;
                oo0.m139502a("SimpleCache", str2, e4);
                this.f158446i = new InterfaceC22134nk.a(str2, e4);
                return;
            }
        }
        try {
            this.f158440c.m136226a(this.f158445h);
            C22701wk c22701wk = this.f158441d;
            if (c22701wk != null) {
                c22701wk.m142455a(this.f158445h);
                HashMap mapM142454a = this.f158441d.m142454a();
                m140818a(this.f158438a, true, fileArrListFiles, mapM142454a);
                this.f158441d.m142458a(mapM142454a.keySet());
            } else {
                m140818a(this.f158438a, true, fileArrListFiles, null);
            }
            this.f158440c.m136229b();
            try {
                this.f158440c.m136231c();
            } catch (Throwable th) {
                oo0.m139502a("SimpleCache", "Storing index file failed", th);
            }
        } catch (Throwable th2) {
            String str3 = "Failed to initialize cache indices: " + this.f158438a;
            oo0.m139502a("SimpleCache", str3, th2);
            this.f158446i = new InterfaceC22134nk.a(str3, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m140822c() {
        ArrayList arrayList = new ArrayList();
        Iterator<C21556el> it = this.f158440c.m136225a().iterator();
        while (it.hasNext()) {
            for (ur1 ur1Var : it.next().m135867b()) {
                if (ur1Var.f149987f.length() != ur1Var.f149985d) {
                    arrayList.add(ur1Var);
                }
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m140823c((C21281al) arrayList.get(i3));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m140823c(C21281al c21281al) {
        C21556el c21556elM136223a = this.f158440c.m136223a(c21281al.f149983b);
        if (c21556elM136223a == null || !c21556elM136223a.m135864a(c21281al)) {
            return;
        }
        if (this.f158441d != null) {
            String name = c21281al.f149987f.getName();
            try {
                this.f158441d.m142456a(name);
            } catch (IOException unused) {
                ar0.m134080a("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        this.f158440c.m136232d(c21556elM136223a.f152008b);
        ArrayList<InterfaceC22134nk.b> arrayList = this.f158442e.get(c21281al.f149983b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo139184a(c21281al);
            }
        }
        this.f158439b.mo139184a(c21281al);
    }

    /* JADX INFO: renamed from: c */
    private static synchronized boolean m140824c(File file) {
        return f158437j.add(file.getAbsoluteFile());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: a */
    public final synchronized File mo139173a(String str, long j3, long j4) throws InterfaceC22134nk.a {
        File file;
        long jCurrentTimeMillis;
        int i3;
        try {
            m140825a();
            C21556el c21556elM136223a = this.f158440c.m136223a(str);
            c21556elM136223a.getClass();
            if (!c21556elM136223a.m135869c(j3, j4)) {
                throw new IllegalStateException();
            }
            if (!this.f158438a.exists()) {
                m140817a(this.f158438a);
                m140822c();
            }
            this.f158439b.mo141449a(this, j4);
            file = new File(this.f158438a, Integer.toString(this.f158443f.nextInt(10)));
            if (!file.exists()) {
                m140817a(file);
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            i3 = c21556elM136223a.f152007a;
            int i4 = ur1.f159562k;
        } catch (Throwable th) {
            throw th;
        }
        return new File(file, i3 + "." + j3 + "." + jCurrentTimeMillis + ".v3.exo");
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m140825a() throws InterfaceC22134nk.a {
        InterfaceC22134nk.a aVar = this.f158446i;
        if (aVar != null) {
            throw aVar;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: a */
    public final synchronized void mo139174a(C21281al c21281al) {
        m140823c(c21281al);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: a */
    public final synchronized void mo139175a(File file, long j3) throws InterfaceC22134nk.a {
        if (file.exists()) {
            if (j3 == 0) {
                file.delete();
                return;
            }
            ur1 ur1VarM141754a = ur1.m141754a(file, j3, C16907C.TIME_UNSET, this.f158440c);
            ur1VarM141754a.getClass();
            C21556el c21556elM136223a = this.f158440c.m136223a(ur1VarM141754a.f149983b);
            c21556elM136223a.getClass();
            if (!c21556elM136223a.m135869c(ur1VarM141754a.f149984c, ur1VarM141754a.f149985d)) {
                throw new IllegalStateException();
            }
            long jM142877b = c21556elM136223a.m135861a().m142877b();
            if (jM142877b != -1 && ur1VarM141754a.f149984c + ur1VarM141754a.f149985d > jM142877b) {
                throw new IllegalStateException();
            }
            if (this.f158441d == null) {
                m140816a(ur1VarM141754a);
                this.f158440c.m136231c();
                notifyAll();
                return;
            }
            try {
                this.f158441d.m142457a(file.getName(), ur1VarM141754a.f149985d, ur1VarM141754a.f149988g);
                m140816a(ur1VarM141754a);
                try {
                    this.f158440c.m136231c();
                    notifyAll();
                    return;
                } catch (Throwable th) {
                    throw new InterfaceC22134nk.a(th);
                }
            } catch (IOException e3) {
                throw new InterfaceC22134nk.a(e3);
            }
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: a */
    public final synchronized void mo139176a(String str) {
        Iterator it = m140826c(str).iterator();
        while (it.hasNext()) {
            m140823c((C21281al) it.next());
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: a */
    public final synchronized void mo139177a(String str, C22456sp c22456sp) throws InterfaceC22134nk.a {
        m140825a();
        this.f158440c.m136227a(str, c22456sp);
        try {
            this.f158440c.m136231c();
        } catch (Throwable th) {
            throw new InterfaceC22134nk.a(th);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: b */
    public final synchronized long mo139178b(String str, long j3, long j4) {
        long j5;
        long j6 = j4 == -1 ? Long.MAX_VALUE : j4 + j3;
        long j7 = j6 >= 0 ? j6 : Long.MAX_VALUE;
        j5 = 0;
        while (j3 < j7) {
            long jMo139182d = mo139182d(str, j3, j7 - j3);
            if (jMo139182d > 0) {
                j5 += jMo139182d;
            } else {
                jMo139182d = -jMo139182d;
            }
            j3 += jMo139182d;
        }
        return j5;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: b */
    public final synchronized C22789xw mo139179b(String str) {
        return this.f158440c.m136228b(str);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: b */
    public final synchronized void mo139180b(C21281al c21281al) {
        C21556el c21556elM136223a = this.f158440c.m136223a(c21281al.f149983b);
        c21556elM136223a.getClass();
        c21556elM136223a.m135862a(c21281al.f149984c);
        this.f158440c.m136232d(c21556elM136223a.f152008b);
        notifyAll();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    @Nullable
    /* JADX INFO: renamed from: c */
    public final synchronized C21281al mo139181c(String str, long j3, long j4) throws InterfaceC22134nk.a {
        ur1 ur1VarM135866b;
        ur1 ur1VarM141756a;
        boolean z2;
        try {
            m140825a();
            C21556el c21556elM136223a = this.f158440c.m136223a(str);
            if (c21556elM136223a == null) {
                ur1VarM141756a = ur1.m141756a(str, j3, j4);
            } else {
                while (true) {
                    ur1VarM135866b = c21556elM136223a.m135866b(j3, j4);
                    if (!ur1VarM135866b.f149986e || ur1VarM135866b.f149987f.length() == ur1VarM135866b.f149985d) {
                        break;
                    }
                    m140822c();
                }
                ur1VarM141756a = ur1VarM135866b;
            }
            if (!ur1VarM141756a.f149986e) {
                if (this.f158440c.m136230c(str).m135871d(j3, ur1VarM141756a.f149985d)) {
                    return ur1VarM141756a;
                }
                return null;
            }
            if (this.f158444g) {
                File file = ur1VarM141756a.f149987f;
                file.getClass();
                String name = file.getName();
                long j5 = ur1VarM141756a.f149985d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C22701wk c22701wk = this.f158441d;
                if (c22701wk != null) {
                    try {
                        c22701wk.m142457a(name, j5, jCurrentTimeMillis);
                    } catch (IOException unused) {
                        oo0.m139506d("SimpleCache", "Failed to update index with new touch timestamp.");
                    }
                    z2 = false;
                } else {
                    z2 = true;
                }
                ur1 ur1VarM135860a = this.f158440c.m136223a(str).m135860a(ur1VarM141756a, jCurrentTimeMillis, z2);
                ArrayList<InterfaceC22134nk.b> arrayList = this.f158442e.get(ur1VarM141756a.f149983b);
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        arrayList.get(size).mo139186a(this, ur1VarM141756a, ur1VarM135860a);
                    }
                }
                this.f158439b.mo139186a(this, ur1VarM141756a, ur1VarM135860a);
                ur1VarM141756a = ur1VarM135860a;
            }
            return ur1VarM141756a;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized TreeSet m140826c(String str) {
        C21556el c21556elM136223a;
        try {
            c21556elM136223a = this.f158440c.m136223a(str);
        } catch (Throwable th) {
            throw th;
        }
        return (c21556elM136223a == null || c21556elM136223a.m135868c()) ? new TreeSet() : new TreeSet((Collection) c21556elM136223a.m135867b());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: d */
    public final synchronized long mo139182d(String str, long j3, long j4) {
        C21556el c21556elM136223a;
        if (j4 == -1) {
            j4 = Long.MAX_VALUE;
        }
        c21556elM136223a = this.f158440c.m136223a(str);
        return c21556elM136223a != null ? c21556elM136223a.m135859a(j3, j4) : -j4;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22134nk
    /* JADX INFO: renamed from: e */
    public final synchronized C21281al mo139183e(String str, long j3, long j4) throws InterruptedException, InterfaceC22134nk.a {
        C21281al c21281alMo139181c;
        m140825a();
        while (true) {
            c21281alMo139181c = mo139181c(str, j3, j4);
            if (c21281alMo139181c == null) {
                wait();
            }
        }
        return c21281alMo139181c;
    }
}
