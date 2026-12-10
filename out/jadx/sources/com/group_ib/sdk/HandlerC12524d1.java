package com.group_ib.sdk;

import android.content.ContentValues;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.group_ib.sdk.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC12524d1 extends HandlerC12549i1 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f94212f = 0;

    /* JADX INFO: renamed from: c */
    public HandlerThread f94213c;

    /* JADX INFO: renamed from: d */
    public a f94214d;

    /* JADX INFO: renamed from: com.group_ib.sdk.d1$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static class a extends Handler {

        /* JADX INFO: renamed from: a */
        public final MobileSdkService f94215a;

        /* JADX INFO: renamed from: b */
        public String f94216b;

        /* JADX INFO: renamed from: c */
        public int f94217c;

        /* JADX INFO: renamed from: d */
        public boolean f94218d;

        /* JADX INFO: renamed from: e */
        public boolean f94219e;

        /* JADX INFO: renamed from: f */
        public boolean f94220f;

        /* JADX INFO: renamed from: g */
        public final boolean f94221g;

        public a(Looper looper, MobileSdkService mobileSdkService) {
            super(looper);
            this.f94216b = null;
            this.f94217c = 4000;
            this.f94218d = true;
            this.f94219e = false;
            this.f94220f = false;
            this.f94215a = mobileSdkService;
            this.f94221g = C12548i0.m89047d(mobileSdkService);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004e  */
        /* JADX INFO: renamed from: a */
        public final String m89004a() {
            ArrayList<PackageInfo> arrayList;
            String str;
            MobileSdkService mobileSdkService = this.f94215a;
            Set<String> setM89174b = C12610x.m89174b(mobileSdkService);
            PackageManager packageManager = mobileSdkService.getPackageManager();
            if (packageManager != null) {
                char[] cArr = C12548i0.f94288a;
                if (setM89174b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(setM89174b.size());
                    for (String str2 : setM89174b) {
                        try {
                            arrayList.add(packageManager.getPackageInfo(str2, 8));
                        } catch (Exception e3) {
                            C12572n1.m89095i("PackageProvider", "Failed to collect info for package " + str2, e3);
                        }
                    }
                }
            } else {
                arrayList = null;
            }
            char[] cArr2 = C12548i0.f94288a;
            if (arrayList != null && !arrayList.isEmpty()) {
                TreeMap treeMap = new TreeMap();
                for (PackageInfo packageInfo : arrayList) {
                    if (packageInfo.providers != null) {
                        String str3 = packageInfo.packageName;
                        synchronized (C12610x.class) {
                            str = C12610x.f94485g;
                        }
                        if (!str3.equals(str)) {
                            for (ProviderInfo providerInfo : packageInfo.providers) {
                                String str4 = providerInfo.authority;
                                if (str4 != null && str4.endsWith(".gib") && providerInfo.exported) {
                                    treeMap.put(Long.valueOf(packageInfo.firstInstallTime), providerInfo.packageName);
                                    break;
                                }
                            }
                        }
                    }
                }
                Iterator it = treeMap.entrySet().iterator();
                while (it.hasNext()) {
                    String strM89005b = m89005b((String) ((Map.Entry) it.next()).getValue());
                    if (strM89005b != null) {
                        return strM89005b;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final String m89005b(String str) {
            C12572n1.m89100n("GlobalIdProvider", "Calling content provider '" + str + ".gib'");
            String string = null;
            try {
                Cursor cursorQuery = this.f94215a.getContentResolver().query(Uri.parse("content://" + str + ".gib/group_ib"), null, null, null, null);
                if (cursorQuery != null) {
                    int columnIndex = cursorQuery.getColumnIndex("name");
                    if (columnIndex >= 0 && cursorQuery.moveToFirst()) {
                        string = cursorQuery.getString(columnIndex);
                    }
                    cursorQuery.close();
                }
            } catch (Exception e3) {
                C12572n1.m89100n("GlobalIdProvider", "failed to get " + str + " provider global id, " + e3.getMessage());
            }
            return string;
        }

        /* JADX INFO: renamed from: c */
        public final void m89006c() {
            if (this.f94218d) {
                sendEmptyMessageDelayed(C13781a.f101803n, this.f94217c);
                int i3 = this.f94217c << 1;
                this.f94217c = i3;
                if (i3 > 60000) {
                    this.f94217c = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m89007d(String str) {
            String str2;
            this.f94215a.m88975y(str);
            synchronized (C12610x.class) {
                str2 = C12610x.f94485g;
            }
            if (str2 != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", "1");
                    contentValues.put("name", str);
                    this.f94215a.getContentResolver().insert(Uri.parse("content://" + str2 + ".gib/group_ib"), contentValues);
                } catch (Exception e3) {
                    C12572n1.m89095i("GlobalIdProvider", "Update Global Id failed", e3);
                }
            }
            getLooper().quit();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            HttpsURLConnection httpsURLConnection;
            String str;
            int i3 = message.what;
            if (i3 == 4) {
                this.f94217c = 4000;
            } else {
                if (i3 != 16) {
                    if (i3 == 32) {
                        this.f94218d = false;
                        return;
                    }
                    if (i3 == 1024) {
                        synchronized (C12610x.class) {
                            str = C12610x.f94485g;
                        }
                        String strM89005b = str != null ? m89005b(str) : null;
                        this.f94216b = strM89005b;
                        if (strM89005b == null) {
                            this.f94216b = m89004a();
                        }
                    } else if (i3 != 2048) {
                        return;
                    }
                }
                this.f94218d = true;
                this.f94217c = 4000;
            }
            if (this.f94218d) {
                String str2 = this.f94216b;
                URL url = C12610x.f94497s;
                if (url == null) {
                    URL url2 = C12610x.f94480b;
                    String string = url2 != null ? url2.toString() : null;
                    if (string != null) {
                        try {
                            URL url3 = new URL(string.concat("/id.html"));
                            try {
                                C12610x.f94497s = url3;
                                url = url3;
                            } catch (Exception unused) {
                                url = url3;
                                C12572n1.m89094h("SharedSettings", "failed to get Global ID URL");
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                try {
                    httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
                    C12591s0.m89143a(httpsURLConnection, this.f94221g);
                    httpsURLConnection.setRequestMethod(C13293am.f99294a);
                    httpsURLConnection.setRequestProperty("Content-length", "0");
                    httpsURLConnection.setUseCaches(false);
                    httpsURLConnection.setAllowUserInteraction(false);
                    httpsURLConnection.setConnectTimeout(20000);
                    httpsURLConnection.setReadTimeout(20000);
                    if (str2 != null) {
                        httpsURLConnection.setRequestProperty("Cookie", "gcfids=".concat(str2));
                    }
                    httpsURLConnection.connect();
                } catch (Exception e3) {
                    if (this.f94219e) {
                        C12572n1.m89094h("GlobalIdProvider", "Failed to connect to " + url + ": " + e3.getMessage());
                    } else {
                        C12572n1.m89095i("GlobalIdProvider", "Failed to connect to " + url, e3);
                        this.f94219e = true;
                    }
                    m89006c();
                    httpsURLConnection = null;
                }
                try {
                    if (httpsURLConnection != null) {
                        try {
                            String str3 = C12610x.f94479a;
                            C12591s0.m89144b(httpsURLConnection);
                            int responseCode = httpsURLConnection.getResponseCode();
                            if (responseCode == 200) {
                                Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
                                List<String> list = headerFields != null ? headerFields.get("Set-Cookie") : null;
                                if (list != null) {
                                    Iterator<String> it = list.iterator();
                                    while (it.hasNext()) {
                                        for (String str4 : it.next().split(Word.TAGS_SPLITTER)) {
                                            String[] strArrSplit = str4.split(C14170v8.i.f104242b, 2);
                                            if (strArrSplit.length == 2 && strArrSplit[0].trim().equals("gcfids")) {
                                                String strTrim = strArrSplit[1].trim();
                                                C12572n1.m89100n("GlobalIdProvider", "Global Id refreshed: " + strTrim);
                                                m89007d(strTrim);
                                                break;
                                            }
                                        }
                                    }
                                }
                                httpsURLConnection.getInputStream().close();
                            } else if (responseCode < 500 || responseCode > 505) {
                                C12572n1.m89100n("GlobalIdProvider", "Server response code for " + url + ": " + responseCode + ", skip update Global Id");
                                try {
                                    InputStream errorStream = httpsURLConnection.getErrorStream();
                                    if (errorStream != null) {
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream), 256);
                                        while (bufferedReader.readLine() != null) {
                                        }
                                        bufferedReader.close();
                                    }
                                } catch (IOException e4) {
                                    C12572n1.m89094h("ConnectionHelper", "failed to read error from " + httpsURLConnection.getURL() + ": " + e4.getMessage());
                                }
                                this.f94215a.m88975y(null);
                                getLooper().quit();
                            } else {
                                C12572n1.m89100n("GlobalIdProvider", "Server response code for " + url + ": " + responseCode + ", retry later");
                                try {
                                    InputStream errorStream2 = httpsURLConnection.getErrorStream();
                                    if (errorStream2 != null) {
                                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream2), 256);
                                        while (bufferedReader2.readLine() != null) {
                                        }
                                        bufferedReader2.close();
                                    }
                                } catch (IOException e5) {
                                    C12572n1.m89094h("ConnectionHelper", "failed to read error from " + httpsURLConnection.getURL() + ": " + e5.getMessage());
                                }
                                m89006c();
                            }
                        } catch (Exception e6) {
                            if (this.f94220f) {
                                C12572n1.m89094h("GlobalIdProvider", "Failed to get Global Id from " + url + ": " + e6.getMessage());
                            } else {
                                C12572n1.m89095i("GlobalIdProvider", "Failed to get Global Id from " + url, e6);
                                this.f94220f = true;
                            }
                            m89006c();
                        }
                        httpsURLConnection.disconnect();
                    }
                } catch (Throwable th) {
                    httpsURLConnection.disconnect();
                    throw th;
                }
            }
        }
    }

    public HandlerC12524d1(MobileSdkService mobileSdkService) {
        super(mobileSdkService.m88968P(), mobileSdkService);
        this.f94213c = null;
        this.f94214d = null;
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        a aVar = this.f94214d;
        if (aVar != null) {
            if (i3 == 4 || i3 == 16 || i3 == 32) {
                aVar.sendEmptyMessage(i3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[Catch: all -> 0x0016, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000d, B:9:0x0011, B:15:0x001b, B:16:0x0024, B:19:0x0029, B:21:0x0032, B:22:0x0053, B:24:0x0058, B:26:0x005c), top: B:32:0x0001 }] */
    @Override // android.os.Handler
    public final synchronized void handleMessage(Message message) {
        HandlerThread handlerThread;
        if (message.what == 1) {
            URL url = C12610x.f94497s;
            if (url == null) {
                URL url2 = C12610x.f94480b;
                String string = url2 != null ? url2.toString() : null;
                if (string != null) {
                    try {
                        URL url3 = new URL(string.concat("/id.html"));
                        try {
                            C12610x.f94497s = url3;
                            url = url3;
                        } catch (Exception unused) {
                            url = url3;
                            C12572n1.m89094h("SharedSettings", "failed to get Global ID URL");
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            if (url != null) {
                HandlerThread handlerThread2 = new HandlerThread("GIBSDK Global Id thread");
                this.f94213c = handlerThread2;
                handlerThread2.start();
                a aVar = new a(this.f94213c.getLooper(), this.f94289b);
                this.f94214d = aVar;
                aVar.sendEmptyMessage(1024);
            } else if (message.what == 2) {
                handlerThread.quit();
                this.f94213c = null;
                this.f94214d = null;
            }
        } else if (message.what == 2 && (handlerThread = this.f94213c) != null) {
            handlerThread.quit();
            this.f94213c = null;
            this.f94214d = null;
        }
    }
}
