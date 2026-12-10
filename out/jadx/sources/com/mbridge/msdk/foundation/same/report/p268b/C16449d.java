package com.mbridge.msdk.foundation.same.report.p268b;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Log;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.report.C16463f;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.b.d */
/* JADX INFO: loaded from: classes8.dex */
public class C16449d implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b */
    private static volatile C16449d f123337b;

    /* JADX INFO: renamed from: a */
    Handler f123338a = new Handler() { // from class: com.mbridge.msdk.foundation.same.report.b.d.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Context context;
            HashMap map;
            super.handleMessage(message);
            if (message.what == 101 && (context = (Context) C16449d.this.f123339c.get()) != null) {
                Object obj = message.obj;
                if (!(obj instanceof HashMap) || (map = (HashMap) obj) == null) {
                    return;
                }
                new C16465h(context).m112808a((String) map.get("crashinfo"), (File) map.get(C14170v8.h.f104164b));
            }
        }
    };

    /* JADX INFO: renamed from: c */
    private final WeakReference<Context> f123339c;

    /* JADX INFO: renamed from: d */
    private Throwable f123340d;

    /* JADX INFO: renamed from: e */
    private Thread.UncaughtExceptionHandler f123341e;

    private C16449d(Context context) {
        this.f123339c = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: a */
    public static C16449d m112653a(Context context) {
        if (f123337b == null) {
            synchronized (C16449d.class) {
                try {
                    if (f123337b == null) {
                        f123337b = new C16449d(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f123337b;
    }

    /* JADX INFO: renamed from: a */
    public static String m112654a() {
        try {
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            String strM111282V = c16180gM111490b.m111282V();
            return TextUtils.isEmpty(strM111282V) ? "<mvpackage>mbridge</mvpackage>" : strM111282V;
        } catch (Exception unused) {
            return "<mvpackage>mbridge</mvpackage>";
        }
    }

    /* JADX INFO: renamed from: a */
    private String m112655a(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.toString() + "\n");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m112656a(Throwable th, String str) {
        try {
            JSONObject jSONObjectM112666b = m112666b(str);
            if (jSONObjectM112666b == null) {
                return "";
            }
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            jSONObjectM112666b.put("crashinfo", stringWriter.toString());
            String string = jSONObjectM112666b.toString();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=2000052");
            stringBuffer.append(C14170v8.i.f104244c);
            stringBuffer.append("crash_first_index_from_mtg=");
            stringBuffer.append(C16448c.m112648b(th.getStackTrace()));
            stringBuffer.append("&exception=" + string);
            return stringBuffer.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m112658a(String str) {
        try {
            List<String> listM112659a = m112659a(str, "<mvpackage>(.*?)</mvpackage>");
            return listM112659a == null ? new ArrayList() : listM112659a;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m112659a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = Pattern.compile(str2).matcher(str);
            while (matcher.find()) {
                arrayList.add(matcher.group(1));
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m112660a(String str, String str2, Throwable th, Thread thread) {
        if (!str.contains(str2)) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f123341e;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
                return;
            }
            return;
        }
        HashMap<String, Object> mapM112664c = m112664c();
        if (mapM112664c == null || mapM112664c.get(C14170v8.h.f104164b) == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        HashMap map = new HashMap();
        map.put("crashinfo", m112656a(th, (String) mapM112664c.get("time")));
        map.put(C14170v8.h.f104164b, mapM112664c.get(C14170v8.h.f104164b));
        messageObtain.obj = map;
        messageObtain.what = 101;
        this.f123338a.sendMessage(messageObtain);
        m112661a(thread, th);
    }

    /* JADX INFO: renamed from: a */
    private void m112661a(Thread thread, Throwable th) {
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
        Process.killProcess(Process.myPid());
    }

    /* JADX INFO: renamed from: b */
    private static String m112662b(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e3) {
            Log.e("", e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    private String m112663c(Context context) {
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private HashMap<String, Object> m112664c() {
        HashMap<String, Object> map = new HashMap<>();
        if (this.f123340d == null) {
            return null;
        }
        String strM112503a = C16401e.m112503a(EnumC16399c.MBRIDGE_CRASH_INFO);
        File file = new File(strM112503a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str = new SimpleDateFormat(Word.DATE_YYYY_MM_DD_HH_MM_SS).format(new Date(System.currentTimeMillis()));
        File file2 = new File(strM112503a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + "sdkcrash" + str + ".txt");
        try {
            PrintWriter printWriter = new PrintWriter(new BufferedWriter(new FileWriter(file2)));
            printWriter.println(m112656a(this.f123340d, str));
            printWriter.println("====");
            this.f123340d.printStackTrace(printWriter);
            printWriter.close();
            map.put(C14170v8.h.f104164b, file2);
            map.put("time", str);
            return map;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private int m112665d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m112666b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context context = this.f123339c.get();
        if (context == null) {
            return null;
        }
        float fMaxMemory = (float) ((Runtime.getRuntime().maxMemory() * 1.0d) / 1048576.0d);
        float f3 = (float) ((Runtime.getRuntime().totalMemory() * 1.0d) / 1048576.0d);
        float fFreeMemory = (float) ((Runtime.getRuntime().freeMemory() * 1.0d) / 1048576.0d);
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        long usableSpace = externalStorageDirectory.getUsableSpace();
        long totalSpace = externalStorageDirectory.getTotalSpace();
        String fileSize = Formatter.formatFileSize(context, usableSpace);
        String fileSize2 = Formatter.formatFileSize(context, totalSpace);
        jSONObject.put("max_memory", String.valueOf(fMaxMemory));
        jSONObject.put("memoryby_app", String.valueOf(f3));
        jSONObject.put("remaining_memory", fFreeMemory);
        jSONObject.put("sdcard_remainder", fileSize);
        jSONObject.put("totalspacestr", fileSize2);
        jSONObject.put("crashtime", str);
        String strM111880a = C16303a.m111877a().m111880a(MBridgeConstans.SDK_APP_ID);
        if (!TextUtils.isEmpty(strM111880a)) {
            jSONObject.put("appid", strM111880a);
        }
        try {
            jSONObject.put("osversion", Build.VERSION.SDK_INT);
            jSONObject.put("appversioncode", m112665d(context));
            jSONObject.put("appversionname", m112662b(context));
            jSONObject.put("appname", m112663c(context));
        } catch (Exception unused) {
            jSONObject.put("osversion", 0);
            jSONObject.put("appversioncode", "-1");
            jSONObject.put("appversionname", "-1");
            jSONObject.put("appname", "");
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public final void m112667b() {
        this.f123341e = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C16463f.m112791a().m112793b();
        try {
            this.f123340d = th;
            String strM112654a = m112654a();
            List<String> listM112658a = m112658a(strM112654a);
            if (listM112658a.size() <= 0) {
                m112660a(m112655a(th), strM112654a, th, thread);
                return;
            }
            for (int i3 = 0; i3 < listM112658a.size(); i3++) {
                m112660a(m112655a(th), listM112658a.get(i3), th, thread);
            }
        } catch (Exception e3) {
            m112661a(thread, th);
            e3.printStackTrace();
        }
    }
}
