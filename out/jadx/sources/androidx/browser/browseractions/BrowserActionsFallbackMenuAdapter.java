package androidx.browser.browseractions;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.browser.R;
import androidx.core.content.res.ResourcesCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
class BrowserActionsFallbackMenuAdapter extends BaseAdapter {

    /* JADX INFO: renamed from: b */
    private final List f3652b;

    /* JADX INFO: renamed from: c */
    private final Context f3653c;

    /* JADX INFO: loaded from: classes4.dex */
    static class ViewHolderItem {

        /* JADX INFO: renamed from: a */
        final ImageView f3659a;

        /* JADX INFO: renamed from: b */
        final TextView f3660b;

        ViewHolderItem(ImageView imageView, TextView textView) {
            this.f3659a = imageView;
            this.f3660b = textView;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f3652b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i3) {
        return this.f3652b.get(i3);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        final ViewHolderItem viewHolderItem;
        BrowserActionItem browserActionItem = (BrowserActionItem) this.f3652b.get(i3);
        if (view == null) {
            view = LayoutInflater.from(this.f3653c).inflate(R.layout.f3645a, (ViewGroup) null);
            ImageView imageView = (ImageView) view.findViewById(R.id.f3643a);
            TextView textView = (TextView) view.findViewById(R.id.f3644b);
            if (imageView == null || textView == null) {
                throw new IllegalStateException("Browser Actions fallback UI does not contain necessary Views.");
            }
            viewHolderItem = new ViewHolderItem(imageView, textView);
            view.setTag(viewHolderItem);
        } else {
            viewHolderItem = (ViewHolderItem) view.getTag();
        }
        final String strM1980e = browserActionItem.m1980e();
        viewHolderItem.f3660b.setText(strM1980e);
        if (browserActionItem.m1977b() != 0) {
            viewHolderItem.f3659a.setImageDrawable(ResourcesCompat.m27013f(this.f3653c.getResources(), browserActionItem.m1977b(), null));
        } else if (browserActionItem.m1978c() != null) {
            final ListenableFuture listenableFutureM1984a = BrowserServiceFileProvider.m1984a(this.f3653c.getContentResolver(), browserActionItem.m1978c());
            listenableFutureM1984a.addListener(new Runnable() { // from class: androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap bitmap;
                    if (TextUtils.equals(strM1980e, viewHolderItem.f3660b.getText())) {
                        try {
                            bitmap = (Bitmap) listenableFutureM1984a.get();
                        } catch (InterruptedException | ExecutionException unused) {
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            viewHolderItem.f3659a.setVisibility(0);
                            viewHolderItem.f3659a.setImageBitmap(bitmap);
                        } else {
                            viewHolderItem.f3659a.setVisibility(4);
                            viewHolderItem.f3659a.setImageBitmap(null);
                        }
                    }
                }
            }, new Executor() { // from class: androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter.2
                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    runnable.run();
                }
            });
        } else {
            viewHolderItem.f3659a.setImageBitmap(null);
            viewHolderItem.f3659a.setVisibility(4);
        }
        return view;
    }
}
