package com.p346my.tracker.obfuscated;

import android.app.Application;
import com.p346my.tracker.plugins.MyTrackerPlugin;
import com.p346my.tracker.plugins.MyTrackerPluginConfig;
import com.p346my.tracker.plugins.PluginEventTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.p0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C18227p0 {

    /* JADX INFO: renamed from: a */
    private final List<MyTrackerPlugin> f130027a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f130028b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    private final PluginEventTracker f130029c;

    /* JADX INFO: renamed from: d */
    private final Application f130030d;

    private C18227p0(PluginEventTracker pluginEventTracker, Application application) {
        this.f130029c = pluginEventTracker;
        this.f130030d = application;
    }

    /* JADX INFO: renamed from: a */
    public static C18227p0 m118852a(C18226p c18226p, Application application) {
        return new C18227p0(PluginEventTracker.newTracker(c18226p), application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m118854b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MyTrackerPluginConfig myTrackerPluginConfig = (MyTrackerPluginConfig) it.next();
            String pluginName = myTrackerPluginConfig.getPluginName();
            C18276z0.m119120c("PluginHandler: initializing plugin " + pluginName);
            try {
                MyTrackerPlugin myTrackerPlugin = (MyTrackerPlugin) Class.forName(myTrackerPluginConfig.getPluginClass()).newInstance();
                myTrackerPlugin.init(myTrackerPluginConfig, this.f130029c, this.f130030d);
                this.f130027a.add(myTrackerPlugin);
                C18276z0.m119120c("PluginHandler: plugin " + pluginName + " is initialized");
            } catch (Throwable th) {
                C18276z0.m119119b("PluginHandler: exception occurred while initialization plugin " + pluginName, th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118855a(final List<MyTrackerPluginConfig> list) {
        if (this.f130028b.compareAndSet(false, true)) {
            C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.i3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f129912b.m118854b(list);
                }
            });
        } else {
            C18276z0.m119114a("PluginHandler: instance has already been initialized");
        }
    }
}
