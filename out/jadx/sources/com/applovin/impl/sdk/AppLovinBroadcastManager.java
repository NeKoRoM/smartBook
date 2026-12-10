package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public class AppLovinBroadcastManager {

    /* JADX INFO: renamed from: a */
    private static final Map f58083a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final Map f58084b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final ArrayList f58085c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private static final Handler f58086d = new HandlerC4951a(Looper.getMainLooper());

    /* JADX INFO: loaded from: classes10.dex */
    public interface Receiver {
        void onReceive(Intent intent, @Nullable Map<String, Object> map);
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.AppLovinBroadcastManager$a */
    /* JADX INFO: loaded from: classes3.dex */
    class HandlerC4951a extends Handler {
        HandlerC4951a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                AppLovinBroadcastManager.m51578b();
            } else {
                super.handleMessage(message);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.AppLovinBroadcastManager$b */
    private static class C4952b {

        /* JADX INFO: renamed from: a */
        final Intent f58087a;

        /* JADX INFO: renamed from: b */
        final Map f58088b;

        /* JADX INFO: renamed from: c */
        final List f58089c;

        C4952b(Intent intent, Map map, List list) {
            this.f58087a = intent;
            this.f58088b = map;
            this.f58089c = list;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.AppLovinBroadcastManager$c */
    private static class C4953c {

        /* JADX INFO: renamed from: a */
        final IntentFilter f58090a;

        /* JADX INFO: renamed from: b */
        final Receiver f58091b;

        /* JADX INFO: renamed from: c */
        boolean f58092c;

        /* JADX INFO: renamed from: d */
        boolean f58093d;

        C4953c(IntentFilter intentFilter, Receiver receiver) {
            this.f58090a = intentFilter;
            this.f58091b = receiver;
        }
    }

    /* JADX INFO: renamed from: a */
    private static List m51576a(Intent intent) {
        synchronized (f58083a) {
            try {
                String action = intent.getAction();
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                List<C4953c> list = (List) f58084b.get(action);
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = null;
                for (C4953c c4953c : list) {
                    if (!c4953c.f58092c && c4953c.f58090a.match(action, null, scheme, data, categories, "AppLovinBroadcastManager") >= 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(c4953c);
                        c4953c.f58092c = true;
                    }
                }
                if (arrayList == null) {
                    return null;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C4953c) it.next()).f58092c = false;
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m51578b() {
        int size;
        C4952b[] c4952bArr;
        while (true) {
            synchronized (f58083a) {
                try {
                    ArrayList arrayList = f58085c;
                    size = arrayList.size();
                    if (size <= 0) {
                        return;
                    }
                    c4952bArr = new C4952b[size];
                    arrayList.toArray(c4952bArr);
                    arrayList.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i3 = 0; i3 < size; i3++) {
                C4952b c4952b = c4952bArr[i3];
                if (c4952b != null) {
                    for (C4953c c4953c : c4952b.f58089c) {
                        if (c4953c != null && !c4953c.f58093d) {
                            c4953c.f58091b.onReceive(c4952b.f58087a, c4952b.f58088b);
                        }
                    }
                }
            }
        }
    }

    public static void registerReceiver(Receiver receiver, IntentFilter intentFilter) {
        Map map = f58083a;
        synchronized (map) {
            try {
                C4953c c4953c = new C4953c(intentFilter, receiver);
                ArrayList arrayList = (ArrayList) map.get(receiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    map.put(receiver, arrayList);
                }
                arrayList.add(c4953c);
                Iterator<String> itActionsIterator = intentFilter.actionsIterator();
                while (itActionsIterator.hasNext()) {
                    String next = itActionsIterator.next();
                    Map map2 = f58084b;
                    ArrayList arrayList2 = (ArrayList) map2.get(next);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        map2.put(next, arrayList2);
                    }
                    arrayList2.add(c4953c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean sendBroadcast(Intent intent, @Nullable Map<String, Object> map) {
        synchronized (f58083a) {
            try {
                List listM51576a = m51576a(intent);
                if (listM51576a == null) {
                    return false;
                }
                f58085c.add(new C4952b(intent, map, listM51576a));
                Handler handler = f58086d;
                if (!handler.hasMessages(1)) {
                    handler.sendEmptyMessage(1);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void sendBroadcastSync(Intent intent, @Nullable Map<String, Object> map) {
        List<C4953c> listM51576a = m51576a(intent);
        if (listM51576a == null) {
            return;
        }
        for (C4953c c4953c : listM51576a) {
            if (!c4953c.f58093d) {
                c4953c.f58091b.onReceive(intent, map);
            }
        }
    }

    public static void sendBroadcastSyncWithPendingBroadcasts(Intent intent, @Nullable Map<String, Object> map) {
        if (sendBroadcast(intent, map)) {
            m51578b();
        }
    }

    public static boolean sendBroadcastWithAdObject(String str, Object obj) {
        HashMap map = new HashMap(1);
        map.put("ad", obj);
        return sendBroadcast(new Intent(str), map);
    }

    public static void unregisterReceiver(Receiver receiver) {
        Map map = f58083a;
        synchronized (map) {
            try {
                List<C4953c> list = (List) map.remove(receiver);
                if (list == null) {
                    return;
                }
                for (C4953c c4953c : list) {
                    c4953c.f58093d = true;
                    Iterator<String> itActionsIterator = c4953c.f58090a.actionsIterator();
                    while (itActionsIterator.hasNext()) {
                        String next = itActionsIterator.next();
                        List list2 = (List) f58084b.get(next);
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((C4953c) it.next()).f58091b == receiver) {
                                    c4953c.f58093d = true;
                                    it.remove();
                                }
                            }
                            if (list2.size() <= 0) {
                                f58084b.remove(next);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
