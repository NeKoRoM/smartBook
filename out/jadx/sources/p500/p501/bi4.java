package p500.p501;

import android.app.AlertDialog;
import android.view.View;

/* JADX INFO: loaded from: classes14.dex */
class bi4 implements View.OnClickListener {
    private final AlertDialog val$create;

    bi4(AlertDialog alertDialog) {
        this.val$create = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.val$create.dismiss();
    }
}
