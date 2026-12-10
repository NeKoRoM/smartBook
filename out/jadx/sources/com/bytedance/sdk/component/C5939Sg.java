package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C5939Sg {

    /* JADX INFO: renamed from: GA */
    private static YFl f63942GA;
    private static boolean YFl;
    private static ArrayMap<File, C5939Sg> YoT;

    /* JADX INFO: renamed from: eT */
    @GuardedBy
    private static ArrayMap<String, File> f63943eT;

    @GuardedBy
    private Properties AlY;

    @GuardedBy
    private long DSW;
    private final File NjR;

    /* JADX INFO: renamed from: Sg */
    private final Object f63944Sg;

    /* JADX INFO: renamed from: nc */
    private final File f63945nc;

    @GuardedBy
    private long qsH;

    /* JADX INFO: renamed from: tN */
    private final Object f63946tN;

    /* JADX INFO: renamed from: vc */
    @GuardedBy
    private int f63947vc;

    /* JADX INFO: renamed from: wN */
    private volatile boolean f63948wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Sg$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    private static class Sg {

        @GuardedBy
        volatile boolean AlY;

        /* JADX INFO: renamed from: Sg */
        final Properties f63951Sg;
        final long YFl;

        /* JADX INFO: renamed from: tN */
        final CountDownLatch f63952tN;

        /* JADX INFO: renamed from: wN */
        boolean f63953wN;

        private Sg(long j3, Properties properties) {
            this.f63952tN = new CountDownLatch(1);
            this.AlY = false;
            this.f63953wN = false;
            this.YFl = j3;
            this.f63951Sg = properties;
        }

        void YFl(boolean z2, boolean z3) {
            this.f63953wN = z2;
            this.AlY = z3;
            this.f63952tN.countDown();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Sg$YFl */
    public interface YFl {
        ExecutorService getExecutorService();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Sg$tN */
    public class tN implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: Sg */
        private final Object f63954Sg = new Object();

        /* JADX INFO: renamed from: tN */
        @GuardedBy
        private final Map<String, Object> f63955tN = new HashMap();

        @GuardedBy
        private boolean AlY = false;

        public tN() {
        }

        /* JADX INFO: renamed from: Sg */
        private Sg m56802Sg() {
            Properties properties;
            long j3;
            Object obj;
            boolean z2;
            synchronized (C5939Sg.this.f63944Sg) {
                try {
                    if (C5939Sg.this.f63947vc > 0) {
                        Properties properties2 = new Properties();
                        properties2.putAll(C5939Sg.this.AlY);
                        C5939Sg.this.AlY = properties2;
                    }
                    properties = C5939Sg.this.AlY;
                    C5939Sg.m56800wN(C5939Sg.this);
                    synchronized (this.f63954Sg) {
                        try {
                            boolean z3 = false;
                            if (this.AlY) {
                                if (properties.isEmpty()) {
                                    z2 = false;
                                } else {
                                    properties.clear();
                                    z2 = true;
                                }
                                this.AlY = false;
                                z3 = z2;
                            }
                            for (Map.Entry<String, Object> entry : this.f63955tN.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value == this || value == null) {
                                    if (properties.containsKey(key)) {
                                        properties.remove(key);
                                        z3 = true;
                                    }
                                } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                    properties.put(key, String.valueOf(value));
                                    z3 = true;
                                }
                            }
                            this.f63955tN.clear();
                            if (z3) {
                                C5939Sg.m56799vc(C5939Sg.this);
                            }
                            j3 = C5939Sg.this.DSW;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return new Sg(j3, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public tN clear() {
            synchronized (this.f63954Sg) {
                this.AlY = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public tN remove(String str) {
            synchronized (this.f63954Sg) {
                this.f63955tN.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public tN putFloat(String str, float f3) {
            synchronized (this.f63954Sg) {
                this.f63955tN.put(str, Float.valueOf(f3));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public tN putInt(String str, int i3) {
            synchronized (this.f63954Sg) {
                this.f63955tN.put(str, Integer.valueOf(i3));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public tN putLong(String str, long j3) {
            synchronized (this.f63954Sg) {
                this.f63955tN.put(str, Long.valueOf(j3));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public tN putString(String str, @Nullable String str2) {
            synchronized (this.f63954Sg) {
                this.f63955tN.put(str, str2);
            }
            return this;
        }

        public tN YFl(String str, @Nullable Set<String> set) {
            synchronized (this.f63954Sg) {
                this.f63955tN.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public tN putBoolean(String str, boolean z2) {
            synchronized (this.f63954Sg) {
                this.f63955tN.put(str, Boolean.valueOf(z2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            C5939Sg.this.YFl(m56802Sg(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long jCurrentTimeMillis = C5939Sg.YFl ? System.currentTimeMillis() : 0L;
            Sg sgM56802Sg = m56802Sg();
            C5939Sg.this.YFl(sgM56802Sg, true);
            try {
                sgM56802Sg.f63952tN.await();
                return sgM56802Sg.AlY;
            } catch (InterruptedException unused) {
            } finally {
                if (C5939Sg.YFl) {
                    Log.d("TTPropHelper", C5939Sg.this.NjR.getName() + StringUtils.PROCESS_POSTFIX_DELIMITER + sgM56802Sg.YFl + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, @Nullable Set set) {
            return YFl(str, (Set<String>) set);
        }
    }

    private C5939Sg(File file) {
        Object obj = new Object();
        this.f63944Sg = obj;
        this.f63946tN = new Object();
        this.AlY = new Properties();
        this.f63948wN = false;
        this.f63947vc = 0;
        this.NjR = file;
        this.f63945nc = YFl(file);
        synchronized (obj) {
            this.f63948wN = false;
        }
        YFl yFl = f63942GA;
        if (yFl == null || yFl.getExecutorService() == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.Sg.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    C5939Sg.this.YFl();
                }
            }.start();
        } else {
            f63942GA.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.Sg.2
                @Override // java.lang.Runnable
                public void run() {
                    C5939Sg.this.YFl();
                }
            });
        }
    }

    private void AlY() {
        while (!this.f63948wN) {
            try {
                this.f63944Sg.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    static /* synthetic */ int NjR(C5939Sg c5939Sg) {
        int i3 = c5939Sg.f63947vc;
        c5939Sg.f63947vc = i3 - 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:121:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0128 A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x012f  */
    /* JADX WARN: Code duplicated, block: B:88:0x013a A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x014e A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x014e, please report this as an issue */
    @GuardedBy
    /* JADX INFO: renamed from: Sg */
    public void m56795Sg(Sg sg, boolean z2) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        Throwable th;
        long jCurrentTimeMillis3;
        String str;
        String message;
        long jCurrentTimeMillis4;
        long jCurrentTimeMillis5;
        boolean z3;
        long jCurrentTimeMillis6 = YFl ? System.currentTimeMillis() : 0L;
        boolean zExists = this.NjR.exists();
        if (YFl) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jCurrentTimeMillis2 = jCurrentTimeMillis;
        } else {
            jCurrentTimeMillis = 0;
            jCurrentTimeMillis2 = 0;
        }
        if (zExists) {
            if (this.qsH >= sg.YFl) {
                z3 = false;
            } else if (z2) {
                z3 = true;
            } else {
                synchronized (this.f63944Sg) {
                    z3 = this.DSW == sg.YFl;
                }
            }
            if (!z3) {
                sg.YFl(false, true);
                return;
            }
            boolean zExists2 = this.f63945nc.exists();
            if (YFl) {
                jCurrentTimeMillis2 = System.currentTimeMillis();
            }
            if (zExists2) {
                this.NjR.delete();
            } else if (!this.NjR.renameTo(this.f63945nc)) {
                Log.e("TTPropHelper", "Couldn't rename file " + this.NjR + " to backup file " + this.f63945nc);
                sg.YFl(false, false);
                return;
            }
        }
        try {
            synchronized (this.f63946tN) {
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(this.NjR);
                        try {
                            try {
                                jCurrentTimeMillis3 = YFl ? System.currentTimeMillis() : 0L;
                                try {
                                    sg.f63951Sg.store(fileOutputStream2, (String) null);
                                    if (YFl) {
                                        Log.d("TTPropHelper", "save: " + sg.f63951Sg);
                                        Log.d("TTPropHelper", "saveToLocal: save to" + this.NjR.getAbsolutePath() + "success");
                                    }
                                    try {
                                        fileOutputStream2.close();
                                    } catch (Throwable th2) {
                                        str = "TTPropHelper";
                                        message = th2.getMessage();
                                        Log.w(str, message);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    fileOutputStream = fileOutputStream2;
                                    Log.e("TTPropHelper", "saveToLocal: ", e);
                                    sg.YFl(false, false);
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th3) {
                                            str = "TTPropHelper";
                                            message = th3.getMessage();
                                            Log.w(str, message);
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream == null) {
                                    throw th;
                                }
                                try {
                                    fileOutputStream.close();
                                    throw th;
                                } catch (Throwable th5) {
                                    Log.w("TTPropHelper", th5.getMessage());
                                    throw th;
                                }
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream = fileOutputStream2;
                            jCurrentTimeMillis3 = 0;
                            Log.e("TTPropHelper", "saveToLocal: ", e);
                            sg.YFl(false, false);
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (YFl) {
                                jCurrentTimeMillis4 = System.currentTimeMillis();
                            } else {
                                jCurrentTimeMillis4 = 0;
                            }
                            this.f63945nc.delete();
                            if (YFl) {
                                jCurrentTimeMillis5 = System.currentTimeMillis();
                            } else {
                                jCurrentTimeMillis5 = 0;
                            }
                            this.qsH = sg.YFl;
                            sg.YFl(true, true);
                            if (YFl) {
                                Log.d("TTPropHelper", "write: " + (jCurrentTimeMillis - jCurrentTimeMillis6) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + (jCurrentTimeMillis2 - jCurrentTimeMillis6) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + (jCurrentTimeMillis3 - jCurrentTimeMillis6) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + (jCurrentTimeMillis4 - jCurrentTimeMillis6) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + (jCurrentTimeMillis5 - jCurrentTimeMillis6));
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            }
            if (YFl) {
                jCurrentTimeMillis4 = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis4 = 0;
            }
            this.f63945nc.delete();
            if (YFl) {
                jCurrentTimeMillis5 = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis5 = 0;
            }
            this.qsH = sg.YFl;
            sg.YFl(true, true);
            if (YFl) {
                Log.d("TTPropHelper", "write: " + (jCurrentTimeMillis - jCurrentTimeMillis6) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + (jCurrentTimeMillis2 - jCurrentTimeMillis6) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + (jCurrentTimeMillis3 - jCurrentTimeMillis6) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + (jCurrentTimeMillis4 - jCurrentTimeMillis6) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + (jCurrentTimeMillis5 - jCurrentTimeMillis6));
            }
        } catch (Throwable th7) {
            Log.w("TTPropHelper", "writeToFile: Got exception:", th7);
            if (this.NjR.exists() && !this.NjR.delete()) {
                Log.e("TTPropHelper", "Couldn't clean up partially-written file " + this.NjR);
            }
            sg.YFl(false, false);
        }
    }

    @RequiresApi
    public static C5939Sg YFl(@NotNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (C5939Sg.class) {
            try {
                if (f63943eT == null) {
                    f63943eT = new ArrayMap<>();
                }
                File file = f63943eT.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    f63943eT.put(str, file);
                }
                if (YoT == null) {
                    YoT = new ArrayMap<>();
                }
                C5939Sg c5939Sg = YoT.get(file);
                if (c5939Sg != null) {
                    return c5939Sg;
                }
                C5939Sg c5939Sg2 = new C5939Sg(file);
                YoT.put(file, c5939Sg2);
                return c5939Sg2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static File YFl(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final Sg sg, final boolean z2) {
        boolean z3;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.Sg.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C5939Sg.this.f63946tN) {
                    try {
                        C5939Sg.this.m56795Sg(sg, z2);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (C5939Sg.this.f63944Sg) {
                    C5939Sg.NjR(C5939Sg.this);
                }
            }
        };
        if (z2) {
            synchronized (this.f63944Sg) {
                z3 = this.f63947vc == 1;
            }
            if (z3) {
                runnable.run();
                return;
            }
        }
        C6121tN.YFl(runnable, true ^ z2);
    }

    public static void YFl(@NotNull YFl yFl) {
        f63942GA = yFl;
    }

    /* JADX INFO: renamed from: vc */
    static /* synthetic */ long m56799vc(C5939Sg c5939Sg) {
        long j3 = c5939Sg.DSW;
        c5939Sg.DSW = 1 + j3;
        return j3;
    }

    /* JADX INFO: renamed from: wN */
    static /* synthetic */ int m56800wN(C5939Sg c5939Sg) {
        int i3 = c5939Sg.f63947vc;
        c5939Sg.f63947vc = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: Sg */
    public tN m56801Sg() {
        return new tN();
    }

    public float YFl(String str, float f3) {
        float f4;
        if (TextUtils.isEmpty(str)) {
            return f3;
        }
        synchronized (this.f63944Sg) {
            try {
                try {
                    AlY();
                    f4 = Float.parseFloat(this.AlY.getProperty(str, String.valueOf(f3)));
                } catch (NumberFormatException e3) {
                    Log.e("TTPropHelper", e3.getMessage());
                    return f3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4;
    }

    public int YFl(String str, int i3) {
        int i4;
        if (TextUtils.isEmpty(str)) {
            return i3;
        }
        synchronized (this.f63944Sg) {
            try {
                try {
                    AlY();
                    i4 = Integer.parseInt(this.AlY.getProperty(str, String.valueOf(i3)));
                } catch (NumberFormatException e3) {
                    Log.e("TTPropHelper", e3.getMessage());
                    return i3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i4;
    }

    public long YFl(String str, long j3) {
        long j4;
        if (TextUtils.isEmpty(str)) {
            return j3;
        }
        synchronized (this.f63944Sg) {
            try {
                try {
                    AlY();
                    j4 = Long.parseLong(this.AlY.getProperty(str, String.valueOf(j3)));
                } catch (NumberFormatException e3) {
                    Log.e("TTPropHelper", e3.getMessage());
                    return j3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j4;
    }

    public String YFl(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.f63944Sg) {
            AlY();
            property = this.AlY.getProperty(str, str2);
        }
        return property;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00da A[Catch: all -> 0x00dd, TryCatch #5 {all -> 0x00dd, blocks: (B:50:0x00d4, B:52:0x00da, B:55:0x00df, B:56:0x00e7), top: B:71:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void YFl() {
        FileInputStream fileInputStream;
        Throwable th;
        synchronized (this.f63944Sg) {
            try {
                if (this.f63948wN) {
                    if (YFl) {
                        Log.d("TTPropHelper", "reload: already loaded, ignore");
                    }
                    return;
                }
                if (this.f63945nc.exists()) {
                    this.NjR.delete();
                    this.f63945nc.renameTo(this.NjR);
                }
                if (YFl) {
                    Log.d("TTPropHelper", "reload: " + this.NjR.getAbsolutePath() + ", exist? " + this.NjR.exists());
                }
                Properties properties = null;
                if (this.NjR.exists()) {
                    Properties properties2 = new Properties();
                    try {
                        try {
                            fileInputStream = new FileInputStream(this.NjR);
                            try {
                                properties2.load(fileInputStream);
                                if (YFl) {
                                    Log.d("TTPropHelper", "reload: find " + properties2.size() + " ,items from " + this.NjR.getAbsolutePath());
                                }
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    Log.e("TTPropHelper", "reload: ", th);
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    properties = properties2;
                                    synchronized (this.f63944Sg) {
                                        if (properties != null) {
                                            try {
                                                if (!properties.isEmpty()) {
                                                    this.AlY = properties;
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                        this.f63948wN = true;
                                        this.f63944Sg.notifyAll();
                                    }
                                } catch (Throwable th4) {
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Throwable th5) {
                                            Log.w("TTPropHelper", th5.getMessage());
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Throwable th6) {
                            Log.w("TTPropHelper", th6.getMessage());
                        }
                    } catch (Throwable th7) {
                        fileInputStream = null;
                        th = th7;
                    }
                    properties = properties2;
                }
                synchronized (this.f63944Sg) {
                    if (properties != null) {
                        if (!properties.isEmpty()) {
                            this.AlY = properties;
                        }
                    }
                    this.f63948wN = true;
                    this.f63944Sg.notifyAll();
                }
            } catch (Throwable th8) {
                throw th8;
            }
        }
    }

    public boolean YFl(String str) {
        boolean zContainsKey;
        synchronized (this.f63944Sg) {
            try {
                try {
                    AlY();
                    zContainsKey = this.AlY.containsKey(str);
                } catch (NumberFormatException e3) {
                    Log.e("TTPropHelper", e3.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContainsKey;
    }

    public boolean YFl(String str, boolean z2) {
        boolean z3;
        if (TextUtils.isEmpty(str)) {
            return z2;
        }
        synchronized (this.f63944Sg) {
            try {
                try {
                    AlY();
                    z3 = Boolean.parseBoolean(this.AlY.getProperty(str, String.valueOf(z2)));
                } catch (NumberFormatException e3) {
                    Log.e("TTPropHelper", e3.getMessage());
                    return z2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }
}
