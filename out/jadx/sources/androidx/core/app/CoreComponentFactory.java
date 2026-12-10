package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
@RestrictTo
public class CoreComponentFactory extends android.app.AppComponentFactory {

    @RestrictTo
    public interface CompatWrapped {
        /* JADX INFO: renamed from: a */
        Object m26418a();
    }

    /* JADX INFO: renamed from: a */
    static Object m26417a(Object obj) {
        Object objM26418a;
        return (!(obj instanceof CompatWrapped) || (objM26418a = ((CompatWrapped) obj).m26418a()) == null) ? obj : objM26418a;
    }

    @Override // android.app.AppComponentFactory
    public Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        return (Activity) m26417a(super.instantiateActivity(classLoader, str, intent));
    }

    @Override // android.app.AppComponentFactory
    public Application instantiateApplication(ClassLoader classLoader, String str) {
        return (Application) m26417a(super.instantiateApplication(classLoader, str));
    }

    @Override // android.app.AppComponentFactory
    public ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        return (ContentProvider) m26417a(super.instantiateProvider(classLoader, str));
    }

    @Override // android.app.AppComponentFactory
    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        return (BroadcastReceiver) m26417a(super.instantiateReceiver(classLoader, str, intent));
    }

    @Override // android.app.AppComponentFactory
    public Service instantiateService(ClassLoader classLoader, String str, Intent intent) {
        return (Service) m26417a(super.instantiateService(classLoader, str, intent));
    }
}
