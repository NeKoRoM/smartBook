package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class TintResources extends ResourcesWrapper {

    /* JADX INFO: renamed from: b */
    private final WeakReference f3497b;

    public TintResources(Context context, Resources resources) {
        super(resources);
        this.f3497b = new WeakReference(context);
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int i3) {
        Drawable drawableM1703a = m1703a(i3);
        Context context = (Context) this.f3497b.get();
        if (drawableM1703a != null && context != null) {
            ResourceManagerInternal.m1682h().m1698x(context, i3, drawableM1703a);
        }
        return drawableM1703a;
    }
}
