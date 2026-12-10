package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class NotificationManagerCompat {

    /* JADX INFO: renamed from: d */
    private static String f35316d;

    /* JADX INFO: renamed from: a */
    private final Context f35319a;

    /* JADX INFO: renamed from: b */
    private final NotificationManager f35320b;

    /* JADX INFO: renamed from: c */
    private static final Object f35315c = new Object();

    /* JADX INFO: renamed from: e */
    private static Set f35317e = new HashSet();

    /* JADX INFO: renamed from: f */
    private static final Object f35318f = new Object();

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static List<StatusBarNotification> m26776a(NotificationManager notificationManager) {
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            return activeNotifications == null ? new ArrayList() : Arrays.asList(activeNotifications);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m26777b(NotificationManager notificationManager) {
            return notificationManager.getCurrentInterruptionFilter();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26778a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m26779b(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26780a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m26781b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m26782c(NotificationManager notificationManager, List<NotificationChannelGroup> list) {
            notificationManager.createNotificationChannelGroups(list);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m26783d(NotificationManager notificationManager, List<NotificationChannel> list) {
            notificationManager.createNotificationChannels(list);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m26784e(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m26785f(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static String m26786g(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static String m26787h(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static NotificationChannel m26788i(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        static List<NotificationChannelGroup> m26789j(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        static List<NotificationChannel> m26790k(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static NotificationChannelGroup m26791a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    @RequiresApi
    static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static NotificationChannel m26792a(NotificationManager notificationManager, String str, String str2) {
            return notificationManager.getNotificationChannel(str, str2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static String m26793b(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26794a(NotificationManager notificationManager) {
            return notificationManager.canUseFullScreenIntent();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class CancelTask implements Task {

        /* JADX INFO: renamed from: a */
        final String f35321a;

        /* JADX INFO: renamed from: b */
        final int f35322b;

        /* JADX INFO: renamed from: c */
        final String f35323c;

        /* JADX INFO: renamed from: d */
        final boolean f35324d;

        @Override // androidx.core.app.NotificationManagerCompat.Task
        /* JADX INFO: renamed from: a */
        public void mo26795a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.f35324d) {
                iNotificationSideChannel.cancelAll(this.f35321a);
            } else {
                iNotificationSideChannel.cancel(this.f35321a, this.f35322b, this.f35323c);
            }
        }

        public String toString() {
            return "CancelTask[packageName:" + this.f35321a + ", id:" + this.f35322b + ", tag:" + this.f35323c + ", all:" + this.f35324d + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface InterruptionFilter {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class NotificationWithIdAndTag {
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class NotifyTask implements Task {

        /* JADX INFO: renamed from: a */
        final String f35325a;

        /* JADX INFO: renamed from: b */
        final int f35326b;

        /* JADX INFO: renamed from: c */
        final String f35327c;

        /* JADX INFO: renamed from: d */
        final Notification f35328d;

        @Override // androidx.core.app.NotificationManagerCompat.Task
        /* JADX INFO: renamed from: a */
        public void mo26795a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f35325a, this.f35326b, this.f35327c, this.f35328d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f35325a + ", id:" + this.f35326b + ", tag:" + this.f35327c + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class ServiceConnectedEvent {

        /* JADX INFO: renamed from: a */
        final ComponentName f35329a;

        /* JADX INFO: renamed from: b */
        final IBinder f35330b;

        ServiceConnectedEvent(ComponentName componentName, IBinder iBinder) {
            this.f35329a = componentName;
            this.f35330b = iBinder;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class SideChannelManager implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: b */
        private final Context f35331b;

        /* JADX INFO: renamed from: c */
        private final Handler f35332c;

        /* JADX INFO: renamed from: d */
        private final Map f35333d;

        /* JADX INFO: renamed from: f */
        private Set f35334f;

        /* JADX INFO: loaded from: classes4.dex */
        private static class ListenerRecord {

            /* JADX INFO: renamed from: a */
            final ComponentName f35335a;

            /* JADX INFO: renamed from: c */
            INotificationSideChannel f35337c;

            /* JADX INFO: renamed from: b */
            boolean f35336b = false;

            /* JADX INFO: renamed from: d */
            ArrayDeque f35338d = new ArrayDeque();

            /* JADX INFO: renamed from: e */
            int f35339e = 0;

            ListenerRecord(ComponentName componentName) {
                this.f35335a = componentName;
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m26796a(ListenerRecord listenerRecord) {
            if (listenerRecord.f35336b) {
                return true;
            }
            boolean zBindService = this.f35331b.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(listenerRecord.f35335a), this, 33);
            listenerRecord.f35336b = zBindService;
            if (zBindService) {
                listenerRecord.f35339e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + listenerRecord.f35335a);
                this.f35331b.unbindService(this);
            }
            return listenerRecord.f35336b;
        }

        /* JADX INFO: renamed from: b */
        private void m26797b(ListenerRecord listenerRecord) {
            if (listenerRecord.f35336b) {
                this.f35331b.unbindService(this);
                listenerRecord.f35336b = false;
            }
            listenerRecord.f35337c = null;
        }

        /* JADX INFO: renamed from: c */
        private void m26798c(Task task) {
            m26804i();
            for (ListenerRecord listenerRecord : this.f35333d.values()) {
                listenerRecord.f35338d.add(task);
                m26802g(listenerRecord);
            }
        }

        /* JADX INFO: renamed from: d */
        private void m26799d(ComponentName componentName) {
            ListenerRecord listenerRecord = (ListenerRecord) this.f35333d.get(componentName);
            if (listenerRecord != null) {
                m26802g(listenerRecord);
            }
        }

        /* JADX INFO: renamed from: e */
        private void m26800e(ComponentName componentName, IBinder iBinder) {
            ListenerRecord listenerRecord = (ListenerRecord) this.f35333d.get(componentName);
            if (listenerRecord != null) {
                listenerRecord.f35337c = INotificationSideChannel.Stub.asInterface(iBinder);
                listenerRecord.f35339e = 0;
                m26802g(listenerRecord);
            }
        }

        /* JADX INFO: renamed from: f */
        private void m26801f(ComponentName componentName) {
            ListenerRecord listenerRecord = (ListenerRecord) this.f35333d.get(componentName);
            if (listenerRecord != null) {
                m26797b(listenerRecord);
            }
        }

        /* JADX INFO: renamed from: g */
        private void m26802g(ListenerRecord listenerRecord) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + listenerRecord.f35335a + ", " + listenerRecord.f35338d.size() + " queued tasks");
            }
            if (listenerRecord.f35338d.isEmpty()) {
                return;
            }
            if (!m26796a(listenerRecord) || listenerRecord.f35337c == null) {
                m26803h(listenerRecord);
                return;
            }
            while (true) {
                Task task = (Task) listenerRecord.f35338d.peek();
                if (task == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + task);
                    }
                    task.mo26795a(listenerRecord.f35337c);
                    listenerRecord.f35338d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + listenerRecord.f35335a);
                    }
                } catch (RemoteException e3) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + listenerRecord.f35335a, e3);
                }
            }
            if (listenerRecord.f35338d.isEmpty()) {
                return;
            }
            m26803h(listenerRecord);
        }

        /* JADX INFO: renamed from: h */
        private void m26803h(ListenerRecord listenerRecord) {
            if (this.f35332c.hasMessages(3, listenerRecord.f35335a)) {
                return;
            }
            int i3 = listenerRecord.f35339e;
            int i4 = i3 + 1;
            listenerRecord.f35339e = i4;
            if (i4 <= 6) {
                int i5 = (1 << i3) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i5 + " ms");
                }
                this.f35332c.sendMessageDelayed(this.f35332c.obtainMessage(3, listenerRecord.f35335a), i5);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + listenerRecord.f35338d.size() + " tasks to " + listenerRecord.f35335a + " after " + listenerRecord.f35339e + " retries");
            listenerRecord.f35338d.clear();
        }

        /* JADX INFO: renamed from: i */
        private void m26804i() {
            Set setM26772e = NotificationManagerCompat.m26772e(this.f35331b);
            if (setM26772e.equals(this.f35334f)) {
                return;
            }
            this.f35334f = setM26772e;
            List<ResolveInfo> listQueryIntentServices = this.f35331b.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setM26772e.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f35333d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f35333d.put(componentName2, new ListenerRecord(componentName2));
                }
            }
            Iterator it = this.f35333d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    m26797b((ListenerRecord) entry.getValue());
                    it.remove();
                }
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                m26798c((Task) message.obj);
                return true;
            }
            if (i3 == 1) {
                ServiceConnectedEvent serviceConnectedEvent = (ServiceConnectedEvent) message.obj;
                m26800e(serviceConnectedEvent.f35329a, serviceConnectedEvent.f35330b);
                return true;
            }
            if (i3 == 2) {
                m26801f((ComponentName) message.obj);
                return true;
            }
            if (i3 != 3) {
                return false;
            }
            m26799d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f35332c.obtainMessage(1, new ServiceConnectedEvent(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f35332c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private interface Task {
        /* JADX INFO: renamed from: a */
        void mo26795a(INotificationSideChannel iNotificationSideChannel);
    }

    private NotificationManagerCompat(Context context) {
        this.f35319a = context;
        this.f35320b = (NotificationManager) context.getSystemService("notification");
    }

    /* JADX INFO: renamed from: d */
    public static NotificationManagerCompat m26771d(Context context) {
        return new NotificationManagerCompat(context);
    }

    /* JADX INFO: renamed from: e */
    public static Set m26772e(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f35315c) {
            if (string != null) {
                try {
                    if (!string.equals(f35316d)) {
                        String[] strArrSplit = string.split(StringUtils.PROCESS_POSTFIX_DELIMITER, -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f35317e = hashSet;
                        f35316d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f35317e;
        }
        return set;
    }

    /* JADX INFO: renamed from: a */
    public boolean m26773a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return Api24Impl.m26778a(this.f35320b);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f35319a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f35319a.getApplicationInfo();
        String packageName = this.f35319a.getApplicationContext().getPackageName();
        int i3 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i3), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m26774b(int i3) {
        m26775c(null, i3);
    }

    /* JADX INFO: renamed from: c */
    public void m26775c(String str, int i3) {
        this.f35320b.cancel(str, i3);
    }
}
