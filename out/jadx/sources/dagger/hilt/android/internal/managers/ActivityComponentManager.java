package dagger.hilt.android.internal.managers;

import android.app.Activity;
import android.app.Application;
import androidx.view.ComponentActivity;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.internal.GeneratedComponentManager;

/* JADX INFO: loaded from: classes11.dex */
public class ActivityComponentManager implements GeneratedComponentManager<Object> {

    /* JADX INFO: renamed from: b */
    private volatile Object f162343b;

    /* JADX INFO: renamed from: c */
    private final Object f162344c = new Object();

    /* JADX INFO: renamed from: d */
    protected final Activity f162345d;

    /* JADX INFO: renamed from: f */
    private final GeneratedComponentManager f162346f;

    /* JADX INFO: loaded from: classes.dex */
    @EntryPoint
    @InstallIn
    public interface ActivityComponentBuilderEntryPoint {
        /* JADX INFO: renamed from: a */
        ActivityComponentBuilder mo99562a();
    }

    public ActivityComponentManager(Activity activity) {
        this.f162345d = activity;
        this.f162346f = new ActivityRetainedComponentManager((ComponentActivity) activity);
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public Object mo99920C() {
        if (this.f162343b == null) {
            synchronized (this.f162344c) {
                try {
                    if (this.f162343b == null) {
                        this.f162343b = m143743a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f162343b;
    }

    /* JADX INFO: renamed from: a */
    protected Object m143743a() {
        String str;
        if (this.f162345d.getApplication() instanceof GeneratedComponentManager) {
            return ((ActivityComponentBuilderEntryPoint) EntryPoints.m143727a(this.f162346f, ActivityComponentBuilderEntryPoint.class)).mo99562a().mo99400a(this.f162345d).build();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Hilt Activity must be attached to an @HiltAndroidApp Application. ");
        if (Application.class.equals(this.f162345d.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + this.f162345d.getApplication().getClass();
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    public final SavedStateHandleHolder m143744b() {
        return ((ActivityRetainedComponentManager) this.f162346f).m143748c();
    }
}
