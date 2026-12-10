package com.group_ib.sdk;

import android.os.Build;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.group_ib.sdk.y0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12615y0 implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94511b;

    /* JADX INFO: renamed from: c */
    public int f94512c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f94513d = false;

    public C12615y0(MobileSdkService mobileSdkService) {
        this.f94511b = mobileSdkService;
    }

    /* JADX INFO: renamed from: b */
    public static void m89192b(C12568m1 c12568m1) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            HashSet hashSet = new HashSet();
            JSONArray jSONArray = null;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String[] strArrSplit = line.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                if (strArrSplit.length > 1) {
                    String strTrim = strArrSplit[0].trim();
                    if (strTrim.equals("model name") || strTrim.equals("Processor")) {
                        String strTrim2 = strArrSplit[1].trim();
                        if (hashSet.add(strTrim2)) {
                            if (jSONArray == null) {
                                jSONArray = new JSONArray();
                            }
                            jSONArray.put(strTrim2);
                        }
                    }
                }
            }
            if (jSONArray != null) {
                c12568m1.put("CPUModels", jSONArray);
            }
            bufferedReader.close();
        } catch (Exception e3) {
            C12572n1.m89095i("CpuProvider", "failed to get CPU model", e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m89193c(int i3) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/sys/devices/system/cpu/cpu" + i3 + "/cpufreq/scaling_cur_freq")), 1000);
            String line = bufferedReader.readLine();
            bufferedReader.close();
            return Integer.parseInt(line);
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        C12568m1 c12568m1;
        if (i3 == 128) {
            int i4 = 1;
            this.f94513d = true;
            c12568m1 = new C12568m1();
            try {
                m89192b(c12568m1);
                JSONArray jSONArray = new JSONArray();
                for (String str : Build.SUPPORTED_ABIS) {
                    jSONArray.put(str);
                }
                c12568m1.put("ABIs", jSONArray);
                try {
                    File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new C12607w0());
                    int length = (fileArrListFiles == null || fileArrListFiles.length <= 0) ? 1 : fileArrListFiles.length;
                    this.f94512c = length;
                    i4 = length;
                } catch (Exception unused) {
                    this.f94512c = 1;
                }
                this.f94512c = i4;
                c12568m1.put("CoreCount", Integer.valueOf(i4));
            } catch (Exception e3) {
                C12572n1.m89095i("CpuProvider", "failed to get CPU params", e3);
            }
        } else {
            c12568m1 = null;
        }
        if (this.f94513d) {
            if (i3 == 4 || i3 == 8 || i3 == 16 || i3 == 32 || i3 == 128) {
                if (c12568m1 == null) {
                    c12568m1 = new C12568m1();
                }
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i5 = 0; i5 < this.f94512c; i5++) {
                        jSONArray2.put(m89193c(i5));
                    }
                    c12568m1.put("Frequency", jSONArray2);
                } catch (Exception e4) {
                    C12572n1.m89095i("CpuProvider", "failed to get CPU frequency", e4);
                }
                MobileSdkService mobileSdkService = this.f94511b;
                mobileSdkService.getClass();
                c12568m1.m89071d(MobileSdkService.f94126O, "cpu parameters updated:");
                synchronized (mobileSdkService.f94154p) {
                    try {
                        C12568m1 c12568m2 = mobileSdkService.f94140N;
                        if (c12568m2 != null) {
                            c12568m2.putAll(c12568m1);
                        } else {
                            mobileSdkService.f94140N = c12568m1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
    }
}
