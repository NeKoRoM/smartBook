package com.bytedance.sdk.openadsdk.core.settings;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.C6130lG;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6980nc;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.EH */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6776EH implements InterfaceC6799wN {
    private final String DSW;

    /* JADX INFO: renamed from: nc */
    private YFl f66956nc;

    /* JADX INFO: renamed from: tN */
    private final ConcurrentHashMap<String, Object> f66957tN = new ConcurrentHashMap<>();
    private final Object AlY = new Object();

    /* JADX INFO: renamed from: wN */
    private final Object f66959wN = new Object();

    /* JADX INFO: renamed from: vc */
    private final CountDownLatch f66958vc = new CountDownLatch(1);
    private Properties qsH = new Properties();
    private volatile boolean NjR = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.EH$Sg */
    /* JADX INFO: loaded from: classes7.dex */
    public class Sg implements InterfaceC6799wN.YFl {

        /* JADX INFO: renamed from: Sg */
        private final Map<String, Object> f66960Sg = new HashMap();

        /* JADX INFO: renamed from: tN */
        private final Object f66961tN = new Object();

        public Sg() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.YFl
        public InterfaceC6799wN.YFl YFl(String str) {
            synchronized (this.f66961tN) {
                this.f66960Sg.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.YFl
        public InterfaceC6799wN.YFl YFl(String str, float f3) {
            synchronized (this.f66961tN) {
                this.f66960Sg.put(str, Float.valueOf(f3));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.YFl
        public InterfaceC6799wN.YFl YFl(String str, int i3) {
            synchronized (this.f66961tN) {
                this.f66960Sg.put(str, Integer.valueOf(i3));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.YFl
        public InterfaceC6799wN.YFl YFl(String str, long j3) {
            synchronized (this.f66961tN) {
                this.f66960Sg.put(str, Long.valueOf(j3));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.YFl
        public InterfaceC6799wN.YFl YFl(String str, String str2) {
            synchronized (this.f66961tN) {
                this.f66960Sg.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.YFl
        public InterfaceC6799wN.YFl YFl(String str, boolean z2) {
            synchronized (this.f66961tN) {
                this.f66960Sg.put(str, Boolean.valueOf(z2));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.YFl
        public void YFl() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.f66961tN) {
                try {
                    properties.putAll(AbstractC6776EH.this.qsH);
                    boolean z2 = false;
                    for (Map.Entry<String, Object> entry : this.f66960Sg.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == this || value == null) {
                            if (properties.containsKey(key)) {
                                properties.remove(key);
                                z2 = true;
                            }
                        } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(value)) {
                            properties.put(key, String.valueOf(value));
                            z2 = true;
                        }
                    }
                    this.f66960Sg.clear();
                    if (z2) {
                        AbstractC6776EH.this.YFl(properties);
                        AbstractC6776EH.this.qsH = properties;
                        AbstractC6776EH.this.f66957tN.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.EH$YFl */
    /* JADX INFO: loaded from: classes5.dex */
    public interface YFl {
        /* JADX INFO: renamed from: Sg */
        void mo59620Sg();

        void YFl();
    }

    public AbstractC6776EH(String str, YFl yFl) {
        this.DSW = str;
        this.f66956nc = yFl;
        C6979mn.YFl(new com.bytedance.sdk.component.qsH.qsH("SetL_".concat(String.valueOf(str))) { // from class: com.bytedance.sdk.openadsdk.core.settings.EH.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC6776EH.this.YFl(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(Properties properties) {
        synchronized (this.f66959wN) {
            File fileM59616vc = m59616vc();
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(fileM59616vc);
                    try {
                        properties.store(fileOutputStream2, (String) null);
                        fileM59616vc.getAbsolutePath();
                        C6980nc.YFl(fileOutputStream2);
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream2;
                        com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "saveToLocal: ", e);
                        if (fileOutputStream != null) {
                            C6980nc.YFl(fileOutputStream);
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            C6980nc.YFl(fileOutputStream);
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        rkt.wqc();
    }

    /* JADX INFO: renamed from: vc */
    private File m59616vc() {
        return new File(C6707lG.YFl().getFilesDir(), this.DSW);
    }

    /* JADX INFO: renamed from: wN */
    private void m59617wN() {
        if (this.NjR) {
            return;
        }
        try {
            SystemClock.elapsedRealtime();
            this.f66958vc.await(C6979mn.m60185wN() ? 4 : 8, TimeUnit.SECONDS);
        } catch (InterruptedException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "awaitLoadedLocked: ", e3);
        }
    }

    protected void AlY() {
        YFl yFl = this.f66956nc;
        if (yFl != null) {
            yFl.mo59620Sg();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m59618Sg() {
        return this.NjR;
    }

    public float YFl(String str, float f3) {
        if (str != null && !str.isEmpty()) {
            m59617wN();
            try {
                return Float.parseFloat(this.qsH.getProperty(str, String.valueOf(f3)));
            } catch (NumberFormatException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "", e3);
            }
        }
        return f3;
    }

    public int YFl(String str, int i3) {
        if (str != null && !str.isEmpty()) {
            m59617wN();
            try {
                return Integer.parseInt(this.qsH.getProperty(str, String.valueOf(i3)));
            } catch (NumberFormatException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "", e3);
            }
        }
        return i3;
    }

    public long YFl(String str, long j3) {
        if (str != null && !str.isEmpty()) {
            m59617wN();
            try {
                return Long.parseLong(this.qsH.getProperty(str, String.valueOf(j3)));
            } catch (NumberFormatException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "", e3);
            }
        }
        return j3;
    }

    public InterfaceC6799wN.YFl YFl() {
        return new Sg();
    }

    public <T> T YFl(String str, T t2, InterfaceC6799wN.Sg<T> sg) {
        T tMo59700Sg;
        if (str != null && !str.isEmpty()) {
            if (this.f66957tN.containsKey(str)) {
                try {
                    return (T) this.f66957tN.get(str);
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "", e3);
                    return t2;
                }
            }
            m59617wN();
            String property = this.qsH.getProperty(str, null);
            if (property != null && sg != null && (tMo59700Sg = sg.mo59700Sg(property)) != null) {
                this.f66957tN.put(str, tMo59700Sg);
                return tMo59700Sg;
            }
        }
        return t2;
    }

    public String YFl(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        m59617wN();
        return this.qsH.getProperty(str, str2);
    }

    public void YFl(boolean z2) {
        YFl yFl;
        Object obj;
        synchronized (this.AlY) {
            try {
                if (!this.NjR || z2) {
                    File fileM59616vc = m59616vc();
                    if (fileM59616vc.exists()) {
                        Properties properties = new Properties();
                        FileInputStream fileInputStream = null;
                        try {
                            try {
                                FileInputStream fileInputStream2 = new FileInputStream(fileM59616vc);
                                try {
                                    properties.load(fileInputStream2);
                                    properties.size();
                                    new StringBuilder("items from ").append(fileM59616vc.getAbsolutePath());
                                    if (!properties.isEmpty()) {
                                        this.qsH = properties;
                                        this.f66957tN.clear();
                                    }
                                    C6980nc.YFl(fileInputStream2);
                                    obj = this.AlY;
                                } catch (OutOfMemoryError unused) {
                                    fileInputStream = fileInputStream2;
                                    try {
                                        C6135vc.m57516tN(fileM59616vc);
                                    } catch (Throwable th) {
                                        com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "delete: ", th);
                                    }
                                    if (fileInputStream != null) {
                                        C6980nc.YFl(fileInputStream);
                                    }
                                    obj = this.AlY;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileInputStream = fileInputStream2;
                                    com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "reload: ", th);
                                    if (fileInputStream != null) {
                                        C6980nc.YFl(fileInputStream);
                                    }
                                    obj = this.AlY;
                                }
                            } catch (Throwable th3) {
                                if (fileInputStream != null) {
                                    C6980nc.YFl(fileInputStream);
                                }
                                this.AlY.notifyAll();
                                throw th3;
                            }
                        } catch (OutOfMemoryError unused2) {
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        obj.notifyAll();
                    } else if (C6130lG.YFl(C6707lG.YFl()) && "tt_sdk_settings.prop".equals(this.DSW)) {
                        try {
                            boolean z3 = false;
                            SharedPreferences sharedPreferences = C6707lG.YFl().getSharedPreferences("tt_sdk_settings", 0);
                            if (!sharedPreferences.getAll().isEmpty()) {
                                InterfaceC6799wN.YFl YFl2 = YFl();
                                for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (key != null && !key.isEmpty() && value != null) {
                                        YFl2.YFl(key, value.toString());
                                        z3 = true;
                                    }
                                }
                                if (z3) {
                                    YFl2.YFl();
                                }
                                sharedPreferences.edit().clear().commit();
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    if (!this.NjR && (yFl = this.f66956nc) != null) {
                        yFl.YFl();
                    }
                    this.NjR = true;
                    this.f66958vc.countDown();
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public boolean YFl(String str, boolean z2) {
        if (str != null && !str.isEmpty()) {
            m59617wN();
            try {
                return Boolean.parseBoolean(this.qsH.getProperty(str, String.valueOf(z2)));
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("SdkSettings.Prop", "", e3);
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: tN */
    public void m59619tN() {
        File fileM59616vc = m59616vc();
        if (fileM59616vc.exists()) {
            fileM59616vc.delete();
        }
    }
}
