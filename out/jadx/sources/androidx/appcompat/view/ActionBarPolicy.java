package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ActionBarPolicy {

    /* JADX INFO: renamed from: a */
    private Context f2579a;

    private ActionBarPolicy(Context context) {
        this.f2579a = context;
    }

    /* JADX INFO: renamed from: b */
    public static ActionBarPolicy m957b(Context context) {
        return new ActionBarPolicy(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m958a() {
        return this.f2579a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* JADX INFO: renamed from: c */
    public int m959c() {
        return this.f2579a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* JADX INFO: renamed from: d */
    public int m960d() {
        Configuration configuration = this.f2579a.getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i4 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i3 > 600) {
            return 5;
        }
        if (i3 > 960 && i4 > 720) {
            return 5;
        }
        if (i3 > 720 && i4 > 960) {
            return 5;
        }
        if (i3 >= 500) {
            return 4;
        }
        if (i3 > 640 && i4 > 480) {
            return 4;
        }
        if (i3 <= 480 || i4 <= 640) {
            return i3 >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* JADX INFO: renamed from: e */
    public int m961e() {
        return this.f2579a.getResources().getDimensionPixelSize(R.dimen.f1710b);
    }

    /* JADX INFO: renamed from: f */
    public int m962f() {
        TypedArray typedArrayObtainStyledAttributes = this.f2579a.obtainStyledAttributes(null, R.styleable.f1992a, R.attr.f1676c, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.f2041j, 0);
        Resources resources = this.f2579a.getResources();
        if (!m963g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R.dimen.f1709a));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* JADX INFO: renamed from: g */
    public boolean m963g() {
        return this.f2579a.getResources().getBoolean(R.bool.f1700a);
    }

    /* JADX INFO: renamed from: h */
    public boolean m964h() {
        return true;
    }
}
