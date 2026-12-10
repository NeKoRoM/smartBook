package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes11.dex */
@Singleton
class MetadataBackendRegistry implements BackendRegistry {

    /* JADX INFO: renamed from: a */
    private final BackendFactoryProvider f73074a;

    /* JADX INFO: renamed from: b */
    private final CreationContextFactory f73075b;

    /* JADX INFO: renamed from: c */
    private final Map f73076c;

    /* JADX INFO: loaded from: classes6.dex */
    static class BackendFactoryProvider {

        /* JADX INFO: renamed from: a */
        private final Context f73077a;

        /* JADX INFO: renamed from: b */
        private Map f73078b = null;

        BackendFactoryProvider(Context context) {
            this.f73077a = context;
        }

        /* JADX INFO: renamed from: a */
        private Map m66848a(Context context) {
            Bundle bundleM66850d = m66850d(context);
            if (bundleM66850d == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.emptyMap();
            }
            HashMap map = new HashMap();
            for (String str : bundleM66850d.keySet()) {
                Object obj = bundleM66850d.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(StringUtils.COMMA, -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        /* JADX INFO: renamed from: c */
        private Map m66849c() {
            if (this.f73078b == null) {
                this.f73078b = m66848a(this.f73077a);
            }
            return this.f73078b;
        }

        /* JADX INFO: renamed from: d */
        private static Bundle m66850d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        BackendFactory m66851b(String str) {
            String str2 = (String) m66849c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (BackendFactory) Class.forName(str2).asSubclass(BackendFactory.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e3) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e3);
                return null;
            } catch (IllegalAccessException e4) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e4);
                return null;
            } catch (InstantiationException e5) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e5);
                return null;
            } catch (NoSuchMethodException e6) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e6);
                return null;
            } catch (InvocationTargetException e7) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e7);
                return null;
            }
        }
    }

    MetadataBackendRegistry(Context context, CreationContextFactory creationContextFactory) {
        this(new BackendFactoryProvider(context), creationContextFactory);
    }

    MetadataBackendRegistry(BackendFactoryProvider backendFactoryProvider, CreationContextFactory creationContextFactory) {
        this.f73076c = new HashMap();
        this.f73074a = backendFactoryProvider;
        this.f73075b = creationContextFactory;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRegistry
    public synchronized TransportBackend get(String str) {
        if (this.f73076c.containsKey(str)) {
            return (TransportBackend) this.f73076c.get(str);
        }
        BackendFactory backendFactoryM66851b = this.f73074a.m66851b(str);
        if (backendFactoryM66851b == null) {
            return null;
        }
        TransportBackend transportBackendCreate = backendFactoryM66851b.create(this.f73075b.m66844a(str));
        this.f73076c.put(str, transportBackendCreate);
        return transportBackendCreate;
    }
}
