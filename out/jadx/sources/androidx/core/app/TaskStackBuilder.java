package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.google.android.gms.drive.DriveFile;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class TaskStackBuilder implements Iterable<Intent> {

    /* JADX INFO: renamed from: b */
    private final ArrayList f35371b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final Context f35372c;

    public interface SupportParentable {
        Intent getSupportParentActivityIntent();
    }

    private TaskStackBuilder(Context context) {
        this.f35372c = context;
    }

    /* JADX INFO: renamed from: f */
    public static TaskStackBuilder m26871f(Context context) {
        return new TaskStackBuilder(context);
    }

    /* JADX INFO: renamed from: a */
    public TaskStackBuilder m26872a(Intent intent) {
        this.f35371b.add(intent);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public TaskStackBuilder m26873b(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f35372c.getPackageManager());
        }
        if (component != null) {
            m26875e(component);
        }
        m26872a(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public TaskStackBuilder m26874d(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof SupportParentable ? ((SupportParentable) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = NavUtils.m26456a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f35372c.getPackageManager());
            }
            m26875e(component);
            m26872a(supportParentActivityIntent);
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public TaskStackBuilder m26875e(ComponentName componentName) {
        int size = this.f35371b.size();
        try {
            Intent intentM26457b = NavUtils.m26457b(this.f35372c, componentName);
            while (intentM26457b != null) {
                this.f35371b.add(size, intentM26457b);
                intentM26457b = NavUtils.m26457b(this.f35372c, intentM26457b.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e3) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e3);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m26876g() {
        m26877h(null);
    }

    /* JADX INFO: renamed from: h */
    public void m26877h(Bundle bundle) {
        if (this.f35371b.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f35371b.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (ContextCompat.startActivities(this.f35372c, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        this.f35372c.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public Iterator<Intent> iterator() {
        return this.f35371b.iterator();
    }
}
