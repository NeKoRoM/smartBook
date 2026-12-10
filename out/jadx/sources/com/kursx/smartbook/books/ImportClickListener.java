package com.kursx.smartbook.books;

import android.content.ActivityNotFoundException;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import com.kursx.smartbook.common.files.FileChooserContract;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/books/ImportClickListener;", "Landroidx/activity/result/ActivityResultCallback;", "Landroid/net/Uri;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "bottomSheet", "Lcom/kursx/smartbook/books/BooksMvpView;", "booksMvpView", "<init>", "(Landroid/view/View;Lcom/kursx/smartbook/books/BooksMvpView;)V", "result", "", "a", "(Landroid/net/Uri;)V", "v", "onClick", "(Landroid/view/View;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/books/BooksMvpView;", "Landroidx/activity/result/ActivityResultLauncher;", "c", "Landroidx/activity/result/ActivityResultLauncher;", "fileChooser", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "txtChooser", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ImportClickListener implements ActivityResultCallback<Uri>, View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BooksMvpView booksMvpView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ActivityResultLauncher fileChooser;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ActivityResultLauncher txtChooser;

    public ImportClickListener(View bottomSheet, BooksMvpView booksMvpView) {
        Intrinsics.m151744j(bottomSheet, "bottomSheet");
        Intrinsics.m151744j(booksMvpView, "booksMvpView");
        this.booksMvpView = booksMvpView;
        this.fileChooser = booksMvpView.mo100474J(new FileChooserContract(null, 1, null), this);
        this.txtChooser = booksMvpView.mo100474J(new FileChooserContract("text/plain"), this);
        ViewExtensionsKt.m108791l(bottomSheet, R.id.f106290x).setOnClickListener(this);
        ViewExtensionsKt.m108791l(bottomSheet, R.id.f106250A).setOnClickListener(this);
        TextView textView = (TextView) bottomSheet.findViewById(R.id.f106291y);
        textView.setOnClickListener(this);
        textView.setCompoundDrawablesWithIntrinsicBounds(AppCompatResources.m875b(textView.getContext(), com.kursx.smartbook.res.R.drawable.f114254n), (Drawable) null, (Drawable) null, (Drawable) null);
        ViewExtensionsKt.m108791l(bottomSheet, R.id.f106292z).setOnClickListener(this);
    }

    @Override // androidx.view.result.ActivityResultCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onActivityResult(Uri result) {
        if (result != null) {
            this.booksMvpView.mo100485b(result);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        ActivityResultLauncher activityResultLauncher;
        Intrinsics.m151744j(v2, "v");
        try {
            int id = v2.getId();
            if (id == R.id.f106290x) {
                this.booksMvpView.mo100497z();
                return;
            }
            if (id == R.id.f106292z) {
                this.booksMvpView.mo100493n();
                return;
            }
            if (id == R.id.f106250A) {
                activityResultLauncher = this.txtChooser;
            } else {
                activityResultLauncher = id == R.id.f106291y ? this.fileChooser : null;
            }
            if (activityResultLauncher != null) {
                activityResultLauncher.m420a(Unit.f175455a);
            }
        } catch (ActivityNotFoundException unused) {
            this.booksMvpView.mo102079B(com.kursx.smartbook.shared.R.string.f117676Y0);
        }
    }
}
