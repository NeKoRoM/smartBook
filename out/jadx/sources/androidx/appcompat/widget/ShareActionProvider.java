package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes8.dex */
public class ShareActionProvider extends ActionProvider {

    /* JADX INFO: renamed from: d */
    private int f3452d;

    /* JADX INFO: renamed from: e */
    private final ShareMenuItemOnMenuItemClickListener f3453e;

    /* JADX INFO: renamed from: f */
    final Context f3454f;

    /* JADX INFO: renamed from: g */
    String f3455g;

    /* JADX INFO: renamed from: h */
    OnShareTargetSelectedListener f3456h;

    /* JADX INFO: loaded from: classes14.dex */
    public interface OnShareTargetSelectedListener {
        /* JADX INFO: renamed from: a */
        boolean m1776a(ShareActionProvider shareActionProvider, Intent intent);
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class ShareActivityChooserModelPolicy implements ActivityChooserModel.OnChooseActivityListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ShareActionProvider f3457a;

        @Override // androidx.appcompat.widget.ActivityChooserModel.OnChooseActivityListener
        /* JADX INFO: renamed from: a */
        public boolean mo1307a(ActivityChooserModel activityChooserModel, Intent intent) {
            ShareActionProvider shareActionProvider = this.f3457a;
            OnShareTargetSelectedListener onShareTargetSelectedListener = shareActionProvider.f3456h;
            if (onShareTargetSelectedListener == null) {
                return false;
            }
            onShareTargetSelectedListener.m1776a(shareActionProvider, intent);
            return false;
        }
    }

    private class ShareMenuItemOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ShareActionProvider f3458a;

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ShareActionProvider shareActionProvider = this.f3458a;
            Intent intentM1298b = ActivityChooserModel.m1291d(shareActionProvider.f3454f, shareActionProvider.f3455g).m1298b(menuItem.getItemId());
            if (intentM1298b == null) {
                return true;
            }
            String action = intentM1298b.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                this.f3458a.m1775l(intentM1298b);
            }
            this.f3458a.f3454f.startActivity(intentM1298b);
            return true;
        }
    }

    @Override // androidx.core.view.ActionProvider
    /* JADX INFO: renamed from: a */
    public boolean mo1173a() {
        return true;
    }

    @Override // androidx.core.view.ActionProvider
    /* JADX INFO: renamed from: c */
    public View mo1174c() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f3454f);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(ActivityChooserModel.m1291d(this.f3454f, this.f3455g));
        }
        TypedValue typedValue = new TypedValue();
        this.f3454f.getTheme().resolveAttribute(R.attr.f1683j, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(AppCompatResources.m875b(this.f3454f, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(R.string.f1856r);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(R.string.f1855q);
        return activityChooserView;
    }

    @Override // androidx.core.view.ActionProvider
    /* JADX INFO: renamed from: f */
    public void mo1176f(SubMenu subMenu) {
        subMenu.clear();
        ActivityChooserModel activityChooserModelM1291d = ActivityChooserModel.m1291d(this.f3454f, this.f3455g);
        PackageManager packageManager = this.f3454f.getPackageManager();
        int iM1300f = activityChooserModelM1291d.m1300f();
        int iMin = Math.min(iM1300f, this.f3452d);
        for (int i3 = 0; i3 < iMin; i3++) {
            ResolveInfo resolveInfoM1299e = activityChooserModelM1291d.m1299e(i3);
            subMenu.add(0, i3, i3, resolveInfoM1299e.loadLabel(packageManager)).setIcon(resolveInfoM1299e.loadIcon(packageManager)).setOnMenuItemClickListener(this.f3453e);
        }
        if (iMin < iM1300f) {
            SubMenu subMenuAddSubMenu = subMenu.addSubMenu(0, iMin, iMin, this.f3454f.getString(R.string.f1840b));
            for (int i4 = 0; i4 < iM1300f; i4++) {
                ResolveInfo resolveInfoM1299e2 = activityChooserModelM1291d.m1299e(i4);
                subMenuAddSubMenu.add(0, i4, i4, resolveInfoM1299e2.loadLabel(packageManager)).setIcon(resolveInfoM1299e2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f3453e);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    void m1775l(Intent intent) {
        intent.addFlags(134742016);
    }
}
