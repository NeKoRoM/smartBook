package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes9.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {

    /* JADX INFO: renamed from: b */
    final AlertController f2255b;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final AlertController.AlertParams f2256a;

        /* JADX INFO: renamed from: b */
        private final int f2257b;

        public Builder(Context context) {
            this(context, AlertDialog.m581f(context, 0));
        }

        public Builder(@NonNull Context context, @StyleRes int i3) {
            this.f2256a = new AlertController.AlertParams(new ContextThemeWrapper(context, AlertDialog.m581f(context, i3)));
            this.f2257b = i3;
        }

        /* JADX INFO: renamed from: a */
        public Builder mo583a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f2256a;
            alertParams.f2236w = listAdapter;
            alertParams.f2237x = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public Builder mo584b(View view) {
            this.f2256a.f2220g = view;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder mo585c(Drawable drawable) {
            this.f2256a.f2217d = drawable;
            return this;
        }

        @NonNull
        public AlertDialog create() {
            AlertDialog alertDialog = new AlertDialog(this.f2256a.f2214a, this.f2257b);
            this.f2256a.m578a(alertDialog.f2255b);
            alertDialog.setCancelable(this.f2256a.f2231r);
            if (this.f2256a.f2231r) {
                alertDialog.setCanceledOnTouchOutside(true);
            }
            alertDialog.setOnCancelListener(this.f2256a.f2232s);
            alertDialog.setOnDismissListener(this.f2256a.f2233t);
            DialogInterface.OnKeyListener onKeyListener = this.f2256a.f2234u;
            if (onKeyListener != null) {
                alertDialog.setOnKeyListener(onKeyListener);
            }
            return alertDialog;
        }

        /* JADX INFO: renamed from: d */
        public Builder mo586d(CharSequence charSequence) {
            this.f2256a.f2221h = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder mo587e(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f2256a;
            alertParams.f2225l = charSequence;
            alertParams.f2227n = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder mo588f(DialogInterface.OnCancelListener onCancelListener) {
            this.f2256a.f2232s = onCancelListener;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder mo589g(DialogInterface.OnKeyListener onKeyListener) {
            this.f2256a.f2234u = onKeyListener;
            return this;
        }

        @NonNull
        public Context getContext() {
            return this.f2256a.f2214a;
        }

        /* JADX INFO: renamed from: h */
        public Builder mo590h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f2256a;
            alertParams.f2222i = charSequence;
            alertParams.f2224k = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder mo591i(ListAdapter listAdapter, int i3, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f2256a;
            alertParams.f2236w = listAdapter;
            alertParams.f2237x = onClickListener;
            alertParams.f2206I = i3;
            alertParams.f2205H = true;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public AlertDialog m592j() {
            AlertDialog alertDialogCreate = create();
            alertDialogCreate.show();
            return alertDialogCreate;
        }

        public Builder setNegativeButton(@StringRes int i3, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f2256a;
            alertParams.f2225l = alertParams.f2214a.getText(i3);
            this.f2256a.f2227n = onClickListener;
            return this;
        }

        public Builder setPositiveButton(@StringRes int i3, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f2256a;
            alertParams.f2222i = alertParams.f2214a.getText(i3);
            this.f2256a.f2224k = onClickListener;
            return this;
        }

        public Builder setTitle(@Nullable CharSequence charSequence) {
            this.f2256a.f2219f = charSequence;
            return this;
        }

        public Builder setView(View view) {
            AlertController.AlertParams alertParams = this.f2256a;
            alertParams.f2239z = view;
            alertParams.f2238y = 0;
            alertParams.f2202E = false;
            return this;
        }
    }

    protected AlertDialog(Context context, int i3) {
        super(context, m581f(context, i3));
        this.f2255b = new AlertController(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: f */
    static int m581f(Context context, int i3) {
        if (((i3 >>> 24) & 255) >= 1) {
            return i3;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.f1689p, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: e */
    public ListView m582e() {
        return this.f2255b.m563d();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2255b.m564e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (this.f2255b.m565g(i3, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        if (this.f2255b.m566h(i3, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i3, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f2255b.m572q(charSequence);
    }
}
