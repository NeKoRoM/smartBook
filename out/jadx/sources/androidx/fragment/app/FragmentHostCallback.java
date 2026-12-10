package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.util.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentHostCallback<E> extends FragmentContainer {

    /* JADX INFO: renamed from: b */
    private final Activity f37705b;

    /* JADX INFO: renamed from: c */
    private final Context f37706c;

    /* JADX INFO: renamed from: d */
    private final Handler f37707d;

    /* JADX INFO: renamed from: f */
    private final int f37708f;

    /* JADX INFO: renamed from: g */
    final FragmentManager f37709g;

    FragmentHostCallback(Activity activity, Context context, Handler handler, int i3) {
        this.f37709g = new FragmentManagerImpl();
        this.f37705b = activity;
        this.f37706c = (Context) Preconditions.m27671i(context, "context == null");
        this.f37707d = (Handler) Preconditions.m27671i(handler, "handler == null");
        this.f37708f = i3;
    }

    FragmentHostCallback(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    @Override // androidx.fragment.app.FragmentContainer
    /* JADX INFO: renamed from: c */
    public View mo30818c(int i3) {
        return null;
    }

    @Override // androidx.fragment.app.FragmentContainer
    /* JADX INFO: renamed from: d */
    public boolean mo30819d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    Activity m30868e() {
        return this.f37705b;
    }

    /* JADX INFO: renamed from: f */
    Context m30869f() {
        return this.f37706c;
    }

    /* JADX INFO: renamed from: g */
    public Handler m30870g() {
        return this.f37707d;
    }

    /* JADX INFO: renamed from: h */
    public void mo30839h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* JADX INFO: renamed from: i */
    public abstract Object mo30840i();

    /* JADX INFO: renamed from: j */
    public LayoutInflater mo30841j() {
        return LayoutInflater.from(this.f37706c);
    }

    /* JADX INFO: renamed from: k */
    public void m30871k(Fragment fragment, String[] strArr, int i3) {
    }

    /* JADX INFO: renamed from: l */
    public boolean mo30842l(String str) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public void m30872m(Fragment fragment, Intent intent, int i3, Bundle bundle) {
        if (i3 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        ContextCompat.startActivity(this.f37706c, intent, bundle);
    }

    /* JADX INFO: renamed from: n */
    public void m30873n(Fragment fragment, IntentSender intentSender, int i3, Intent intent, int i4, int i5, int i6, Bundle bundle) {
        if (i3 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        ActivityCompat.m26353m(this.f37705b, intentSender, i3, intent, i4, i5, i6, bundle);
    }

    /* JADX INFO: renamed from: o */
    public void mo30843o() {
    }
}
