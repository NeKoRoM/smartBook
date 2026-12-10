package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.util.AtomicFile;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4207ba;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5154u2;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okio.Segment;

/* JADX INFO: renamed from: com.applovin.impl.sdk.l */
/* JADX INFO: loaded from: classes13.dex */
public class C5024l {

    /* JADX INFO: renamed from: b */
    private final C5018j f58396b;

    /* JADX INFO: renamed from: c */
    private final C5030n f58397c;

    /* JADX INFO: renamed from: f */
    private final boolean f58400f;

    /* JADX INFO: renamed from: a */
    private final String f58395a = "FileManager";

    /* JADX INFO: renamed from: d */
    private final Object f58398d = new Object();

    /* JADX INFO: renamed from: e */
    private final Set f58399e = new HashSet();

    C5024l(C5018j c5018j) {
        this.f58396b = c5018j;
        this.f58397c = c5018j.m52003I();
        this.f58400f = ((Boolean) c5018j.m52027a(C5097sj.f58878W0)).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    private long m52156a() {
        long jLongValue = ((Long) this.f58396b.m52027a(C5097sj.f58729B0)).longValue();
        if (jLongValue >= 0) {
            return jLongValue;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    private long m52157a(long j3) {
        return j3 / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    /* JADX INFO: renamed from: a */
    private long m52158a(Context context) {
        long jM52156a = m52156a();
        boolean z2 = jM52156a != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List listM52049c = this.f58396b.m52049c(C5097sj.f58766G0);
        long length = 0;
        for (File file : m52171c(context)) {
            if (z2 && !listM52049c.contains(file.getName()) && !m52170b(file) && seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) > jM52156a) {
                if (C5030n.m52216a()) {
                    this.f58397c.m52227a("FileManager", "File " + file.getName() + " has expired, removing...");
                }
                if (m52175f(file)) {
                    this.f58396b.m51996C().m46810c(C4207ba.f53307j);
                }
            }
            length += file.length();
        }
        return length;
    }

    /* JADX INFO: renamed from: a */
    private File m52159a(String str, boolean z2, Context context) {
        if (!StringUtils.isValidString(str)) {
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (C5030n.m52216a()) {
            this.f58397c.m52227a("FileManager", "Looking up cached resource: " + str);
        }
        String strReplace = str.contains("icon") ? str.replace(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, "_").replace(".", "_") : str;
        File fileM52173d = m52173d(context);
        File file = new File(fileM52173d, strReplace);
        if (AbstractC5325yp.m54235a(C5097sj.f58815N0, this.f58396b)) {
            boolean z3 = file.length() == 0;
            boolean zEquals = str.equals(".nomedia");
            if (file.exists() && z3 && !zEquals) {
                this.f58396b.m51997D().m49510a(C4540ka.f55753U, "removeEmptyCachedResource", (Map) CollectionUtils.hashMap("path", file.getAbsolutePath()));
                m52175f(file);
            }
        }
        if (z2) {
            try {
                fileM52173d.mkdirs();
            } catch (Throwable th) {
                if (C5030n.m52216a()) {
                    this.f58397c.m52228a("FileManager", "Unable to make cache directory at " + fileM52173d, th);
                }
                this.f58396b.m51997D().m49517a("FileManager", "createCacheDir", th);
                return null;
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    private void m52160a(long j3, Context context) {
        long jIntValue = ((Integer) this.f58396b.m52027a(C5097sj.f58737C0)).intValue();
        if (jIntValue == -1) {
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "Cache has no maximum size set; skipping drop...");
            }
        } else if (m52157a(j3) <= jIntValue) {
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "Cache is present but under size limit; not dropping...");
            }
        } else {
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "Cache has exceeded maximum size; dropping...");
            }
            Iterator it = m52171c(context).iterator();
            while (it.hasNext()) {
                m52175f((File) it.next());
            }
            this.f58396b.m51996C().m46810c(C4207ba.f53308k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52161a(AbstractC4963b abstractC4963b, Context context) {
        ArrayList arrayList = new ArrayList(abstractC4963b.m51767i());
        CollectionUtils.addObjectIfExists(abstractC4963b.mo46271u0(), arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m52175f(m52178a(((Uri) it.next()).getLastPathSegment(), context));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m52163a(boolean z2, String str, int i3, long j3) {
        C4540ka c4540ka = z2 ? C4540ka.f55774n : C4540ka.f55775o;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j3;
        HashMap map = new HashMap(3);
        map.put("details", "Download attempts: " + i3);
        map.put("url", str);
        map.put("duration_ms", String.valueOf(jElapsedRealtime));
        this.f58396b.m51997D().m49512a(c4540ka, (Map) map);
    }

    /* JADX INFO: renamed from: a */
    private boolean m52164a(File file, String str, List list, boolean z2, C5154u2 c5154u2) throws Throwable {
        InputStream inputStreamM52179a;
        Boolean bool = (Boolean) this.f58396b.m52027a(C5097sj.f58885X0);
        if (bool.booleanValue()) {
            m52172c(file);
        }
        if (m52184a(file)) {
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "File exists for " + str);
            }
            if (c5154u2 != null) {
                c5154u2.m52814a(file.length());
            }
            if (!bool.booleanValue()) {
                return true;
            }
            m52176g(file);
            return true;
        }
        if (((Boolean) this.f58396b.m52027a(C5097sj.f59102z)).booleanValue()) {
            try {
                InputStream inputStreamM52179a2 = m52179a(str, list, z2, c5154u2);
                try {
                    boolean zM52166a = m52166a(inputStreamM52179a2, file, bool.booleanValue());
                    if (inputStreamM52179a2 != null) {
                        inputStreamM52179a2.close();
                    }
                    if (bool.booleanValue()) {
                        m52176g(file);
                    }
                    return zM52166a;
                } catch (Throwable th) {
                    if (inputStreamM52179a2 != null) {
                        try {
                            inputStreamM52179a2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    this.f58397c.m52229a("FileManager", th3);
                    this.f58396b.m51997D().m49517a("FileManager", "loadAndCacheResource", th3);
                } finally {
                    if (bool.booleanValue()) {
                        m52176g(file);
                    }
                }
            }
        }
        try {
            inputStreamM52179a = m52179a(str, list, z2, c5154u2);
            try {
                boolean zM52166a2 = m52166a(inputStreamM52179a, file, bool.booleanValue());
                if (bool.booleanValue()) {
                    m52176g(file);
                }
                AbstractC5325yp.m54223a(inputStreamM52179a, this.f58396b);
                return zM52166a2;
            } catch (Throwable th4) {
                th = th4;
                if (bool.booleanValue()) {
                    m52176g(file);
                }
                AbstractC5325yp.m54223a(inputStreamM52179a, this.f58396b);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStreamM52179a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m52165a(File file, String str, List list, boolean z2, C5154u2 c5154u2, int i3) {
        HashMap map = new HashMap(1);
        map.put("url", str);
        this.f58396b.m51997D().m49512a(C4540ka.f55773m, (Map) map);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i4 = 1; i4 <= i3; i4++) {
            if (m52164a(file, str, list, z2, c5154u2)) {
                m52163a(true, str, i4, jElapsedRealtime);
                return true;
            }
        }
        m52163a(false, str, i3, jElapsedRealtime);
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m52166a(InputStream inputStream, File file, boolean z2) {
        if (file == null) {
            return false;
        }
        if (C5030n.m52216a()) {
            this.f58397c.m52227a("FileManager", "Caching " + file.getAbsolutePath() + "...");
        }
        if (!m52167a(inputStream, file, false, z2)) {
            if (C5030n.m52216a()) {
                this.f58397c.m52230b("FileManager", "Unable to cache " + file.getAbsolutePath());
            }
            return false;
        }
        if (!C5030n.m52216a()) {
            return true;
        }
        this.f58397c.m52227a("FileManager", "Caching completed for " + file);
        return true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00f6 */
    /* JADX WARN: Code duplicated, block: B:148:0x020e A[Catch: all -> 0x0214, TRY_LEAVE, TryCatch #8 {all -> 0x0214, blocks: (B:146:0x0208, B:148:0x020e), top: B:191:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0224 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0226  */
    /* JADX WARN: Code duplicated, block: B:157:0x022a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0234  */
    /* JADX WARN: Code duplicated, block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m52167a(InputStream inputStream, File file, boolean z2, boolean z3) throws Throwable {
        AtomicFile atomicFile;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        Throwable th;
        if (C5030n.m52216a()) {
            this.f58397c.m52227a("FileManager", "Writing resource to filesystem: " + file.getName());
        }
        boolean z7 = true;
        if (!((Boolean) this.f58396b.m52027a(C5097sj.f59102z)).booleanValue() || this.f58400f) {
            FileOutputStream fileOutputStreamM27649f = null;
            if (!z3) {
                try {
                    m52172c(file);
                } catch (Throwable th2) {
                    th = th2;
                    atomicFile = null;
                    z4 = false;
                    if (C5030n.m52216a()) {
                        this.f58397c.m52228a("FileManager", "Unknown failure to write file.", th);
                    }
                    this.f58396b.m51997D().m49517a("FileManager", "writeResource", th);
                    if (this.f58400f) {
                        AbstractC5325yp.m54223a(fileOutputStreamM27649f, this.f58396b);
                        m52183a(file, "removeFileAfterCacheFail");
                    } else if (atomicFile != null) {
                        atomicFile.m27645a(fileOutputStreamM27649f);
                    }
                    if (!z3) {
                        return false;
                    }
                    m52176g(file);
                    return false;
                }
            }
            try {
                if (AbstractC5325yp.m54235a(C5097sj.f58843R0, this.f58396b) && !z2 && file.exists()) {
                    if (C5030n.m52216a()) {
                        this.f58397c.m52227a("FileManager", "Overwrite not allowed for local resource: " + file.getName() + " - aborting write.");
                    }
                    this.f58396b.m51997D().m49510a(C4540ka.f55753U, "cacheResourceOverwriteAttempted", (Map) CollectionUtils.hashMap("path", file.getAbsolutePath()));
                    if (!this.f58400f) {
                        AbstractC5325yp.m54223a((Closeable) null, this.f58396b);
                    }
                    if (z3) {
                        return true;
                    }
                    m52176g(file);
                    return true;
                }
                if (this.f58400f) {
                    atomicFile = new AtomicFile(file);
                    try {
                        fileOutputStreamM27649f = atomicFile.m27649f();
                        i3 = Segment.SIZE;
                    } catch (Throwable th3) {
                        th = th3;
                        z4 = false;
                    }
                } else {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    i3 = Segment.SIZE;
                    atomicFile = null;
                    fileOutputStreamM27649f = fileOutputStream;
                }
                byte[] bArr = new byte[i3];
                while (true) {
                    int i4 = inputStream.read(bArr, 0, i3);
                    if (i4 < 0) {
                        break;
                    }
                    try {
                        fileOutputStreamM27649f.write(bArr, 0, i4);
                    } catch (Throwable th4) {
                        if (C5030n.m52216a()) {
                            this.f58397c.m52228a("FileManager", "Failed to write next buffer to file", th4);
                        }
                        try {
                            this.f58396b.m51997D().m49517a("FileManager", "writeResourceStream", th4);
                            if (!this.f58400f) {
                                AbstractC5325yp.m54223a(fileOutputStreamM27649f, this.f58396b);
                                m52183a(file, "removeFileAfterCacheFail");
                            } else if (atomicFile != null) {
                                atomicFile.m27645a(fileOutputStreamM27649f);
                            }
                            if (z3) {
                                return false;
                            }
                            m52176g(file);
                            return false;
                        } catch (Throwable th5) {
                            th = th5;
                            z4 = true;
                        }
                    }
                }
                if (!this.f58400f) {
                    AbstractC5325yp.m54223a(fileOutputStreamM27649f, this.f58396b);
                } else if (atomicFile != null) {
                    atomicFile.m27646b(fileOutputStreamM27649f);
                }
                if (z3) {
                    return true;
                }
                m52176g(file);
                return true;
            } catch (Throwable th6) {
                th = th6;
                atomicFile = null;
                z4 = false;
            }
            try {
                if (C5030n.m52216a()) {
                    this.f58397c.m52228a("FileManager", "Unknown failure to write file.", th);
                }
                try {
                    this.f58396b.m51997D().m49517a("FileManager", "writeResource", th);
                    if (this.f58400f) {
                        AbstractC5325yp.m54223a(fileOutputStreamM27649f, this.f58396b);
                        m52183a(file, "removeFileAfterCacheFail");
                    } else if (atomicFile != null) {
                        atomicFile.m27645a(fileOutputStreamM27649f);
                    }
                    if (!z3) {
                        return false;
                    }
                    m52176g(file);
                    return false;
                } catch (Throwable th7) {
                    th = th7;
                    z5 = true;
                    if (!this.f58400f) {
                        AbstractC5325yp.m54223a(fileOutputStreamM27649f, this.f58396b);
                        if (z5) {
                            m52183a(file, "removeFileAfterCacheFail");
                        }
                    } else if (atomicFile != null) {
                        if (z5) {
                            atomicFile.m27645a(fileOutputStreamM27649f);
                        } else {
                            atomicFile.m27646b(fileOutputStreamM27649f);
                        }
                    }
                    if (!z3) {
                        m52176g(file);
                    }
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                z5 = z4;
            }
        } else {
            if (!z3) {
                m52172c(file);
            }
            if (AbstractC5325yp.m54235a(C5097sj.f58843R0, this.f58396b) && !z2 && file.exists()) {
                if (C5030n.m52216a()) {
                    this.f58397c.m52227a("FileManager", "Overwrite not allowed for local resource: " + file.getName() + " - aborting write.");
                }
                this.f58396b.m51997D().m49510a(C4540ka.f55753U, "cacheResourceOverwriteAttempted", (Map) CollectionUtils.hashMap("path", file.getAbsolutePath()));
                return true;
            }
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                int i5 = Segment.SIZE;
                try {
                    byte[] bArr2 = new byte[Segment.SIZE];
                    while (true) {
                        int i6 = inputStream.read(bArr2, 0, i5);
                        if (i6 < 0) {
                            break;
                        }
                        try {
                            fileOutputStream2.write(bArr2, 0, i6);
                            i5 = Segment.SIZE;
                        } catch (Throwable th9) {
                            if (C5030n.m52216a()) {
                                this.f58397c.m52228a("FileManager", "Failed to write next buffer to file", th9);
                            }
                            try {
                                this.f58396b.m51997D().m49517a("FileManager", "writeResourceStream", th9);
                                try {
                                    fileOutputStream2.close();
                                    m52183a(file, "removeFileAfterCacheFail");
                                    if (z3) {
                                        return false;
                                    }
                                    m52176g(file);
                                    return false;
                                } catch (Throwable th10) {
                                    th = th10;
                                    z6 = true;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                z6 = true;
                                try {
                                    fileOutputStream2.close();
                                    throw th;
                                } catch (Throwable th12) {
                                    th.addSuppressed(th12);
                                    throw th;
                                }
                            }
                        }
                        try {
                            if (C5030n.m52216a()) {
                                this.f58397c.m52228a("FileManager", "Unknown failure to write file.", th);
                            }
                            this.f58397c.m52229a("FileManager", th);
                            try {
                                this.f58396b.m51997D().m49517a("FileManager", "writeResource", th);
                                m52183a(file, "removeFileAfterCacheFail");
                                if (z3) {
                                    return false;
                                }
                                m52176g(file);
                                return false;
                            } catch (Throwable th13) {
                                th = th13;
                                if (z7) {
                                    m52183a(file, "removeFileAfterCacheFail");
                                }
                                if (!z3) {
                                    m52176g(file);
                                }
                                throw th;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            z7 = z6;
                        }
                    }
                    fileOutputStream2.close();
                    if (!z3) {
                        m52176g(file);
                    }
                    return true;
                } catch (Throwable th15) {
                    th = th15;
                    z6 = false;
                    fileOutputStream2.close();
                    throw th;
                }
            } catch (Throwable th16) {
                th = th16;
                z6 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m52168b(AbstractC4963b abstractC4963b, Context context) {
        if (abstractC4963b.mo46271u0() == null) {
            return;
        }
        m52175f(m52178a(abstractC4963b.mo46271u0().getLastPathSegment(), context));
    }

    /* JADX INFO: renamed from: b */
    private boolean m52170b(File file) {
        boolean zContains;
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f58398d) {
            zContains = this.f58399e.contains(absolutePath);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: c */
    private List m52171c(Context context) {
        File[] fileArrListFiles;
        File fileM52173d = m52173d(context);
        return (!fileM52173d.isDirectory() || (fileArrListFiles = fileM52173d.listFiles()) == null) ? Collections.emptyList() : Arrays.asList(fileArrListFiles);
    }

    /* JADX INFO: renamed from: c */
    private void m52172c(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f58398d) {
            boolean zAdd = this.f58399e.add(absolutePath);
            while (!zAdd) {
                try {
                    this.f58398d.wait();
                    zAdd = this.f58399e.add(absolutePath);
                } catch (InterruptedException e3) {
                    if (C5030n.m52216a()) {
                        this.f58397c.m52228a("FileManager", "Lock '" + absolutePath + "' interrupted", e3);
                    }
                    throw new RuntimeException(e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private File m52173d(Context context) {
        return new File(context.getFilesDir(), CampaignEx.JSON_KEY_AD_AL);
    }

    /* JADX INFO: renamed from: d */
    private boolean m52174d(File file) {
        if (file == null) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f58398d) {
            try {
                if (this.f58399e.contains(absolutePath)) {
                    return false;
                }
                m52172c(file);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m52175f(File file) {
        if (C5030n.m52216a()) {
            this.f58397c.m52227a("FileManager", "Removing file " + file.getName() + " from filesystem...");
        }
        try {
            m52172c(file);
            boolean zDelete = file.delete();
            if (!zDelete) {
                this.f58396b.m51997D().m49510a(C4540ka.f55753U, "removeFile", (Map) CollectionUtils.hashMap("path", file.getAbsolutePath()));
            }
            m52176g(file);
            return zDelete;
        } catch (Throwable th) {
            try {
                if (C5030n.m52216a()) {
                    this.f58397c.m52228a("FileManager", "Failed to remove file " + file.getName() + " from filesystem!", th);
                }
                this.f58396b.m51997D().m49517a("FileManager", "removeFile", th);
                return false;
            } finally {
                m52176g(file);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m52176g(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f58398d) {
            try {
                if (!this.f58399e.remove(absolutePath)) {
                    this.f58396b.m51997D().m49510a(C4540ka.f55753U, "unlockFile", (Map) CollectionUtils.hashMap("path", absolutePath));
                }
                this.f58398d.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m52177a(String str, AbstractC4963b abstractC4963b) {
        List listM51733Z = abstractC4963b.m51733Z();
        if (abstractC4963b.m51724U0() || listM51733Z.contains(str)) {
            return abstractC4963b.m51701G();
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public File m52178a(String str, Context context) {
        return m52159a(str, true, context);
    }

    /* JADX INFO: renamed from: a */
    public InputStream m52179a(String str, List list, boolean z2, C5154u2 c5154u2) {
        HttpURLConnection httpURLConnection;
        if (z2 && !AbstractC5325yp.m54240a(str, list)) {
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "Domain is not whitelisted, skipping precache for url: " + str);
            }
            return null;
        }
        if (((Boolean) this.f58396b.m52027a(C5097sj.f58880W2)).booleanValue() && !str.contains("https://")) {
            if (C5030n.m52216a()) {
                this.f58397c.m52234k("FileManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
            }
            str = str.replace("http://", "https://");
        }
        if (C5030n.m52216a()) {
            this.f58397c.m52227a("FileManager", "Loading " + str + "...");
        }
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setConnectTimeout(((Integer) this.f58396b.m52027a(C5097sj.f58866U2)).intValue());
                httpURLConnection.setReadTimeout(((Integer) this.f58396b.m52027a(C5097sj.f58873V2)).intValue());
                httpURLConnection.setDefaultUseCaches(true);
                httpURLConnection.setUseCaches(true);
                httpURLConnection.setAllowUserInteraction(false);
                httpURLConnection.setInstanceFollowRedirects(true);
                int responseCode = httpURLConnection.getResponseCode();
                c5154u2.m52813a(responseCode);
                this.f58396b.m51997D().m49514a("loadResource", str, responseCode);
                if (responseCode >= 200 && responseCode < 300) {
                    if (C5030n.m52216a()) {
                        this.f58397c.m52227a("FileManager", "Opened stream to resource " + str);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (((Boolean) this.f58396b.m52027a(C5097sj.f59058t3)).booleanValue()) {
                        AbstractC5325yp.m54232a(httpURLConnection, this.f58396b);
                    }
                    return inputStream;
                }
                if (((Boolean) this.f58396b.m52027a(C5097sj.f59058t3)).booleanValue()) {
                    AbstractC5325yp.m54232a(httpURLConnection, this.f58396b);
                }
                return null;
            } catch (Throwable th) {
                th = th;
                try {
                    if (C5030n.m52216a()) {
                        this.f58397c.m52228a("FileManager", "Error loading " + str, th);
                    }
                    this.f58396b.m51997D().m49518a("FileManager", "loadResource", th, CollectionUtils.hashMap("url", str));
                    c5154u2.m52815a(th);
                    return null;
                } finally {
                    if (((Boolean) this.f58396b.m52027a(C5097sj.f59058t3)).booleanValue()) {
                        AbstractC5325yp.m54232a(httpURLConnection, this.f58396b);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m52180a(Context context, String str, String str2, List list, boolean z2, C5154u2 c5154u2, int i3) {
        return m52181a(context, str, str2, list, z2, false, c5154u2, i3);
    }

    /* JADX INFO: renamed from: a */
    public String m52181a(Context context, String str, String str2, List list, boolean z2, boolean z3, C5154u2 c5154u2, int i3) {
        if (!StringUtils.isValidString(str)) {
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "Nothing to cache, skipping...");
            }
            this.f58396b.m51997D().m49509a(C4540ka.f55753U, "cacheResource");
            return null;
        }
        String strM54206a = AbstractC5325yp.m54206a(Uri.parse(str), str2, this.f58396b);
        File fileM52178a = m52178a(strM54206a, context);
        if (!m52165a(fileM52178a, str, list, z2, c5154u2, i3)) {
            return null;
        }
        if (C5030n.m52216a()) {
            this.f58397c.m52227a("FileManager", "Caching succeeded for file " + strM54206a);
        }
        return z3 ? Uri.fromFile(fileM52178a).toString() : strM54206a;
    }

    /* JADX INFO: renamed from: a */
    public String m52182a(InputStream inputStream) throws IOException {
        if (((Boolean) this.f58396b.m52027a(C5097sj.f59102z)).booleanValue()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[Segment.SIZE];
                    while (true) {
                        int i3 = inputStream.read(bArr, 0, Segment.SIZE);
                        if (i3 < 0) {
                            String string = byteArrayOutputStream.toString(C16907C.UTF8_NAME);
                            byteArrayOutputStream.close();
                            return string;
                        }
                        byteArrayOutputStream.write(bArr, 0, i3);
                        this.f58397c.m52229a("FileManager", th);
                        this.f58396b.m51997D().m49517a("FileManager", "readInputStreamAsString", th);
                        return null;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                this.f58397c.m52229a("FileManager", th3);
                this.f58396b.m51997D().m49517a("FileManager", "readInputStreamAsString", th3);
                return null;
            }
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[Segment.SIZE];
        while (true) {
            int i4 = inputStream.read(bArr2, 0, Segment.SIZE);
            if (i4 < 0) {
                return byteArrayOutputStream2.toString(C16907C.UTF8_NAME);
            }
            try {
                byteArrayOutputStream2.write(bArr2, 0, i4);
            } catch (Throwable th4) {
                AbstractC5325yp.m54223a(byteArrayOutputStream2, this.f58396b);
                this.f58396b.m51997D().m49517a("FileManager", "readInputStreamAsString", th4);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52183a(File file, String str) {
        if (C5030n.m52216a()) {
            this.f58397c.m52227a("FileManager", "Removing file " + file.getName() + " for source " + str + ".");
        }
        try {
            if (file.delete()) {
                return;
            }
            this.f58396b.m51997D().m49510a(C4540ka.f55753U, str, (Map) CollectionUtils.hashMap("path", file.getAbsolutePath()));
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f58397c.m52228a("FileManager", "Failed to remove file " + file.getName() + " from filesystem after failed operation.", th);
            }
            this.f58396b.m51997D().m49517a("FileManager", str, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m52184a(File file) {
        if (!AbstractC5325yp.m54235a(C5097sj.f58836Q0, this.f58396b)) {
            return (file == null || !file.exists() || file.isDirectory()) ? false : true;
        }
        if (file == null) {
            return false;
        }
        AbstractC5325yp.m54218a();
        m52172c(file);
        boolean z2 = file.exists() && !file.isDirectory();
        m52176g(file);
        return z2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m52185a(File file, String str, List list, C5154u2 c5154u2, int i3) {
        return m52165a(file, str, list, true, c5154u2, i3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m52186a(InputStream inputStream, File file) {
        return m52166a(inputStream, file, false);
    }

    /* JADX INFO: renamed from: b */
    public void m52187b(Context context) {
        if (this.f58396b.m52090v0()) {
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "Compacting cache...");
            }
            m52160a(m52158a(context), context);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m52188b(InputStream inputStream, File file, boolean z2) {
        return m52167a(inputStream, file, z2, false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m52189b(String str, Context context) {
        return m52184a(m52159a(str, false, context));
    }

    /* JADX INFO: renamed from: c */
    public void m52190c(final AbstractC4963b abstractC4963b, final Context context) {
        this.f58396b.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58396b, false, "removeCachedResourcesForAd", new Runnable() { // from class: com.applovin.impl.sdk.f1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58238b.m52161a(abstractC4963b, context);
            }
        }), C5137tm.b.CACHING);
    }

    /* JADX INFO: renamed from: c */
    public boolean m52191c(String str, Context context) {
        if (this.f58400f) {
            return m52189b(str, context);
        }
        boolean z2 = false;
        File fileM52159a = m52159a(str, false, context);
        if (!m52174d(fileM52159a)) {
            return false;
        }
        if (fileM52159a.exists() && !fileM52159a.isDirectory()) {
            z2 = true;
        }
        m52176g(fileM52159a);
        return z2;
    }

    /* JADX INFO: renamed from: d */
    public void m52192d(final AbstractC4963b abstractC4963b, final Context context) {
        this.f58396b.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58396b, false, "removeCachedVideoResourceForAd", new Runnable() { // from class: com.applovin.impl.sdk.g1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58266b.m52168b(abstractC4963b, context);
            }
        }), C5137tm.b.CACHING);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, java.io.Closeable] */
    /* JADX INFO: renamed from: e */
    public String m52193e(File file) throws Throwable {
        Throwable th;
        InputStream fileInputStream;
        IOException e3;
        FileNotFoundException e4;
        if (file == null) {
            return null;
        }
        if (C5030n.m52216a()) {
            this.f58397c.m52227a("FileManager", "Reading resource from filesystem: " + file.getName());
        }
        ?? BooleanValue = ((Boolean) this.f58396b.m52027a(C5097sj.f59102z)).booleanValue();
        boolean z2 = false;
        boolean z3 = true;
        try {
            try {
                try {
                    try {
                        if (BooleanValue != 0) {
                            try {
                                try {
                                    FileInputStream fileInputStream2 = new FileInputStream(file);
                                    try {
                                        m52172c(file);
                                        String strM52182a = m52182a(fileInputStream2);
                                        z2 = strM52182a == null;
                                        fileInputStream2.close();
                                        if (z2 && ((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                                            m52183a(file, "removeFileAfterReadFail");
                                        }
                                        m52176g(file);
                                        return strM52182a;
                                    } catch (Throwable th2) {
                                        try {
                                            fileInputStream2.close();
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                        }
                                        throw th2;
                                    }
                                } catch (FileNotFoundException e5) {
                                    if (C5030n.m52216a()) {
                                        this.f58397c.m52231d("FileManager", "File not found. " + e5);
                                    }
                                    this.f58397c.m52229a("FileManager", e5);
                                    this.f58396b.m51997D().m49517a("FileManager", "readFileNotFound", e5);
                                    if (0 != 0 && ((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                                        m52183a(file, "removeFileAfterReadFail");
                                    }
                                    m52176g(file);
                                    return null;
                                }
                            } catch (IOException e6) {
                                if (C5030n.m52216a()) {
                                    this.f58397c.m52227a("FileManager", "Failed to read file: " + file.getName() + e6);
                                }
                                this.f58397c.m52229a("FileManager", e6);
                                this.f58396b.m51997D().m49517a("FileManager", "readFileIO", e6);
                                if (((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                                    m52183a(file, "removeFileAfterReadFail");
                                }
                                m52176g(file);
                                return null;
                            } catch (Throwable th4) {
                                if (C5030n.m52216a()) {
                                    this.f58397c.m52228a("FileManager", "Unknown failure to read file.", th4);
                                }
                                this.f58397c.m52229a("FileManager", th4);
                                this.f58396b.m51997D().m49517a("FileManager", "readFile", th4);
                                if (((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                                    m52183a(file, "removeFileAfterReadFail");
                                }
                                m52176g(file);
                                return null;
                            }
                        }
                        try {
                            m52172c(file);
                            fileInputStream = new FileInputStream(file);
                            try {
                                String strM52182a2 = m52182a(fileInputStream);
                                z2 = strM52182a2 == null;
                                AbstractC5325yp.m54223a(fileInputStream, this.f58396b);
                                if (z2 && ((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                                    m52183a(file, "removeFileAfterReadFail");
                                }
                                m52176g(file);
                                return strM52182a2;
                            } catch (FileNotFoundException e7) {
                                e4 = e7;
                                if (C5030n.m52216a()) {
                                    this.f58397c.m52231d("FileManager", "File not found. " + e4);
                                }
                                this.f58396b.m51997D().m49517a("FileManager", "readFileNotFound", e4);
                                AbstractC5325yp.m54223a(fileInputStream, this.f58396b);
                                m52176g(file);
                                return null;
                            } catch (IOException e8) {
                                e3 = e8;
                                if (C5030n.m52216a()) {
                                    this.f58397c.m52227a("FileManager", "Failed to read file: " + file.getName() + e3);
                                }
                                this.f58396b.m51997D().m49517a("FileManager", "readFileIO", e3);
                                AbstractC5325yp.m54223a(fileInputStream, this.f58396b);
                                if (((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                                    m52183a(file, "removeFileAfterReadFail");
                                }
                                m52176g(file);
                                return null;
                            } catch (Throwable th5) {
                                th = th5;
                                if (C5030n.m52216a()) {
                                    this.f58397c.m52228a("FileManager", "Unknown failure to read file.", th);
                                }
                                this.f58396b.m51997D().m49517a("FileManager", "readFile", th);
                                AbstractC5325yp.m54223a(fileInputStream, this.f58396b);
                                if (((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                                    m52183a(file, "removeFileAfterReadFail");
                                }
                                m52176g(file);
                                return null;
                            }
                        } catch (FileNotFoundException e9) {
                            e4 = e9;
                            fileInputStream = null;
                        } catch (IOException e10) {
                            e3 = e10;
                            fileInputStream = null;
                        } catch (Throwable th6) {
                            th = th6;
                            fileInputStream = null;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        AbstractC5325yp.m54223a((Closeable) BooleanValue, this.f58396b);
                        if (z2 && ((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                            m52183a(file, "removeFileAfterReadFail");
                        }
                        m52176g(file);
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    z2 = true;
                    AbstractC5325yp.m54223a((Closeable) BooleanValue, this.f58396b);
                    if (z2) {
                        m52183a(file, "removeFileAfterReadFail");
                    }
                    m52176g(file);
                    throw th;
                }
            } catch (Throwable th9) {
                th = th9;
                z3 = false;
                if (z3 && ((Boolean) this.f58396b.m52027a(C5097sj.f58801L0)).booleanValue()) {
                    m52183a(file, "removeFileAfterReadFail");
                }
                m52176g(file);
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            if (z3) {
                m52183a(file, "removeFileAfterReadFail");
            }
            m52176g(file);
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m52194e(Context context) {
        try {
            m52178a(".nomedia", context);
            File file = new File(m52173d(context), ".nomedia");
            if (m52184a(file)) {
                return;
            }
            if (C5030n.m52216a()) {
                this.f58397c.m52227a("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
            }
            if (file.createNewFile()) {
                return;
            }
            if (C5030n.m52216a()) {
                this.f58397c.m52230b("FileManager", "Failed to create .nomedia file");
            }
            this.f58396b.m51997D().m49509a(C4540ka.f55753U, "createNoMediaFile");
        } catch (IOException e3) {
            if (C5030n.m52216a()) {
                this.f58397c.m52228a("FileManager", "Failed to create .nomedia file", e3);
            }
        }
    }
}
