package com.p346my.target;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.my.target.k */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC17870k extends Dialog {

    /* JADX INFO: renamed from: a */
    public final a f128342a;

    /* JADX INFO: renamed from: com.my.target.k$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116811a(DialogC17870k dialogC17870k, FrameLayout frameLayout);

        /* JADX INFO: renamed from: b */
        void mo116813b(boolean z2);

        /* JADX INFO: renamed from: q */
        void mo116815q();
    }

    public DialogC17870k(a aVar, Context context) {
        super(context);
        this.f128342a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static DialogC17870k m117096a(a aVar, Context context) {
        return new DialogC17870k(aVar, context);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.f128342a.mo116815q();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        FrameLayout frameLayout = new FrameLayout(getContext());
        setContentView(frameLayout);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
        }
        this.f128342a.mo116811a(this, frameLayout);
        super.onCreate(bundle);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        this.f128342a.mo116813b(z2);
        super.onWindowFocusChanged(z2);
    }
}
