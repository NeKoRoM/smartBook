package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.core.os.UserManagerCompat;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.inject.Provider;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultHeartBeatController implements HeartBeatController, HeartBeatInfo {

    /* JADX INFO: renamed from: a */
    private final Provider f90975a;

    /* JADX INFO: renamed from: b */
    private final Context f90976b;

    /* JADX INFO: renamed from: c */
    private final Provider f90977c;

    /* JADX INFO: renamed from: d */
    private final Set f90978d;

    /* JADX INFO: renamed from: e */
    private final Executor f90979e;

    private DefaultHeartBeatController(final Context context, final String str, Set set, Provider provider, Executor executor) {
        this(new Provider() { // from class: com.google.firebase.heartbeatinfo.d
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return DefaultHeartBeatController.m85041j(context, str);
            }
        }, set, executor, provider, context);
    }

    DefaultHeartBeatController(Provider provider, Set set, Executor executor, Provider provider2, Context context) {
        this.f90975a = provider;
        this.f90978d = set;
        this.f90979e = executor;
        this.f90977c = provider2;
        this.f90976b = context;
    }

    /* JADX INFO: renamed from: g */
    public static Component m85038g() {
        final Qualified qualifiedM82562a = Qualified.m82562a(Background.class, Executor.class);
        return Component.m82446f(DefaultHeartBeatController.class, HeartBeatController.class, HeartBeatInfo.class).m82465b(Dependency.m82528l(Context.class)).m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82531o(HeartBeatConsumer.class)).m82465b(Dependency.m82530n(UserAgentPublisher.class)).m82465b(Dependency.m82527k(qualifiedM82562a)).m82469f(new ComponentFactory() { // from class: com.google.firebase.heartbeatinfo.c
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return DefaultHeartBeatController.m85039h(qualifiedM82562a, componentContainer);
            }
        }).m82467d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ DefaultHeartBeatController m85039h(Qualified qualified, ComponentContainer componentContainer) {
        return new DefaultHeartBeatController((Context) componentContainer.mo82471a(Context.class), ((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class)).m82282o(), componentContainer.mo82472b(HeartBeatConsumer.class), componentContainer.mo82473c(UserAgentPublisher.class), (Executor) componentContainer.mo82478h(qualified));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ String m85040i() {
        String string;
        synchronized (this) {
            try {
                HeartBeatInfoStorage heartBeatInfoStorage = (HeartBeatInfoStorage) this.f90975a.get();
                List listM85055c = heartBeatInfoStorage.m85055c();
                heartBeatInfoStorage.m85054b();
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < listM85055c.size(); i3++) {
                    HeartBeatResult heartBeatResult = (HeartBeatResult) listM85055c.get(i3);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", heartBeatResult.mo85031c());
                    jSONObject.put("dates", new JSONArray((Collection) heartBeatResult.mo85030b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes(C16907C.UTF8_NAME));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString(C16907C.UTF8_NAME);
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ HeartBeatInfoStorage m85041j(Context context, String str) {
        return new HeartBeatInfoStorage(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ Void m85042k() {
        synchronized (this) {
            ((HeartBeatInfoStorage) this.f90975a.get()).m85060k(System.currentTimeMillis(), ((UserAgentPublisher) this.f90977c.get()).getUserAgent());
        }
        return null;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    /* JADX INFO: renamed from: a */
    public synchronized HeartBeatInfo.HeartBeat mo85043a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HeartBeatInfoStorage heartBeatInfoStorage = (HeartBeatInfoStorage) this.f90975a.get();
        if (!heartBeatInfoStorage.m85058i(jCurrentTimeMillis)) {
            return HeartBeatInfo.HeartBeat.NONE;
        }
        heartBeatInfoStorage.m85057g();
        return HeartBeatInfo.HeartBeat.GLOBAL;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatController
    /* JADX INFO: renamed from: b */
    public Task mo85044b() {
        return !UserManagerCompat.m27482a(this.f90976b) ? Tasks.forResult("") : Tasks.call(this.f90979e, new Callable() { // from class: com.google.firebase.heartbeatinfo.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f90988b.m85040i();
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public Task m85045l() {
        if (this.f90978d.size() > 0 && UserManagerCompat.m27482a(this.f90976b)) {
            return Tasks.call(this.f90979e, new Callable() { // from class: com.google.firebase.heartbeatinfo.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f90987b.m85042k();
                }
            });
        }
        return Tasks.forResult(null);
    }
}
