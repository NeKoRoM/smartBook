package p000a;

import android.view.View;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: a.f0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C0056f0 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final RelativeLayout f376a;

    /* JADX INFO: renamed from: b */
    public final AppCompatImageView f377b;

    /* JADX INFO: renamed from: c */
    public final TextView f378c;

    /* JADX INFO: renamed from: d */
    public final CardView f379d;

    /* JADX INFO: renamed from: e */
    public final WebView f380e;

    public C0056f0(RelativeLayout relativeLayout, AppCompatImageView appCompatImageView, TextView textView, CardView cardView, WebView webView) {
        this.f376a = relativeLayout;
        this.f377b = appCompatImageView;
        this.f378c = textView;
        this.f379d = cardView;
        this.f380e = webView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f376a;
    }
}
