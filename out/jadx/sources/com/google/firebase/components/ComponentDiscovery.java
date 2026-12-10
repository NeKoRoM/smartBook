package com.google.firebase.components;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.inject.Provider;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ComponentDiscovery<T> {

    /* JADX INFO: renamed from: a */
    private final Object f88937a;

    /* JADX INFO: renamed from: b */
    private final RegistrarNameRetriever f88938b;

    /* JADX INFO: loaded from: classes12.dex */
    private static class MetadataRegistrarNameRetriever implements RegistrarNameRetriever<Context> {

        /* JADX INFO: renamed from: a */
        private final Class f88939a;

        private MetadataRegistrarNameRetriever(Class cls) {
            this.f88939a = cls;
        }

        /* JADX INFO: renamed from: b */
        private Bundle m82485b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) this.f88939a), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("ComponentDiscovery", this.f88939a + " has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }

        @Override // com.google.firebase.components.ComponentDiscovery.RegistrarNameRetriever
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List mo82486a(Context context) {
            Bundle bundleM82485b = m82485b(context);
            if (bundleM82485b == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleM82485b.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleM82485b.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }
    }

    @VisibleForTesting
    interface RegistrarNameRetriever<T> {
        /* JADX INFO: renamed from: a */
        List mo82486a(Object obj);
    }

    ComponentDiscovery(Object obj, RegistrarNameRetriever registrarNameRetriever) {
        this.f88937a = obj;
        this.f88938b = registrarNameRetriever;
    }

    /* JADX INFO: renamed from: c */
    public static ComponentDiscovery m82481c(Context context, Class cls) {
        return new ComponentDiscovery(context, new MetadataRegistrarNameRetriever(cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static ComponentRegistrar m82482d(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e3) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e3);
        } catch (InstantiationException e4) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e4);
        } catch (NoSuchMethodException e5) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e5);
        } catch (InvocationTargetException e6) {
            throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e6);
        }
    }

    /* JADX INFO: renamed from: b */
    public List m82484b() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f88938b.mo82486a(this.f88937a)) {
            arrayList.add(new Provider() { // from class: com.google.firebase.components.d
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return ComponentDiscovery.m82482d(str);
                }
            });
        }
        return arrayList;
    }
}
