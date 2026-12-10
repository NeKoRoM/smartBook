package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.core.util.Pair;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* JADX INFO: renamed from: j */
    static final boolean f38625j = Log.isLoggable("MBServiceCompat", 3);

    /* JADX INFO: renamed from: b */
    private MediaBrowserServiceImpl f38626b;

    /* JADX INFO: renamed from: c */
    final ConnectionRecord f38627c;

    /* JADX INFO: renamed from: d */
    final ArrayList f38628d;

    /* JADX INFO: renamed from: f */
    final ArrayMap f38629f;

    /* JADX INFO: renamed from: g */
    ConnectionRecord f38630g;

    /* JADX INFO: renamed from: h */
    final ServiceHandler f38631h;

    /* JADX INFO: renamed from: i */
    MediaSessionCompat.Token f38632i;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class BrowserRoot {

        /* JADX INFO: renamed from: a */
        private final String f38644a;

        /* JADX INFO: renamed from: b */
        private final Bundle f38645b;

        public BrowserRoot(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.f38644a = str;
            this.f38645b = bundle;
        }

        /* JADX INFO: renamed from: c */
        public Bundle m31668c() {
            return this.f38645b;
        }

        /* JADX INFO: renamed from: d */
        public String m31669d() {
            return this.f38644a;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class ConnectionRecord implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a */
        public final String f38646a;

        /* JADX INFO: renamed from: b */
        public final int f38647b;

        /* JADX INFO: renamed from: c */
        public final int f38648c;

        /* JADX INFO: renamed from: d */
        public final MediaSessionManager.RemoteUserInfo f38649d;

        /* JADX INFO: renamed from: e */
        public final Bundle f38650e;

        /* JADX INFO: renamed from: f */
        public final ServiceCallbacks f38651f;

        /* JADX INFO: renamed from: g */
        public final HashMap f38652g = new HashMap();

        /* JADX INFO: renamed from: h */
        public BrowserRoot f38653h;

        ConnectionRecord(String str, int i3, int i4, Bundle bundle, ServiceCallbacks serviceCallbacks) {
            this.f38646a = str;
            this.f38647b = i3;
            this.f38648c = i4;
            this.f38649d = new MediaSessionManager.RemoteUserInfo(str, i3, i4);
            this.f38650e = bundle;
            this.f38651f = serviceCallbacks;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f38631h.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ConnectionRecord.1
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = ConnectionRecord.this;
                    MediaBrowserServiceCompat.this.f38629f.remove(connectionRecord.f38651f.asBinder());
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    interface MediaBrowserServiceImpl {
        IBinder onBind(Intent intent);

        void onCreate();
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    class MediaBrowserServiceImplApi21 implements MediaBrowserServiceImpl {

        /* JADX INFO: renamed from: a */
        final List f38656a = new ArrayList();

        /* JADX INFO: renamed from: b */
        MediaBrowserService f38657b;

        /* JADX INFO: renamed from: c */
        Messenger f38658c;

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1 */
        /* JADX INFO: loaded from: classes4.dex */
        class RunnableC24071 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ MediaSessionCompat.Token f38660b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ MediaBrowserServiceImplApi21 f38661c;

            @Override // java.lang.Runnable
            public void run() {
                this.f38661c.m31673d(this.f38660b);
            }
        }

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3 */
        /* JADX INFO: loaded from: classes.dex */
        class RunnableC24093 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f38664b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Bundle f38665c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ MediaBrowserServiceImplApi21 f38666d;

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaBrowserServiceCompat.this.f38629f.keySet().iterator();
                while (it.hasNext()) {
                    this.f38666d.m31670a((ConnectionRecord) MediaBrowserServiceCompat.this.f38629f.get((IBinder) it.next()), this.f38664b, this.f38665c);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$4 */
        /* JADX INFO: loaded from: classes4.dex */
        class RunnableC24104 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ MediaSessionManager.RemoteUserInfo f38667b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ String f38668c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ Bundle f38669d;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ MediaBrowserServiceImplApi21 f38670f;

            @Override // java.lang.Runnable
            public void run() {
                for (int i3 = 0; i3 < MediaBrowserServiceCompat.this.f38629f.getSize(); i3++) {
                    ConnectionRecord connectionRecord = (ConnectionRecord) MediaBrowserServiceCompat.this.f38629f.m2633k(i3);
                    if (connectionRecord.f38649d.equals(this.f38667b)) {
                        this.f38670f.m31670a(connectionRecord, this.f38668c, this.f38669d);
                    }
                }
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @RequiresApi
        class MediaBrowserServiceApi21 extends MediaBrowserService {
            MediaBrowserServiceApi21(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i3, Bundle bundle) {
                MediaSessionCompat.ensureClassLoader(bundle);
                BrowserRoot browserRootM31671b = MediaBrowserServiceImplApi21.this.m31671b(str, i3, bundle == null ? null : new Bundle(bundle));
                if (browserRootM31671b == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(browserRootM31671b.f38644a, browserRootM31671b.f38645b);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result result) {
                MediaBrowserServiceImplApi21.this.m31672c(str, new ResultWrapper(result));
            }
        }

        MediaBrowserServiceImplApi21() {
        }

        /* JADX INFO: renamed from: a */
        void m31670a(ConnectionRecord connectionRecord, String str, Bundle bundle) {
            List<Pair> list = (List) connectionRecord.f38652g.get(str);
            if (list != null) {
                for (Pair pair : list) {
                    if (MediaBrowserCompatUtils.m31643b(bundle, (Bundle) pair.f35870b)) {
                        MediaBrowserServiceCompat.this.m31656m(str, connectionRecord, (Bundle) pair.f35870b, bundle);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public BrowserRoot m31671b(String str, int i3, Bundle bundle) {
            Bundle bundleM31668c;
            int i4;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundleM31668c = null;
                i4 = -1;
            } else {
                bundle.remove("extra_client_version");
                this.f38658c = new Messenger(MediaBrowserServiceCompat.this.f38631h);
                bundleM31668c = new Bundle();
                bundleM31668c.putInt("extra_service_version", 2);
                BundleCompat.m26415b(bundleM31668c, "extra_messenger", this.f38658c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.f38632i;
                if (token != null) {
                    IMediaSession extraBinder = token.getExtraBinder();
                    BundleCompat.m26415b(bundleM31668c, "extra_session_binder", extraBinder == null ? null : extraBinder.asBinder());
                } else {
                    this.f38656a.add(bundleM31668c);
                }
                int i5 = bundle.getInt("extra_calling_pid", -1);
                bundle.remove("extra_calling_pid");
                i4 = i5;
            }
            ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.new ConnectionRecord(str, i4, i3, bundle, null);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f38630g = connectionRecord;
            BrowserRoot browserRootM31648e = mediaBrowserServiceCompat.m31648e(str, i3, bundle);
            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat2.f38630g = null;
            if (browserRootM31648e == null) {
                return null;
            }
            if (this.f38658c != null) {
                mediaBrowserServiceCompat2.f38628d.add(connectionRecord);
            }
            if (bundleM31668c == null) {
                bundleM31668c = browserRootM31648e.m31668c();
            } else if (browserRootM31648e.m31668c() != null) {
                bundleM31668c.putAll(browserRootM31648e.m31668c());
            }
            return new BrowserRoot(browserRootM31648e.m31669d(), bundleM31668c);
        }

        /* JADX INFO: renamed from: c */
        public void m31672c(String str, final ResultWrapper resultWrapper) {
            Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.2
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
                public void mo31660d(List list) {
                    ArrayList arrayList;
                    if (list != null) {
                        arrayList = new ArrayList(list.size());
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            MediaBrowserCompat.MediaItem mediaItem = (MediaBrowserCompat.MediaItem) it.next();
                            Parcel parcelObtain = Parcel.obtain();
                            mediaItem.writeToParcel(parcelObtain, 0);
                            arrayList.add(parcelObtain);
                        }
                    } else {
                        arrayList = null;
                    }
                    resultWrapper.m31686b(arrayList);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f38630g = mediaBrowserServiceCompat.f38627c;
            mediaBrowserServiceCompat.m31649f(str, result);
            MediaBrowserServiceCompat.this.f38630g = null;
        }

        /* JADX INFO: renamed from: d */
        void m31673d(MediaSessionCompat.Token token) {
            if (!this.f38656a.isEmpty()) {
                IMediaSession extraBinder = token.getExtraBinder();
                if (extraBinder != null) {
                    Iterator it = this.f38656a.iterator();
                    while (it.hasNext()) {
                        BundleCompat.m26415b((Bundle) it.next(), "extra_session_binder", extraBinder.asBinder());
                    }
                }
                this.f38656a.clear();
            }
            this.f38657b.setSessionToken((MediaSession.Token) token.getToken());
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public IBinder onBind(Intent intent) {
            return this.f38657b.onBind(intent);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            MediaBrowserServiceApi21 mediaBrowserServiceApi21 = new MediaBrowserServiceApi21(MediaBrowserServiceCompat.this);
            this.f38657b = mediaBrowserServiceApi21;
            mediaBrowserServiceApi21.onCreate();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    class MediaBrowserServiceImplApi23 extends MediaBrowserServiceImplApi21 {

        /* JADX INFO: loaded from: classes12.dex */
        class MediaBrowserServiceApi23 extends MediaBrowserServiceImplApi21.MediaBrowserServiceApi21 {
            MediaBrowserServiceApi23(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result result) {
                MediaBrowserServiceImplApi23.this.m31675e(str, new ResultWrapper(result));
            }
        }

        MediaBrowserServiceImplApi23() {
            super();
        }

        /* JADX INFO: renamed from: e */
        public void m31675e(String str, final ResultWrapper resultWrapper) {
            Result<MediaBrowserCompat.MediaItem> result = new Result<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
                public void mo31660d(MediaBrowserCompat.MediaItem mediaItem) {
                    if (mediaItem == null) {
                        resultWrapper.m31686b(null);
                        return;
                    }
                    Parcel parcelObtain = Parcel.obtain();
                    mediaItem.writeToParcel(parcelObtain, 0);
                    resultWrapper.m31686b(parcelObtain);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f38630g = mediaBrowserServiceCompat.f38627c;
            mediaBrowserServiceCompat.m31651h(str, result);
            MediaBrowserServiceCompat.this.f38630g = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            MediaBrowserServiceApi23 mediaBrowserServiceApi23 = new MediaBrowserServiceApi23(MediaBrowserServiceCompat.this);
            this.f38657b = mediaBrowserServiceApi23;
            mediaBrowserServiceApi23.onCreate();
        }
    }

    @RequiresApi
    class MediaBrowserServiceImplApi26 extends MediaBrowserServiceImplApi23 {

        /* JADX INFO: loaded from: classes.dex */
        class MediaBrowserServiceApi26 extends MediaBrowserServiceImplApi23.MediaBrowserServiceApi23 {
            MediaBrowserServiceApi26(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
                MediaSessionCompat.ensureClassLoader(bundle);
                MediaBrowserServiceImplApi26 mediaBrowserServiceImplApi26 = MediaBrowserServiceImplApi26.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.f38630g = mediaBrowserServiceCompat.f38627c;
                mediaBrowserServiceImplApi26.m31677f(str, new ResultWrapper(result), bundle);
                MediaBrowserServiceCompat.this.f38630g = null;
            }
        }

        MediaBrowserServiceImplApi26() {
            super();
        }

        /* JADX INFO: renamed from: f */
        public void m31677f(String str, final ResultWrapper resultWrapper, final Bundle bundle) {
            Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi26.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
                public void mo31660d(List list) {
                    if (list == null) {
                        resultWrapper.m31686b(null);
                        return;
                    }
                    if ((m31680a() & 1) != 0) {
                        list = MediaBrowserServiceCompat.this.m31645b(list, bundle);
                    }
                    ArrayList arrayList = new ArrayList(list.size());
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                    resultWrapper.m31686b(arrayList);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f38630g = mediaBrowserServiceCompat.f38627c;
            mediaBrowserServiceCompat.m31650g(str, result, bundle);
            MediaBrowserServiceCompat.this.f38630g = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            MediaBrowserServiceApi26 mediaBrowserServiceApi26 = new MediaBrowserServiceApi26(MediaBrowserServiceCompat.this);
            this.f38657b = mediaBrowserServiceApi26;
            mediaBrowserServiceApi26.onCreate();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    class MediaBrowserServiceImplApi28 extends MediaBrowserServiceImplApi26 {
        MediaBrowserServiceImplApi28() {
            super();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    class MediaBrowserServiceImplBase implements MediaBrowserServiceImpl {

        /* JADX INFO: renamed from: a */
        private Messenger f38682a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MediaBrowserServiceCompat f38683b;

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1 */
        /* JADX INFO: loaded from: classes8.dex */
        class RunnableC24131 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ MediaSessionCompat.Token f38684b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ MediaBrowserServiceImplBase f38685c;

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = this.f38685c.f38683b.f38629f.values().iterator();
                while (it.hasNext()) {
                    ConnectionRecord connectionRecord = (ConnectionRecord) it.next();
                    try {
                        connectionRecord.f38651f.mo31698c(connectionRecord.f38653h.m31669d(), this.f38684b, connectionRecord.f38653h.m31668c());
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "Connection for " + connectionRecord.f38646a + " is no longer valid.");
                        it.remove();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$2 */
        /* JADX INFO: loaded from: classes10.dex */
        class RunnableC24142 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f38686b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Bundle f38687c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ MediaBrowserServiceImplBase f38688d;

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = this.f38688d.f38683b.f38629f.keySet().iterator();
                while (it.hasNext()) {
                    this.f38688d.m31679a((ConnectionRecord) this.f38688d.f38683b.f38629f.get((IBinder) it.next()), this.f38686b, this.f38687c);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3 */
        /* JADX INFO: loaded from: classes13.dex */
        class RunnableC24153 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ MediaSessionManager.RemoteUserInfo f38689b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ String f38690c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ Bundle f38691d;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ MediaBrowserServiceImplBase f38692f;

            @Override // java.lang.Runnable
            public void run() {
                for (int i3 = 0; i3 < this.f38692f.f38683b.f38629f.getSize(); i3++) {
                    ConnectionRecord connectionRecord = (ConnectionRecord) this.f38692f.f38683b.f38629f.m2633k(i3);
                    if (connectionRecord.f38649d.equals(this.f38689b)) {
                        this.f38692f.m31679a(connectionRecord, this.f38690c, this.f38691d);
                        return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void m31679a(ConnectionRecord connectionRecord, String str, Bundle bundle) {
            List<Pair> list = (List) connectionRecord.f38652g.get(str);
            if (list != null) {
                for (Pair pair : list) {
                    if (MediaBrowserCompatUtils.m31643b(bundle, (Bundle) pair.f35870b)) {
                        this.f38683b.m31656m(str, connectionRecord, (Bundle) pair.f35870b, bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public IBinder onBind(Intent intent) {
            if ("android.media.browse.MediaBrowserService".equals(intent.getAction())) {
                return this.f38682a.getBinder();
            }
            return null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            this.f38682a = new Messenger(this.f38683b.f38631h);
        }
    }

    public static class Result<T> {

        /* JADX INFO: renamed from: a */
        private final Object f38693a;

        /* JADX INFO: renamed from: b */
        private boolean f38694b;

        /* JADX INFO: renamed from: c */
        private boolean f38695c;

        /* JADX INFO: renamed from: d */
        private boolean f38696d;

        /* JADX INFO: renamed from: e */
        private int f38697e;

        Result(Object obj) {
            this.f38693a = obj;
        }

        /* JADX INFO: renamed from: a */
        int m31680a() {
            return this.f38697e;
        }

        /* JADX INFO: renamed from: b */
        boolean m31681b() {
            return this.f38694b || this.f38695c || this.f38696d;
        }

        /* JADX INFO: renamed from: c */
        void mo31664c(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f38693a);
        }

        /* JADX INFO: renamed from: d */
        void mo31660d(Object obj) {
        }

        /* JADX INFO: renamed from: e */
        public void m31682e(Bundle bundle) {
            if (!this.f38695c && !this.f38696d) {
                this.f38696d = true;
                mo31664c(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f38693a);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m31683f(Object obj) {
            if (!this.f38695c && !this.f38696d) {
                this.f38695c = true;
                mo31660d(obj);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f38693a);
            }
        }

        /* JADX INFO: renamed from: g */
        void m31684g(int i3) {
            this.f38697e = i3;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    static class ResultWrapper<T> {

        /* JADX INFO: renamed from: a */
        MediaBrowserService.Result f38698a;

        ResultWrapper(MediaBrowserService.Result result) {
            this.f38698a = result;
        }

        /* JADX INFO: renamed from: a */
        List m31685a(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Parcel parcel = (Parcel) it.next();
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public void m31686b(Object obj) {
            if (obj instanceof List) {
                this.f38698a.sendResult(m31685a((List) obj));
                return;
            }
            if (!(obj instanceof Parcel)) {
                this.f38698a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            this.f38698a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class ServiceBinderImpl {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MediaBrowserServiceCompat f38699a;

        /* JADX INFO: renamed from: a */
        public void m31687a(final String str, final IBinder iBinder, final Bundle bundle, final ServiceCallbacks serviceCallbacks) {
            this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ServiceBinderImpl.this.f38699a.f38629f.get(serviceCallbacks.asBinder());
                    if (connectionRecord != null) {
                        ServiceBinderImpl.this.f38699a.m31644a(str, connectionRecord, iBinder, bundle);
                        return;
                    }
                    Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + str);
                }
            });
        }

        /* JADX INFO: renamed from: b */
        public void m31688b(final String str, final int i3, final int i4, final Bundle bundle, final ServiceCallbacks serviceCallbacks) {
            if (this.f38699a.m31646c(str, i4)) {
                this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.1
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // java.lang.Runnable
                    public void run() {
                        IBinder iBinderAsBinder = serviceCallbacks.asBinder();
                        ServiceBinderImpl.this.f38699a.f38629f.remove(iBinderAsBinder);
                        ConnectionRecord connectionRecord = ServiceBinderImpl.this.f38699a.new ConnectionRecord(str, i3, i4, bundle, serviceCallbacks);
                        MediaBrowserServiceCompat mediaBrowserServiceCompat = ServiceBinderImpl.this.f38699a;
                        mediaBrowserServiceCompat.f38630g = connectionRecord;
                        BrowserRoot browserRootM31648e = mediaBrowserServiceCompat.m31648e(str, i4, bundle);
                        connectionRecord.f38653h = browserRootM31648e;
                        MediaBrowserServiceCompat mediaBrowserServiceCompat2 = ServiceBinderImpl.this.f38699a;
                        mediaBrowserServiceCompat2.f38630g = null;
                        if (browserRootM31648e != null) {
                            try {
                                mediaBrowserServiceCompat2.f38629f.put(iBinderAsBinder, connectionRecord);
                                iBinderAsBinder.linkToDeath(connectionRecord, 0);
                                if (ServiceBinderImpl.this.f38699a.f38632i != null) {
                                    serviceCallbacks.mo31698c(connectionRecord.f38653h.m31669d(), ServiceBinderImpl.this.f38699a.f38632i, connectionRecord.f38653h.m31668c());
                                    return;
                                }
                                return;
                            } catch (RemoteException unused) {
                                Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + str);
                                ServiceBinderImpl.this.f38699a.f38629f.remove(iBinderAsBinder);
                                return;
                            }
                        }
                        Log.i("MBServiceCompat", "No root for client " + str + " from service " + getClass().getName());
                        try {
                            serviceCallbacks.mo31697b();
                        } catch (RemoteException unused2) {
                            Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + str);
                        }
                    }
                });
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i4 + " package=" + str);
        }

        /* JADX INFO: renamed from: c */
        public void m31689c(final ServiceCallbacks serviceCallbacks) {
            this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ServiceBinderImpl.this.f38699a.f38629f.remove(serviceCallbacks.asBinder());
                    if (connectionRecord != null) {
                        connectionRecord.f38651f.asBinder().unlinkToDeath(connectionRecord, 0);
                    }
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public void m31690d(final String str, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.5
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ServiceBinderImpl.this.f38699a.f38629f.get(serviceCallbacks.asBinder());
                    if (connectionRecord != null) {
                        ServiceBinderImpl.this.f38699a.m31657n(str, connectionRecord, resultReceiver);
                        return;
                    }
                    Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + str);
                }
            });
        }

        /* JADX INFO: renamed from: e */
        public void m31691e(final ServiceCallbacks serviceCallbacks, final String str, final int i3, final int i4, final Bundle bundle) {
            this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.6
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord;
                    IBinder iBinderAsBinder = serviceCallbacks.asBinder();
                    ServiceBinderImpl.this.f38699a.f38629f.remove(iBinderAsBinder);
                    Iterator it = ServiceBinderImpl.this.f38699a.f38628d.iterator();
                    while (true) {
                        connectionRecord = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        ConnectionRecord connectionRecord2 = (ConnectionRecord) it.next();
                        if (connectionRecord2.f38648c == i4) {
                            connectionRecord = (TextUtils.isEmpty(str) || i3 <= 0) ? ServiceBinderImpl.this.f38699a.new ConnectionRecord(connectionRecord2.f38646a, connectionRecord2.f38647b, connectionRecord2.f38648c, bundle, serviceCallbacks) : null;
                            it.remove();
                            break;
                        }
                    }
                    if (connectionRecord == null) {
                        connectionRecord = ServiceBinderImpl.this.f38699a.new ConnectionRecord(str, i3, i4, bundle, serviceCallbacks);
                    }
                    ServiceBinderImpl.this.f38699a.f38629f.put(iBinderAsBinder, connectionRecord);
                    try {
                        iBinderAsBinder.linkToDeath(connectionRecord, 0);
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "IBinder is already dead.");
                    }
                }
            });
        }

        /* JADX INFO: renamed from: f */
        public void m31692f(final String str, final IBinder iBinder, final ServiceCallbacks serviceCallbacks) {
            this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ServiceBinderImpl.this.f38699a.f38629f.get(serviceCallbacks.asBinder());
                    if (connectionRecord == null) {
                        Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + str);
                        return;
                    }
                    if (ServiceBinderImpl.this.f38699a.m31659p(str, connectionRecord, iBinder)) {
                        return;
                    }
                    Log.w("MBServiceCompat", "removeSubscription called for " + str + " which is not subscribed");
                }
            });
        }

        /* JADX INFO: renamed from: g */
        public void m31693g(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.8
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ServiceBinderImpl.this.f38699a.f38629f.get(serviceCallbacks.asBinder());
                    if (connectionRecord != null) {
                        ServiceBinderImpl.this.f38699a.m31658o(str, bundle, connectionRecord, resultReceiver);
                        return;
                    }
                    Log.w("MBServiceCompat", "search for callback that isn't registered query=" + str);
                }
            });
        }

        /* JADX INFO: renamed from: h */
        public void m31694h(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.9
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ServiceBinderImpl.this.f38699a.f38629f.get(serviceCallbacks.asBinder());
                    if (connectionRecord != null) {
                        ServiceBinderImpl.this.f38699a.m31655l(str, bundle, connectionRecord, resultReceiver);
                        return;
                    }
                    Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
                }
            });
        }

        /* JADX INFO: renamed from: i */
        public void m31695i(final ServiceCallbacks serviceCallbacks) {
            this.f38699a.f38631h.m31700a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.7
                @Override // java.lang.Runnable
                public void run() {
                    IBinder iBinderAsBinder = serviceCallbacks.asBinder();
                    ConnectionRecord connectionRecord = (ConnectionRecord) ServiceBinderImpl.this.f38699a.f38629f.remove(iBinderAsBinder);
                    if (connectionRecord != null) {
                        iBinderAsBinder.unlinkToDeath(connectionRecord, 0);
                    }
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private interface ServiceCallbacks {
        /* JADX INFO: renamed from: a */
        void mo31696a(String str, List list, Bundle bundle, Bundle bundle2);

        IBinder asBinder();

        /* JADX INFO: renamed from: b */
        void mo31697b();

        /* JADX INFO: renamed from: c */
        void mo31698c(String str, MediaSessionCompat.Token token, Bundle bundle);
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class ServiceCallbacksCompat implements ServiceCallbacks {

        /* JADX INFO: renamed from: a */
        final Messenger f38739a;

        ServiceCallbacksCompat(Messenger messenger) {
            this.f38739a = messenger;
        }

        /* JADX INFO: renamed from: d */
        private void m31699d(int i3, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i3;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.f38739a.send(messageObtain);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        /* JADX INFO: renamed from: a */
        public void mo31696a(String str, List list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            m31699d(3, bundle3);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public IBinder asBinder() {
            return this.f38739a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        /* JADX INFO: renamed from: b */
        public void mo31697b() throws RemoteException {
            m31699d(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        /* JADX INFO: renamed from: c */
        public void mo31698c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            m31699d(1, bundle2);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private final class ServiceHandler extends Handler {

        /* JADX INFO: renamed from: a */
        private final ServiceBinderImpl f38740a;

        /* JADX INFO: renamed from: a */
        public void m31700a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.f38740a.m31688b(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new ServiceCallbacksCompat(message.replyTo));
                    break;
                case 2:
                    this.f38740a.m31689c(new ServiceCallbacksCompat(message.replyTo));
                    break;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.f38740a.m31687a(data.getString("data_media_item_id"), BundleCompat.m26414a(data, "data_callback_token"), bundle2, new ServiceCallbacksCompat(message.replyTo));
                    break;
                case 4:
                    this.f38740a.m31692f(data.getString("data_media_item_id"), BundleCompat.m26414a(data, "data_callback_token"), new ServiceCallbacksCompat(message.replyTo));
                    break;
                case 5:
                    this.f38740a.m31690d(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
                    break;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.f38740a.m31691e(new ServiceCallbacksCompat(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                    break;
                case 7:
                    this.f38740a.m31695i(new ServiceCallbacksCompat(message.replyTo));
                    break;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.f38740a.m31693g(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
                    break;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.f38740a.m31694h(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
                    break;
                default:
                    Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    break;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j3) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j3);
        }
    }

    /* JADX INFO: renamed from: a */
    void m31644a(String str, ConnectionRecord connectionRecord, IBinder iBinder, Bundle bundle) {
        List<Pair> arrayList = (List) connectionRecord.f38652g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (Pair pair : arrayList) {
            if (iBinder == pair.f35869a && MediaBrowserCompatUtils.m31642a(bundle, (Bundle) pair.f35870b)) {
                return;
            }
        }
        arrayList.add(new Pair(iBinder, bundle));
        connectionRecord.f38652g.put(str, arrayList);
        m31656m(str, connectionRecord, bundle, null);
        this.f38630g = connectionRecord;
        m31653j(str, bundle);
        this.f38630g = null;
    }

    /* JADX INFO: renamed from: b */
    List m31645b(List list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i3 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        int i4 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        if (i3 == -1 && i4 == -1) {
            return list;
        }
        int i5 = i4 * i3;
        int size = i5 + i4;
        if (i3 < 0 || i4 < 1 || i5 >= list.size()) {
            return Collections.emptyList();
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i5, size);
    }

    /* JADX INFO: renamed from: c */
    boolean m31646c(String str, int i3) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i3)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m31647d(String str, Bundle bundle, Result result) {
        result.m31682e(null);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* JADX INFO: renamed from: e */
    public abstract BrowserRoot m31648e(String str, int i3, Bundle bundle);

    /* JADX INFO: renamed from: f */
    public abstract void m31649f(String str, Result result);

    /* JADX INFO: renamed from: g */
    public void m31650g(String str, Result result, Bundle bundle) {
        result.m31684g(1);
        m31649f(str, result);
    }

    /* JADX INFO: renamed from: h */
    public void m31651h(String str, Result result) {
        result.m31684g(2);
        result.m31683f(null);
    }

    /* JADX INFO: renamed from: i */
    public void m31652i(String str, Bundle bundle, Result result) {
        result.m31684g(4);
        result.m31683f(null);
    }

    /* JADX INFO: renamed from: j */
    public void m31653j(String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: k */
    public void m31654k(String str) {
    }

    /* JADX INFO: renamed from: l */
    void m31655l(String str, Bundle bundle, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<Bundle> result = new Result<Bundle>(str) { // from class: androidx.media.MediaBrowserServiceCompat.4
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: c */
            void mo31664c(Bundle bundle2) {
                resultReceiver.send(-1, bundle2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo31660d(Bundle bundle2) {
                resultReceiver.send(0, bundle2);
            }
        };
        this.f38630g = connectionRecord;
        m31647d(str, bundle, result);
        this.f38630g = null;
        if (result.m31681b()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    /* JADX INFO: renamed from: m */
    void m31656m(final String str, final ConnectionRecord connectionRecord, final Bundle bundle, final Bundle bundle2) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo31660d(List list) {
                if (MediaBrowserServiceCompat.this.f38629f.get(connectionRecord.f38651f.asBinder()) != connectionRecord) {
                    if (MediaBrowserServiceCompat.f38625j) {
                        Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + connectionRecord.f38646a + " id=" + str);
                        return;
                    }
                    return;
                }
                if ((m31680a() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.m31645b(list, bundle);
                }
                try {
                    connectionRecord.f38651f.mo31696a(str, list, bundle, bundle2);
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str + " package=" + connectionRecord.f38646a);
                }
            }
        };
        this.f38630g = connectionRecord;
        if (bundle == null) {
            m31649f(str, result);
        } else {
            m31650g(str, result, bundle);
        }
        this.f38630g = null;
        if (result.m31681b()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + connectionRecord.f38646a + " id=" + str);
    }

    /* JADX INFO: renamed from: n */
    void m31657n(String str, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<MediaBrowserCompat.MediaItem> result = new Result<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo31660d(MediaBrowserCompat.MediaItem mediaItem) {
                if ((m31680a() & 2) != 0) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("media_item", mediaItem);
                resultReceiver.send(0, bundle);
            }
        };
        this.f38630g = connectionRecord;
        m31651h(str, result);
        this.f38630g = null;
        if (result.m31681b()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    /* JADX INFO: renamed from: o */
    void m31658o(String str, Bundle bundle, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void mo31660d(List list) {
                if ((m31680a() & 4) != 0 || list == null) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
                resultReceiver.send(0, bundle2);
            }
        };
        this.f38630g = connectionRecord;
        m31652i(str, bundle, result);
        this.f38630g = null;
        if (result.m31681b()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f38626b.onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            this.f38626b = new MediaBrowserServiceImplApi28();
        } else if (i3 >= 26) {
            this.f38626b = new MediaBrowserServiceImplApi26();
        } else if (i3 >= 23) {
            this.f38626b = new MediaBrowserServiceImplApi23();
        } else {
            this.f38626b = new MediaBrowserServiceImplApi21();
        }
        this.f38626b.onCreate();
    }

    /* JADX INFO: renamed from: p */
    boolean m31659p(String str, ConnectionRecord connectionRecord, IBinder iBinder) {
        boolean z2 = false;
        try {
            if (iBinder != null) {
                List list = (List) connectionRecord.f38652g.get(str);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (iBinder == ((Pair) it.next()).f35869a) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (list.size() == 0) {
                        connectionRecord.f38652g.remove(str);
                    }
                }
            } else if (connectionRecord.f38652g.remove(str) != null) {
                z2 = true;
            }
            this.f38630g = connectionRecord;
            m31654k(str);
            this.f38630g = null;
            return z2;
        } catch (Throwable th) {
            this.f38630g = connectionRecord;
            m31654k(str);
            this.f38630g = null;
            throw th;
        }
    }
}
