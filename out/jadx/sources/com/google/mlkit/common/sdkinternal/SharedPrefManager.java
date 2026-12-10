package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.model.RemoteModel;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class SharedPrefManager {

    /* JADX INFO: renamed from: b */
    public static final Component f93368b = Component.m82445e(SharedPrefManager.class).m82465b(Dependency.m82528l(MlKitContext.class)).m82465b(Dependency.m82528l(Context.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.sdkinternal.zzs
        @Override // com.google.firebase.components.ComponentFactory
        public final Object create(ComponentContainer componentContainer) {
            return new SharedPrefManager((Context) componentContainer.mo82471a(Context.class));
        }
    }).m82467d();

    /* JADX INFO: renamed from: a */
    protected final Context f93369a;

    public SharedPrefManager(Context context) {
        this.f93369a = context;
    }

    /* JADX INFO: renamed from: f */
    public static SharedPrefManager m87776f(MlKitContext mlKitContext) {
        return (SharedPrefManager) mlKitContext.m87753a(SharedPrefManager.class);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m87777a(RemoteModel remoteModel) {
        m87791p().edit().remove(String.format("downloading_model_id_%s", remoteModel.mo87728e())).remove(String.format("downloading_model_hash_%s", remoteModel.mo87728e())).remove(String.format("downloading_model_type_%s", m87779c(remoteModel))).remove(String.format("downloading_begin_time_%s", remoteModel.mo87728e())).remove(String.format("model_first_use_time_%s", remoteModel.mo87728e())).apply();
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m87778b(RemoteModel remoteModel) {
        m87791p().edit().remove(String.format("current_model_hash_%s", remoteModel.mo87728e())).commit();
    }

    /* JADX INFO: renamed from: c */
    public synchronized String m87779c(RemoteModel remoteModel) {
        return m87791p().getString(String.format("downloading_model_hash_%s", remoteModel.mo87728e()), null);
    }

    /* JADX INFO: renamed from: d */
    public synchronized Long m87780d(RemoteModel remoteModel) {
        long j3 = m87791p().getLong(String.format("downloading_model_id_%s", remoteModel.mo87728e()), -1L);
        if (j3 < 0) {
            return null;
        }
        return Long.valueOf(j3);
    }

    /* JADX INFO: renamed from: e */
    public synchronized String m87781e(RemoteModel remoteModel) {
        return m87791p().getString(String.format("bad_hash_%s", remoteModel.mo87728e()), null);
    }

    /* JADX INFO: renamed from: g */
    public synchronized String m87782g(RemoteModel remoteModel) {
        return m87791p().getString(String.format("current_model_hash_%s", remoteModel.mo87728e()), null);
    }

    /* JADX INFO: renamed from: h */
    public synchronized String m87783h() {
        String string = m87791p().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        m87791p().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    /* JADX INFO: renamed from: i */
    public synchronized long m87784i(RemoteModel remoteModel) {
        return m87791p().getLong(String.format("downloading_begin_time_%s", remoteModel.mo87728e()), 0L);
    }

    /* JADX INFO: renamed from: j */
    public synchronized long m87785j(RemoteModel remoteModel) {
        return m87791p().getLong(String.format("model_first_use_time_%s", remoteModel.mo87728e()), 0L);
    }

    /* JADX INFO: renamed from: k */
    public synchronized String m87786k() {
        return m87791p().getString("app_version", null);
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m87787l(long j3, ModelInfo modelInfo) {
        String strM87759b = modelInfo.m87759b();
        m87791p().edit().putString(String.format("downloading_model_hash_%s", strM87759b), modelInfo.m87758a()).putLong(String.format("downloading_model_id_%s", strM87759b), j3).putLong(String.format("downloading_begin_time_%s", strM87759b), SystemClock.elapsedRealtime()).apply();
    }

    /* JADX INFO: renamed from: m */
    public synchronized void m87788m(RemoteModel remoteModel, String str, String str2) {
        m87791p().edit().putString(String.format("bad_hash_%s", remoteModel.mo87728e()), str).putString("app_version", str2).apply();
    }

    /* JADX INFO: renamed from: n */
    public synchronized void m87789n(RemoteModel remoteModel, String str) {
        m87791p().edit().putString(String.format("current_model_hash_%s", remoteModel.mo87728e()), str).apply();
    }

    /* JADX INFO: renamed from: o */
    public synchronized void m87790o(RemoteModel remoteModel, long j3) {
        m87791p().edit().putLong(String.format("model_first_use_time_%s", remoteModel.mo87728e()), j3).apply();
    }

    /* JADX INFO: renamed from: p */
    protected final SharedPreferences m87791p() {
        return this.f93369a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
