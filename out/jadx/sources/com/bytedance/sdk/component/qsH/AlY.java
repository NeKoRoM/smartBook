package com.bytedance.sdk.component.qsH;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.YoT;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class AlY {

    /* JADX INFO: renamed from: tN */
    private static AtomicInteger f64563tN = new AtomicInteger(0);
    public static final String[] YFl = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};

    /* JADX INFO: renamed from: Sg */
    public static final String[] f64562Sg = {"tt_pangle", "bd_tracker"};
    private static int AlY = 0;

    /* JADX INFO: renamed from: wN */
    private static int f64564wN = 0;

    public static class YFl {
        public String AlY;

        /* JADX INFO: renamed from: Sg */
        public String f64565Sg;
        public int YFl;

        /* JADX INFO: renamed from: tN */
        public String f64566tN;

        public YFl(String str, int i3, String str2, String str3) {
            this.f64566tN = str;
            this.YFl = i3;
            this.AlY = str2;
            this.f64565Sg = str3;
        }

        public int YFl() {
            return this.YFl;
        }

        public void YFl(int i3) {
            this.YFl = i3;
        }

        public String toString() {
            return "ThreadModel{times=" + this.YFl + ", name='" + this.f64565Sg + "', lastStackStack='" + this.f64566tN + "'}";
        }
    }

    /* JADX INFO: renamed from: Sg */
    private static void m57414Sg() {
        InterfaceC6114tN interfaceC6114tNNjR = C6119vc.NjR();
        if (interfaceC6114tNNjR == null) {
            return;
        }
        int i3 = 1;
        int iAddAndGet = f64563tN.addAndGet(1);
        int i4 = C6119vc.f64613tN;
        if (i4 < 0 || iAddAndGet % i4 != 0 || Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        HashMap map = new HashMap();
        if (allStackTraces == null) {
            return;
        }
        boolean zYFl = YoT.YFl();
        int size = allStackTraces.size();
        if (size > f64564wN) {
            f64564wN = size;
        }
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
        int i5 = 0;
        int i6 = 0;
        while (it.hasNext()) {
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            i6 += i3;
            Thread key = next.getKey();
            StackTraceElement[] value = next.getValue();
            StringBuilder sb = new StringBuilder("\n");
            if (zYFl) {
                sb.append("Thread Name is : " + key.getName());
                sb.append("\n");
            }
            int length = value.length;
            String str = null;
            int i7 = 0;
            while (i7 < length) {
                String string = value[i7].toString();
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                if (zYFl) {
                    sb.append(string + "\n");
                }
                if (TextUtils.isEmpty(str) && (YFl(string, YFl) || YFl(key.getName(), f64562Sg))) {
                    i5++;
                    str = string;
                }
                i7++;
                it = it2;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it;
            if (zYFl) {
                if (!TextUtils.isEmpty(str)) {
                    String str2 = str + C14170v8.i.f104244c + key.getName();
                    YFl yFl = (YFl) map.get(str2);
                    if (yFl != null) {
                        yFl.YFl(yFl.YFl() + 1);
                    } else {
                        yFl = new YFl(str2, 1, sb.toString(), key.getName());
                    }
                    map.put(str2, yFl);
                }
                if (!TextUtils.isEmpty(sb.toString())) {
                    Log.e("PoolTaskStatistics", "Thread index = " + i6 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    Log.w("PoolTaskStatistics", sb.toString());
                }
            }
            it = it3;
            i3 = 1;
        }
        if (i5 > AlY) {
            AlY = i5;
        }
        if (zYFl) {
            Log.e("PoolTaskStatistics", "SDK current threads=" + i5 + ", SDK Max threads=" + AlY + ", Application threads = " + size + ", Application max threads = " + f64564wN);
            Iterator it4 = map.entrySet().iterator();
            while (it4.hasNext()) {
                Log.i("PoolTaskStatistics", ((YFl) ((Map.Entry) it4.next()).getValue()).toString());
            }
        }
        interfaceC6114tNNjR.YFl(new com.bytedance.sdk.component.qsH.p126Sg.YFl(i5, AlY, size, f64564wN));
    }

    public static void YFl() {
        try {
            m57414Sg();
        } catch (Throwable unused) {
        }
    }

    private static boolean YFl(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
