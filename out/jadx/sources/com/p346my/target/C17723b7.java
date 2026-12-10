package com.p346my.target;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.gms.drive.DriveFile;
import com.p346my.target.common.MyTargetActivity;
import com.p346my.target.nativeads.NativeAppwallAd;
import com.p346my.target.nativeads.factories.NativeAppwallViewsFactory;
import com.p346my.target.nativeads.views.AppwallAdView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.my.target.b7 */
/* JADX INFO: loaded from: classes.dex */
public class C17723b7 implements MyTargetActivity.ActivityEngine {

    /* JADX INFO: renamed from: a */
    public final NativeAppwallAd f127888a;

    /* JADX INFO: renamed from: b */
    public WeakReference f127889b;

    /* JADX INFO: renamed from: c */
    public boolean f127890c;

    public C17723b7(NativeAppwallAd nativeAppwallAd) {
        this.f127888a = nativeAppwallAd;
    }

    /* JADX INFO: renamed from: a */
    public static C17723b7 m116503a(NativeAppwallAd nativeAppwallAd) {
        return new C17723b7(nativeAppwallAd);
    }

    /* JADX INFO: renamed from: a */
    public void m116504a() {
        m116509b();
    }

    /* JADX INFO: renamed from: a */
    public final void m116505a(ActionBar actionBar, int i3) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(actionBar.getTitle());
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), 0, actionBar.getTitle().length(), 18);
        actionBar.setTitle(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: a */
    public void m116506a(Context context) {
        if (this.f127890c) {
            AbstractC17864ja.m117087a("NativeAppwallAdEngine: Unable to open Appwall Ad twice, please dismiss currently showing ad first");
            return;
        }
        this.f127890c = true;
        MyTargetActivity.activityEngine = this;
        Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(DriveFile.MODE_READ_ONLY);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public final void m116507a(ViewGroup viewGroup) {
        C18067v c18067v = new C18067v(viewGroup.getContext());
        c18067v.setTitle(this.f127888a.getTitle());
        c18067v.setStripeColor(this.f127888a.getTitleSupplementaryColor());
        c18067v.setMainColor(this.f127888a.getTitleBackgroundColor());
        c18067v.setTitleColor(this.f127888a.getTitleTextColor());
        c18067v.setLayoutParams(new ViewGroup.LayoutParams(-1, C17881ka.m117180e(viewGroup.getContext()).m117183b(52)));
        viewGroup.addView(c18067v);
        c18067v.setOnCloseClickListener(new C18067v.a() { // from class: com.my.target.kb
            @Override // com.p346my.target.C18067v.a
            /* JADX INFO: renamed from: a */
            public final void mo117185a() {
                this.f128415a.m116509b();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m116508a(MyTargetActivity myTargetActivity) {
        Window window = myTargetActivity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        myTargetActivity.setTheme(R.style.Theme.Material.Light.DarkActionBar);
        ActionBar actionBar = myTargetActivity.getActionBar();
        if (actionBar != null) {
            actionBar.setTitle(this.f127888a.getTitle());
            actionBar.setIcon(R.color.transparent);
            actionBar.setDisplayShowTitleEnabled(true);
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setBackgroundDrawable(new ColorDrawable(this.f127888a.getTitleBackgroundColor()));
            m116505a(actionBar, this.f127888a.getTitleTextColor());
            actionBar.setElevation(C17881ka.m117180e(myTargetActivity).m117183b(4));
        }
        window.setStatusBarColor(this.f127888a.getTitleSupplementaryColor());
    }

    /* JADX INFO: renamed from: b */
    public void m116509b() {
        this.f127890c = false;
        WeakReference weakReference = this.f127889b;
        MyTargetActivity myTargetActivity = weakReference == null ? null : (MyTargetActivity) weakReference.get();
        if (myTargetActivity != null) {
            myTargetActivity.finish();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m116510b(ViewGroup viewGroup) {
        AppwallAdView appwallView = NativeAppwallViewsFactory.getAppwallView(this.f127888a, viewGroup.getContext());
        this.f127888a.registerAppwallAdView(appwallView);
        appwallView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewGroup.addView(appwallView);
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityAttach(MyTargetActivity myTargetActivity) {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public boolean onActivityBackPressed() {
        return true;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        this.f127889b = new WeakReference(myTargetActivity);
        m116508a(myTargetActivity);
        if (myTargetActivity.getActionBar() == null) {
            LinearLayout linearLayout = new LinearLayout(myTargetActivity);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(linearLayout);
            m116507a(linearLayout);
            m116510b(linearLayout);
        } else {
            m116510b(frameLayout);
        }
        NativeAppwallAd.AppwallAdListener listener = this.f127888a.getListener();
        if (listener != null) {
            listener.onDisplay(this.f127888a);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        this.f127890c = false;
        this.f127889b = null;
        NativeAppwallAd.AppwallAdListener listener = this.f127888a.getListener();
        if (listener != null) {
            listener.onDismiss(this.f127888a);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public boolean onActivityOptionsItemSelected(MenuItem menuItem) {
        WeakReference weakReference;
        MyTargetActivity myTargetActivity;
        if (menuItem.getItemId() != 16908332 || (weakReference = this.f127889b) == null || (myTargetActivity = (MyTargetActivity) weakReference.get()) == null) {
            return false;
        }
        myTargetActivity.finish();
        return true;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStart() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStop() {
    }
}
