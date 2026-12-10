package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bn */
/* JADX INFO: loaded from: classes.dex */
public class C20544bn {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147114a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final String f147115b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20119L0 f147116c;

    /* JADX INFO: renamed from: d */
    private File f147117d;

    /* JADX INFO: renamed from: e */
    private FileLock f147118e;

    /* JADX INFO: renamed from: f */
    private RandomAccessFile f147119f;

    /* JADX INFO: renamed from: g */
    private FileChannel f147120g;

    /* JADX INFO: renamed from: h */
    private int f147121h;

    public C20544bn(@NonNull Context context, @NonNull String str) {
        this(context, str, new C20119L0());
    }

    @VisibleForTesting
    C20544bn(@NonNull Context context, @NonNull String str, @NonNull C20119L0 c20119l0) {
        this.f147121h = 0;
        this.f147114a = context;
        this.f147115b = str + ".lock";
        this.f147116c = c20119l0;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131871a() throws Throwable {
        try {
            File fileM130678b = this.f147116c.m130678b(this.f147114a.getFilesDir(), this.f147115b);
            this.f147117d = fileM130678b;
            if (fileM130678b == null) {
                throw new IllegalStateException("Cannot create lock file");
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f147117d, "rw");
            this.f147119f = randomAccessFile;
            FileChannel channel = randomAccessFile.getChannel();
            this.f147120g = channel;
            if (this.f147121h == 0) {
                this.f147118e = channel.lock();
            }
            this.f147121h++;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m131872b() {
        try {
            File file = this.f147117d;
            if (file != null) {
                file.getAbsolutePath();
            }
            int i3 = this.f147121h - 1;
            this.f147121h = i3;
            if (i3 == 0) {
                C20368V0.m131470a(this.f147118e);
            }
            C20345U2.m131415a((Closeable) this.f147119f);
            C20345U2.m131415a((Closeable) this.f147120g);
            this.f147119f = null;
            this.f147118e = null;
            this.f147120g = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m131873c() {
        m131872b();
        File file = this.f147117d;
        if (file != null) {
            file.delete();
        }
    }
}
